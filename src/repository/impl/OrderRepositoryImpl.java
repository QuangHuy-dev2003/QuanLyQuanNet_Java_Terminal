package repository.impl;

import model.Order;
import model.OrderItem;
import model.OrderType;
import model.PaymentMethod;
import model.PaymentStatus;
import repository.OrderRepository;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation của OrderRepository sử dụng JDBC
 */
public class OrderRepositoryImpl implements OrderRepository {
    
    @Override
    public boolean addOrder(Order order) {
        String sql = "INSERT INTO orders (order_code, customer_id, computer_session_id, order_type, " +
                    "total_amount, discount_amount, final_amount, payment_method, payment_status, " +
                    "note, created_by, created_at, updated_at) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, order.getOrderCode());
            if (order.getCustomerId() != null) {
                stmt.setLong(2, order.getCustomerId());
            } else {
                stmt.setNull(2, Types.BIGINT);
            }
            if (order.getComputerSessionId() != null) {
                stmt.setLong(3, order.getComputerSessionId());
            } else {
                stmt.setNull(3, Types.BIGINT);
            }
            stmt.setString(4, order.getOrderType().name());
            stmt.setBigDecimal(5, order.getTotalAmount());
            stmt.setBigDecimal(6, order.getDiscountAmount());
            stmt.setBigDecimal(7, order.getFinalAmount());
            stmt.setString(8, order.getPaymentMethod().name());
            stmt.setString(9, order.getPaymentStatus().name());
            stmt.setString(10, order.getNote());
            stmt.setLong(11, order.getCreatedBy());
            stmt.setTimestamp(12, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setTimestamp(13, Timestamp.valueOf(LocalDateTime.now()));
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        order.setId(rs.getLong(1));
                    }
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm hóa đơn: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean updateOrder(Order order) {
        String sql = "UPDATE orders SET order_code = ?, customer_id = ?, computer_session_id = ?, " +
                    "order_type = ?, total_amount = ?, discount_amount = ?, final_amount = ?, " +
                    "payment_method = ?, payment_status = ?, note = ?, updated_at = ? WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, order.getOrderCode());
            if (order.getCustomerId() != null) {
                stmt.setLong(2, order.getCustomerId());
            } else {
                stmt.setNull(2, Types.BIGINT);
            }
            if (order.getComputerSessionId() != null) {
                stmt.setLong(3, order.getComputerSessionId());
            } else {
                stmt.setNull(3, Types.BIGINT);
            }
            stmt.setString(4, order.getOrderType().name());
            stmt.setBigDecimal(5, order.getTotalAmount());
            stmt.setBigDecimal(6, order.getDiscountAmount());
            stmt.setBigDecimal(7, order.getFinalAmount());
            stmt.setString(8, order.getPaymentMethod().name());
            stmt.setString(9, order.getPaymentStatus().name());
            stmt.setString(10, order.getNote());
            stmt.setTimestamp(11, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(12, order.getId());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật hóa đơn: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean deleteOrder(long orderId) {
        String sql = "DELETE FROM orders WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, orderId);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa hóa đơn: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public Order findById(long orderId) {
        String sql = "SELECT * FROM orders WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, orderId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToOrder(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm hóa đơn: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public Order findByOrderCode(String orderCode) {
        String sql = "SELECT * FROM orders WHERE order_code = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, orderCode);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToOrder(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm hóa đơn theo mã: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public List<Order> findAll() {
        String sql = "SELECT * FROM orders ORDER BY created_at DESC";
        List<Order> orders = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                orders.add(mapResultSetToOrder(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách hóa đơn: " + e.getMessage());
        }
        
        return orders;
    }
    
    @Override
    public List<Order> findByCustomerId(long customerId) {
        String sql = "SELECT * FROM orders WHERE customer_id = ? ORDER BY created_at DESC";
        List<Order> orders = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, customerId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapResultSetToOrder(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm hóa đơn theo khách hàng: " + e.getMessage());
        }
        
        return orders;
    }
    
    @Override
    public List<Order> findByComputerSessionId(long sessionId) {
        String sql = "SELECT * FROM orders WHERE computer_session_id = ? ORDER BY created_at DESC";
        List<Order> orders = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, sessionId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapResultSetToOrder(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm hóa đơn theo phiên sử dụng: " + e.getMessage());
        }
        
        return orders;
    }
    
    @Override
    public List<Order> findByOrderType(OrderType orderType) {
        String sql = "SELECT * FROM orders WHERE order_type = ? ORDER BY created_at DESC";
        List<Order> orders = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, orderType.name());
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapResultSetToOrder(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm hóa đơn theo loại: " + e.getMessage());
        }
        
        return orders;
    }
    
    @Override
    public List<Order> findByPaymentMethod(PaymentMethod paymentMethod) {
        String sql = "SELECT * FROM orders WHERE payment_method = ? ORDER BY created_at DESC";
        List<Order> orders = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, paymentMethod.name());
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapResultSetToOrder(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm hóa đơn theo phương thức thanh toán: " + e.getMessage());
        }
        
        return orders;
    }
    
    @Override
    public List<Order> findByPaymentStatus(PaymentStatus paymentStatus) {
        String sql = "SELECT * FROM orders WHERE payment_status = ? ORDER BY created_at DESC";
        List<Order> orders = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, paymentStatus.name());
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapResultSetToOrder(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm hóa đơn theo trạng thái thanh toán: " + e.getMessage());
        }
        
        return orders;
    }
    
    @Override
    public List<Order> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        String sql = "SELECT * FROM orders WHERE created_at >= ? AND created_at <= ? ORDER BY created_at DESC";
        List<Order> orders = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setTimestamp(1, Timestamp.valueOf(startDate));
            stmt.setTimestamp(2, Timestamp.valueOf(endDate));
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapResultSetToOrder(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm hóa đơn theo khoảng thời gian: " + e.getMessage());
        }
        
        return orders;
    }
    
