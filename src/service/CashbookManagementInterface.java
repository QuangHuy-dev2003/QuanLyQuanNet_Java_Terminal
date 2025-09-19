package service;

import model.CashEntry;
import model.ExpenseCategory;
import model.DailyClosing;
import model.dto.DailySummary;
import model.dto.PeriodSummary;
import java.time.LocalDate;
import java.util.List;

/**
 * Interface quản lý thu chi
 */
public interface CashbookManagementInterface {
    
    // ============================================
    // QUẢN LÝ GIAO DỊCH THU CHI
    // ============================================
    
    /**
     * Ghi thu từ hóa đơn
     */
    boolean recordIncomeFromOrder(long orderId, long userId);
    
    /**
     * Ghi thu thủ công
     */
    boolean recordIncome(double amount, String description, long userId);
    
    /**
     * Ghi chi theo danh mục
     */
    boolean recordExpense(int categoryId, double amount, String description, long userId);
    
    /**
     * Cập nhật giao dịch thu chi
     */
    boolean updateCashEntry(CashEntry cashEntry);
    
    /**
     * Xóa giao dịch thu chi
     */
    boolean deleteCashEntry(long entryId);
    
    /**
     * Lấy giao dịch theo ID
     */
    CashEntry getCashEntryById(long entryId);
    
    /**
     * Lấy danh sách giao dịch theo ngày
     */
    List<CashEntry> getCashEntriesByDate(LocalDate date);
    
    /**
     * Lấy danh sách giao dịch theo khoảng thời gian
     */
    List<CashEntry> getCashEntriesByDateRange(LocalDate startDate, LocalDate endDate);
    
    /**
     * Lấy danh sách giao dịch theo loại (IN/OUT)
     */
    List<CashEntry> getCashEntriesByType(String entryType);
    
    // ============================================
    // QUẢN LÝ DANH MỤC CHI PHÍ
    // ============================================
    
    /**
     * Thêm danh mục chi phí mới
     */
    boolean addExpenseCategory(ExpenseCategory category);
    
    /**
     * Cập nhật danh mục chi phí
     */
    boolean updateExpenseCategory(ExpenseCategory category);
    
    /**
     * Xóa danh mục chi phí
     */
    boolean deleteExpenseCategory(int categoryId);
    
    /**
     * Lấy danh mục theo ID
     */
    ExpenseCategory getExpenseCategoryById(int categoryId);
    
    /**
     * Lấy tất cả danh mục chi phí
     */
    List<ExpenseCategory> getAllExpenseCategories();
    
    /**
     * Lấy danh mục chi phí đang hoạt động
     */
    List<ExpenseCategory> getActiveExpenseCategories();
    
    // ============================================
    // QUẢN LÝ KHÓA SỔ NGÀY
    // ============================================
    
    /**
     * Khóa sổ ngày
     */
    boolean closeDay(LocalDate date, long userId);
    
    /**
     * Kiểm tra ngày đã khóa sổ chưa
     */
    boolean isDateClosed(LocalDate date);
    
    /**
     * Lấy khóa sổ theo ngày
     */
    DailyClosing getDailyClosingByDate(LocalDate date);
    
    /**
     * Lấy khóa sổ gần nhất
     */
    DailyClosing getLatestDailyClosing();
    
    /**
     * Lấy danh sách khóa sổ theo khoảng thời gian
     */
    List<DailyClosing> getDailyClosingsByDateRange(LocalDate startDate, LocalDate endDate);
    
    // ============================================
    // THỐNG KÊ VÀ BÁO CÁO
    // ============================================
    
    /**
     * Tính tổng thu theo ngày
     */
    double getTotalIncomeByDate(LocalDate date);
    
    /**
     * Tính tổng chi theo ngày
     */
    double getTotalExpenseByDate(LocalDate date);
    
    /**
     * Tính tổng thu theo khoảng thời gian
     */
    double getTotalIncomeByDateRange(LocalDate startDate, LocalDate endDate);
    
    /**
     * Tính tổng chi theo khoảng thời gian
     */
    double getTotalExpenseByDateRange(LocalDate startDate, LocalDate endDate);
    
    /**
     * Lấy số dư hiện tại
     */
    double getCurrentBalance();
    
    /**
     * Lấy số dư tại ngày cụ thể
     */
    double getBalanceAtDate(LocalDate date);
    
    /**
     * Tính số dư mở đầu ngày
     */
    double getOpeningBalanceForDate(LocalDate date);
    
    /**
     * Lấy báo cáo tổng hợp ngày
     */
    DailySummary getDailySummary(LocalDate date);
    
    /**
     * Lấy báo cáo tổng hợp khoảng thời gian
     */
    PeriodSummary getPeriodSummary(LocalDate startDate, LocalDate endDate);
}
