package model.dto;

import java.math.BigDecimal;

/**
 * DTO chứa thống kê hóa đơn
 */
public class OrderStatistics {
    private int totalOrders;
    private int pendingOrders;
    private int paidOrders;
    private int refundedOrders;
    private BigDecimal totalRevenue;
    private BigDecimal pendingAmount;
    private BigDecimal paidAmount;
    private BigDecimal refundedAmount;
    private BigDecimal averageOrderValue;
    
    // Constructors
    public OrderStatistics() {}
    
    public OrderStatistics(int totalOrders, int pendingOrders, int paidOrders, int refundedOrders,
                          BigDecimal totalRevenue, BigDecimal pendingAmount, BigDecimal paidAmount,
                          BigDecimal refundedAmount, BigDecimal averageOrderValue) {
        this.totalOrders = totalOrders;
        this.pendingOrders = pendingOrders;
        this.paidOrders = paidOrders;
        this.refundedOrders = refundedOrders;
        this.totalRevenue = totalRevenue;
        this.pendingAmount = pendingAmount;
        this.paidAmount = paidAmount;
        this.refundedAmount = refundedAmount;
        this.averageOrderValue = averageOrderValue;
    }
    
    // Getters and Setters
    public int getTotalOrders() {
        return totalOrders;
    }
    
    public void setTotalOrders(int totalOrders) {
        this.totalOrders = totalOrders;
    }
    
    public int getPendingOrders() {
        return pendingOrders;
    }
    
    public void setPendingOrders(int pendingOrders) {
        this.pendingOrders = pendingOrders;
    }
    
    public int getPaidOrders() {
        return paidOrders;
    }
    
    public void setPaidOrders(int paidOrders) {
        this.paidOrders = paidOrders;
    }
    
    public int getRefundedOrders() {
        return refundedOrders;
    }
    
    public void setRefundedOrders(int refundedOrders) {
        this.refundedOrders = refundedOrders;
    }
    
    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
    
    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
    
    public BigDecimal getPendingAmount() {
        return pendingAmount;
    }
    
    public void setPendingAmount(BigDecimal pendingAmount) {
        this.pendingAmount = pendingAmount;
    }
    
    public BigDecimal getPaidAmount() {
        return paidAmount;
    }
    
    public void setPaidAmount(BigDecimal paidAmount) {
        this.paidAmount = paidAmount;
    }
    
    public BigDecimal getRefundedAmount() {
        return refundedAmount;
    }
    
    public void setRefundedAmount(BigDecimal refundedAmount) {
        this.refundedAmount = refundedAmount;
    }
    
    public BigDecimal getAverageOrderValue() {
        return averageOrderValue;
    }
    
    public void setAverageOrderValue(BigDecimal averageOrderValue) {
        this.averageOrderValue = averageOrderValue;
    }
    
    @Override
    public String toString() {
        return "OrderStatistics{" +
                "totalOrders=" + totalOrders +
                ", pendingOrders=" + pendingOrders +
                ", paidOrders=" + paidOrders +
                ", refundedOrders=" + refundedOrders +
                ", totalRevenue=" + totalRevenue +
                ", pendingAmount=" + pendingAmount +
                ", paidAmount=" + paidAmount +
                ", refundedAmount=" + refundedAmount +
                ", averageOrderValue=" + averageOrderValue +
                '}';
    }
}
