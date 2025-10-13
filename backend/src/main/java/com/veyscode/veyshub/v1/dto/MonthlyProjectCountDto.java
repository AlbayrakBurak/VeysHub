package com.veyscode.veyshub.v1.dto;

public class MonthlyProjectCountDto {
    
    private String month;
    private long count;
    
    // Constructors
    public MonthlyProjectCountDto() {}
    
    public MonthlyProjectCountDto(String month, long count) {
        this.month = month;
        this.count = count;
    }
    
    // Getters and Setters
    public String getMonth() {
        return month;
    }
    
    public void setMonth(String month) {
        this.month = month;
    }
    
    public long getCount() {
        return count;
    }
    
    public void setCount(long count) {
        this.count = count;
    }
}
