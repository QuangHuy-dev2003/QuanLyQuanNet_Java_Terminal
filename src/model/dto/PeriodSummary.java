package model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO cho báo cáo tổng hợp khoảng thời gian
 */
public class PeriodSummary {
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal netAmount;
    private int totalIncomeEntries;
    private int totalExpenseEntries;
    private BigDecimal averageDailyIncome;
    private BigDecimal averageDailyExpense;
    private LocalDateTime generatedAt;

    // Constructors
    public PeriodSummary() {}

    public PeriodSummary(LocalDate startDate, LocalDate endDate, BigDecimal totalIncome, 
                        BigDecimal totalExpense, BigDecimal netAmount, 
                        int totalIncomeEntries, int totalExpenseEntries) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.netAmount = netAmount;
        this.totalIncomeEntries = totalIncomeEntries;
        this.totalExpenseEntries = totalExpenseEntries;
        this.generatedAt = LocalDateTime.now();
        
        // Tính trung bình hàng ngày
        long days = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate) + 1;
        this.averageDailyIncome = totalIncome.divide(BigDecimal.valueOf(days), 2, BigDecimal.ROUND_HALF_UP);
        this.averageDailyExpense = totalExpense.divide(BigDecimal.valueOf(days), 2, BigDecimal.ROUND_HALF_UP);
    }

    // Getters and Setters
    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public BigDecimal getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(BigDecimal totalIncome) {
        this.totalIncome = totalIncome;
    }

    public BigDecimal getTotalExpense() {
        return totalExpense;
    }

    public void setTotalExpense(BigDecimal totalExpense) {
        this.totalExpense = totalExpense;
    }

    public BigDecimal getNetAmount() {
        return netAmount;
    }

    public void setNetAmount(BigDecimal netAmount) {
        this.netAmount = netAmount;
    }

    public int getTotalIncomeEntries() {
        return totalIncomeEntries;
    }

    public void setTotalIncomeEntries(int totalIncomeEntries) {
        this.totalIncomeEntries = totalIncomeEntries;
    }

    public int getTotalExpenseEntries() {
        return totalExpenseEntries;
    }

    public void setTotalExpenseEntries(int totalExpenseEntries) {
        this.totalExpenseEntries = totalExpenseEntries;
    }

    public BigDecimal getAverageDailyIncome() {
        return averageDailyIncome;
    }

    public void setAverageDailyIncome(BigDecimal averageDailyIncome) {
        this.averageDailyIncome = averageDailyIncome;
    }

    public BigDecimal getAverageDailyExpense() {
        return averageDailyExpense;
    }

    public void setAverageDailyExpense(BigDecimal averageDailyExpense) {
        this.averageDailyExpense = averageDailyExpense;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }

    @Override
    public String toString() {
        return "PeriodSummary{" +
                "startDate=" + startDate +
                ", endDate=" + endDate +
                ", totalIncome=" + totalIncome +
                ", totalExpense=" + totalExpense +
                ", netAmount=" + netAmount +
                ", totalIncomeEntries=" + totalIncomeEntries +
                ", totalExpenseEntries=" + totalExpenseEntries +
                ", averageDailyIncome=" + averageDailyIncome +
                ", averageDailyExpense=" + averageDailyExpense +
                ", generatedAt=" + generatedAt +
                '}';
    }
}
