package com.veyscode.veyshub.v1.dto;

import com.veyscode.veyshub.v1.entity.Task;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TaskDto {
    
    private Long id;
    
    @NotNull(message = "Project is required")
    private Long projectId;
    
    @NotBlank(message = "Task title is required")
    @Size(max = 255, message = "Task title must not exceed 255 characters")
    private String title;
    
    private String description;
    
    private Task.TaskStatus status;
    private Task.TaskPriority priority;
    
    private BigDecimal totalCost;
    private BigDecimal quotedPrice;
    private BigDecimal paymentMade;
    private String assignee;
    private LocalDate startDate;
    private LocalDate dueDate;
    private Integer position;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Project info for display
    private String projectName;
    private Long companyId;
    
    // Constructors
    public TaskDto() {}
    
    public TaskDto(String title, Long projectId, Task.TaskStatus status) {
        this.title = title;
        this.projectId = projectId;
        this.status = status;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getProjectId() {
        return projectId;
    }
    
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Task.TaskStatus getStatus() {
        return status;
    }
    
    public void setStatus(Task.TaskStatus status) {
        this.status = status;
    }
    
    public Task.TaskPriority getPriority() {
        return priority;
    }
    
    public void setPriority(Task.TaskPriority priority) {
        this.priority = priority;
    }
    
    public BigDecimal getTotalCost() {
        return totalCost;
    }
    
    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }
    
    public BigDecimal getQuotedPrice() {
        return quotedPrice;
    }
    
    public void setQuotedPrice(BigDecimal quotedPrice) {
        this.quotedPrice = quotedPrice;
    }
    
    public BigDecimal getPaymentMade() {
        return paymentMade;
    }
    
    public void setPaymentMade(BigDecimal paymentMade) {
        this.paymentMade = paymentMade;
    }
    
    public String getAssignee() {
        return assignee;
    }
    
    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }
    
    public LocalDate getStartDate() {
        return startDate;
    }
    
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    
    public Integer getPosition() {
        return position;
    }
    
    public void setPosition(Integer position) {
        this.position = position;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public String getProjectName() {
        return projectName;
    }
    
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
    
    public Long getCompanyId() {
        return companyId;
    }
    
    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }
}
