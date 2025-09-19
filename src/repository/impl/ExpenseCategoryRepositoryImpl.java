package repository.impl;

import dao.DBConnection;
import model.ExpenseCategory;
import repository.ExpenseCategoryRepository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation của ExpenseCategoryRepository
 */
public class ExpenseCategoryRepositoryImpl implements ExpenseCategoryRepository {
    
    @Override
    public boolean addExpenseCategory(ExpenseCategory category) {
        String sql = "INSERT INTO expense_categories (name, description, is_active, created_at) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, category.getName());
            stmt.setString(2, category.getDescription());
            stmt.setBoolean(3, category.isActive());
            stmt.setTimestamp(4, Timestamp.valueOf(category.getCreatedAt()));
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        category.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm danh mục chi phí: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean updateExpenseCategory(ExpenseCategory category) {
        String sql = "UPDATE expense_categories SET name = ?, description = ?, is_active = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, category.getName());
            stmt.setString(2, category.getDescription());
            stmt.setBoolean(3, category.isActive());
            stmt.setInt(4, category.getId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật danh mục chi phí: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean deleteExpenseCategory(int id) {
        String sql = "UPDATE expense_categories SET is_active = FALSE WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa danh mục chi phí: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public ExpenseCategory getExpenseCategoryById(int id) {
        String sql = "SELECT * FROM expense_categories WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToExpenseCategory(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh mục chi phí: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<ExpenseCategory> getAllExpenseCategories() {
        String sql = "SELECT * FROM expense_categories ORDER BY name";
        List<ExpenseCategory> categories = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                categories.add(mapResultSetToExpenseCategory(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách danh mục chi phí: " + e.getMessage());
        }
        return categories;
    }
    
    @Override
    public List<ExpenseCategory> getActiveExpenseCategories() {
        String sql = "SELECT * FROM expense_categories WHERE is_active = TRUE ORDER BY name";
        List<ExpenseCategory> categories = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                categories.add(mapResultSetToExpenseCategory(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh mục chi phí đang hoạt động: " + e.getMessage());
        }
        return categories;
    }
    
    @Override
    public ExpenseCategory getExpenseCategoryByName(String name) {
        String sql = "SELECT * FROM expense_categories WHERE name = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToExpenseCategory(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh mục theo tên: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public boolean existsExpenseCategory(int id) {
        String sql = "SELECT COUNT(*) FROM expense_categories WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi kiểm tra danh mục chi phí: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean existsExpenseCategoryByName(String name) {
        String sql = "SELECT COUNT(*) FROM expense_categories WHERE name = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi kiểm tra tên danh mục chi phí: " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Map ResultSet thành ExpenseCategory object
     */
    private ExpenseCategory mapResultSetToExpenseCategory(ResultSet rs) throws SQLException {
        ExpenseCategory category = new ExpenseCategory();
        category.setId(rs.getInt("id"));
        category.setName(rs.getString("name"));
        category.setDescription(rs.getString("description"));
        category.setActive(rs.getBoolean("is_active"));
        category.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        
        return category;
    }
}
