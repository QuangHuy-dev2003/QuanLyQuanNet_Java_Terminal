package repository;

import model.Order;
import model.OrderItem;
import model.OrderType;
import model.PaymentMethod;
import model.PaymentStatus;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Interface quản lý dữ liệu hóa đơn
 */
public interface OrderRepository {
    
    /**
     * Thêm hóa đơn mới
     */
    boolean addOrder(Order order);
    
    /**
     * Cập nhật thông tin hóa đơn
     */
    boolean updateOrder(Order order);
    
    /**
     * Xóa hóa đơn theo ID
     */
    boolean deleteOrder(long orderId);
    
    /**
     * Tìm hóa đơn theo ID
     */
    Order findById(long orderId);
    
    /**
     * Tìm hóa đơn theo mã hóa đơn
     */
    Order findByOrderCode(String orderCode);
    
    /**
     * Lấy tất cả hóa đơn
     */
    List<Order> findAll();
    
    /**
     * Lấy hóa đơn theo khách hàng
     */
    List<Order> findByCustomerId(long customerId);
    
    /**
     * Lấy hóa đơn theo phiên sử dụng
     */
    List<Order> findByComputerSessionId(long sessionId);
    
    /**
     * Lấy hóa đơn theo loại
     */
    List<Order> findByOrderType(OrderType orderType);
    
    /**
     * Lấy hóa đơn theo phương thức thanh toán
     */
    List<Order> findByPaymentMethod(PaymentMethod paymentMethod);
    
    /**
     * Lấy hóa đơn theo trạng thái thanh toán
     */
    List<Order> findByPaymentStatus(PaymentStatus paymentStatus);
    
    /**
     * Lấy hóa đơn trong khoảng thời gian
     */
    List<Order> findByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Đếm số hóa đơn theo trạng thái thanh toán
     */
    long countByPaymentStatus(PaymentStatus paymentStatus);
    
    /**
     * Đếm số hóa đơn theo loại
     */
    long countByOrderType(OrderType orderType);
    
    /**
     * Đếm số hóa đơn theo khách hàng
     */
    long countByCustomerId(long customerId);
    
    /**
     * Kiểm tra mã hóa đơn có tồn tại không
     */
    boolean isOrderCodeExists(String orderCode);
    
    /**
     * Lấy hóa đơn gần nhất của khách hàng
     */
    Order findLatestOrderByCustomerId(long customerId);
    
    /**
     * Lấy hóa đơn gần nhất của phiên sử dụng
     */
    Order findLatestOrderBySessionId(long sessionId);
    
    /**
     * Thêm chi tiết hóa đơn
     */
    boolean addOrderItem(OrderItem orderItem);
    
    /**
     * Cập nhật chi tiết hóa đơn
     */
    boolean updateOrderItem(OrderItem orderItem);
    
    /**
     * Xóa chi tiết hóa đơn
     */
    boolean deleteOrderItem(long orderItemId);
    
    /**
     * Lấy chi tiết hóa đơn theo ID
     */
    OrderItem findOrderItemById(long orderItemId);
    
    /**
     * Lấy tất cả chi tiết hóa đơn theo ID hóa đơn
     */
    List<OrderItem> findOrderItemsByOrderId(long orderId);
    
    /**
     * Xóa tất cả chi tiết hóa đơn theo ID hóa đơn
     */
    boolean deleteOrderItemsByOrderId(long orderId);
}
