package utils;

import dao.DBConnection;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Class để kiểm tra và tạo dữ liệu mẫu cho hệ thống
 */
public class DataInitializer {
    
    private static final String[] VIETNAMESE_NAMES = {
        "Nguyen Van An", "Tran Thi Binh", "Le Van Cuong", "Pham Thi Dung", "Hoang Van Em",
        "Vu Thi Phuong", "Dang Van Giang", "Nguyen Thi Hoa", "Pham Van Inh", "Truong Thi Kim",
        "Bui Van Long", "Do Thi Mai", "Ngo Van Nam", "Vo Thi Oanh", "Dinh Van Phong"
    };
    
    private static final String[] COMPUTER_LOCATIONS = {
        "Tang 1 - Khu A", "Tang 1 - Khu B", "Tang 2 - Khu VIP", "Tang 2 - Khu Gaming",
        "Tang 3 - Khu Thoai", "Tang 3 - Khu Lam Viec", "Tang 4 - Khu Cao Cap",
        "Tang 4 - Khu Doi", "Tang 5 - Khu Rieng", "Tang 5 - Khu Vip"
    };
    
    private static final String[] COMPUTER_SPECS = {
        "Intel i5-10400F, 8GB RAM, GTX 1660 Super, 256GB SSD",
        "Intel i7-10700F, 16GB RAM, RTX 3060, 512GB SSD", 
        "Intel i9-11900K, 32GB RAM, RTX 3080, 1TB SSD",
        "AMD Ryzen 5 5600X, 16GB RAM, RTX 3070, 512GB SSD",
        "AMD Ryzen 7 5800X, 32GB RAM, RTX 3080 Ti, 1TB SSD",
        "Intel i5-12400F, 16GB RAM, RTX 4060, 512GB SSD",
        "Intel i7-12700F, 32GB RAM, RTX 4070, 1TB SSD",
        "AMD Ryzen 9 5900X, 64GB RAM, RTX 4080, 2TB SSD",
        "Intel i9-12900K, 64GB RAM, RTX 4090, 2TB SSD",
        "AMD Ryzen 9 7950X, 64GB RAM, RTX 4090, 2TB SSD"
    };
    
    private static final String[] SERVICE_NAMES = {
        "Choi game 1 gio", "Choi game 2 gio", "Choi game 4 gio", "Su dung may VIP",
        "Mi tom", "Com rang", "Banh mi", "Xoi", "Coca Cola", "Nuoc suoi",
        "Tra sua", "Ca phe", "Nuoc cam", "Sinh to", "Kem"
    };
    
    private static final String[] FOOD_ITEMS = {
        "Mi tom thit bo", "Com rang thap cam", "Banh mi pate", "Xoi dau xanh",
        "Pho bo", "Bun bo Hue", "Banh xeo", "Goi cuon", "Nem ran", "Cha gio"
    };
    
    private static final String[] DRINK_ITEMS = {
        "Coca Cola 330ml", "Nuoc suoi 500ml", "Tra sua tran chau", "Ca phe den",
        "Nuoc cam tuoi", "Sinh to dau", "Kem vani", "Nuoc chanh", "Tra da", "Nuoc loc"
    };
    
    private static final Random random = new Random();
    
    /**
     * Kiểm tra và tạo dữ liệu mẫu cho tất cả các bảng
     */
    public static void initializeData() {
        try (Connection conn = DBConnection.getConnection()) {
            checkAndCreateUsers(conn);
            checkAndCreateCustomers(conn);
            checkAndCreateComputers(conn);
            checkAndCreateServices(conn);
            checkAndCreateExpenseCategories(conn);
            checkAndCreateServiceCombos(conn);
            checkAndCreateOrders(conn);
            checkAndCreateSessions(conn);
            checkAndCreateCashEntries(conn);
        } catch (SQLException e) {
            // Silent error handling
        }
    }
    
