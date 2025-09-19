package model.dto;

import java.math.BigDecimal;

/**
 * DTO chứa thống kê phiên sử dụng
 */
public class SessionStatistics {
    private int totalSessions;
    private int activeSessions;
    private int completedSessions;
    private int cancelledSessions;
    private BigDecimal totalRevenue;
    private BigDecimal averageSessionDuration;
    private BigDecimal totalHours;
    
    // Constructors
    public SessionStatistics() {}
    
    public SessionStatistics(int totalSessions, int activeSessions, int completedSessions, 
                           int cancelledSessions, BigDecimal totalRevenue, 
                           BigDecimal averageSessionDuration, BigDecimal totalHours) {
        this.totalSessions = totalSessions;
        this.activeSessions = activeSessions;
        this.completedSessions = completedSessions;
        this.cancelledSessions = cancelledSessions;
        this.totalRevenue = totalRevenue;
        this.averageSessionDuration = averageSessionDuration;
        this.totalHours = totalHours;
    }
    
    // Getters and Setters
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
    
    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
    
    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
    
    public BigDecimal getAverageSessionDuration() {
        return averageSessionDuration;
    }
    
    public void setAverageSessionDuration(BigDecimal averageSessionDuration) {
        this.averageSessionDuration = averageSessionDuration;
    }
    
    public BigDecimal getTotalHours() {
        return totalHours;
    }
    
    public void setTotalHours(BigDecimal totalHours) {
        this.totalHours = totalHours;
    }
    
    @Override
    public String toString() {
        return "SessionStatistics{" +
                "totalSessions=" + totalSessions +
                ", activeSessions=" + activeSessions +
                ", completedSessions=" + completedSessions +
                ", cancelledSessions=" + cancelledSessions +
                ", totalRevenue=" + totalRevenue +
                ", averageSessionDuration=" + averageSessionDuration +
                ", totalHours=" + totalHours +
                '}';
    }
}
