package model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO chứa báo cáo phiên sử dụng
 */
public class SessionReport {
    private LocalDate reportDate;
    private LocalDateTime generatedAt;
    private int totalSessions;
    private int activeSessions;
    private int completedSessions;
    private int cancelledSessions;
    private BigDecimal totalHours;
    private BigDecimal averageSessionDuration;
    private BigDecimal totalSessionRevenue;
    private BigDecimal averageSessionRevenue;
    private BigDecimal highestSessionRevenue;
    private BigDecimal lowestSessionRevenue;
    private int totalCustomers;
    private int newCustomers;
    private int returningCustomers;
    
    // Constructors
    public SessionReport() {}
    
    public SessionReport(LocalDate reportDate, LocalDateTime generatedAt, int totalSessions,
                        int activeSessions, int completedSessions, int cancelledSessions,
                        BigDecimal totalHours, BigDecimal averageSessionDuration,
                        BigDecimal totalSessionRevenue, BigDecimal averageSessionRevenue,
                        BigDecimal highestSessionRevenue, BigDecimal lowestSessionRevenue,
                        int totalCustomers, int newCustomers, int returningCustomers) {
        this.reportDate = reportDate;
        this.generatedAt = generatedAt;
        this.totalSessions = totalSessions;
        this.activeSessions = activeSessions;
        this.completedSessions = completedSessions;
        this.cancelledSessions = cancelledSessions;
        this.totalHours = totalHours;
        this.averageSessionDuration = averageSessionDuration;
        this.totalSessionRevenue = totalSessionRevenue;
        this.averageSessionRevenue = averageSessionRevenue;
        this.highestSessionRevenue = highestSessionRevenue;
        this.lowestSessionRevenue = lowestSessionRevenue;
        this.totalCustomers = totalCustomers;
        this.newCustomers = newCustomers;
        this.returningCustomers = returningCustomers;
    }
    
    // Getters and Setters
    public LocalDate getReportDate() {
        return reportDate;
    }
    
    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }
    
    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }
    
    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }
    
    public int getTotalSessions() {
        return totalSessions;
    }
    
    public void setTotalSessions(int totalSessions) {
        this.totalSessions = totalSessions;
    }
    
    public int getActiveSessions() {
        return activeSessions;
    }
    
    public void setActiveSessions(int activeSessions) {
        this.activeSessions = activeSessions;
    }
    
    public int getCompletedSessions() {
        return completedSessions;
    }
    
    public void setCompletedSessions(int completedSessions) {
        this.completedSessions = completedSessions;
    }
    
    public int getCancelledSessions() {
        return cancelledSessions;
    }
    
    public void setCancelledSessions(int cancelledSessions) {
        this.cancelledSessions = cancelledSessions;
    }
    
    public BigDecimal getTotalHours() {
        return totalHours;
    }
    
    public void setTotalHours(BigDecimal totalHours) {
        this.totalHours = totalHours;
    }
    
    public BigDecimal getAverageSessionDuration() {
        return averageSessionDuration;
    }
    
    public void setAverageSessionDuration(BigDecimal averageSessionDuration) {
        this.averageSessionDuration = averageSessionDuration;
    }
    
    public BigDecimal getTotalSessionRevenue() {
        return totalSessionRevenue;
    }
    
    public void setTotalSessionRevenue(BigDecimal totalSessionRevenue) {
        this.totalSessionRevenue = totalSessionRevenue;
    }
    
    public BigDecimal getAverageSessionRevenue() {
        return averageSessionRevenue;
    }
    
    public void setAverageSessionRevenue(BigDecimal averageSessionRevenue) {
        this.averageSessionRevenue = averageSessionRevenue;
    }
    
    public BigDecimal getHighestSessionRevenue() {
        return highestSessionRevenue;
    }
    
    public void setHighestSessionRevenue(BigDecimal highestSessionRevenue) {
        this.highestSessionRevenue = highestSessionRevenue;
    }
    
    public BigDecimal getLowestSessionRevenue() {
        return lowestSessionRevenue;
    }
    
    public void setLowestSessionRevenue(BigDecimal lowestSessionRevenue) {
        this.lowestSessionRevenue = lowestSessionRevenue;
    }
    
    public int getTotalCustomers() {
        return totalCustomers;
    }
    
    public void setTotalCustomers(int totalCustomers) {
        this.totalCustomers = totalCustomers;
    }
    
    public int getNewCustomers() {
        return newCustomers;
    }
    
    public void setNewCustomers(int newCustomers) {
        this.newCustomers = newCustomers;
    }
    
    public int getReturningCustomers() {
        return returningCustomers;
    }
    
    public void setReturningCustomers(int returningCustomers) {
        this.returningCustomers = returningCustomers;
    }
    
    @Override
    public String toString() {
        return "SessionReport{" +
                "reportDate=" + reportDate +
                ", generatedAt=" + generatedAt +
                ", totalSessions=" + totalSessions +
                ", activeSessions=" + activeSessions +
                ", completedSessions=" + completedSessions +
                ", totalHours=" + totalHours +
                ", totalSessionRevenue=" + totalSessionRevenue +
                '}';
    }
}
