package model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO chứa báo cáo khách hàng
 */
public class CustomerReport {
    private LocalDate reportDate;
    private LocalDateTime generatedAt;
    private int totalCustomers;
    private int activeCustomers;
    private int inactiveCustomers;
    private int newCustomers;
    private int regularMembers;
    private int vipMembers;
    private int premiumMembers;
    private BigDecimal totalCustomerSpending;
    private BigDecimal averageSpendingPerCustomer;
    private BigDecimal highestCustomerSpending;
    private BigDecimal lowestCustomerSpending;
    private int totalPoints;
    private int averagePointsPerCustomer;
    private int customersWithBirthday;
    private int topSpendingCustomers;
    
    // Constructors
    public CustomerReport() {}
    
    public CustomerReport(LocalDate reportDate, LocalDateTime generatedAt, int totalCustomers,
                         int activeCustomers, int inactiveCustomers, int newCustomers,
                         int regularMembers, int vipMembers, int premiumMembers,
                         BigDecimal totalCustomerSpending, BigDecimal averageSpendingPerCustomer,
                         BigDecimal highestCustomerSpending, BigDecimal lowestCustomerSpending,
                         int totalPoints, int averagePointsPerCustomer, int customersWithBirthday,
                         int topSpendingCustomers) {
        this.reportDate = reportDate;
        this.generatedAt = generatedAt;
        this.totalCustomers = totalCustomers;
        this.activeCustomers = activeCustomers;
        this.inactiveCustomers = inactiveCustomers;
        this.newCustomers = newCustomers;
        this.regularMembers = regularMembers;
        this.vipMembers = vipMembers;
        this.premiumMembers = premiumMembers;
        this.totalCustomerSpending = totalCustomerSpending;
        this.averageSpendingPerCustomer = averageSpendingPerCustomer;
        this.highestCustomerSpending = highestCustomerSpending;
        this.lowestCustomerSpending = lowestCustomerSpending;
        this.totalPoints = totalPoints;
        this.averagePointsPerCustomer = averagePointsPerCustomer;
        this.customersWithBirthday = customersWithBirthday;
        this.topSpendingCustomers = topSpendingCustomers;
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
    
    public int getNewCustomers() {
        return newCustomers;
    }
    
    public void setNewCustomers(int newCustomers) {
        this.newCustomers = newCustomers;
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
    
    public BigDecimal getTotalCustomerSpending() {
        return totalCustomerSpending;
    }
    
    public void setTotalCustomerSpending(BigDecimal totalCustomerSpending) {
        this.totalCustomerSpending = totalCustomerSpending;
    }
    
    public BigDecimal getAverageSpendingPerCustomer() {
        return averageSpendingPerCustomer;
    }
    
    public void setAverageSpendingPerCustomer(BigDecimal averageSpendingPerCustomer) {
        this.averageSpendingPerCustomer = averageSpendingPerCustomer;
    }
    
    public BigDecimal getHighestCustomerSpending() {
        return highestCustomerSpending;
    }
    
    public void setHighestCustomerSpending(BigDecimal highestCustomerSpending) {
        this.highestCustomerSpending = highestCustomerSpending;
    }
    
    public BigDecimal getLowestCustomerSpending() {
        return lowestCustomerSpending;
    }
    
    public void setLowestCustomerSpending(BigDecimal lowestCustomerSpending) {
        this.lowestCustomerSpending = lowestCustomerSpending;
    }
    
    public int getTotalPoints() {
        return totalPoints;
    }
    
    public void setTotalPoints(int totalPoints) {
        this.totalPoints = totalPoints;
    }
    
    public int getAveragePointsPerCustomer() {
        return averagePointsPerCustomer;
    }
    
    public void setAveragePointsPerCustomer(int averagePointsPerCustomer) {
        this.averagePointsPerCustomer = averagePointsPerCustomer;
    }
    
    public int getCustomersWithBirthday() {
        return customersWithBirthday;
    }
    
    public void setCustomersWithBirthday(int customersWithBirthday) {
        this.customersWithBirthday = customersWithBirthday;
    }
    
    public int getTopSpendingCustomers() {
        return topSpendingCustomers;
    }
    
    public void setTopSpendingCustomers(int topSpendingCustomers) {
        this.topSpendingCustomers = topSpendingCustomers;
    }
    
    @Override
    public String toString() {
        return "CustomerReport{" +
                "reportDate=" + reportDate +
                ", generatedAt=" + generatedAt +
                ", totalCustomers=" + totalCustomers +
                ", activeCustomers=" + activeCustomers +
                ", newCustomers=" + newCustomers +
                ", totalCustomerSpending=" + totalCustomerSpending +
                '}';
    }
}
