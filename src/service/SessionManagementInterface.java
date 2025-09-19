package service;

import model.ComputerSession;
import model.SessionStatus;
import model.dto.SessionStatistics;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Interface quản lý phiên sử dụng máy tính
 */
public interface SessionManagementInterface {
    
    /**
     * Bắt đầu phiên sử dụng mới
     */
    boolean startSession(String sessionCode, long computerId, Long customerId, BigDecimal hourlyRate, long createdBy);
    
    /**
     * Kết thúc phiên sử dụng
     */
    boolean endSession(long sessionId);
    
    /**
     * Kết thúc phiên sử dụng theo mã phiên
     */
    boolean endSessionByCode(String sessionCode);
    
    /**
     * Hủy phiên sử dụng
     */
    boolean cancelSession(long sessionId);
    
    /**
     * Cập nhật thông tin phiên sử dụng
     */
    boolean updateSession(ComputerSession session);
    
    /**
     * Xóa phiên sử dụng
     */
    boolean deleteSession(long sessionId);
    
    /**
     * Tìm phiên sử dụng theo ID
     */
    ComputerSession findSessionById(long sessionId);
    
    /**
     * Tìm phiên sử dụng theo mã phiên
     */
    ComputerSession findSessionByCode(String sessionCode);
    
    /**
     * Lấy tất cả phiên sử dụng
     */
    List<ComputerSession> getAllSessions();
    
    /**
     * Lấy phiên sử dụng theo máy tính
     */
    List<ComputerSession> getSessionsByComputer(long computerId);
    
    /**
     * Lấy phiên sử dụng theo khách hàng
     */
    List<ComputerSession> getSessionsByCustomer(long customerId);
    
    /**
     * Lấy phiên sử dụng theo trạng thái
     */
    List<ComputerSession> getSessionsByStatus(SessionStatus status);
    
    /**
     * Lấy phiên sử dụng đang hoạt động của máy tính
     */
    ComputerSession getActiveSessionByComputer(long computerId);
    
    /**
     * Lấy phiên sử dụng trong khoảng thời gian
     */
    List<ComputerSession> getSessionsByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Kiểm tra máy tính có phiên sử dụng đang hoạt động không
     */
    boolean isComputerInUse(long computerId);
    
    /**
     * Tính toán thời gian sử dụng và số tiền
     */
    boolean calculateSessionCost(long sessionId);
    
    /**
     * Lấy thống kê phiên sử dụng
     */
    SessionStatistics getSessionStatistics();
    
    /**
     * Lấy phiên sử dụng gần nhất của máy tính
     */
    ComputerSession getLatestSessionByComputer(long computerId);
    
    /**
     * Lấy phiên sử dụng gần nhất của khách hàng
     */
    ComputerSession getLatestSessionByCustomer(long customerId);
    
    /**
     * Kiểm tra mã phiên sử dụng có tồn tại không
     */
    boolean isSessionCodeExists(String sessionCode);
    
    /**
     * Tạo mã phiên sử dụng mới
     */
    String generateSessionCode();
}
