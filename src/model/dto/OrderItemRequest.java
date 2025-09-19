package model.dto;

/**
 * DTO class cho request tạo order item
 */
public class OrderItemRequest {
    private Long serviceId;
    private Long comboId;
    private int quantity;

    // Constructors
    public OrderItemRequest() {}

    public OrderItemRequest(Long serviceId, Long comboId, int quantity) {
        this.serviceId = serviceId;
        this.comboId = comboId;
        this.quantity = quantity;
    }

    // Getters and Setters
    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public Long getComboId() {
        return comboId;
    }

    public void setComboId(Long comboId) {
        this.comboId = comboId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "OrderItemRequest{" +
                "serviceId=" + serviceId +
                ", comboId=" + comboId +
                ", quantity=" + quantity +
                '}';
    }
}
