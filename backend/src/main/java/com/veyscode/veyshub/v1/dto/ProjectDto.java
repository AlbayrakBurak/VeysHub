package com.veyscode.veyshub.v1.dto;

import com.veyscode.veyshub.v1.entity.Project;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ProjectDto {
    
    private Long id;
    
    @NotNull(message = "Company is required")
    private Long companyId;
    
    @NotBlank(message = "Project name is required")
    @Size(max = 255, message = "Project name must not exceed 255 characters")
    private String name;
    
    private String description;
    
    private LocalDate startDate;
    private LocalDate endDate;
    
    private BigDecimal totalCost;
    private BigDecimal quotedPrice;
    private BigDecimal paymentMade;
    private BigDecimal agreedPrice;
    
    private String proposalDocument;
    
    private Project.ProjectStatus status;
    private Project.ProjectPriority priority;
    private Integer progressPercentage;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Company info for display
    private String companyName;
    
    // Constructors
    public ProjectDto() {}
    
    public ProjectDto(String name, Long companyId, Project.ProjectStatus status) {
        this.name = name;
        this.companyId = companyId;
        this.status = status;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getCompanyId() {
        return companyId;
    }
    
    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LocalDate getStartDate() {
        return startDate;
    }
    
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    
    public LocalDate getEndDate() {
        return endDate;
    }
    
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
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
    
    public BigDecimal getAgreedPrice() {
        return agreedPrice;
    }
    
    public void setAgreedPrice(BigDecimal agreedPrice) {
        this.agreedPrice = agreedPrice;
    }
    
    public String getProposalDocument() {
        return proposalDocument;
    }
    
    public void setProposalDocument(String proposalDocument) {
        this.proposalDocument = proposalDocument;
    }
    
    public Project.ProjectStatus getStatus() {
        return status;
    }
    
    public void setStatus(Project.ProjectStatus status) {
        this.status = status;
    }
    
    public Project.ProjectPriority getPriority() {
        return priority;
    }
    
    public void setPriority(Project.ProjectPriority priority) {
        this.priority = priority;
    }
    
    public Integer getProgressPercentage() {
        return progressPercentage;
    }
    
    public void setProgressPercentage(Integer progressPercentage) {
        this.progressPercentage = progressPercentage;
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
    
    public String getCompanyName() {
        return companyName;
    }
    
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
}
