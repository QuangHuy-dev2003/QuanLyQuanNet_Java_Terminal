package model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO cho báo cáo thu chi
 */
public class CashbookReport {
    private LocalDate reportDate;
    private LocalDateTime generatedAt;
    private BigDecimal openingBalance;
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal closingBalance;
    private int totalIncomeEntries;
    private int totalExpenseEntries;
    private BigDecimal netAmount;
    private BigDecimal averageIncomePerEntry;
    private BigDecimal averageExpensePerEntry;
    private BigDecimal highestIncome;
    private BigDecimal lowestIncome;
    private BigDecimal highestExpense;
    private BigDecimal lowestExpense;

    // Constructors
    public CashbookReport() {}

    public CashbookReport(LocalDate reportDate, BigDecimal openingBalance, BigDecimal totalIncome, 
                         BigDecimal totalExpense, BigDecimal closingBalance, 
                         int totalIncomeEntries, int totalExpenseEntries) {
        this.reportDate = reportDate;
        this.openingBalance = openingBalance;
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.closingBalance = closingBalance;
        this.totalIncomeEntries = totalIncomeEntries;
        this.totalExpenseEntries = totalExpenseEntries;
        this.netAmount = totalIncome.subtract(totalExpense);
        this.generatedAt = LocalDateTime.now();
        
        // Tính trung bình
        if (totalIncomeEntries > 0) {
            this.averageIncomePerEntry = totalIncome.divide(BigDecimal.valueOf(totalIncomeEntries), 2, BigDecimal.ROUND_HALF_UP);
        } else {
            this.averageIncomePerEntry = BigDecimal.ZERO;
        }
        
        if (totalExpenseEntries > 0) {
            this.averageExpensePerEntry = totalExpense.divide(BigDecimal.valueOf(totalExpenseEntries), 2, BigDecimal.ROUND_HALF_UP);
        } else {
            this.averageExpensePerEntry = BigDecimal.ZERO;
        }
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

    public BigDecimal getNetAmount() {
        return netAmount;
    }

    public void setNetAmount(BigDecimal netAmount) {
        this.netAmount = netAmount;
    }

    public BigDecimal getAverageIncomePerEntry() {
        return averageIncomePerEntry;
    }

    public void setAverageIncomePerEntry(BigDecimal averageIncomePerEntry) {
        this.averageIncomePerEntry = averageIncomePerEntry;
    }

    public BigDecimal getAverageExpensePerEntry() {
        return averageExpensePerEntry;
    }

    public void setAverageExpensePerEntry(BigDecimal averageExpensePerEntry) {
        this.averageExpensePerEntry = averageExpensePerEntry;
    }

    public BigDecimal getHighestIncome() {
        return highestIncome;
    }

    public void setHighestIncome(BigDecimal highestIncome) {
        this.highestIncome = highestIncome;
    }

    public BigDecimal getLowestIncome() {
        return lowestIncome;
    }

    public void setLowestIncome(BigDecimal lowestIncome) {
        this.lowestIncome = lowestIncome;
    }

    public BigDecimal getHighestExpense() {
        return highestExpense;
    }

    public void setHighestExpense(BigDecimal highestExpense) {
        this.highestExpense = highestExpense;
    }

    public BigDecimal getLowestExpense() {
        return lowestExpense;
    }

    public void setLowestExpense(BigDecimal lowestExpense) {
        this.lowestExpense = lowestExpense;
    }

    @Override
    public String toString() {
        return "CashbookReport{" +
                "reportDate=" + reportDate +
                ", openingBalance=" + openingBalance +
                ", totalIncome=" + totalIncome +
                ", totalExpense=" + totalExpense +
                ", closingBalance=" + closingBalance +
                ", netAmount=" + netAmount +
                ", totalIncomeEntries=" + totalIncomeEntries +
                ", totalExpenseEntries=" + totalExpenseEntries +
                '}';
    }
}
