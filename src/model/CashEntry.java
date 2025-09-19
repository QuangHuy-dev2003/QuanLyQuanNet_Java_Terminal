package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Model class đại diện cho giao dịch thu chi trong hệ thống
 */
public class CashEntry {
    private long id;
    private String entryType; // IN (thu) hoặc OUT (chi)
    private BigDecimal amount;
    private Long sourceOrderId; // ID hóa đơn nếu thu từ hóa đơn
    private Integer expenseCategoryId; // ID danh mục chi phí nếu là chi
    private String description;
    private long createdBy;
    private LocalDateTime createdAt;

    // Constructors
    public CashEntry() {}

    public CashEntry(String entryType, BigDecimal amount, String description, long createdBy) {
        this.entryType = entryType;
        this.amount = amount;
        this.description = description;
        this.createdBy = createdBy;
        this.createdAt = LocalDateTime.now();
    }

    public CashEntry(String entryType, BigDecimal amount, Long sourceOrderId, 
                    Integer expenseCategoryId, String description, long createdBy) {
        this.entryType = entryType;
        this.amount = amount;
        this.sourceOrderId = sourceOrderId;
        this.expenseCategoryId = expenseCategoryId;
        this.description = description;
        this.createdBy = createdBy;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getEntryType() {
        return entryType;
    }

    public void setEntryType(String entryType) {
        this.entryType = entryType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Long getSourceOrderId() {
        return sourceOrderId;
    }

    public void setSourceOrderId(Long sourceOrderId) {
        this.sourceOrderId = sourceOrderId;
    }

    public Integer getExpenseCategoryId() {
        return expenseCategoryId;
    }

    public void setExpenseCategoryId(Integer expenseCategoryId) {
        this.expenseCategoryId = expenseCategoryId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(long createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "CashEntry{" +
                "id=" + id +
                ", entryType='" + entryType + '\'' +
                ", amount=" + amount +
                ", description='" + description + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
