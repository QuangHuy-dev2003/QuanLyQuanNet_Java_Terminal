package repository.impl;

import model.Customer;
import model.MembershipType;
import repository.CustomerRepository;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation của CustomerRepository sử dụng JDBC
 */
public class CustomerRepositoryImpl implements CustomerRepository {
    
    @Override
    public boolean addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (customer_code, full_name, phone, email, date_of_birth, " +
                    "address, membership_type, total_spent, points, is_active, created_at, updated_at) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, customer.getCustomerCode());
            stmt.setString(2, customer.getFullName());
            stmt.setString(3, customer.getPhone());
            stmt.setString(4, customer.getEmail());
            
            if (customer.getDateOfBirth() != null) {
                stmt.setDate(5, Date.valueOf(customer.getDateOfBirth()));
            } else {
                stmt.setNull(5, Types.DATE);
            }
            
            stmt.setString(6, customer.getAddress());
            stmt.setString(7, customer.getMembershipType().name());
            stmt.setBigDecimal(8, customer.getTotalSpent());
            stmt.setInt(9, customer.getPoints());
            stmt.setBoolean(10, customer.isActive());
            stmt.setTimestamp(11, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setTimestamp(12, Timestamp.valueOf(LocalDateTime.now()));
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        customer.setId(rs.getLong(1));
                    }
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm khách hàng: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean updateCustomer(Customer customer) {
        String sql = "UPDATE customers SET customer_code = ?, full_name = ?, phone = ?, email = ?, " +
                    "date_of_birth = ?, address = ?, membership_type = ?, total_spent = ?, points = ?, " +
                    "is_active = ?, updated_at = ? WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, customer.getCustomerCode());
            stmt.setString(2, customer.getFullName());
            stmt.setString(3, customer.getPhone());
            stmt.setString(4, customer.getEmail());
            
            if (customer.getDateOfBirth() != null) {
                stmt.setDate(5, Date.valueOf(customer.getDateOfBirth()));
            } else {
                stmt.setNull(5, Types.DATE);
            }
            
            stmt.setString(6, customer.getAddress());
            stmt.setString(7, customer.getMembershipType().name());
            stmt.setBigDecimal(8, customer.getTotalSpent());
            stmt.setInt(9, customer.getPoints());
            stmt.setBoolean(10, customer.isActive());
            stmt.setTimestamp(11, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(12, customer.getId());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật khách hàng: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean deleteCustomer(long customerId) {
        String sql = "DELETE FROM customers WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, customerId);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa khách hàng: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public Customer findById(long customerId) {
        String sql = "SELECT * FROM customers WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, customerId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCustomer(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm khách hàng: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public Customer findByCustomerCode(String customerCode) {
        String sql = "SELECT * FROM customers WHERE customer_code = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, customerCode);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCustomer(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm khách hàng theo mã: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public Customer findByPhone(String phone) {
        String sql = "SELECT * FROM customers WHERE phone = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, phone);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCustomer(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm khách hàng theo số điện thoại: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public Customer findByEmail(String email) {
        String sql = "SELECT * FROM customers WHERE email = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, email);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCustomer(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm khách hàng theo email: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public List<Customer> findAll() {
        String sql = "SELECT * FROM customers ORDER BY created_at DESC";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                customers.add(mapResultSetToCustomer(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách khách hàng: " + e.getMessage());
        }
        
        return customers;
    }
    
    @Override
    public List<Customer> findByMembershipType(MembershipType membershipType) {
        String sql = "SELECT * FROM customers WHERE membership_type = ? ORDER BY created_at DESC";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, membershipType.name());
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    customers.add(mapResultSetToCustomer(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm khách hàng theo loại thành viên: " + e.getMessage());
        }
        
        return customers;
    }
    
    @Override
    public List<Customer> findActiveCustomers() {
        String sql = "SELECT * FROM customers WHERE is_active = true ORDER BY created_at DESC";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                customers.add(mapResultSetToCustomer(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khách hàng đang hoạt động: " + e.getMessage());
        }
        
        return customers;
    }
    
    @Override
    public List<Customer> findInactiveCustomers() {
        String sql = "SELECT * FROM customers WHERE is_active = false ORDER BY created_at DESC";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                customers.add(mapResultSetToCustomer(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khách hàng không hoạt động: " + e.getMessage());
        }
        
        return customers;
    }
    
    @Override
    public List<Customer> searchByName(String name) {
        String sql = "SELECT * FROM customers WHERE full_name LIKE ? ORDER BY full_name ASC";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + name + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    customers.add(mapResultSetToCustomer(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm kiếm khách hàng theo tên: " + e.getMessage());
        }
        
        return customers;
    }
    
    @Override
    public List<Customer> searchByPhone(String phone) {
        String sql = "SELECT * FROM customers WHERE phone LIKE ? ORDER BY full_name ASC";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + phone + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    customers.add(mapResultSetToCustomer(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm kiếm khách hàng theo số điện thoại: " + e.getMessage());
        }
        
        return customers;
    }
    
    @Override
    public List<Customer> findVipCustomers() {
        String sql = "SELECT * FROM customers WHERE membership_type IN ('VIP', 'PREMIUM') ORDER BY total_spent DESC";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                customers.add(mapResultSetToCustomer(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khách hàng VIP: " + e.getMessage());
        }
        
        return customers;
    }
    
    @Override
    public List<Customer> findTopCustomersByPoints(int limit) {
        String sql = "SELECT * FROM customers ORDER BY points DESC LIMIT ?";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, limit);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    customers.add(mapResultSetToCustomer(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khách hàng có điểm cao: " + e.getMessage());
        }
        
        return customers;
    }
    
    @Override
    public List<Customer> findTopCustomersBySpending(int limit) {
        String sql = "SELECT * FROM customers ORDER BY total_spent DESC LIMIT ?";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, limit);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    customers.add(mapResultSetToCustomer(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khách hàng chi tiêu cao: " + e.getMessage());
        }
        
        return customers;
    }
    
    @Override
    public List<Customer> findNewCustomers(LocalDateTime startDate, LocalDateTime endDate) {
        String sql = "SELECT * FROM customers WHERE created_at >= ? AND created_at <= ? ORDER BY created_at DESC";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setTimestamp(1, Timestamp.valueOf(startDate));
            stmt.setTimestamp(2, Timestamp.valueOf(endDate));
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    customers.add(mapResultSetToCustomer(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khách hàng mới: " + e.getMessage());
        }
        
        return customers;
    }
    
    @Override
    public long countByMembershipType(MembershipType membershipType) {
        String sql = "SELECT COUNT(*) FROM customers WHERE membership_type = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, membershipType.name());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi đếm khách hàng theo loại thành viên: " + e.getMessage());
        }
        
        return 0;
    }
    
    @Override
    public long countActiveCustomers() {
        String sql = "SELECT COUNT(*) FROM customers WHERE is_active = true";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getLong(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi đếm khách hàng đang hoạt động: " + e.getMessage());
        }
        
        return 0;
    }
    
    @Override
    public long countNewCustomersThisMonth() {
        String sql = "SELECT COUNT(*) FROM customers WHERE MONTH(created_at) = MONTH(CURRENT_DATE()) " +
                    "AND YEAR(created_at) = YEAR(CURRENT_DATE())";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getLong(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi đếm khách hàng mới trong tháng: " + e.getMessage());
        }
        
        return 0;
    }
    
    @Override
    public boolean isCustomerCodeExists(String customerCode) {
        try {
            return findByCustomerCode(customerCode) != null;
        } catch (Exception e) {
            System.err.println("Lỗi khi kiểm tra mã khách hàng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean isPhoneExists(String phone) {
        try {
            return findByPhone(phone) != null;
        } catch (Exception e) {
            System.err.println("Lỗi khi kiểm tra số điện thoại: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean isEmailExists(String email) {
        try {
            return findByEmail(email) != null;
        } catch (Exception e) {
            System.err.println("Lỗi khi kiểm tra email: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean updatePoints(long customerId, int points) {
        String sql = "UPDATE customers SET points = ?, updated_at = ? WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, points);
            stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, customerId);
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật điểm thưởng: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean updateTotalSpent(long customerId, BigDecimal amount) {
        String sql = "UPDATE customers SET total_spent = ?, updated_at = ? WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBigDecimal(1, amount);
            stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, customerId);
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật tổng chi tiêu: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean updateMembershipType(long customerId, MembershipType membershipType) {
        String sql = "UPDATE customers SET membership_type = ?, updated_at = ? WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, membershipType.name());
            stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, customerId);
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật loại thành viên: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean setActiveStatus(long customerId, boolean isActive) {
        String sql = "UPDATE customers SET is_active = ?, updated_at = ? WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, isActive);
            stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, customerId);
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật trạng thái khách hàng: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public List<Customer> findCustomersWithBirthdayThisMonth() {
        String sql = "SELECT * FROM customers WHERE MONTH(date_of_birth) = MONTH(CURRENT_DATE()) " +
                    "AND is_active = true ORDER BY DAY(date_of_birth) ASC";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                customers.add(mapResultSetToCustomer(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khách hàng có sinh nhật trong tháng: " + e.getMessage());
        }
        
        return customers;
    }
    
    @Override
    public List<Customer> findCustomersByAgeRange(int minAge, int maxAge) {
        String sql = "SELECT * FROM customers WHERE " +
                    "YEAR(CURRENT_DATE()) - YEAR(date_of_birth) BETWEEN ? AND ? " +
                    "AND is_active = true ORDER BY total_spent DESC";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, minAge);
            stmt.setInt(2, maxAge);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    customers.add(mapResultSetToCustomer(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khách hàng theo độ tuổi: " + e.getMessage());
        }
        
        return customers;
    }
    
    /**
     * Map ResultSet thành Customer object
     */
    private Customer mapResultSetToCustomer(ResultSet rs) throws SQLException {
        Customer customer = new Customer();
        customer.setId(rs.getLong("id"));
        customer.setCustomerCode(rs.getString("customer_code"));
        customer.setFullName(rs.getString("full_name"));
        customer.setPhone(rs.getString("phone"));
        customer.setEmail(rs.getString("email"));
        
        Date dateOfBirth = rs.getDate("date_of_birth");
        if (dateOfBirth != null) {
            customer.setDateOfBirth(dateOfBirth.toLocalDate());
        }
        
        customer.setAddress(rs.getString("address"));
        customer.setMembershipType(MembershipType.valueOf(rs.getString("membership_type")));
        customer.setTotalSpent(rs.getBigDecimal("total_spent"));
        customer.setPoints(rs.getInt("points"));
        customer.setActive(rs.getBoolean("is_active"));
        customer.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            customer.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return customer;
    }
}
