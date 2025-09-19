package app;

import java.sql.Connection;
import cli.SimpleCLI;
import dao.DBConnection;
import utils.DataInitializer;

/**
 * Main class - Entry point của hệ thống Quản lý quán nét
 * Khởi động CLI interface để quản lý quán nét
 */
public class Main {
    public static void main(String[] args) {
        // Kiểm tra kết nối database
        Connection conn = DBConnection.getConnection();
        if (conn != null) {
            // Test kết nối
            if (DBConnection.testConnection()) {
                // Khởi tạo dữ liệu mẫu nếu cần
                DataInitializer.initializeData();
                
                // Khởi động CLI
                SimpleCLI cli = new SimpleCLI();
                cli.start();
            }
        }
        
        // Đóng kết nối khi thoát
        DBConnection.closeConnection();
    }
}
