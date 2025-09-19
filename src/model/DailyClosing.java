package model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Model class đại diện cho khóa sổ ngày
 */
public class DailyClosing {
    private long id;
    private LocalDate closeDate;
    private BigDecimal openingBalance;
    private BigDecimal totalRevenue;
    private BigDecimal totalExpense;
    private BigDecimal closingBalance;
    private int totalOrders;
    private int totalSessions;
    private long closedBy;
    private LocalDateTime closedAt;

    // Constructors
    public DailyClosing() {}

    public DailyClosing(LocalDate closeDate, BigDecimal openingBalance, BigDecimal totalRevenue, 
                       BigDecimal totalExpense, BigDecimal closingBalance, int totalOrders, 
                       int totalSessions, long closedBy) {
        this.closeDate = closeDate;
        this.openingBalance = openingBalance;
        this.totalRevenue = totalRevenue;
        this.totalExpense = totalExpense;
        this.closingBalance = closingBalance;
        this.totalOrders = totalOrders;
        this.totalSessions = totalSessions;
        this.closedBy = closedBy;
        this.closedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDate getCloseDate() {
        return closeDate;
    }

    public void setCloseDate(LocalDate closeDate) {
        this.closeDate = closeDate;
    }

    public BigDecimal getOpeningBalance() {
        return openingBalance;
    }

    public void setOpeningBalance(BigDecimal openingBalance) {
        this.openingBalance = openingBalance;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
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

    public int getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(int totalOrders) {
        this.totalOrders = totalOrders;
    }

    public int getTotalSessions() {
        return totalSessions;
    }

    public void setTotalSessions(int totalSessions) {
        this.totalSessions = totalSessions;
    }

    public long getClosedBy() {
        return closedBy;
    }

    public void setClosedBy(long closedBy) {
        this.closedBy = closedBy;
    }

    public LocalDateTime getClosedAt() {
        return closedAt;
    }

    public void setClosedAt(LocalDateTime closedAt) {
        this.closedAt = closedAt;
    }

    @Override
    public String toString() {
        return "DailyClosing{" +
                "id=" + id +
                ", closeDate=" + closeDate +
                ", openingBalance=" + openingBalance +
                ", totalRevenue=" + totalRevenue +
                ", totalExpense=" + totalExpense +
                ", closingBalance=" + closingBalance +
                ", totalOrders=" + totalOrders +
                ", totalSessions=" + totalSessions +
                ", closedAt=" + closedAt +
                '}';
    }
}
