package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Model class đại diện cho dịch vụ trong hệ thống
 */
public class Service {
    private long id;
    private String serviceCode;
    private String name;
    private String description;
    private ServiceType serviceType;
    private BigDecimal price;
    private String unit;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructors
    public Service() {}

    public Service(String serviceCode, String name, ServiceType serviceType, BigDecimal price) {
        this.serviceCode = serviceCode;
        this.name = name;
        this.serviceType = serviceType;
        this.price = price;
        this.unit = "item";
        this.isActive = true;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getServiceCode() {
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        this.serviceCode = serviceCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ServiceType getServiceType() {
        return serviceType;
    }

    public void setServiceType(ServiceType serviceType) {
        this.serviceType = serviceType;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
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
        return "Service{" +
                "id=" + id +
                ", serviceCode='" + serviceCode + '\'' +
                ", name='" + name + '\'' +
                ", serviceType=" + serviceType +
                ", price=" + price +
                '}';
    }
}
