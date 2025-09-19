package model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO chứa báo cáo tổng quan hệ thống
 */
public class SystemReport {
    private LocalDate reportDate;
    private LocalDateTime generatedAt;
    private int totalComputers;
    private int availableComputers;
    private int occupiedComputers;
    private int maintenanceComputers;
    private int offlineComputers;
    private int totalSessions;
    private int activeSessions;
    private int totalOrders;
    private int totalCustomers;
    private BigDecimal totalRevenue;
    private BigDecimal totalSessionRevenue;
    private BigDecimal totalOrderRevenue;
    private BigDecimal averageSessionDuration;
    private BigDecimal averageOrderValue;
    private BigDecimal systemUtilization;
    private BigDecimal customerSatisfaction;
    
    // Constructors
    public SystemReport() {}
    
    public SystemReport(LocalDate reportDate, LocalDateTime generatedAt, int totalComputers,
                       int availableComputers, int occupiedComputers, int maintenanceComputers,
                       int offlineComputers, int totalSessions, int activeSessions,
                       int totalOrders, int totalCustomers, BigDecimal totalRevenue,
                       BigDecimal totalSessionRevenue, BigDecimal totalOrderRevenue,
                       BigDecimal averageSessionDuration, BigDecimal averageOrderValue,
                       BigDecimal systemUtilization, BigDecimal customerSatisfaction) {
        this.reportDate = reportDate;
        this.generatedAt = generatedAt;
        this.totalComputers = totalComputers;
        this.availableComputers = availableComputers;
        this.occupiedComputers = occupiedComputers;
        this.maintenanceComputers = maintenanceComputers;
        this.offlineComputers = offlineComputers;
        this.totalSessions = totalSessions;
        this.activeSessions = activeSessions;
        this.totalOrders = totalOrders;
        this.totalCustomers = totalCustomers;
        this.totalRevenue = totalRevenue;
        this.totalSessionRevenue = totalSessionRevenue;
        this.totalOrderRevenue = totalOrderRevenue;
        this.averageSessionDuration = averageSessionDuration;
        this.averageOrderValue = averageOrderValue;
        this.systemUtilization = systemUtilization;
        this.customerSatisfaction = customerSatisfaction;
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
    
    public int getTotalComputers() {
        return totalComputers;
    }
    
    public void setTotalComputers(int totalComputers) {
        this.totalComputers = totalComputers;
    }
    
    public int getAvailableComputers() {
        return availableComputers;
    }
    
    public void setAvailableComputers(int availableComputers) {
        this.availableComputers = availableComputers;
    }
    
    public int getOccupiedComputers() {
        return occupiedComputers;
    }
    
    public void setOccupiedComputers(int occupiedComputers) {
        this.occupiedComputers = occupiedComputers;
    }
    
    public int getMaintenanceComputers() {
        return maintenanceComputers;
    }
    
    public void setMaintenanceComputers(int maintenanceComputers) {
        this.maintenanceComputers = maintenanceComputers;
    }
    
    public int getOfflineComputers() {
        return offlineComputers;
    }
    
    public void setOfflineComputers(int offlineComputers) {
        this.offlineComputers = offlineComputers;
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
    
    public int getTotalOrders() {
        return totalOrders;
    }
    
    public void setTotalOrders(int totalOrders) {
        this.totalOrders = totalOrders;
    }
    
    public int getTotalCustomers() {
        return totalCustomers;
    }
    
    public void setTotalCustomers(int totalCustomers) {
        this.totalCustomers = totalCustomers;
    }
    
    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
    
    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
    
    public BigDecimal getTotalSessionRevenue() {
        return totalSessionRevenue;
    }
    
    public void setTotalSessionRevenue(BigDecimal totalSessionRevenue) {
        this.totalSessionRevenue = totalSessionRevenue;
    }
    
    public BigDecimal getTotalOrderRevenue() {
        return totalOrderRevenue;
    }
    
    public void setTotalOrderRevenue(BigDecimal totalOrderRevenue) {
        this.totalOrderRevenue = totalOrderRevenue;
    }
    
    public BigDecimal getAverageSessionDuration() {
        return averageSessionDuration;
    }
    
    public void setAverageSessionDuration(BigDecimal averageSessionDuration) {
        this.averageSessionDuration = averageSessionDuration;
    }
    
    public BigDecimal getAverageOrderValue() {
        return averageOrderValue;
    }
    
    public void setAverageOrderValue(BigDecimal averageOrderValue) {
        this.averageOrderValue = averageOrderValue;
    }
    
    public BigDecimal getSystemUtilization() {
        return systemUtilization;
    }
    
    public void setSystemUtilization(BigDecimal systemUtilization) {
        this.systemUtilization = systemUtilization;
    }
    
    public BigDecimal getCustomerSatisfaction() {
        return customerSatisfaction;
    }
    
    public void setCustomerSatisfaction(BigDecimal customerSatisfaction) {
        this.customerSatisfaction = customerSatisfaction;
    }
    
    @Override
    public String toString() {
        return "SystemReport{" +
                "reportDate=" + reportDate +
                ", generatedAt=" + generatedAt +
                ", totalComputers=" + totalComputers +
                ", totalSessions=" + totalSessions +
                ", totalOrders=" + totalOrders +
                ", totalRevenue=" + totalRevenue +
                '}';
    }
}
