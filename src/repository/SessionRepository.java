package repository;

import model.ComputerSession;
import model.SessionStatus;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Interface quản lý dữ liệu phiên sử dụng máy tính
 */
public interface SessionRepository {
    
    /**
     * Thêm phiên sử dụng mới
     */
    boolean addSession(ComputerSession session);
    
    /**
     * Cập nhật thông tin phiên sử dụng
     */
    boolean updateSession(ComputerSession session);
    
    /**
     * Xóa phiên sử dụng theo ID
     */
    boolean deleteSession(long sessionId);
    
    /**
     * Tìm phiên sử dụng theo ID
     */
    ComputerSession findById(long sessionId);
    
    /**
     * Tìm phiên sử dụng theo mã phiên
     */
    ComputerSession findBySessionCode(String sessionCode);
    
    /**
     * Lấy tất cả phiên sử dụng
     */
    List<ComputerSession> findAll();
    
    /**
     * Lấy phiên sử dụng theo máy tính
     */
    List<ComputerSession> findByComputerId(long computerId);
    
    /**
     * Lấy phiên sử dụng theo khách hàng
     */
    List<ComputerSession> findByCustomerId(long customerId);
    
    /**
     * Lấy phiên sử dụng theo trạng thái
     */
    List<ComputerSession> findByStatus(SessionStatus status);
    
    /**
     * Lấy phiên sử dụng đang hoạt động của máy tính
     */
    ComputerSession findActiveSessionByComputerId(long computerId);
    
    /**
     * Lấy phiên sử dụng trong khoảng thời gian
     */
    List<ComputerSession> findByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Đếm số phiên sử dụng theo trạng thái
     */
    long countByStatus(SessionStatus status);
    
    /**
     * Đếm số phiên sử dụng theo máy tính
     */
    long countByComputerId(long computerId);
    
    /**
     * Đếm số phiên sử dụng theo khách hàng
     */
    long countByCustomerId(long customerId);
    
    /**
     * Kiểm tra máy tính có phiên sử dụng đang hoạt động không
     */
    boolean hasActiveSession(long computerId);
    
    /**
     * Lấy phiên sử dụng gần nhất của máy tính
     */
    ComputerSession findLatestSessionByComputerId(long computerId);
    
    /**
     * Lấy phiên sử dụng gần nhất của khách hàng
     */
    ComputerSession findLatestSessionByCustomerId(long customerId);
}
