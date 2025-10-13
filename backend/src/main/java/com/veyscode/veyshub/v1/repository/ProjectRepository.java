package com.veyscode.veyshub.v1.repository;

import com.veyscode.veyshub.v1.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    
    // Find projects by company
    List<Project> findByCompanyId(Long companyId);
    
    // Find projects by status
    List<Project> findByStatus(Project.ProjectStatus status);
    
    // Find projects by priority
    List<Project> findByPriority(Project.ProjectPriority priority);
    
    // Find projects by company and status
    List<Project> findByCompanyIdAndStatus(Long companyId, Project.ProjectStatus status);
    
    // Find projects ending soon (within specified days)
    @Query("SELECT p FROM Project p WHERE p.endDate BETWEEN :startDate AND :endDate")
    List<Project> findProjectsEndingBetween(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    // Find overdue projects
    @Query("SELECT p FROM Project p WHERE p.endDate < :today AND p.status NOT IN ('COMPLETED', 'CANCELLED')")
    List<Project> findOverdueProjects(@Param("today") LocalDate today);
    
    // Find active projects
    @Query("SELECT p FROM Project p WHERE p.status IN ('PLANNING', 'IN_PROGRESS', 'TESTING') ORDER BY p.priority DESC, p.endDate ASC")
    List<Project> findActiveProjects();
    
    // Count projects by status
    long countByStatus(Project.ProjectStatus status);
    
    // Calculate total cost by status
    @Query("SELECT COALESCE(SUM(p.totalCost), 0) FROM Project p WHERE p.status = :status")
    Double getTotalCostByStatus(@Param("status") Project.ProjectStatus status);
    
    // Calculate quoted price by status
    @Query("SELECT COALESCE(SUM(p.quotedPrice), 0) FROM Project p WHERE p.status = :status")
    Double getQuotedPriceByStatus(@Param("status") Project.ProjectStatus status);
    
    // Calculate payment made by status
    @Query("SELECT COALESCE(SUM(p.paymentMade), 0) FROM Project p WHERE p.status = :status")
    Double getPaymentMadeByStatus(@Param("status") Project.ProjectStatus status);
    
    // Calculate total cost from all projects
    @Query("SELECT COALESCE(SUM(p.totalCost), 0) FROM Project p")
    Double getTotalCostFromAllProjects();
    
    // Calculate total revenue from quoted prices
    @Query("SELECT COALESCE(SUM(p.quotedPrice), 0) FROM Project p")
    Double getTotalRevenueFromQuotedPrices();
    
    // Calculate total agreed prices
    @Query("SELECT COALESCE(SUM(p.agreedPrice), 0) FROM Project p")
    Double getTotalAgreedPrices();
    
    // Calculate total payment made
    @Query("SELECT COALESCE(SUM(p.paymentMade), 0) FROM Project p")
    Double getTotalPaymentMade();
    
    // Calculate monthly payment made for chart
    @Query("SELECT COALESCE(SUM(p.paymentMade), 0) FROM Project p WHERE YEAR(p.createdAt) = :year AND MONTH(p.createdAt) = :month")
    Double getMonthlyPaymentMade(@Param("year") int year, @Param("month") int month);
    
    // Count projects created in specific month and year
    @Query("SELECT COUNT(p) FROM Project p WHERE YEAR(p.createdAt) = :year AND MONTH(p.createdAt) = :month")
    Long countProjectsByMonth(@Param("year") int year, @Param("month") int month);
    
    // Find projects by name (case insensitive)
    List<Project> findByNameContainingIgnoreCase(String name);
}
