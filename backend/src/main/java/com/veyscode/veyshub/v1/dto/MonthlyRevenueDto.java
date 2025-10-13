package com.veyscode.veyshub.v1.dto;

import java.math.BigDecimal;

public class MonthlyRevenueDto {
    private String month;
    private BigDecimal revenue;
    
    // Constructors
    public MonthlyRevenueDto() {}
    
    public MonthlyRevenueDto(String month, BigDecimal revenue) {
        this.month = month;
        this.revenue = revenue;
    }
    
    // Getters and Setters
    public String getMonth() {
        return month;
    }
    
    public void setMonth(String month) {
        this.month = month;
    }
    
    public BigDecimal getRevenue() {
        return revenue;
    }
    
    public void setRevenue(BigDecimal revenue) {
        this.revenue = revenue;
    }
}