    @Override
    public long countByPaymentStatus(PaymentStatus paymentStatus) {
        String sql = "SELECT COUNT(*) FROM orders WHERE payment_status = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, paymentStatus.name());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi đếm hóa đơn theo trạng thái thanh toán: " + e.getMessage());
        }
        
        return 0;
    }
    
    @Override
    public long countByOrderType(OrderType orderType) {
        String sql = "SELECT COUNT(*) FROM orders WHERE order_type = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, orderType.name());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi đếm hóa đơn theo loại: " + e.getMessage());
        }
        
        return 0;
    }
    
    @Override
    public long countByCustomerId(long customerId) {
        String sql = "SELECT COUNT(*) FROM orders WHERE customer_id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, customerId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi đếm hóa đơn theo khách hàng: " + e.getMessage());
        }
        
        return 0;
    }
    
    @Override
    public boolean isOrderCodeExists(String orderCode) {
        try {
            return findByOrderCode(orderCode) != null;
        } catch (Exception e) {
            System.err.println("Lỗi khi kiểm tra mã hóa đơn: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public Order findLatestOrderByCustomerId(long customerId) {
        String sql = "SELECT * FROM orders WHERE customer_id = ? ORDER BY created_at DESC LIMIT 1";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, customerId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToOrder(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm hóa đơn gần nhất của khách hàng: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public Order findLatestOrderBySessionId(long sessionId) {
        String sql = "SELECT * FROM orders WHERE computer_session_id = ? ORDER BY created_at DESC LIMIT 1";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, sessionId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToOrder(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm hóa đơn gần nhất của phiên sử dụng: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public boolean addOrderItem(OrderItem orderItem) {
        String sql = "INSERT INTO order_items (order_id, item_type, service_id, combo_id, " +
                    "item_name, quantity, unit_price, total_price, created_at) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setLong(1, orderItem.getOrderId());
            stmt.setString(2, orderItem.getItemType().name());
            if (orderItem.getServiceId() != null) {
                stmt.setLong(3, orderItem.getServiceId());
            } else {
                stmt.setNull(3, Types.BIGINT);
            }
            if (orderItem.getComboId() != null) {
                stmt.setLong(4, orderItem.getComboId());
            } else {
                stmt.setNull(4, Types.BIGINT);
            }
            stmt.setString(5, orderItem.getItemName());
            stmt.setInt(6, orderItem.getQuantity());
            stmt.setBigDecimal(7, orderItem.getUnitPrice());
            stmt.setBigDecimal(8, orderItem.getTotalPrice());
            stmt.setTimestamp(9, Timestamp.valueOf(LocalDateTime.now()));
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        orderItem.setId(rs.getLong(1));
                    }
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm chi tiết hóa đơn: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean updateOrderItem(OrderItem orderItem) {
        String sql = "UPDATE order_items SET item_type = ?, service_id = ?, combo_id = ?, " +
                    "item_name = ?, quantity = ?, unit_price = ?, total_price = ? WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, orderItem.getItemType().name());
            if (orderItem.getServiceId() != null) {
                stmt.setLong(2, orderItem.getServiceId());
            } else {
                stmt.setNull(2, Types.BIGINT);
            }
            if (orderItem.getComboId() != null) {
                stmt.setLong(3, orderItem.getComboId());
            } else {
                stmt.setNull(3, Types.BIGINT);
            }
            stmt.setString(4, orderItem.getItemName());
            stmt.setInt(5, orderItem.getQuantity());
            stmt.setBigDecimal(6, orderItem.getUnitPrice());
            stmt.setBigDecimal(7, orderItem.getTotalPrice());
            stmt.setLong(8, orderItem.getId());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật chi tiết hóa đơn: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean deleteOrderItem(long orderItemId) {
        String sql = "DELETE FROM order_items WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, orderItemId);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa chi tiết hóa đơn: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public OrderItem findOrderItemById(long orderItemId) {
        String sql = "SELECT * FROM order_items WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, orderItemId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToOrderItem(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm chi tiết hóa đơn: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public List<OrderItem> findOrderItemsByOrderId(long orderId) {
        String sql = "SELECT * FROM order_items WHERE order_id = ? ORDER BY created_at ASC";
        List<OrderItem> items = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, orderId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    items.add(mapResultSetToOrderItem(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy chi tiết hóa đơn: " + e.getMessage());
        }
        
        return items;
    }
    
    @Override
    public boolean deleteOrderItemsByOrderId(long orderId) {
        String sql = "DELETE FROM order_items WHERE order_id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, orderId);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa chi tiết hóa đơn theo hóa đơn: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Map ResultSet thành Order object
     */
    private Order mapResultSetToOrder(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setId(rs.getLong("id"));
        order.setOrderCode(rs.getString("order_code"));
        
        long customerId = rs.getLong("customer_id");
        if (!rs.wasNull()) {
            order.setCustomerId(customerId);
        }
        
        long sessionId = rs.getLong("computer_session_id");
        if (!rs.wasNull()) {
            order.setComputerSessionId(sessionId);
        }
        
        order.setOrderType(OrderType.valueOf(rs.getString("order_type")));
        order.setTotalAmount(rs.getBigDecimal("total_amount"));
        order.setDiscountAmount(rs.getBigDecimal("discount_amount"));
        order.setFinalAmount(rs.getBigDecimal("final_amount"));
        order.setPaymentMethod(PaymentMethod.valueOf(rs.getString("payment_method")));
        order.setPaymentStatus(PaymentStatus.valueOf(rs.getString("payment_status")));
        order.setNote(rs.getString("note"));
        order.setCreatedBy(rs.getLong("created_by"));
        order.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            order.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return order;
    }
    
    /**
     * Map ResultSet thành OrderItem object
     */
    private OrderItem mapResultSetToOrderItem(ResultSet rs) throws SQLException {
        OrderItem item = new OrderItem();
        item.setId(rs.getLong("id"));
        item.setOrderId(rs.getLong("order_id"));
        item.setItemType(model.ItemType.valueOf(rs.getString("item_type")));
        
        long serviceId = rs.getLong("service_id");
        if (!rs.wasNull()) {
            item.setServiceId(serviceId);
        }
        
        long comboId = rs.getLong("combo_id");
        if (!rs.wasNull()) {
            item.setComboId(comboId);
        }
        
        item.setItemName(rs.getString("item_name"));
        item.setQuantity(rs.getInt("quantity"));
        item.setUnitPrice(rs.getBigDecimal("unit_price"));
        item.setTotalPrice(rs.getBigDecimal("total_price"));
        item.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        
        return item;
    }
}
