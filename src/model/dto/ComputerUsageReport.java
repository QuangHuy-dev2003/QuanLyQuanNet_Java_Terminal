package model.dto;

import java.math.BigDecimal;

/**
 * DTO class cho báo cáo sử dụng máy tính
 */
public class ComputerUsageReport {
    private String computerCode;
    private String computerName;
    private String location;
    private int totalSessions;
    private BigDecimal totalHours;
    private BigDecimal totalRevenue;
    private BigDecimal averageSessionDuration;
    private BigDecimal utilizationRate;

    // Constructors
    public ComputerUsageReport() {}

    public ComputerUsageReport(String computerCode, String computerName, String location) {
        this.computerCode = computerCode;
        this.computerName = computerName;
        this.location = location;
        this.totalSessions = 0;
        this.totalHours = BigDecimal.ZERO;
        this.totalRevenue = BigDecimal.ZERO;
    }

    // Getters and Setters
    public String getComputerCode() {
        return computerCode;
    }

    public void setComputerCode(String computerCode) {
        this.computerCode = computerCode;
    }

    public String getComputerName() {
        return computerName;
    }

    public void setComputerName(String computerName) {
        this.computerName = computerName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getTotalSessions() {
        return totalSessions;
    }

    public void setTotalSessions(int totalSessions) {
        this.totalSessions = totalSessions;
    }

    public BigDecimal getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(BigDecimal totalHours) {
        this.totalHours = totalHours;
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

    public BigDecimal getUtilizationRate() {
        return utilizationRate;
    }

    public void setUtilizationRate(BigDecimal utilizationRate) {
        this.utilizationRate = utilizationRate;
    }

    @Override
    public String toString() {
        return "ComputerUsageReport{" +
                "computerCode='" + computerCode + '\'' +
                ", computerName='" + computerName + '\'' +
                ", location='" + location + '\'' +
                ", totalSessions=" + totalSessions +
                ", totalHours=" + totalHours +
                ", totalRevenue=" + totalRevenue +
                '}';
    }
}
