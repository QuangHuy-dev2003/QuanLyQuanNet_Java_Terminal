package repository;

import model.DailyClosing;
import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface cho quản lý khóa sổ ngày
 */
public interface DailyClosingRepository {
    
    /**
     * Thêm khóa sổ ngày mới
     */
    boolean addDailyClosing(DailyClosing dailyClosing);
    
    /**
     * Cập nhật khóa sổ ngày
     */
    boolean updateDailyClosing(DailyClosing dailyClosing);
    
    /**
     * Lấy khóa sổ theo ID
     */
    DailyClosing getDailyClosingById(long id);
    
    /**
     * Lấy khóa sổ theo ngày
     */
    DailyClosing getDailyClosingByDate(LocalDate date);
    
    /**
     * Lấy tất cả khóa sổ
     */
    List<DailyClosing> getAllDailyClosings();
    
    /**
     * Lấy khóa sổ theo khoảng thời gian
     */
    List<DailyClosing> getDailyClosingsByDateRange(LocalDate startDate, LocalDate endDate);
    
    /**
     * Lấy khóa sổ theo người khóa
     */
    List<DailyClosing> getDailyClosingsByUser(long userId);
    
    /**
     * Kiểm tra ngày đã khóa sổ chưa
     */
    boolean isDateClosed(LocalDate date);
    
    /**
     * Lấy khóa sổ gần nhất
     */
    DailyClosing getLatestDailyClosing();
    
    /**
     * Lấy số dư cuối ngày
     */
    double getClosingBalanceByDate(LocalDate date);
}
