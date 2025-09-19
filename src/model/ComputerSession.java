package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Model class đại diện cho phiên sử dụng máy tính
 */
public class ComputerSession {
    private long id;
    private String sessionCode;
    private long computerId;
    private Long customerId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private BigDecimal hourlyRate;
    private BigDecimal totalHours;
    private BigDecimal totalAmount;
    private SessionStatus status;
    private long createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructors
    public ComputerSession() {}

    public ComputerSession(String sessionCode, long computerId, Long customerId, BigDecimal hourlyRate, long createdBy) {
        this.sessionCode = sessionCode;
        this.computerId = computerId;
        this.customerId = customerId;
        this.hourlyRate = hourlyRate;
        this.createdBy = createdBy;
        this.startTime = LocalDateTime.now();
        this.status = SessionStatus.ACTIVE;
        this.totalHours = BigDecimal.ZERO;
        this.totalAmount = BigDecimal.ZERO;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getSessionCode() {
        return sessionCode;
    }

    public void setSessionCode(String sessionCode) {
        this.sessionCode = sessionCode;
    }

    public long getComputerId() {
        return computerId;
    }

    public void setComputerId(long computerId) {
        this.computerId = computerId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(BigDecimal hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public BigDecimal getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(BigDecimal totalHours) {
        this.totalHours = totalHours;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public SessionStatus getStatus() {
        return status;
    }

    public void setStatus(SessionStatus status) {
        this.status = status;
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

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "ComputerSession{" +
                "id=" + id +
                ", sessionCode='" + sessionCode + '\'' +
                ", computerId=" + computerId +
                ", customerId=" + customerId +
                ", startTime=" + startTime +
                ", status=" + status +
                ", totalAmount=" + totalAmount +
                '}';
    }
}
