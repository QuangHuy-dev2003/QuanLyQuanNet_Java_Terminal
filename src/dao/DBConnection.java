package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Lớp quản lý kết nối cơ sở dữ liệu MySQL cho hệ thống Quản lý quán nét
 * Sử dụng JDBC trực tiếp để kết nối MySQL
 */
public class DBConnection {
    // Thông tin kết nối database
    private static final String DB_URL = "jdbc:mysql://localhost:3306/quanlyquannet";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "123456";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    
    // Connection pool đơn giản
    private static Connection connection = null;
    
    /**
     * Tạo (hoặc tái sử dụng) kết nối đến MySQL
     * 
     * @return Connection nếu thành công, null nếu lỗi
     */
    public static Connection getConnection() {
        try {
            // Kiểm tra kết nối hiện tại
            if (connection != null && !connection.isClosed()) {
                return connection;
            }
            
            // Load MySQL JDBC Driver
            Class.forName(DB_DRIVER);
            
            // Tạo kết nối mới
            connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
            
        } catch (ClassNotFoundException e) {
            // Silent fail
        } catch (SQLException e) {
            // Silent fail
        } catch (Exception e) {
            // Silent fail
        }
        
        return connection;
    }
    
    /**
     * Kiểm tra kết nối database có hoạt động không
     * 
     * @return true nếu kết nối OK, false nếu lỗi
     */
    public static boolean testConnection() {
        Connection conn = getConnection();
        if (conn != null) {
            try {
                // Test query đơn giản
                conn.createStatement().executeQuery("SELECT 1");
                return true;
            } catch (SQLException e) {
                return false;
            }
        }
        return false;
    }
    
    /**
     * Đóng kết nối database nếu đang mở
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            // Silent fail
        }
    }
    
    /**
     * Lấy thông tin kết nối hiện tại
     * 
     * @return String thông tin kết nối
     */
    public static String getConnectionInfo() {
        if (connection != null) {
            try {
                return String.format("Database: %s | URL: %s | Status: %s", 
                    connection.getCatalog(), 
                    connection.getMetaData().getURL(),
                    connection.isClosed() ? "Closed" : "Open"
                );
            } catch (SQLException e) {
                return "Không thể lấy thông tin kết nối: " + e.getMessage();
            }
        }
        return "Chưa có kết nối database";
    }
    
    /**
     * Tạo database nếu chưa tồn tại
     * 
     * @return true nếu tạo thành công hoặc đã tồn tại
     */
    public static boolean createDatabaseIfNotExists() {
        try {
            // Kết nối không chỉ định database
            String createDbUrl = "jdbc:mysql://localhost:3306/";
            Connection tempConn = DriverManager.getConnection(createDbUrl, DB_USERNAME, DB_PASSWORD);
            
            // Tạo database nếu chưa có
            String createDbSQL = "CREATE DATABASE IF NOT EXISTS quanlyquannet CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
            tempConn.createStatement().executeUpdate(createDbSQL);
            
            tempConn.close();
            return true;
            
        } catch (SQLException e) {
            return false;
        }
    }
}
