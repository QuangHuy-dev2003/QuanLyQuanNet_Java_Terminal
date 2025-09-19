package service;

import model.Order;
import model.OrderItem;
import model.OrderType;
import model.PaymentMethod;
import model.PaymentStatus;
import model.dto.OrderStatistics;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Interface quản lý hóa đơn
 */
public interface OrderManagementInterface {
    
    /**
     * Tạo hóa đơn mới
     */
    boolean createOrder(String orderCode, Long customerId, Long computerSessionId, 
                       OrderType orderType, BigDecimal totalAmount, long createdBy);
    
    /**
     * Cập nhật thông tin hóa đơn
     */
    boolean updateOrder(Order order);
    
    /**
     * Xóa hóa đơn
     */
    boolean deleteOrder(long orderId);
    
    /**
     * Tìm hóa đơn theo ID
     */
    Order findOrderById(long orderId);
    
    /**
     * Tìm hóa đơn theo mã hóa đơn
     */
    Order findOrderByCode(String orderCode);
    
    /**
     * Lấy tất cả hóa đơn
     */
    List<Order> getAllOrders();
    
    /**
     * Lấy hóa đơn theo khách hàng
     */
    List<Order> getOrdersByCustomer(long customerId);
    
    /**
     * Lấy hóa đơn theo phiên sử dụng
     */
    List<Order> getOrdersBySession(long sessionId);
    
    /**
     * Lấy hóa đơn theo loại
     */
    List<Order> getOrdersByType(OrderType orderType);
    
    /**
     * Lấy hóa đơn theo trạng thái thanh toán
     */
    List<Order> getOrdersByPaymentStatus(PaymentStatus paymentStatus);
    
    /**
     * Lấy hóa đơn trong khoảng thời gian
     */
    List<Order> getOrdersByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Thêm chi tiết hóa đơn
     */
    boolean addOrderItem(long orderId, String itemName, int quantity, BigDecimal unitPrice);
    
    /**
     * Cập nhật chi tiết hóa đơn
     */
    boolean updateOrderItem(OrderItem orderItem);
    
    /**
     * Xóa chi tiết hóa đơn
     */
    boolean deleteOrderItem(long orderItemId);
    
    /**
     * Lấy chi tiết hóa đơn theo ID hóa đơn
     */
    List<OrderItem> getOrderItems(long orderId);
    
    /**
     * Thanh toán hóa đơn
     */
    boolean processPayment(long orderId, PaymentMethod paymentMethod, String note);
    
    /**
     * Hoàn tiền hóa đơn
     */
    boolean refundOrder(long orderId, String reason);
    
    /**
     * Tính toán tổng tiền hóa đơn
     */
    boolean calculateOrderTotal(long orderId);
    
    /**
     * Áp dụng giảm giá
     */
    boolean applyDiscount(long orderId, BigDecimal discountAmount, String reason);
    
    /**
     * Lấy thống kê hóa đơn
     */
    OrderStatistics getOrderStatistics();
    
    /**
     * Lấy hóa đơn gần nhất của khách hàng
     */
    Order getLatestOrderByCustomer(long customerId);
    
    /**
     * Lấy hóa đơn gần nhất của phiên sử dụng
     */
    Order getLatestOrderBySession(long sessionId);
    
    /**
     * Kiểm tra mã hóa đơn có tồn tại không
     */
    boolean isOrderCodeExists(String orderCode);
    
    /**
     * Tạo mã hóa đơn mới
     */
    String generateOrderCode();
    
    /**
     * Lấy hóa đơn chưa thanh toán
     */
    List<Order> getPendingOrders();
    
    /**
     * Lấy hóa đơn đã thanh toán
     */
    List<Order> getPaidOrders();
    
    /**
     * Lấy hóa đơn đã hoàn tiền
     */
    List<Order> getRefundedOrders();
}
