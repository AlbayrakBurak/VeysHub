package com.veyscode.veyshub.v1.repository;

import com.veyscode.veyshub.v1.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Find tasks by project
    List<Task> findByProjectId(Long projectId);
    
    // Find tasks by status
    List<Task> findByStatus(Task.TaskStatus status);
    
    // Find tasks by priority
    List<Task> findByPriority(Task.TaskPriority priority);
    
    // Find tasks by assignee
    List<Task> findByAssignee(String assignee);
    
    // Find tasks by project and status
    List<Task> findByProjectIdAndStatus(Long projectId, Task.TaskStatus status);
    
    // Find tasks due soon
    @Query("SELECT t FROM Task t WHERE t.dueDate BETWEEN :startDate AND :endDate ORDER BY t.dueDate ASC")
    List<Task> findTasksDueBetween(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    // Find overdue tasks
    @Query("SELECT t FROM Task t WHERE t.dueDate < :today AND t.status NOT IN ('DONE')")
    List<Task> findOverdueTasks(@Param("today") LocalDate today);
    
    // Find tasks by status ordered by position (for Kanban)
    @Query("SELECT t FROM Task t WHERE t.status = :status ORDER BY t.position ASC")
    List<Task> findByStatusOrderByPosition(@Param("status") Task.TaskStatus status);
    
    // Find tasks by project ordered by status and position
    @Query("SELECT t FROM Task t WHERE t.project.id = :projectId ORDER BY t.status, t.position ASC")
    List<Task> findByProjectIdOrderByStatusAndPosition(@Param("projectId") Long projectId);
    
    // Count tasks by status
    long countByStatus(Task.TaskStatus status);
    
    // Count tasks by project and status
    long countByProjectIdAndStatus(Long projectId, Task.TaskStatus status);
    
    // Find tasks by title (case insensitive)
    List<Task> findByTitleContainingIgnoreCase(String title);
    
    // Calculate total cost by project
    @Query("SELECT COALESCE(SUM(t.totalCost), 0) FROM Task t WHERE t.project.id = :projectId")
    Double getTotalCostByProject(@Param("projectId") Long projectId);
    
    // Calculate quoted price by project
    @Query("SELECT COALESCE(SUM(t.quotedPrice), 0) FROM Task t WHERE t.project.id = :projectId")
    Double getQuotedPriceByProject(@Param("projectId") Long projectId);
    
    // Calculate payment made by project
    @Query("SELECT COALESCE(SUM(t.paymentMade), 0) FROM Task t WHERE t.project.id = :projectId")
    Double getPaymentMadeByProject(@Param("projectId") Long projectId);
}
