package com.veyscode.veyshub.v1.entity;

import com.veyscode.veyshub.v1.dto.ProjectDto;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "projects")
public class Project {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "start_date")
    private LocalDate startDate;
    
    @Column(name = "end_date")
    private LocalDate endDate;
    
    @Column(name = "total_cost", precision = 10, scale = 2)
    private BigDecimal totalCost;
    
    @Column(name = "quoted_price", precision = 10, scale = 2)
    private BigDecimal quotedPrice;
    
    @Column(name = "payment_made", precision = 10, scale = 2)
    private BigDecimal paymentMade;
    
    @Column(name = "agreed_price", precision = 10, scale = 2)
    private BigDecimal agreedPrice;
    
    @Column(name = "proposal_document")
    private String proposalDocument;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ProjectStatus status = ProjectStatus.PLANNING;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false)
    private ProjectPriority priority = ProjectPriority.MEDIUM;
    
    @Column(name = "progress_percentage")
    private Integer progressPercentage = 0;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Task> tasks = new ArrayList<>();
    
    // Constructors
    public Project() {}
    
    public Project(String name, Company company, ProjectStatus status) {
        this.name = name;
        this.company = company;
        this.status = status;
    }


        public void updateFromDto(ProjectDto projectDto, Company company) {
            this.name = projectDto.getName();
            this.description = projectDto.getDescription();
            this.startDate = projectDto.getStartDate();
            this.endDate = projectDto.getEndDate();
            this.totalCost = projectDto.getTotalCost();
            this.quotedPrice = projectDto.getQuotedPrice();
            this.paymentMade = projectDto.getPaymentMade();
            this.agreedPrice = projectDto.getAgreedPrice();
            this.proposalDocument = projectDto.getProposalDocument();
            this.status = projectDto.getStatus();
            this.priority = projectDto.getPriority();
            this.progressPercentage = projectDto.getProgressPercentage();

            if (company != null) {
                this.company = company;
            }
        }



    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Company getCompany() {
        return company;
    }
    
    public void setCompany(Company company) {
        this.company = company;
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
    
    public ProjectStatus getStatus() {
        return status;
    }
    
    public void setStatus(ProjectStatus status) {
        this.status = status;
    }
    
    public ProjectPriority getPriority() {
        return priority;
    }
    
    public void setPriority(ProjectPriority priority) {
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
    
    public List<Task> getTasks() {
        return tasks;
    }
    
    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }
    
    // Enums
    public enum ProjectStatus {
        PLANNING, IN_PROGRESS, TESTING, COMPLETED, CANCELLED
    }
    
    public enum ProjectPriority {
        LOW, MEDIUM, HIGH, URGENT
    }
}
