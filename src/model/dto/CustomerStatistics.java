package model.dto;

import java.math.BigDecimal;

/**
 * DTO chứa thống kê khách hàng
 */
public class CustomerStatistics {
    private int totalCustomers;
    private int activeCustomers;
    private int inactiveCustomers;
    private int regularMembers;
    private int vipMembers;
    private int premiumMembers;
    private int newCustomersThisMonth;
    private BigDecimal totalRevenue;
    private BigDecimal averageSpending;
    private int totalPoints;
    private int averagePoints;
    
    // Constructors
    public CustomerStatistics() {}
    
    public CustomerStatistics(int totalCustomers, int activeCustomers, int inactiveCustomers,
                            int regularMembers, int vipMembers, int premiumMembers,
                            int newCustomersThisMonth, BigDecimal totalRevenue,
                            BigDecimal averageSpending, int totalPoints, int averagePoints) {
        this.totalCustomers = totalCustomers;
        this.activeCustomers = activeCustomers;
        this.inactiveCustomers = inactiveCustomers;
        this.regularMembers = regularMembers;
        this.vipMembers = vipMembers;
        this.premiumMembers = premiumMembers;
        this.newCustomersThisMonth = newCustomersThisMonth;
        this.totalRevenue = totalRevenue;
        this.averageSpending = averageSpending;
        this.totalPoints = totalPoints;
        this.averagePoints = averagePoints;
    }
    
    // Getters and Setters
    public int getTotalCustomers() {
        return totalCustomers;
    }
    
    public void setTotalCustomers(int totalCustomers) {
        this.totalCustomers = totalCustomers;
    }
    
    public int getActiveCustomers() {
        return activeCustomers;
    }
    
    public void setActiveCustomers(int activeCustomers) {
        this.activeCustomers = activeCustomers;
    }
    
    public int getInactiveCustomers() {
        return inactiveCustomers;
    }
    
    public void setInactiveCustomers(int inactiveCustomers) {
        this.inactiveCustomers = inactiveCustomers;
    }
    
    public int getRegularMembers() {
        return regularMembers;
    }
    
    public void setRegularMembers(int regularMembers) {
        this.regularMembers = regularMembers;
    }
    
    public int getVipMembers() {
        return vipMembers;
    }
    
    public void setVipMembers(int vipMembers) {
        this.vipMembers = vipMembers;
    }
    
    public int getPremiumMembers() {
        return premiumMembers;
    }
    
    public void setPremiumMembers(int premiumMembers) {
        this.premiumMembers = premiumMembers;
    }
    
    public int getNewCustomersThisMonth() {
        return newCustomersThisMonth;
    }
    
    public void setNewCustomersThisMonth(int newCustomersThisMonth) {
        this.newCustomersThisMonth = newCustomersThisMonth;
    }
    
    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
    
    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
    
    public BigDecimal getAverageSpending() {
        return averageSpending;
    }
    
    public void setAverageSpending(BigDecimal averageSpending) {
        this.averageSpending = averageSpending;
    }
    
    public int getTotalPoints() {
        return totalPoints;
    }
    
    public void setTotalPoints(int totalPoints) {
        this.totalPoints = totalPoints;
    }
    
    public int getAveragePoints() {
        return averagePoints;
    }
    
    public void setAveragePoints(int averagePoints) {
        this.averagePoints = averagePoints;
    }
    
    @Override
    public String toString() {
        return "CustomerStatistics{" +
                "totalCustomers=" + totalCustomers +
                ", activeCustomers=" + activeCustomers +
                ", inactiveCustomers=" + inactiveCustomers +
                ", regularMembers=" + regularMembers +
                ", vipMembers=" + vipMembers +
                ", premiumMembers=" + premiumMembers +
                ", newCustomersThisMonth=" + newCustomersThisMonth +
                ", totalRevenue=" + totalRevenue +
                ", averageSpending=" + averageSpending +
                ", totalPoints=" + totalPoints +
                ", averagePoints=" + averagePoints +
                '}';
    }
}
