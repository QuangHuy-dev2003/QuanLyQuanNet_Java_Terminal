package repository.impl;

import dao.DBConnection;
import model.CashEntry;
import repository.CashEntryRepository;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation của CashEntryRepository
 */
public class CashEntryRepositoryImpl implements CashEntryRepository {
    
    @Override
    public boolean addCashEntry(CashEntry cashEntry) {
        String sql = "INSERT INTO cash_entries (entry_type, amount, source_order_id, expense_category_id, description, created_by, created_at) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, cashEntry.getEntryType());
            stmt.setBigDecimal(2, cashEntry.getAmount());
            stmt.setObject(3, cashEntry.getSourceOrderId(), Types.BIGINT);
            stmt.setObject(4, cashEntry.getExpenseCategoryId(), Types.INTEGER);
            stmt.setString(5, cashEntry.getDescription());
            stmt.setLong(6, cashEntry.getCreatedBy());
            stmt.setTimestamp(7, Timestamp.valueOf(cashEntry.getCreatedAt()));
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        cashEntry.setId(generatedKeys.getLong(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm giao dịch thu chi: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean updateCashEntry(CashEntry cashEntry) {
        String sql = "UPDATE cash_entries SET entry_type = ?, amount = ?, source_order_id = ?, expense_category_id = ?, description = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cashEntry.getEntryType());
            stmt.setBigDecimal(2, cashEntry.getAmount());
            stmt.setObject(3, cashEntry.getSourceOrderId(), Types.BIGINT);
            stmt.setObject(4, cashEntry.getExpenseCategoryId(), Types.INTEGER);
            stmt.setString(5, cashEntry.getDescription());
            stmt.setLong(6, cashEntry.getId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật giao dịch thu chi: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean deleteCashEntry(long id) {
        String sql = "DELETE FROM cash_entries WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa giao dịch thu chi: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public CashEntry getCashEntryById(long id) {
        String sql = "SELECT * FROM cash_entries WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCashEntry(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy giao dịch thu chi: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<CashEntry> getAllCashEntries() {
        String sql = "SELECT * FROM cash_entries ORDER BY created_at DESC";
        List<CashEntry> entries = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                entries.add(mapResultSetToCashEntry(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách giao dịch thu chi: " + e.getMessage());
        }
        return entries;
    }
    
    @Override
    public List<CashEntry> getCashEntriesByType(String entryType) {
        String sql = "SELECT * FROM cash_entries WHERE entry_type = ? ORDER BY created_at DESC";
        List<CashEntry> entries = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, entryType);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    entries.add(mapResultSetToCashEntry(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy giao dịch theo loại: " + e.getMessage());
        }
        return entries;
    }
    
    @Override
    public List<CashEntry> getCashEntriesByDate(LocalDate date) {
        String sql = "SELECT * FROM cash_entries WHERE DATE(created_at) = ? ORDER BY created_at DESC";
        List<CashEntry> entries = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(date));
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    entries.add(mapResultSetToCashEntry(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy giao dịch theo ngày: " + e.getMessage());
        }
        return entries;
    }
    
    @Override
    public List<CashEntry> getCashEntriesByDateRange(LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT * FROM cash_entries WHERE DATE(created_at) BETWEEN ? AND ? ORDER BY created_at DESC";
        List<CashEntry> entries = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(startDate));
            stmt.setDate(2, Date.valueOf(endDate));
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    entries.add(mapResultSetToCashEntry(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy giao dịch theo khoảng thời gian: " + e.getMessage());
        }
        return entries;
    }
    
    @Override
    public List<CashEntry> getCashEntriesByExpenseCategory(int categoryId) {
        String sql = "SELECT * FROM cash_entries WHERE expense_category_id = ? ORDER BY created_at DESC";
        List<CashEntry> entries = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, categoryId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    entries.add(mapResultSetToCashEntry(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy giao dịch theo danh mục: " + e.getMessage());
        }
        return entries;
    }
    
    @Override
    public List<CashEntry> getCashEntriesByOrder(long orderId) {
        String sql = "SELECT * FROM cash_entries WHERE source_order_id = ? ORDER BY created_at DESC";
        List<CashEntry> entries = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, orderId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    entries.add(mapResultSetToCashEntry(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy giao dịch theo hóa đơn: " + e.getMessage());
        }
        return entries;
    }
    
    @Override
    public List<CashEntry> getCashEntriesByUser(long userId) {
        String sql = "SELECT * FROM cash_entries WHERE created_by = ? ORDER BY created_at DESC";
        List<CashEntry> entries = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    entries.add(mapResultSetToCashEntry(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy giao dịch theo người dùng: " + e.getMessage());
        }
        return entries;
    }
    
    @Override
    public double getTotalIncomeByDate(LocalDate date) {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM cash_entries WHERE entry_type = 'IN' AND DATE(created_at) = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(date));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tính tổng thu: " + e.getMessage());
        }
        return 0.0;
    }
    
    @Override
    public double getTotalExpenseByDate(LocalDate date) {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM cash_entries WHERE entry_type = 'OUT' AND DATE(created_at) = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(date));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tính tổng chi: " + e.getMessage());
        }
        return 0.0;
    }
    
    @Override
    public double getTotalIncomeByDateRange(LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM cash_entries WHERE entry_type = 'IN' AND DATE(created_at) BETWEEN ? AND ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(startDate));
            stmt.setDate(2, Date.valueOf(endDate));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tính tổng thu theo khoảng thời gian: " + e.getMessage());
        }
        return 0.0;
    }
    
    @Override
    public double getTotalExpenseByDateRange(LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM cash_entries WHERE entry_type = 'OUT' AND DATE(created_at) BETWEEN ? AND ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(startDate));
            stmt.setDate(2, Date.valueOf(endDate));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tính tổng chi theo khoảng thời gian: " + e.getMessage());
        }
        return 0.0;
    }
    
    @Override
    public double getCurrentBalance() {
        String sql = "SELECT COALESCE(SUM(CASE WHEN entry_type = 'IN' THEN amount ELSE -amount END), 0) FROM cash_entries";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tính số dư hiện tại: " + e.getMessage());
        }
        return 0.0;
    }
    
    @Override
    public double getBalanceAtDate(LocalDate date) {
        String sql = "SELECT COALESCE(SUM(CASE WHEN entry_type = 'IN' THEN amount ELSE -amount END), 0) FROM cash_entries WHERE DATE(created_at) <= ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(date));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tính số dư tại ngày: " + e.getMessage());
        }
        return 0.0;
    }
    
    /**
     * Map ResultSet thành CashEntry object
     */
    private CashEntry mapResultSetToCashEntry(ResultSet rs) throws SQLException {
        CashEntry entry = new CashEntry();
        entry.setId(rs.getLong("id"));
        entry.setEntryType(rs.getString("entry_type"));
        entry.setAmount(rs.getBigDecimal("amount"));
        
        Long sourceOrderId = rs.getLong("source_order_id");
        if (rs.wasNull()) {
            entry.setSourceOrderId(null);
        } else {
            entry.setSourceOrderId(sourceOrderId);
        }
        
        Integer expenseCategoryId = rs.getInt("expense_category_id");
        if (rs.wasNull()) {
            entry.setExpenseCategoryId(null);
        } else {
            entry.setExpenseCategoryId(expenseCategoryId);
        }
        
        entry.setDescription(rs.getString("description"));
        entry.setCreatedBy(rs.getLong("created_by"));
        entry.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        
        return entry;
    }
}
