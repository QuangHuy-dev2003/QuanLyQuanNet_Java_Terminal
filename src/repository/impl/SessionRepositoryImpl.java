package repository.impl;

import model.ComputerSession;
import model.SessionStatus;
import repository.SessionRepository;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation của SessionRepository sử dụng JDBC
 */
public class SessionRepositoryImpl implements SessionRepository {
    
    @Override
    public boolean addSession(ComputerSession session) {
        String sql = "INSERT INTO computer_sessions (session_code, computer_id, customer_id, start_time, " +
                    "end_time, hourly_rate, total_hours, total_amount, status, created_by, created_at, updated_at) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, session.getSessionCode());
            stmt.setLong(2, session.getComputerId());
            if (session.getCustomerId() != null) {
                stmt.setLong(3, session.getCustomerId());
            } else {
                stmt.setNull(3, Types.BIGINT);
            }
            stmt.setTimestamp(4, Timestamp.valueOf(session.getStartTime()));
            if (session.getEndTime() != null) {
                stmt.setTimestamp(5, Timestamp.valueOf(session.getEndTime()));
            } else {
                stmt.setNull(5, Types.TIMESTAMP);
            }
            stmt.setBigDecimal(6, session.getHourlyRate());
            stmt.setBigDecimal(7, session.getTotalHours());
            stmt.setBigDecimal(8, session.getTotalAmount());
            stmt.setString(9, session.getStatus().name());
            stmt.setLong(10, session.getCreatedBy());
            stmt.setTimestamp(11, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setTimestamp(12, Timestamp.valueOf(LocalDateTime.now()));
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        session.setId(rs.getLong(1));
                    }
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm phiên sử dụng: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean updateSession(ComputerSession session) {
        String sql = "UPDATE computer_sessions SET session_code = ?, computer_id = ?, customer_id = ?, " +
                    "start_time = ?, end_time = ?, hourly_rate = ?, total_hours = ?, total_amount = ?, " +
                    "status = ?, updated_at = ? WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, session.getSessionCode());
            stmt.setLong(2, session.getComputerId());
            if (session.getCustomerId() != null) {
                stmt.setLong(3, session.getCustomerId());
            } else {
                stmt.setNull(3, Types.BIGINT);
            }
            stmt.setTimestamp(4, Timestamp.valueOf(session.getStartTime()));
            if (session.getEndTime() != null) {
                stmt.setTimestamp(5, Timestamp.valueOf(session.getEndTime()));
            } else {
                stmt.setNull(5, Types.TIMESTAMP);
            }
            stmt.setBigDecimal(6, session.getHourlyRate());
            stmt.setBigDecimal(7, session.getTotalHours());
            stmt.setBigDecimal(8, session.getTotalAmount());
            stmt.setString(9, session.getStatus().name());
            stmt.setTimestamp(10, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(11, session.getId());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật phiên sử dụng: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public boolean deleteSession(long sessionId) {
        String sql = "DELETE FROM computer_sessions WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, sessionId);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa phiên sử dụng: " + e.getMessage());
        }
        
        return false;
    }
    
    @Override
    public ComputerSession findById(long sessionId) {
        String sql = "SELECT * FROM computer_sessions WHERE id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, sessionId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToSession(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm phiên sử dụng: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public ComputerSession findBySessionCode(String sessionCode) {
        String sql = "SELECT * FROM computer_sessions WHERE session_code = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, sessionCode);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToSession(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm phiên sử dụng theo mã: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public List<ComputerSession> findAll() {
        String sql = "SELECT * FROM computer_sessions ORDER BY created_at DESC";
        List<ComputerSession> sessions = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                sessions.add(mapResultSetToSession(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách phiên sử dụng: " + e.getMessage());
        }
        
        return sessions;
    }
    
    @Override
    public List<ComputerSession> findByComputerId(long computerId) {
        String sql = "SELECT * FROM computer_sessions WHERE computer_id = ? ORDER BY created_at DESC";
        List<ComputerSession> sessions = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, computerId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    sessions.add(mapResultSetToSession(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm phiên sử dụng theo máy tính: " + e.getMessage());
        }
        
        return sessions;
    }
    
    @Override
    public List<ComputerSession> findByCustomerId(long customerId) {
        String sql = "SELECT * FROM computer_sessions WHERE customer_id = ? ORDER BY created_at DESC";
        List<ComputerSession> sessions = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, customerId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    sessions.add(mapResultSetToSession(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm phiên sử dụng theo khách hàng: " + e.getMessage());
        }
        
        return sessions;
    }
    
    @Override
    public List<ComputerSession> findByStatus(SessionStatus status) {
        String sql = "SELECT * FROM computer_sessions WHERE status = ? ORDER BY created_at DESC";
        List<ComputerSession> sessions = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status.name());
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    sessions.add(mapResultSetToSession(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm phiên sử dụng theo trạng thái: " + e.getMessage());
        }
        
        return sessions;
    }
    
    @Override
    public ComputerSession findActiveSessionByComputerId(long computerId) {
        String sql = "SELECT * FROM computer_sessions WHERE computer_id = ? AND status = 'ACTIVE'";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, computerId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToSession(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm phiên sử dụng đang hoạt động: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public List<ComputerSession> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        String sql = "SELECT * FROM computer_sessions WHERE start_time >= ? AND start_time <= ? ORDER BY start_time DESC";
        List<ComputerSession> sessions = new ArrayList<>();
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setTimestamp(1, Timestamp.valueOf(startDate));
            stmt.setTimestamp(2, Timestamp.valueOf(endDate));
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    sessions.add(mapResultSetToSession(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm phiên sử dụng theo khoảng thời gian: " + e.getMessage());
        }
        
        return sessions;
    }
    
    @Override
    public long countByStatus(SessionStatus status) {
        String sql = "SELECT COUNT(*) FROM computer_sessions WHERE status = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status.name());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi đếm phiên sử dụng theo trạng thái: " + e.getMessage());
        }
        
        return 0;
    }
    
    @Override
    public long countByComputerId(long computerId) {
        String sql = "SELECT COUNT(*) FROM computer_sessions WHERE computer_id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, computerId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi đếm phiên sử dụng theo máy tính: " + e.getMessage());
        }
        
        return 0;
    }
    
    @Override
    public long countByCustomerId(long customerId) {
        String sql = "SELECT COUNT(*) FROM computer_sessions WHERE customer_id = ?";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, customerId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi đếm phiên sử dụng theo khách hàng: " + e.getMessage());
        }
        
        return 0;
    }
    
    @Override
    public boolean hasActiveSession(long computerId) {
        return findActiveSessionByComputerId(computerId) != null;
    }
    
    @Override
    public ComputerSession findLatestSessionByComputerId(long computerId) {
        String sql = "SELECT * FROM computer_sessions WHERE computer_id = ? ORDER BY created_at DESC LIMIT 1";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, computerId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToSession(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm phiên sử dụng gần nhất: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public ComputerSession findLatestSessionByCustomerId(long customerId) {
        String sql = "SELECT * FROM computer_sessions WHERE customer_id = ? ORDER BY created_at DESC LIMIT 1";
        
        try (Connection conn = dao.DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, customerId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToSession(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm phiên sử dụng gần nhất của khách hàng: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Map ResultSet thành ComputerSession object
     */
    private ComputerSession mapResultSetToSession(ResultSet rs) throws SQLException {
        ComputerSession session = new ComputerSession();
        session.setId(rs.getLong("id"));
        session.setSessionCode(rs.getString("session_code"));
        session.setComputerId(rs.getLong("computer_id"));
        
        long customerId = rs.getLong("customer_id");
        if (!rs.wasNull()) {
            session.setCustomerId(customerId);
        }
        
        session.setStartTime(rs.getTimestamp("start_time").toLocalDateTime());
        
        Timestamp endTime = rs.getTimestamp("end_time");
        if (endTime != null) {
            session.setEndTime(endTime.toLocalDateTime());
        }
        
        session.setHourlyRate(rs.getBigDecimal("hourly_rate"));
        session.setTotalHours(rs.getBigDecimal("total_hours"));
        session.setTotalAmount(rs.getBigDecimal("total_amount"));
        session.setStatus(SessionStatus.valueOf(rs.getString("status")));
        session.setCreatedBy(rs.getLong("created_by"));
        session.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            session.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return session;
    }
}
