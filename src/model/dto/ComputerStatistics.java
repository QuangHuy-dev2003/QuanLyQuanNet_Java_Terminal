package model.dto;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO class cho thống kê máy tính
 */
public class ComputerStatistics {
    private int totalComputers;
    private int availableComputers;
    private int occupiedComputers;
    private int maintenanceComputers;
    private int offlineComputers;
    private BigDecimal totalRevenue;
    private BigDecimal averageHourlyRate;
    private List<ComputerUsageReport> usageReports;

    // Constructors
    public ComputerStatistics() {}

    public ComputerStatistics(int totalComputers, int availableComputers, int occupiedComputers, 
                             int maintenanceComputers, int offlineComputers) {
        this.totalComputers = totalComputers;
        this.availableComputers = availableComputers;
        this.occupiedComputers = occupiedComputers;
        this.maintenanceComputers = maintenanceComputers;
        this.offlineComputers = offlineComputers;
    }

    // Getters and Setters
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

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public BigDecimal getAverageHourlyRate() {
        return averageHourlyRate;
    }

    public void setAverageHourlyRate(BigDecimal averageHourlyRate) {
        this.averageHourlyRate = averageHourlyRate;
    }

    public List<ComputerUsageReport> getUsageReports() {
        return usageReports;
    }

    public void setUsageReports(List<ComputerUsageReport> usageReports) {
        this.usageReports = usageReports;
    }

    @Override
    public String toString() {
        return "ComputerStatistics{" +
                "totalComputers=" + totalComputers +
                ", availableComputers=" + availableComputers +
                ", occupiedComputers=" + occupiedComputers +
                ", maintenanceComputers=" + maintenanceComputers +
                ", offlineComputers=" + offlineComputers +
                ", totalRevenue=" + totalRevenue +
                '}';
    }
}
