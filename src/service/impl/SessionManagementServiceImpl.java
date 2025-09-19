package service.impl;

import model.ComputerSession;
import model.SessionStatus;
import model.dto.SessionStatistics;
import repository.SessionRepository;
import repository.impl.SessionRepositoryImpl;
import service.SessionManagementInterface;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Random;

/**
 * Implementation của SessionManagementInterface
 */
public class SessionManagementServiceImpl implements SessionManagementInterface {
    
    private SessionRepository sessionRepository;
    
    public SessionManagementServiceImpl() {
        this.sessionRepository = new SessionRepositoryImpl();
    }
    
    @Override
    public boolean startSession(String sessionCode, long computerId, Long customerId, BigDecimal hourlyRate, long createdBy) {
        try {
            // Kiểm tra máy tính có đang được sử dụng không
            if (isComputerInUse(computerId)) {
                System.err.println("Máy tính đang được sử dụng!");
                return false;
            }
            
            // Tạo phiên sử dụng mới
            ComputerSession session = new ComputerSession(sessionCode, computerId, customerId, hourlyRate, createdBy);
            
            // Lưu vào database
            if (sessionRepository.addSession(session)) {
                return true;
            }
            
        } catch (Exception e) {
            System.err.println("Lỗi khi bắt đầu phiên sử dụng: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean endSession(long sessionId) {
        try {
            ComputerSession session = sessionRepository.findById(sessionId);
            if (session == null) {
                System.err.println("Không tìm thấy phiên sử dụng!");
                return false;
            }
            
            if (session.getStatus() != SessionStatus.ACTIVE) {
                System.err.println("Phiên sử dụng không đang hoạt động!");
                return false;
            }
            
            // Cập nhật thời gian kết thúc
            session.setEndTime(LocalDateTime.now());
            session.setStatus(SessionStatus.COMPLETED);
            
            // Tính toán chi phí
            calculateSessionCost(sessionId);
            
            // Cập nhật vào database
            return sessionRepository.updateSession(session);
            
        } catch (Exception e) {
            System.err.println("Lỗi khi kết thúc phiên sử dụng: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean endSessionByCode(String sessionCode) {
        ComputerSession session = sessionRepository.findBySessionCode(sessionCode);
        if (session != null) {
            return endSession(session.getId());
        }
        return false;
    }
    
    @Override
    public boolean cancelSession(long sessionId) {
        try {
            ComputerSession session = sessionRepository.findById(sessionId);
            if (session == null) {
                System.err.println("Không tìm thấy phiên sử dụng!");
                return false;
            }
            
            if (session.getStatus() != SessionStatus.ACTIVE) {
                System.err.println("Phiên sử dụng không đang hoạt động!");
                return false;
            }
            
            // Cập nhật trạng thái
            session.setStatus(SessionStatus.CANCELLED);
            session.setEndTime(LocalDateTime.now());
            
            // Cập nhật vào database
            return sessionRepository.updateSession(session);
            
        } catch (Exception e) {
            System.err.println("Lỗi khi hủy phiên sử dụng: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean updateSession(ComputerSession session) {
        try {
            return sessionRepository.updateSession(session);
        } catch (Exception e) {
            System.err.println("Lỗi khi cập nhật phiên sử dụng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean deleteSession(long sessionId) {
        try {
            return sessionRepository.deleteSession(sessionId);
        } catch (Exception e) {
            System.err.println("Lỗi khi xóa phiên sử dụng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public ComputerSession findSessionById(long sessionId) {
        try {
            return sessionRepository.findById(sessionId);
        } catch (Exception e) {
            System.err.println("Lỗi khi tìm phiên sử dụng: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public ComputerSession findSessionByCode(String sessionCode) {
        try {
            return sessionRepository.findBySessionCode(sessionCode);
        } catch (Exception e) {
            System.err.println("Lỗi khi tìm phiên sử dụng theo mã: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<ComputerSession> getAllSessions() {
        try {
            return sessionRepository.findAll();
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy danh sách phiên sử dụng: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<ComputerSession> getSessionsByComputer(long computerId) {
        try {
            return sessionRepository.findByComputerId(computerId);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy phiên sử dụng theo máy tính: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<ComputerSession> getSessionsByCustomer(long customerId) {
        try {
            return sessionRepository.findByCustomerId(customerId);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy phiên sử dụng theo khách hàng: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<ComputerSession> getSessionsByStatus(SessionStatus status) {
        try {
            return sessionRepository.findByStatus(status);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy phiên sử dụng theo trạng thái: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public ComputerSession getActiveSessionByComputer(long computerId) {
        try {
            return sessionRepository.findActiveSessionByComputerId(computerId);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy phiên sử dụng đang hoạt động: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<ComputerSession> getSessionsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        try {
            return sessionRepository.findByDateRange(startDate, endDate);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy phiên sử dụng theo khoảng thời gian: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public boolean isComputerInUse(long computerId) {
        try {
            return sessionRepository.hasActiveSession(computerId);
        } catch (Exception e) {
            System.err.println("Lỗi khi kiểm tra trạng thái máy tính: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean calculateSessionCost(long sessionId) {
        try {
            ComputerSession session = sessionRepository.findById(sessionId);
            if (session == null) {
                return false;
            }
            
            if (session.getEndTime() == null) {
                // Nếu chưa kết thúc, tính theo thời gian hiện tại
                LocalDateTime endTime = LocalDateTime.now();
                session.setEndTime(endTime);
            }
            
            // Tính số giờ sử dụng
            long minutes = ChronoUnit.MINUTES.between(session.getStartTime(), session.getEndTime());
            BigDecimal hours = BigDecimal.valueOf(minutes).divide(BigDecimal.valueOf(60), 2, BigDecimal.ROUND_HALF_UP);
            session.setTotalHours(hours);
            
            // Tính tổng tiền
            BigDecimal totalAmount = hours.multiply(session.getHourlyRate());
            session.setTotalAmount(totalAmount);
            
            // Cập nhật vào database
            return sessionRepository.updateSession(session);
            
        } catch (Exception e) {
            System.err.println("Lỗi khi tính toán chi phí phiên sử dụng: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public SessionStatistics getSessionStatistics() {
        try {
            SessionStatistics stats = new SessionStatistics();
            
            List<ComputerSession> allSessions = sessionRepository.findAll();
            stats.setTotalSessions(allSessions.size());
            stats.setActiveSessions((int) sessionRepository.countByStatus(SessionStatus.ACTIVE));
            stats.setCompletedSessions((int) sessionRepository.countByStatus(SessionStatus.COMPLETED));
            stats.setCancelledSessions((int) sessionRepository.countByStatus(SessionStatus.CANCELLED));
            
            // Tính tổng doanh thu
            BigDecimal totalRevenue = BigDecimal.ZERO;
            BigDecimal totalHours = BigDecimal.ZERO;
            
            for (ComputerSession session : allSessions) {
                if (session.getTotalAmount() != null) {
                    totalRevenue = totalRevenue.add(session.getTotalAmount());
                }
                if (session.getTotalHours() != null) {
                    totalHours = totalHours.add(session.getTotalHours());
                }
            }
            
            stats.setTotalRevenue(totalRevenue);
            stats.setTotalHours(totalHours);
            
            // Tính thời gian trung bình
            if (stats.getTotalSessions() > 0) {
                BigDecimal averageDuration = totalHours.divide(BigDecimal.valueOf(stats.getTotalSessions()), 2, BigDecimal.ROUND_HALF_UP);
                stats.setAverageSessionDuration(averageDuration);
            } else {
                stats.setAverageSessionDuration(BigDecimal.ZERO);
            }
            
            return stats;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy thống kê phiên sử dụng: " + e.getMessage());
            return new SessionStatistics();
        }
    }
    
    @Override
    public ComputerSession getLatestSessionByComputer(long computerId) {
        try {
            return sessionRepository.findLatestSessionByComputerId(computerId);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy phiên sử dụng gần nhất: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public ComputerSession getLatestSessionByCustomer(long customerId) {
        try {
            return sessionRepository.findLatestSessionByCustomerId(customerId);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy phiên sử dụng gần nhất của khách hàng: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public boolean isSessionCodeExists(String sessionCode) {
        try {
            return sessionRepository.findBySessionCode(sessionCode) != null;
        } catch (Exception e) {
            System.err.println("Lỗi khi kiểm tra mã phiên sử dụng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public String generateSessionCode() {
        String prefix = "SES";
        Random random = new Random();
        String timestamp = String.valueOf(System.currentTimeMillis()).substring(8); // Lấy 3 số cuối
        String randomNum = String.format("%03d", random.nextInt(1000));
        
        String sessionCode = prefix + timestamp + randomNum;
        
        // Kiểm tra mã có trùng không
        int attempts = 0;
        while (isSessionCodeExists(sessionCode) && attempts < 10) {
            randomNum = String.format("%03d", random.nextInt(1000));
            sessionCode = prefix + timestamp + randomNum;
            attempts++;
        }
        
        return sessionCode;
    }
}
