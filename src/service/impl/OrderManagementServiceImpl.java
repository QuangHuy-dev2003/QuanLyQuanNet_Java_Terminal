package service.impl;

import model.Order;
import model.OrderItem;
import model.OrderType;
import model.PaymentMethod;
import model.PaymentStatus;
import model.dto.OrderStatistics;
import repository.OrderRepository;
import repository.impl.OrderRepositoryImpl;
import service.OrderManagementInterface;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

/**
 * Implementation của OrderManagementInterface
 */
public class OrderManagementServiceImpl implements OrderManagementInterface {
    
    private OrderRepository orderRepository;
    
    public OrderManagementServiceImpl() {
        this.orderRepository = new OrderRepositoryImpl();
    }
    
    @Override
    public boolean createOrder(String orderCode, Long customerId, Long computerSessionId, 
                              OrderType orderType, BigDecimal totalAmount, long createdBy) {
        try {
            Order order = new Order(orderCode, customerId, computerSessionId, orderType, totalAmount, createdBy);
            return orderRepository.addOrder(order);
        } catch (Exception e) {
            System.err.println("Lỗi khi tạo hóa đơn: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean updateOrder(Order order) {
        try {
            return orderRepository.updateOrder(order);
        } catch (Exception e) {
            System.err.println("Lỗi khi cập nhật hóa đơn: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean deleteOrder(long orderId) {
        try {
            // Xóa chi tiết hóa đơn trước
            orderRepository.deleteOrderItemsByOrderId(orderId);
            // Xóa hóa đơn
            return orderRepository.deleteOrder(orderId);
        } catch (Exception e) {
            System.err.println("Lỗi khi xóa hóa đơn: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public Order findOrderById(long orderId) {
        try {
            Order order = orderRepository.findById(orderId);
            if (order != null) {
                // Load chi tiết hóa đơn
                order.setItems(orderRepository.findOrderItemsByOrderId(orderId));
            }
            return order;
        } catch (Exception e) {
            System.err.println("Lỗi khi tìm hóa đơn: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public Order findOrderByCode(String orderCode) {
        try {
            Order order = orderRepository.findByOrderCode(orderCode);
            if (order != null) {
                // Load chi tiết hóa đơn
                order.setItems(orderRepository.findOrderItemsByOrderId(order.getId()));
            }
            return order;
        } catch (Exception e) {
            System.err.println("Lỗi khi tìm hóa đơn theo mã: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Order> getAllOrders() {
        try {
            return orderRepository.findAll();
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy danh sách hóa đơn: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Order> getOrdersByCustomer(long customerId) {
        try {
            return orderRepository.findByCustomerId(customerId);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy hóa đơn theo khách hàng: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Order> getOrdersBySession(long sessionId) {
        try {
            return orderRepository.findByComputerSessionId(sessionId);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy hóa đơn theo phiên sử dụng: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Order> getOrdersByType(OrderType orderType) {
        try {
            return orderRepository.findByOrderType(orderType);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy hóa đơn theo loại: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Order> getOrdersByPaymentStatus(PaymentStatus paymentStatus) {
        try {
            return orderRepository.findByPaymentStatus(paymentStatus);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy hóa đơn theo trạng thái thanh toán: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Order> getOrdersByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        try {
            return orderRepository.findByDateRange(startDate, endDate);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy hóa đơn theo khoảng thời gian: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public boolean addOrderItem(long orderId, String itemName, int quantity, BigDecimal unitPrice) {
        try {
            OrderItem orderItem = new OrderItem(orderId, model.ItemType.SERVICE, itemName, quantity, unitPrice);
            return orderRepository.addOrderItem(orderItem);
        } catch (Exception e) {
            System.err.println("Lỗi khi thêm chi tiết hóa đơn: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean updateOrderItem(OrderItem orderItem) {
        try {
            return orderRepository.updateOrderItem(orderItem);
        } catch (Exception e) {
            System.err.println("Lỗi khi cập nhật chi tiết hóa đơn: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean deleteOrderItem(long orderItemId) {
        try {
            return orderRepository.deleteOrderItem(orderItemId);
        } catch (Exception e) {
            System.err.println("Lỗi khi xóa chi tiết hóa đơn: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public List<OrderItem> getOrderItems(long orderId) {
        try {
            return orderRepository.findOrderItemsByOrderId(orderId);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy chi tiết hóa đơn: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public boolean processPayment(long orderId, PaymentMethod paymentMethod, String note) {
        try {
            Order order = orderRepository.findById(orderId);
            if (order == null) {
                System.err.println("Không tìm thấy hóa đơn!");
                return false;
            }
            
            if (order.getPaymentStatus() != PaymentStatus.PENDING) {
                System.err.println("Hóa đơn không ở trạng thái chờ thanh toán!");
                return false;
            }
            
            order.setPaymentMethod(paymentMethod);
            order.setPaymentStatus(PaymentStatus.PAID);
            if (note != null && !note.trim().isEmpty()) {
                order.setNote(note);
            }
            
            return orderRepository.updateOrder(order);
            
        } catch (Exception e) {
            System.err.println("Lỗi khi thanh toán hóa đơn: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean refundOrder(long orderId, String reason) {
        try {
            Order order = orderRepository.findById(orderId);
            if (order == null) {
                System.err.println("Không tìm thấy hóa đơn!");
                return false;
            }
            
            if (order.getPaymentStatus() != PaymentStatus.PAID) {
                System.err.println("Hóa đơn chưa được thanh toán!");
                return false;
            }
            
            order.setPaymentStatus(PaymentStatus.REFUNDED);
            if (reason != null && !reason.trim().isEmpty()) {
                order.setNote(order.getNote() + " | Hoàn tiền: " + reason);
            }
            
            return orderRepository.updateOrder(order);
            
        } catch (Exception e) {
            System.err.println("Lỗi khi hoàn tiền hóa đơn: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean calculateOrderTotal(long orderId) {
        try {
            Order order = orderRepository.findById(orderId);
            if (order == null) {
                return false;
            }
            
            List<OrderItem> items = orderRepository.findOrderItemsByOrderId(orderId);
            BigDecimal totalAmount = BigDecimal.ZERO;
            
            for (OrderItem item : items) {
                totalAmount = totalAmount.add(item.getTotalPrice());
            }
            
            order.setTotalAmount(totalAmount);
            order.setFinalAmount(totalAmount.subtract(order.getDiscountAmount()));
            
            return orderRepository.updateOrder(order);
            
        } catch (Exception e) {
            System.err.println("Lỗi khi tính tổng hóa đơn: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean applyDiscount(long orderId, BigDecimal discountAmount, String reason) {
        try {
            Order order = orderRepository.findById(orderId);
            if (order == null) {
                System.err.println("Không tìm thấy hóa đơn!");
                return false;
            }
            
            if (order.getPaymentStatus() != PaymentStatus.PENDING) {
                System.err.println("Chỉ có thể áp dụng giảm giá cho hóa đơn chờ thanh toán!");
                return false;
            }
            
            order.setDiscountAmount(discountAmount);
            order.setFinalAmount(order.getTotalAmount().subtract(discountAmount));
            
            if (reason != null && !reason.trim().isEmpty()) {
                order.setNote(order.getNote() + " | Giảm giá: " + reason);
            }
            
            return orderRepository.updateOrder(order);
            
        } catch (Exception e) {
            System.err.println("Lỗi khi áp dụng giảm giá: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public OrderStatistics getOrderStatistics() {
        try {
            OrderStatistics stats = new OrderStatistics();
            
            List<Order> allOrders = orderRepository.findAll();
            stats.setTotalOrders(allOrders.size());
            stats.setPendingOrders((int) orderRepository.countByPaymentStatus(PaymentStatus.PENDING));
            stats.setPaidOrders((int) orderRepository.countByPaymentStatus(PaymentStatus.PAID));
            stats.setRefundedOrders((int) orderRepository.countByPaymentStatus(PaymentStatus.REFUNDED));
            
            // Tính tổng doanh thu
            BigDecimal totalRevenue = BigDecimal.ZERO;
            BigDecimal pendingAmount = BigDecimal.ZERO;
            BigDecimal paidAmount = BigDecimal.ZERO;
            BigDecimal refundedAmount = BigDecimal.ZERO;
            
            for (Order order : allOrders) {
                BigDecimal amount = order.getFinalAmount();
                totalRevenue = totalRevenue.add(amount);
                
                switch (order.getPaymentStatus()) {
                    case PENDING:
                        pendingAmount = pendingAmount.add(amount);
                        break;
                    case PAID:
                        paidAmount = paidAmount.add(amount);
                        break;
                    case REFUNDED:
                        refundedAmount = refundedAmount.add(amount);
                        break;
                }
            }
            
            stats.setTotalRevenue(totalRevenue);
            stats.setPendingAmount(pendingAmount);
            stats.setPaidAmount(paidAmount);
            stats.setRefundedAmount(refundedAmount);
            
            // Tính giá trị trung bình
            if (stats.getTotalOrders() > 0) {
                BigDecimal averageValue = totalRevenue.divide(BigDecimal.valueOf(stats.getTotalOrders()), 2, BigDecimal.ROUND_HALF_UP);
                stats.setAverageOrderValue(averageValue);
            } else {
                stats.setAverageOrderValue(BigDecimal.ZERO);
            }
            
            return stats;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy thống kê hóa đơn: " + e.getMessage());
            return new OrderStatistics();
        }
    }
    
    @Override
    public Order getLatestOrderByCustomer(long customerId) {
        try {
            return orderRepository.findLatestOrderByCustomerId(customerId);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy hóa đơn gần nhất của khách hàng: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public Order getLatestOrderBySession(long sessionId) {
        try {
            return orderRepository.findLatestOrderBySessionId(sessionId);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy hóa đơn gần nhất của phiên sử dụng: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public boolean isOrderCodeExists(String orderCode) {
        try {
            return orderRepository.isOrderCodeExists(orderCode);
        } catch (Exception e) {
            System.err.println("Lỗi khi kiểm tra mã hóa đơn: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public String generateOrderCode() {
        String prefix = "ORD";
        Random random = new Random();
        String timestamp = String.valueOf(System.currentTimeMillis()).substring(8); // Lấy 3 số cuối
        String randomNum = String.format("%03d", random.nextInt(1000));
        
        String orderCode = prefix + timestamp + randomNum;
        
        // Kiểm tra mã có trùng không
        int attempts = 0;
        while (isOrderCodeExists(orderCode) && attempts < 10) {
            randomNum = String.format("%03d", random.nextInt(1000));
            orderCode = prefix + timestamp + randomNum;
            attempts++;
        }
        
        return orderCode;
    }
    
    @Override
    public List<Order> getPendingOrders() {
        return getOrdersByPaymentStatus(PaymentStatus.PENDING);
    }
    
    @Override
    public List<Order> getPaidOrders() {
        return getOrdersByPaymentStatus(PaymentStatus.PAID);
    }
    
    @Override
    public List<Order> getRefundedOrders() {
        return getOrdersByPaymentStatus(PaymentStatus.REFUNDED);
    }
}
