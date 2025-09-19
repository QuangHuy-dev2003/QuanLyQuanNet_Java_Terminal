package repository.impl;

import dao.DBConnection;
import model.DailyClosing;
import repository.DailyClosingRepository;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation của DailyClosingRepository
 */
public class DailyClosingRepositoryImpl implements DailyClosingRepository {
    
    @Override
    public boolean addDailyClosing(DailyClosing dailyClosing) {
        String sql = "INSERT INTO daily_closings (close_date, opening_balance, total_revenue, total_expense, closing_balance, total_orders, total_sessions, closed_by, closed_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setDate(1, Date.valueOf(dailyClosing.getCloseDate()));
            stmt.setBigDecimal(2, dailyClosing.getOpeningBalance());
            stmt.setBigDecimal(3, dailyClosing.getTotalRevenue());
            stmt.setBigDecimal(4, dailyClosing.getTotalExpense());
            stmt.setBigDecimal(5, dailyClosing.getClosingBalance());
            stmt.setInt(6, dailyClosing.getTotalOrders());
            stmt.setInt(7, dailyClosing.getTotalSessions());
            stmt.setLong(8, dailyClosing.getClosedBy());
            stmt.setTimestamp(9, Timestamp.valueOf(dailyClosing.getClosedAt()));
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        dailyClosing.setId(generatedKeys.getLong(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm khóa sổ ngày: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean updateDailyClosing(DailyClosing dailyClosing) {
        String sql = "UPDATE daily_closings SET opening_balance = ?, total_revenue = ?, total_expense = ?, closing_balance = ?, total_orders = ?, total_sessions = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBigDecimal(1, dailyClosing.getOpeningBalance());
            stmt.setBigDecimal(2, dailyClosing.getTotalRevenue());
            stmt.setBigDecimal(3, dailyClosing.getTotalExpense());
            stmt.setBigDecimal(4, dailyClosing.getClosingBalance());
            stmt.setInt(5, dailyClosing.getTotalOrders());
            stmt.setInt(6, dailyClosing.getTotalSessions());
            stmt.setLong(7, dailyClosing.getId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật khóa sổ ngày: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public DailyClosing getDailyClosingById(long id) {
        String sql = "SELECT * FROM daily_closings WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToDailyClosing(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khóa sổ ngày: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public DailyClosing getDailyClosingByDate(LocalDate date) {
        String sql = "SELECT * FROM daily_closings WHERE close_date = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(date));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToDailyClosing(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khóa sổ theo ngày: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<DailyClosing> getAllDailyClosings() {
        String sql = "SELECT * FROM daily_closings ORDER BY close_date DESC";
        List<DailyClosing> closings = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                closings.add(mapResultSetToDailyClosing(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách khóa sổ: " + e.getMessage());
        }
        return closings;
    }
    
    @Override
    public List<DailyClosing> getDailyClosingsByDateRange(LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT * FROM daily_closings WHERE close_date BETWEEN ? AND ? ORDER BY close_date DESC";
        List<DailyClosing> closings = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(startDate));
            stmt.setDate(2, Date.valueOf(endDate));
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    closings.add(mapResultSetToDailyClosing(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khóa sổ theo khoảng thời gian: " + e.getMessage());
        }
        return closings;
    }
    
    @Override
    public List<DailyClosing> getDailyClosingsByUser(long userId) {
        String sql = "SELECT * FROM daily_closings WHERE closed_by = ? ORDER BY close_date DESC";
        List<DailyClosing> closings = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    closings.add(mapResultSetToDailyClosing(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khóa sổ theo người dùng: " + e.getMessage());
        }
        return closings;
    }
    
    @Override
    public boolean isDateClosed(LocalDate date) {
        String sql = "SELECT COUNT(*) FROM daily_closings WHERE close_date = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(date));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi kiểm tra ngày đã khóa sổ: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public DailyClosing getLatestDailyClosing() {
        String sql = "SELECT * FROM daily_closings ORDER BY close_date DESC LIMIT 1";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                return mapResultSetToDailyClosing(rs);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy khóa sổ gần nhất: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public double getClosingBalanceByDate(LocalDate date) {
        String sql = "SELECT closing_balance FROM daily_closings WHERE close_date = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(date));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("closing_balance");
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy số dư cuối ngày: " + e.getMessage());
        }
        return 0.0;
    }
    
    /**
     * Map ResultSet thành DailyClosing object
     */
    private DailyClosing mapResultSetToDailyClosing(ResultSet rs) throws SQLException {
        DailyClosing closing = new DailyClosing();
        closing.setId(rs.getLong("id"));
        closing.setCloseDate(rs.getDate("close_date").toLocalDate());
        closing.setOpeningBalance(rs.getBigDecimal("opening_balance"));
        closing.setTotalRevenue(rs.getBigDecimal("total_revenue"));
        closing.setTotalExpense(rs.getBigDecimal("total_expense"));
        closing.setClosingBalance(rs.getBigDecimal("closing_balance"));
        closing.setTotalOrders(rs.getInt("total_orders"));
        closing.setTotalSessions(rs.getInt("total_sessions"));
        closing.setClosedBy(rs.getLong("closed_by"));
        closing.setClosedAt(rs.getTimestamp("closed_at").toLocalDateTime());
        
        return closing;
    }
}
