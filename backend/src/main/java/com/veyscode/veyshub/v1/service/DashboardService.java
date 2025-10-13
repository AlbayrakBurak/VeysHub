package com.veyscode.veyshub.v1.service;

import com.veyscode.veyshub.v1.dto.DashboardStatsDto;
import com.veyscode.veyshub.v1.dto.MonthlyRevenueDto;
import com.veyscode.veyshub.v1.dto.MonthlyProjectCountDto;
import com.veyscode.veyshub.v1.dto.ProjectDto;
import com.veyscode.veyshub.v1.dto.TaskDto;
import com.veyscode.veyshub.v1.entity.Company;
import com.veyscode.veyshub.v1.entity.Project;
import com.veyscode.veyshub.v1.entity.Task;
import com.veyscode.veyshub.repository.*;
import com.veyscode.veyshub.v1.repository.CompanyRepository;
import com.veyscode.veyshub.v1.repository.ProjectRepository;
import com.veyscode.veyshub.v1.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {
    
    @Autowired
    private CompanyRepository companyRepository;
    
    @Autowired
    private ProjectRepository projectRepository;
    
    @Autowired
    private TaskRepository taskRepository;
    
    
    @Autowired
    private ProjectService projectService;
    
    @Autowired
    private TaskService taskService;
    
    public DashboardStatsDto getDashboardStats(String startDate, String endDate) {
        DashboardStatsDto stats = new DashboardStatsDto();
        
        // Company statistics
        stats.setTotalCompanies(companyRepository.count());
        stats.setActiveCompanies(companyRepository.countByStatus(Company.CompanyStatus.ACTIVE));
        
        // Project statistics
        stats.setTotalProjects(projectRepository.count());
        stats.setActiveProjects(projectRepository.countByStatus(Project.ProjectStatus.IN_PROGRESS));
        stats.setCompletedProjects(projectRepository.countByStatus(Project.ProjectStatus.COMPLETED));
        
        // Task statistics
        stats.setTotalTasks(taskRepository.count());
        stats.setCompletedTasks(taskRepository.countByStatus(Task.TaskStatus.DONE));
        stats.setPendingTasks(taskRepository.countByStatus(Task.TaskStatus.TODO) + 
                             taskRepository.countByStatus(Task.TaskStatus.IN_PROGRESS));
        
        // Revenue statistics
        LocalDate now = LocalDate.now();
        LocalDate filterStartDate = now.minusMonths(1); // Default to last month
        LocalDate filterEndDate = now;
        
        // Parse date filters if provided
        if (startDate != null && endDate != null) {
            try {
                filterStartDate = LocalDate.parse(startDate);
                filterEndDate = LocalDate.parse(endDate);
            } catch (Exception e) {
                // Use default dates if parsing fails
            }
        }
        
        // New calculation logic based on project fields
        Double totalCost = projectRepository.getTotalCostFromAllProjects();
        stats.setTotalCost(BigDecimal.valueOf(totalCost != null ? totalCost : 0.0));
        
        // Total Revenue should be from agreed prices, not quoted prices
        Double totalRevenue = projectRepository.getTotalAgreedPrices();
        stats.setTotalRevenue(BigDecimal.valueOf(totalRevenue != null ? totalRevenue : 0.0));
        
        // Get payment data first
        Double totalAgreedPrices = projectRepository.getTotalAgreedPrices();
        Double totalPaymentMade = projectRepository.getTotalPaymentMade();
        BigDecimal agreedPrices = BigDecimal.valueOf(totalAgreedPrices != null ? totalAgreedPrices : 0.0);
        BigDecimal paymentMade = BigDecimal.valueOf(totalPaymentMade != null ? totalPaymentMade : 0.0);
        
        // Net Profit = Payment Made - Total Cost (only from actual payments received)
        BigDecimal netProfit = paymentMade.subtract(stats.getTotalCost());
        stats.setNetProfit(netProfit);
        
        // Expected Payment = Agreed Price - Payment Made
        BigDecimal pendingPayment = agreedPrices.subtract(paymentMade);
        stats.setPendingPayment(pendingPayment);
        
        // Set breakdown fields for detailed display
        stats.setTotalPaymentMade(paymentMade);
        stats.setTotalAgreedPrice(agreedPrices);
        
        // Keep existing monthly/yearly calculations from payments for charts
        Double monthlyRevenue = projectRepository.getMonthlyPaymentMade(now.getYear(), now.getMonthValue());
        stats.setMonthlyRevenue(BigDecimal.valueOf(monthlyRevenue != null ? monthlyRevenue : 0.0));
        
        Double yearlyRevenue = projectRepository.getTotalPaymentMade();
        stats.setYearlyRevenue(BigDecimal.valueOf(yearlyRevenue != null ? yearlyRevenue : 0.0));
        
        // Expense statistics (using project totalCost as expenses)
        Double totalExpenses = projectRepository.getTotalCostFromAllProjects();
        stats.setTotalExpenses(BigDecimal.valueOf(totalExpenses != null ? totalExpenses : 0.0));
        
        // Monthly expenses (simplified - using current month cost)
        Double monthlyExpenses = projectRepository.getTotalCostFromAllProjects() / 12; // Rough estimate
        stats.setMonthlyExpenses(BigDecimal.valueOf(monthlyExpenses != null ? monthlyExpenses : 0.0));
        
        // Note: Monthly net profit calculation is handled above, overall net profit is calculated from project fields
        
        // Recent projects (last 3, ordered by creation date DESC)
        List<ProjectDto> recentProjects = projectService.getAllProjects()
                .stream()
                .sorted((p1, p2) -> p2.getCreatedAt().compareTo(p1.getCreatedAt()))
                .limit(3)
                .collect(Collectors.toList());
        stats.setRecentProjects(recentProjects);
        
        // Upcoming deadlines (next 7 days)
        List<TaskDto> upcomingDeadlines = taskService.getUpcomingDeadlines(7);
        stats.setUpcomingDeadlines(upcomingDeadlines);
        
        // Overdue tasks
        List<TaskDto> overdueTasks = taskService.getOverdueTasks();
        stats.setOverdueTasks(overdueTasks);
        
        // Monthly revenue data for chart (based on date range or last 12 months)
        List<MonthlyRevenueDto> monthlyRevenueData = getMonthlyRevenueData(filterStartDate, filterEndDate);
        stats.setMonthlyRevenueData(monthlyRevenueData);
        
        // Monthly project count data for chart
        List<MonthlyProjectCountDto> monthlyProjectCountData = getMonthlyProjectCountData();
        stats.setMonthlyProjectCountData(monthlyProjectCountData);
        
        return stats;
    }
    
    private List<MonthlyRevenueDto> getMonthlyRevenueData(LocalDate startDate, LocalDate endDate) {
        List<MonthlyRevenueDto> monthlyData = new ArrayList<>();
        
        String[] monthNames = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", 
                              "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        
        // Calculate months between start and end date
        LocalDate current = startDate.withDayOfMonth(1); // Start from first day of month
        
        while (!current.isAfter(endDate.withDayOfMonth(1))) {
            int year = current.getYear();
            int month = current.getMonthValue();
            String monthName = monthNames[month - 1];
            
            // Use project paymentMade data instead of payment table
            Double revenue = projectRepository.getMonthlyPaymentMade(year, month);
            BigDecimal revenueAmount = BigDecimal.valueOf(revenue != null ? revenue : 0.0);
            
            monthlyData.add(new MonthlyRevenueDto(monthName, revenueAmount));
            
            current = current.plusMonths(1);
        }
        
        return monthlyData;
    }
    
    private List<MonthlyProjectCountDto> getMonthlyProjectCountData() {
        List<MonthlyProjectCountDto> monthlyData = new ArrayList<>();
        
        String[] monthNames = {
            "Ocak", "Şubat", "Mart", "Nisan", "Mayıs", "Haziran",
            "Temmuz", "Ağustos", "Eylül", "Ekim", "Kasım", "Aralık"
        };
        
        int currentYear = LocalDate.now().getYear();
        
        for (int month = 1; month <= 12; month++) {
            String monthName = monthNames[month - 1];
            Long count = projectRepository.countProjectsByMonth(currentYear, month);
            
            monthlyData.add(new MonthlyProjectCountDto(monthName, count != null ? count : 0L));
        }
        
        return monthlyData;
    }
}
