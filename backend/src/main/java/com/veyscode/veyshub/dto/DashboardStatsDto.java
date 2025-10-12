package com.veyscode.veyshub.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class DashboardStatsDto {
    
    private long totalCompanies;
    private long activeCompanies;
    private long totalProjects;
    private long activeProjects;
    private long completedProjects;
    private long totalTasks;
    private long completedTasks;
    private long pendingTasks;
    
    private BigDecimal totalCost;
    private BigDecimal totalRevenue;
    private BigDecimal netProfit;
    private BigDecimal pendingPayment;
    
    // Breakdown fields for detailed display
    private BigDecimal totalPaymentMade;
    private BigDecimal totalAgreedPrice;
    
    private BigDecimal monthlyRevenue;
    private BigDecimal yearlyRevenue;
    private BigDecimal totalExpenses;
    private BigDecimal monthlyExpenses;
    
    private List<MonthlyRevenueDto> monthlyRevenueData;
    private List<MonthlyProjectCountDto> monthlyProjectCountData;
    private List<ProjectDto> recentProjects;
    private List<TaskDto> upcomingDeadlines;
    private List<TaskDto> overdueTasks;
    
    // Constructors
    public DashboardStatsDto() {}
    
    // Getters and Setters
    public long getTotalCompanies() {
        return totalCompanies;
    }
    
    public void setTotalCompanies(long totalCompanies) {
        this.totalCompanies = totalCompanies;
    }
    
    public long getActiveCompanies() {
        return activeCompanies;
    }
    
    public void setActiveCompanies(long activeCompanies) {
        this.activeCompanies = activeCompanies;
    }
    
    public long getTotalProjects() {
        return totalProjects;
    }
    
    public void setTotalProjects(long totalProjects) {
        this.totalProjects = totalProjects;
    }
    
    public long getActiveProjects() {
        return activeProjects;
    }
    
    public void setActiveProjects(long activeProjects) {
        this.activeProjects = activeProjects;
    }
    
    public long getCompletedProjects() {
        return completedProjects;
    }
    
    public void setCompletedProjects(long completedProjects) {
        this.completedProjects = completedProjects;
    }
    
    public long getTotalTasks() {
        return totalTasks;
    }
    
    public void setTotalTasks(long totalTasks) {
        this.totalTasks = totalTasks;
    }
    
    public long getCompletedTasks() {
        return completedTasks;
    }
    
    public void setCompletedTasks(long completedTasks) {
        this.completedTasks = completedTasks;
    }
    
    public long getPendingTasks() {
        return pendingTasks;
    }
    
    public void setPendingTasks(long pendingTasks) {
        this.pendingTasks = pendingTasks;
    }
    
    public BigDecimal getTotalCost() {
        return totalCost;
    }
    
    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }
    
    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
    
    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
    
    public BigDecimal getMonthlyRevenue() {
        return monthlyRevenue;
    }
    
    public void setMonthlyRevenue(BigDecimal monthlyRevenue) {
        this.monthlyRevenue = monthlyRevenue;
    }
    
    public BigDecimal getYearlyRevenue() {
        return yearlyRevenue;
    }
    
    public void setYearlyRevenue(BigDecimal yearlyRevenue) {
        this.yearlyRevenue = yearlyRevenue;
    }
    
    public BigDecimal getPendingPayment() {
        return pendingPayment;
    }
    
    public void setPendingPayment(BigDecimal pendingPayment) {
        this.pendingPayment = pendingPayment;
    }
    
    public BigDecimal getTotalExpenses() {
        return totalExpenses;
    }
    
    public void setTotalExpenses(BigDecimal totalExpenses) {
        this.totalExpenses = totalExpenses;
    }
    
    public BigDecimal getMonthlyExpenses() {
        return monthlyExpenses;
    }
    
    public void setMonthlyExpenses(BigDecimal monthlyExpenses) {
        this.monthlyExpenses = monthlyExpenses;
    }
    
    public BigDecimal getNetProfit() {
        return netProfit;
    }
    
    public void setNetProfit(BigDecimal netProfit) {
        this.netProfit = netProfit;
    }
    
    public List<MonthlyRevenueDto> getMonthlyRevenueData() {
        return monthlyRevenueData;
    }
    
    public void setMonthlyRevenueData(List<MonthlyRevenueDto> monthlyRevenueData) {
        this.monthlyRevenueData = monthlyRevenueData;
    }
    
    public List<ProjectDto> getRecentProjects() {
        return recentProjects;
    }
    
    public void setRecentProjects(List<ProjectDto> recentProjects) {
        this.recentProjects = recentProjects;
    }
    
    public List<TaskDto> getUpcomingDeadlines() {
        return upcomingDeadlines;
    }
    
    public void setUpcomingDeadlines(List<TaskDto> upcomingDeadlines) {
        this.upcomingDeadlines = upcomingDeadlines;
    }
    
    public List<TaskDto> getOverdueTasks() {
        return overdueTasks;
    }
    
    public void setOverdueTasks(List<TaskDto> overdueTasks) {
        this.overdueTasks = overdueTasks;
    }
    
    public BigDecimal getTotalPaymentMade() {
        return totalPaymentMade;
    }
    
    public void setTotalPaymentMade(BigDecimal totalPaymentMade) {
        this.totalPaymentMade = totalPaymentMade;
    }
    
    public BigDecimal getTotalAgreedPrice() {
        return totalAgreedPrice;
    }
    
    public void setTotalAgreedPrice(BigDecimal totalAgreedPrice) {
        this.totalAgreedPrice = totalAgreedPrice;
    }
    
    public List<MonthlyProjectCountDto> getMonthlyProjectCountData() {
        return monthlyProjectCountData;
    }
    
    public void setMonthlyProjectCountData(List<MonthlyProjectCountDto> monthlyProjectCountData) {
        this.monthlyProjectCountData = monthlyProjectCountData;
    }
}
