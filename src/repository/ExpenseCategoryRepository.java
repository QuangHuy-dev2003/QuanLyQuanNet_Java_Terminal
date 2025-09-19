package repository;

import model.ExpenseCategory;
import java.util.List;

/**
 * Repository interface cho quản lý danh mục chi phí
 */
public interface ExpenseCategoryRepository {
    
    /**
     * Thêm danh mục chi phí mới
     */
    boolean addExpenseCategory(ExpenseCategory category);
    
    /**
     * Cập nhật danh mục chi phí
     */
    boolean updateExpenseCategory(ExpenseCategory category);
    
    /**
     * Xóa danh mục chi phí (soft delete)
     */
    boolean deleteExpenseCategory(int id);
    
    /**
     * Lấy danh mục theo ID
     */
    ExpenseCategory getExpenseCategoryById(int id);
    
    /**
     * Lấy tất cả danh mục chi phí
     */
    List<ExpenseCategory> getAllExpenseCategories();
    
    /**
     * Lấy danh mục chi phí đang hoạt động
     */
    List<ExpenseCategory> getActiveExpenseCategories();
    
    /**
     * Lấy danh mục theo tên
     */
    ExpenseCategory getExpenseCategoryByName(String name);
    
    /**
     * Kiểm tra danh mục có tồn tại không
     */
    boolean existsExpenseCategory(int id);
    
    /**
     * Kiểm tra tên danh mục có trùng không
     */
    boolean existsExpenseCategoryByName(String name);
}
