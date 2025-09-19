package repository;

import model.CashEntry;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface cho quản lý giao dịch thu chi
 */
public interface CashEntryRepository {
    
    /**
     * Thêm giao dịch thu chi mới
     */
    boolean addCashEntry(CashEntry cashEntry);
    
    /**
     * Cập nhật giao dịch thu chi
     */
    boolean updateCashEntry(CashEntry cashEntry);
    
    /**
     * Xóa giao dịch thu chi
     */
    boolean deleteCashEntry(long id);
    
    /**
     * Lấy giao dịch theo ID
     */
    CashEntry getCashEntryById(long id);
    
    /**
     * Lấy tất cả giao dịch thu chi
     */
    List<CashEntry> getAllCashEntries();
    
    /**
     * Lấy giao dịch theo loại (IN/OUT)
     */
    List<CashEntry> getCashEntriesByType(String entryType);
    
    /**
     * Lấy giao dịch theo ngày
     */
    List<CashEntry> getCashEntriesByDate(LocalDate date);
    
    /**
     * Lấy giao dịch theo khoảng thời gian
     */
    List<CashEntry> getCashEntriesByDateRange(LocalDate startDate, LocalDate endDate);
    
    /**
     * Lấy giao dịch theo danh mục chi phí
     */
    List<CashEntry> getCashEntriesByExpenseCategory(int categoryId);
    
    /**
     * Lấy giao dịch theo hóa đơn
     */
    List<CashEntry> getCashEntriesByOrder(long orderId);
    
    /**
     * Lấy giao dịch theo người tạo
     */
    List<CashEntry> getCashEntriesByUser(long userId);
    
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
     * Lấy số dư tại thời điểm cụ thể
     */
    double getBalanceAtDate(LocalDate date);
}