    private static void checkAndCreateUsers(Connection conn) throws SQLException {
        String countQuery = "SELECT COUNT(*) FROM users";
        try (PreparedStatement stmt = conn.prepareStatement(countQuery);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next() && rs.getInt(1) == 0) {
                String insertQuery = "INSERT INTO users (username, password, full_name, email, phone, role, is_active) VALUES (?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                    
                    for (int i = 1; i <= 10; i++) {
                        String username = "user" + String.format("%02d", i);
                        String fullName = VIETNAMESE_NAMES[i-1];
                        String email = username + "@quannet.com";
                        String phone = "0" + (900000000 + i);
                        String role = i == 1 ? "ADMIN" : (i <= 3 ? "STAFF" : "CASHIER");
                        
                        insertStmt.setString(1, username);
                        insertStmt.setString(2, "password123");
                        insertStmt.setString(3, fullName);
                        insertStmt.setString(4, email);
                        insertStmt.setString(5, phone);
                        insertStmt.setString(6, role);
                        insertStmt.setBoolean(7, true);
                        insertStmt.addBatch();
                    }
                    
                    insertStmt.executeBatch();
                }
            }
        }
    }
    
    private static void checkAndCreateCustomers(Connection conn) throws SQLException {
        String countQuery = "SELECT COUNT(*) FROM customers";
        try (PreparedStatement stmt = conn.prepareStatement(countQuery);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next() && rs.getInt(1) == 0) {
                String insertQuery = "INSERT INTO customers (customer_code, full_name, phone, email, date_of_birth, address, membership_type, total_spent, points, is_active) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                    
                    for (int i = 1; i <= 10; i++) {
                        String customerCode = "KH" + String.format("%03d", i);
                        String fullName = VIETNAMESE_NAMES[i-1];
                        String phone = "0" + (900000000 + i);
                        String email = "khachhang" + i + "@gmail.com";
                        LocalDate dateOfBirth = LocalDate.now().minusYears(18 + random.nextInt(30));
                        String address = "Dia chi " + i + ", Quan " + (1 + random.nextInt(12)) + ", TP.HCM";
                        String membershipType = i <= 3 ? "REGULAR" : (i <= 6 ? "VIP" : "PREMIUM");
                        BigDecimal totalSpent = BigDecimal.valueOf(random.nextInt(1000000) + 50000);
                        int points = totalSpent.intValue() / 1000;
                        
                        insertStmt.setString(1, customerCode);
                        insertStmt.setString(2, fullName);
                        insertStmt.setString(3, phone);
                        insertStmt.setString(4, email);
                        insertStmt.setDate(5, java.sql.Date.valueOf(dateOfBirth));
                        insertStmt.setString(6, address);
                        insertStmt.setString(7, membershipType);
                        insertStmt.setBigDecimal(8, totalSpent);
                        insertStmt.setInt(9, points);
                        insertStmt.setBoolean(10, true);
                        insertStmt.addBatch();
                    }
                    
                    insertStmt.executeBatch();
                }
            }
        }
    }
    
    private static void checkAndCreateComputers(Connection conn) throws SQLException {
        String countQuery = "SELECT COUNT(*) FROM computers";
        try (PreparedStatement stmt = conn.prepareStatement(countQuery);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next() && rs.getInt(1) == 0) {
                String insertQuery = "INSERT INTO computers (computer_code, name, location, specifications, hourly_rate, status, last_maintenance, next_maintenance, is_active) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                    
                    for (int i = 1; i <= 10; i++) {
                        String computerCode = "PC" + String.format("%03d", i);
                        String name = "May " + i;
                        String location = COMPUTER_LOCATIONS[i-1];
                        String specifications = COMPUTER_SPECS[i-1];
                        BigDecimal hourlyRate = BigDecimal.valueOf(15000 + (i * 2000));
                        String status = i <= 8 ? "AVAILABLE" : "MAINTENANCE";
                        LocalDate lastMaintenance = LocalDate.now().minusDays(random.nextInt(30));
                        LocalDate nextMaintenance = lastMaintenance.plusDays(30);
                        
                        insertStmt.setString(1, computerCode);
                        insertStmt.setString(2, name);
                        insertStmt.setString(3, location);
                        insertStmt.setString(4, specifications);
                        insertStmt.setBigDecimal(5, hourlyRate);
                        insertStmt.setString(6, status);
                        insertStmt.setDate(7, java.sql.Date.valueOf(lastMaintenance));
                        insertStmt.setDate(8, java.sql.Date.valueOf(nextMaintenance));
                        insertStmt.setBoolean(9, true);
                        insertStmt.addBatch();
                    }
                    
                    insertStmt.executeBatch();
                }
            }
        }
    }
    
    private static void checkAndCreateServices(Connection conn) throws SQLException {
        String countQuery = "SELECT COUNT(*) FROM services";
        try (PreparedStatement stmt = conn.prepareStatement(countQuery);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next() && rs.getInt(1) == 0) {
                String insertQuery = "INSERT INTO services (service_code, name, description, service_type, price, unit, is_active) VALUES (?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                    
                    // Dịch vụ NET
                    for (int i = 1; i <= 4; i++) {
                        String serviceCode = "NET" + String.format("%02d", i);
                        String name = SERVICE_NAMES[i-1];
                        String description = "Dich vu su dung may tinh " + i + " gio";
                        String serviceType = "NET";
                        BigDecimal price = BigDecimal.valueOf(15000 + (i * 5000));
                        String unit = "gio";
                        
                        insertStmt.setString(1, serviceCode);
                        insertStmt.setString(2, name);
                        insertStmt.setString(3, description);
                        insertStmt.setString(4, serviceType);
                        insertStmt.setBigDecimal(5, price);
                        insertStmt.setString(6, unit);
                        insertStmt.setBoolean(7, true);
                        insertStmt.addBatch();
                    }
                    
                    // Dịch vụ FOOD
                    for (int i = 1; i <= 3; i++) {
                        String serviceCode = "FOOD" + String.format("%02d", i);
                        String name = FOOD_ITEMS[i-1];
                        String description = "Mon an " + name;
                        String serviceType = "FOOD";
                        BigDecimal price = BigDecimal.valueOf(10000 + (i * 5000));
                        String unit = "mon";
                        
                        insertStmt.setString(1, serviceCode);
                        insertStmt.setString(2, name);
                        insertStmt.setString(3, description);
                        insertStmt.setString(4, serviceType);
                        insertStmt.setBigDecimal(5, price);
                        insertStmt.setString(6, unit);
                        insertStmt.setBoolean(7, true);
                        insertStmt.addBatch();
                    }
                    
                    // Dịch vụ DRINK
                    for (int i = 1; i <= 3; i++) {
                        String serviceCode = "DRINK" + String.format("%02d", i);
                        String name = DRINK_ITEMS[i-1];
                        String description = "Do uong " + name;
                        String serviceType = "DRINK";
                        BigDecimal price = BigDecimal.valueOf(5000 + (i * 5000));
                        String unit = "cai";
                        
                        insertStmt.setString(1, serviceCode);
                        insertStmt.setString(2, name);
                        insertStmt.setString(3, description);
                        insertStmt.setString(4, serviceType);
                        insertStmt.setBigDecimal(5, price);
                        insertStmt.setString(6, unit);
                        insertStmt.setBoolean(7, true);
                        insertStmt.addBatch();
                    }
                    
                    insertStmt.executeBatch();
                }
            }
        }
    }
    
    private static void checkAndCreateExpenseCategories(Connection conn) throws SQLException {
        String countQuery = "SELECT COUNT(*) FROM expense_categories";
        try (PreparedStatement stmt = conn.prepareStatement(countQuery);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next() && rs.getInt(1) == 0) {
                String[] categories = {
                    "Dien nuoc", "Luong nhan vien", "Nguyen lieu", "Bao tri may", 
                    "Internet", "Thue nha", "Bao hiem", "Quang cao", "Van chuyen", "Khac"
                };
                
                String[] descriptions = {
                    "Chi phi dien, nuoc sinh hoat", "Chi phi luong cho nhan vien",
                    "Chi phi mua nguyen lieu, do an", "Chi phi bao tri, sua chua may tinh",
                    "Chi phi mang internet", "Chi phi thue mat bang",
                    "Chi phi bao hiem nhan vien", "Chi phi quang cao, marketing",
                    "Chi phi van chuyen, giao hang", "Cac chi phi khac"
                };
                
                String insertQuery = "INSERT INTO expense_categories (name, description, is_active) VALUES (?, ?, ?)";
                try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                    
                    for (int i = 0; i < 10; i++) {
                        insertStmt.setString(1, categories[i]);
                        insertStmt.setString(2, descriptions[i]);
                        insertStmt.setBoolean(3, true);
                        insertStmt.addBatch();
                    }
                    
                    insertStmt.executeBatch();
                }
            }
        }
    }
    
    private static void checkAndCreateServiceCombos(Connection conn) throws SQLException {
        String countQuery = "SELECT COUNT(*) FROM service_combos";
        try (PreparedStatement stmt = conn.prepareStatement(countQuery);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next() && rs.getInt(1) == 0) {
                String[] comboNames = {
                    "Combo 2 gio + nuoc", "Combo 4 gio + mi tom", "Combo VIP 2 gio + tra sua",
                    "Combo ca ngay", "Combo gaming + do an", "Combo lam viec + ca phe",
                    "Combo thoat + nuoc uong", "Combo VIP + an uong", "Combo doi + snack",
                    "Combo gaming cao cap"
                };
                
                String[] descriptions = {
                    "2 gio choi game + 1 nuoc suoi", "4 gio choi game + 1 mi tom",
                    "2 gio may VIP + 1 tra sua", "8 gio choi game + an uong",
                    "Gaming + do an nhanh", "Lam viec + ca phe",
                    "Thoat + nuoc uong", "VIP + an uong day du",
                    "Doi + snack", "Gaming cao cap + dich vu"
                };
                
                String insertQuery = "INSERT INTO service_combos (combo_code, name, description, original_price, combo_price, discount_percentage, is_active) VALUES (?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                    
                    for (int i = 1; i <= 10; i++) {
                        String comboCode = "COMBO" + String.format("%02d", i);
                        String name = comboNames[i-1];
                        String description = descriptions[i-1];
                        BigDecimal originalPrice = BigDecimal.valueOf(30000 + (i * 10000));
                        BigDecimal comboPrice = originalPrice.multiply(BigDecimal.valueOf(0.8 + (random.nextDouble() * 0.2)));
                        BigDecimal discountPercentage = originalPrice.subtract(comboPrice).divide(originalPrice, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100));
                        
                        insertStmt.setString(1, comboCode);
                        insertStmt.setString(2, name);
                        insertStmt.setString(3, description);
                        insertStmt.setBigDecimal(4, originalPrice);
                        insertStmt.setBigDecimal(5, comboPrice);
                        insertStmt.setBigDecimal(6, discountPercentage);
                        insertStmt.setBoolean(7, true);
                        insertStmt.addBatch();
                    }
                    
                    insertStmt.executeBatch();
                }
            }
        }
    }
    
    private static void checkAndCreateOrders(Connection conn) throws SQLException {
        String countQuery = "SELECT COUNT(*) FROM orders";
        try (PreparedStatement stmt = conn.prepareStatement(countQuery);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next() && rs.getInt(1) == 0) {
                // Lấy danh sách customer_id và user_id
                List<Long> customerIds = new ArrayList<>();
                List<Long> userIds = new ArrayList<>();
                
                String customerQuery = "SELECT id FROM customers LIMIT 10";
                try (PreparedStatement customerStmt = conn.prepareStatement(customerQuery);
                     ResultSet customerRs = customerStmt.executeQuery()) {
                    while (customerRs.next()) {
                        customerIds.add(customerRs.getLong("id"));
                    }
                }
                
                String userQuery = "SELECT id FROM users LIMIT 10";
                try (PreparedStatement userStmt = conn.prepareStatement(userQuery);
                     ResultSet userRs = userStmt.executeQuery()) {
                    while (userRs.next()) {
                        userIds.add(userRs.getLong("id"));
                    }
                }
                
                String insertQuery = "INSERT INTO orders (order_code, customer_id, order_type, total_amount, discount_amount, final_amount, payment_method, payment_status, note, created_by) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                    
                    for (int i = 1; i <= 10; i++) {
                        String orderCode = "HD" + String.format("%08d", i);
                        Long customerId = customerIds.get(random.nextInt(customerIds.size()));
                        String orderType = random.nextBoolean() ? "SERVICE" : "MIXED";
                        BigDecimal totalAmount = BigDecimal.valueOf(50000 + random.nextInt(200000));
                        BigDecimal discountAmount = totalAmount.multiply(BigDecimal.valueOf(random.nextDouble() * 0.2));
                        BigDecimal finalAmount = totalAmount.subtract(discountAmount);
                        String paymentMethod = random.nextBoolean() ? "CASH" : "CARD";
                        String paymentStatus = random.nextDouble() > 0.1 ? "PAID" : "PENDING";
                        String note = "Ghi chu don hang " + i;
                        Long createdBy = userIds.get(random.nextInt(userIds.size()));
                        
                        insertStmt.setString(1, orderCode);
                        insertStmt.setLong(2, customerId);
                        insertStmt.setString(3, orderType);
                        insertStmt.setBigDecimal(4, totalAmount);
                        insertStmt.setBigDecimal(5, discountAmount);
                        insertStmt.setBigDecimal(6, finalAmount);
                        insertStmt.setString(7, paymentMethod);
                        insertStmt.setString(8, paymentStatus);
                        insertStmt.setString(9, note);
                        insertStmt.setLong(10, createdBy);
                        insertStmt.addBatch();
                    }
                    
                    insertStmt.executeBatch();
                }
            }
        }
    }
    
    private static void checkAndCreateSessions(Connection conn) throws SQLException {
        String countQuery = "SELECT COUNT(*) FROM computer_sessions";
        try (PreparedStatement stmt = conn.prepareStatement(countQuery);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next() && rs.getInt(1) == 0) {
                // Lấy danh sách computer_id, customer_id và user_id
                List<Long> computerIds = new ArrayList<>();
                List<Long> customerIds = new ArrayList<>();
                List<Long> userIds = new ArrayList<>();
                
                String computerQuery = "SELECT id FROM computers LIMIT 10";
                try (PreparedStatement computerStmt = conn.prepareStatement(computerQuery);
                     ResultSet computerRs = computerStmt.executeQuery()) {
                    while (computerRs.next()) {
                        computerIds.add(computerRs.getLong("id"));
                    }
                }
                
                String customerQuery = "SELECT id FROM customers LIMIT 10";
                try (PreparedStatement customerStmt = conn.prepareStatement(customerQuery);
                     ResultSet customerRs = customerStmt.executeQuery()) {
                    while (customerRs.next()) {
                        customerIds.add(customerRs.getLong("id"));
                    }
                }
                
                String userQuery = "SELECT id FROM users LIMIT 10";
                try (PreparedStatement userStmt = conn.prepareStatement(userQuery);
                     ResultSet userRs = userStmt.executeQuery()) {
                    while (userRs.next()) {
                        userIds.add(userRs.getLong("id"));
                    }
                }
                
                String insertQuery = "INSERT INTO computer_sessions (session_code, computer_id, customer_id, start_time, end_time, hourly_rate, total_hours, total_amount, status, created_by) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                    
                    for (int i = 1; i <= 10; i++) {
                        String sessionCode = "SS" + String.format("%08d", i);
                        Long computerId = computerIds.get(random.nextInt(computerIds.size()));
                        Long customerId = customerIds.get(random.nextInt(customerIds.size()));
                        LocalDateTime startTime = LocalDateTime.now().minusHours(random.nextInt(48));
                        LocalDateTime endTime = startTime.plusHours(1 + random.nextInt(8));
                        BigDecimal hourlyRate = BigDecimal.valueOf(15000 + random.nextInt(10000));
                        BigDecimal totalHours = BigDecimal.valueOf(1 + random.nextInt(8));
                        BigDecimal totalAmount = hourlyRate.multiply(totalHours);
                        String status = random.nextDouble() > 0.2 ? "COMPLETED" : "ACTIVE";
                        Long createdBy = userIds.get(random.nextInt(userIds.size()));
                        
                        insertStmt.setString(1, sessionCode);
                        insertStmt.setLong(2, computerId);
                        insertStmt.setLong(3, customerId);
                        insertStmt.setTimestamp(4, java.sql.Timestamp.valueOf(startTime));
                        insertStmt.setTimestamp(5, java.sql.Timestamp.valueOf(endTime));
                        insertStmt.setBigDecimal(6, hourlyRate);
                        insertStmt.setBigDecimal(7, totalHours);
                        insertStmt.setBigDecimal(8, totalAmount);
                        insertStmt.setString(9, status);
                        insertStmt.setLong(10, createdBy);
                        insertStmt.addBatch();
                    }
                    
                    insertStmt.executeBatch();
                }
            }
        }
    }
    
    private static void checkAndCreateCashEntries(Connection conn) throws SQLException {
        String countQuery = "SELECT COUNT(*) FROM cash_entries";
        try (PreparedStatement stmt = conn.prepareStatement(countQuery);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next() && rs.getInt(1) == 0) {
                // Lấy danh sách order_id, expense_category_id và user_id
                List<Long> orderIds = new ArrayList<>();
                List<Long> expenseCategoryIds = new ArrayList<>();
                List<Long> userIds = new ArrayList<>();
                
                String orderQuery = "SELECT id FROM orders LIMIT 10";
                try (PreparedStatement orderStmt = conn.prepareStatement(orderQuery);
                     ResultSet orderRs = orderStmt.executeQuery()) {
                    while (orderRs.next()) {
                        orderIds.add(orderRs.getLong("id"));
                    }
                }
                
                String expenseQuery = "SELECT id FROM expense_categories LIMIT 10";
                try (PreparedStatement expenseStmt = conn.prepareStatement(expenseQuery);
                     ResultSet expenseRs = expenseStmt.executeQuery()) {
                    while (expenseRs.next()) {
                        expenseCategoryIds.add(expenseRs.getLong("id"));
                    }
                }
                
                String userQuery = "SELECT id FROM users LIMIT 10";
                try (PreparedStatement userStmt = conn.prepareStatement(userQuery);
                     ResultSet userRs = userStmt.executeQuery()) {
                    while (userRs.next()) {
                        userIds.add(userRs.getLong("id"));
                    }
                }
                
                String insertQuery = "INSERT INTO cash_entries (entry_type, amount, source_order_id, expense_category_id, description, created_by) VALUES (?, ?, ?, ?, ?, ?)";
                try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                    
                    for (int i = 1; i <= 10; i++) {
                        String entryType = random.nextBoolean() ? "IN" : "OUT";
                        BigDecimal amount = BigDecimal.valueOf(10000 + random.nextInt(500000));
                        Long sourceOrderId = entryType.equals("IN") ? orderIds.get(random.nextInt(orderIds.size())) : null;
                        Long expenseCategoryId = entryType.equals("OUT") ? expenseCategoryIds.get(random.nextInt(expenseCategoryIds.size())) : null;
                        String description = entryType.equals("IN") ? "Thu tu don hang" : "Chi phi " + (i % 5 + 1);
                        Long createdBy = userIds.get(random.nextInt(userIds.size()));
                        
                        insertStmt.setString(1, entryType);
                        insertStmt.setBigDecimal(2, amount);
                        insertStmt.setObject(3, sourceOrderId);
                        insertStmt.setObject(4, expenseCategoryId);
                        insertStmt.setString(5, description);
                        insertStmt.setLong(6, createdBy);
                        insertStmt.addBatch();
                    }
                    
                    insertStmt.executeBatch();
                }
            }
        }
    }
}