package model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO chứa báo cáo doanh thu
 */
public class RevenueReport {
    private LocalDate reportDate;
    private LocalDateTime generatedAt;
    private BigDecimal totalRevenue;
    private BigDecimal netRevenue;
    private BigDecimal cashRevenue;
    private BigDecimal cardRevenue;
    private BigDecimal momoRevenue;
    private BigDecimal bankingRevenue;
    private int totalOrders;
    private int paidOrders;
    private int pendingOrders;
    private int refundedOrders;
    private BigDecimal averageOrderValue;
    private BigDecimal highestOrderValue;
    private BigDecimal lowestOrderValue;
    
    // Constructors
    public RevenueReport() {}
    
    public RevenueReport(LocalDate reportDate, LocalDateTime generatedAt, BigDecimal totalRevenue,
                        BigDecimal netRevenue, BigDecimal cashRevenue, BigDecimal cardRevenue,
                        BigDecimal momoRevenue, BigDecimal bankingRevenue, int totalOrders,
                        int paidOrders, int pendingOrders, int refundedOrders,
                        BigDecimal averageOrderValue, BigDecimal highestOrderValue,
                        BigDecimal lowestOrderValue) {
        this.reportDate = reportDate;
        this.generatedAt = generatedAt;
        this.totalRevenue = totalRevenue;
        this.netRevenue = netRevenue;
        this.cashRevenue = cashRevenue;
        this.cardRevenue = cardRevenue;
        this.momoRevenue = momoRevenue;
        this.bankingRevenue = bankingRevenue;
        this.totalOrders = totalOrders;
        this.paidOrders = paidOrders;
        this.pendingOrders = pendingOrders;
        this.refundedOrders = refundedOrders;
        this.averageOrderValue = averageOrderValue;
        this.highestOrderValue = highestOrderValue;
        this.lowestOrderValue = lowestOrderValue;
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
    
    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
    
    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
    
    public BigDecimal getNetRevenue() {
        return netRevenue;
    }
    
    public void setNetRevenue(BigDecimal netRevenue) {
        this.netRevenue = netRevenue;
    }
    
    public BigDecimal getCashRevenue() {
        return cashRevenue;
    }
    
    public void setCashRevenue(BigDecimal cashRevenue) {
        this.cashRevenue = cashRevenue;
    }
    
    public BigDecimal getCardRevenue() {
        return cardRevenue;
    }
    
    public void setCardRevenue(BigDecimal cardRevenue) {
        this.cardRevenue = cardRevenue;
    }
    
    public BigDecimal getMomoRevenue() {
        return momoRevenue;
    }
    
    public void setMomoRevenue(BigDecimal momoRevenue) {
        this.momoRevenue = momoRevenue;
    }
    
    public BigDecimal getBankingRevenue() {
        return bankingRevenue;
    }
    
    public void setBankingRevenue(BigDecimal bankingRevenue) {
        this.bankingRevenue = bankingRevenue;
    }
    
    public int getTotalOrders() {
        return totalOrders;
    }
    
    public void setTotalOrders(int totalOrders) {
        this.totalOrders = totalOrders;
    }
    
    public int getPaidOrders() {
        return paidOrders;
    }
    
    public void setPaidOrders(int paidOrders) {
        this.paidOrders = paidOrders;
    }
    
    public int getPendingOrders() {
        return pendingOrders;
    }
    
    public void setPendingOrders(int pendingOrders) {
        this.pendingOrders = pendingOrders;
    }
    
    public int getRefundedOrders() {
        return refundedOrders;
    }
    
    public void setRefundedOrders(int refundedOrders) {
        this.refundedOrders = refundedOrders;
    }
    
    public BigDecimal getAverageOrderValue() {
        return averageOrderValue;
    }
    
    public void setAverageOrderValue(BigDecimal averageOrderValue) {
        this.averageOrderValue = averageOrderValue;
    }
    
    public BigDecimal getHighestOrderValue() {
        return highestOrderValue;
    }
    
    public void setHighestOrderValue(BigDecimal highestOrderValue) {
        this.highestOrderValue = highestOrderValue;
    }
    
    public BigDecimal getLowestOrderValue() {
        return lowestOrderValue;
    }
    
    public void setLowestOrderValue(BigDecimal lowestOrderValue) {
        this.lowestOrderValue = lowestOrderValue;
    }
    
    @Override
    public String toString() {
        return "RevenueReport{" +
                "reportDate=" + reportDate +
                ", generatedAt=" + generatedAt +
                ", totalRevenue=" + totalRevenue +
                ", netRevenue=" + netRevenue +
                ", totalOrders=" + totalOrders +
                ", paidOrders=" + paidOrders +
                ", averageOrderValue=" + averageOrderValue +
                '}';
    }
}