package model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO cho báo cáo tổng hợp ngày
 */
public class DailySummary {
    private LocalDate date;
    private BigDecimal openingBalance;
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal closingBalance;
    private int totalIncomeEntries;
    private int totalExpenseEntries;
    private LocalDateTime generatedAt;

    // Constructors
    public DailySummary() {}

    public DailySummary(LocalDate date, BigDecimal openingBalance, BigDecimal totalIncome, 
                       BigDecimal totalExpense, BigDecimal closingBalance, 
                       int totalIncomeEntries, int totalExpenseEntries) {
        this.date = date;
        this.openingBalance = openingBalance;
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.closingBalance = closingBalance;
        this.totalIncomeEntries = totalIncomeEntries;
        this.totalExpenseEntries = totalExpenseEntries;
        this.generatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public BigDecimal getOpeningBalance() {
        return openingBalance;
    }

    public void setOpeningBalance(BigDecimal openingBalance) {
        this.openingBalance = openingBalance;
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

    public BigDecimal getClosingBalance() {
        return closingBalance;
    }

    public void setClosingBalance(BigDecimal closingBalance) {
        this.closingBalance = closingBalance;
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

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }

    @Override
    public String toString() {
        return "DailySummary{" +
                "date=" + date +
                ", openingBalance=" + openingBalance +
                ", totalIncome=" + totalIncome +
                ", totalExpense=" + totalExpense +
                ", closingBalance=" + closingBalance +
                ", totalIncomeEntries=" + totalIncomeEntries +
                ", totalExpenseEntries=" + totalExpenseEntries +
                ", generatedAt=" + generatedAt +
                '}';
    }
}
