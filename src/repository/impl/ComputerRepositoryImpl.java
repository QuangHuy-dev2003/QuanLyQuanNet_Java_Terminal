package repository.impl;

import model.Computer;
import model.ComputerStatus;
import repository.ComputerRepository;
import dao.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation của ComputerRepository
 */
public class ComputerRepositoryImpl implements ComputerRepository {
    
    @Override
    public boolean save(Computer computer) {
        String sql = "INSERT INTO computers (computer_code, name, location, specifications, hourly_rate, status, is_active) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, computer.getComputerCode());
            stmt.setString(2, computer.getName());
            stmt.setString(3, computer.getLocation());
            stmt.setString(4, computer.getSpecifications());
            stmt.setBigDecimal(5, computer.getHourlyRate());
            stmt.setString(6, computer.getStatus().name());
            stmt.setBoolean(7, computer.isActive());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        computer.setId(generatedKeys.getLong(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lưu máy tính: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean update(Computer computer) {
        String sql = "UPDATE computers SET name=?, location=?, specifications=?, hourly_rate=?, status=?, is_active=?, updated_at=CURRENT_TIMESTAMP WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, computer.getName());
            stmt.setString(2, computer.getLocation());
            stmt.setString(3, computer.getSpecifications());
            stmt.setBigDecimal(4, computer.getHourlyRate());
            stmt.setString(5, computer.getStatus().name());
            stmt.setBoolean(6, computer.isActive());
            stmt.setLong(7, computer.getId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật máy tính: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean deleteById(long id) {
        String sql = "UPDATE computers SET is_active=false WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa máy tính: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public Computer findById(long id) {
        String sql = "SELECT * FROM computers WHERE id=? AND is_active=true";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToComputer(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm máy tính theo ID: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public Computer findByCode(String computerCode) {
        String sql = "SELECT * FROM computers WHERE computer_code=? AND is_active=true";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, computerCode);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToComputer(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm máy tính theo mã: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Computer> findAll() {
        String sql = "SELECT * FROM computers WHERE is_active=true ORDER BY computer_code";
        List<Computer> computers = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                computers.add(mapResultSetToComputer(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách máy tính: " + e.getMessage());
        }
        return computers;
    }
    
    @Override
    public List<Computer> findByStatus(ComputerStatus status) {
        String sql = "SELECT * FROM computers WHERE status=? AND is_active=true ORDER BY computer_code";
        List<Computer> computers = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status.name());
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    computers.add(mapResultSetToComputer(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy máy tính theo trạng thái: " + e.getMessage());
        }
        return computers;
    }
    
    @Override
    public List<Computer> findActiveComputers() {
        return findByStatus(ComputerStatus.AVAILABLE);
    }
    
    @Override
    public List<Computer> findByLocation(String location) {
        String sql = "SELECT * FROM computers WHERE location LIKE ? AND is_active=true ORDER BY computer_code";
        List<Computer> computers = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + location + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    computers.add(mapResultSetToComputer(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy máy tính theo vị trí: " + e.getMessage());
        }
        return computers;
    }
    
    @Override
    public boolean updateStatus(long computerId, ComputerStatus status) {
        String sql = "UPDATE computers SET status=?, updated_at=CURRENT_TIMESTAMP WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status.name());
            stmt.setLong(2, computerId);
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật trạng thái máy tính: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean updateMaintenanceSchedule(long computerId, LocalDate lastMaintenance, LocalDate nextMaintenance) {
        String sql = "UPDATE computers SET last_maintenance=?, next_maintenance=?, updated_at=CURRENT_TIMESTAMP WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(lastMaintenance));
            stmt.setDate(2, Date.valueOf(nextMaintenance));
            stmt.setLong(3, computerId);
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật lịch bảo trì: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean existsByCode(String computerCode) {
        String sql = "SELECT COUNT(*) FROM computers WHERE computer_code=? AND is_active=true";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, computerCode);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi kiểm tra mã máy tính: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public long countByStatus(ComputerStatus status) {
        String sql = "SELECT COUNT(*) FROM computers WHERE status=? AND is_active=true";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status.name());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi đếm máy tính theo trạng thái: " + e.getMessage());
        }
        return 0;
    }
    
    @Override
    public List<Computer> findComputersNeedingMaintenance() {
        String sql = "SELECT * FROM computers WHERE next_maintenance <= CURDATE() AND is_active=true ORDER BY next_maintenance";
        List<Computer> computers = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                computers.add(mapResultSetToComputer(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy máy tính cần bảo trì: " + e.getMessage());
        }
        return computers;
    }
    
    /**
     * Map ResultSet thành Computer object
     */
    private Computer mapResultSetToComputer(ResultSet rs) throws SQLException {
        Computer computer = new Computer();
        computer.setId(rs.getLong("id"));
        computer.setComputerCode(rs.getString("computer_code"));
        computer.setName(rs.getString("name"));
        computer.setLocation(rs.getString("location"));
        computer.setSpecifications(rs.getString("specifications"));
        computer.setHourlyRate(rs.getBigDecimal("hourly_rate"));
        computer.setStatus(ComputerStatus.valueOf(rs.getString("status")));
        computer.setActive(rs.getBoolean("is_active"));
        
        Date lastMaintenance = rs.getDate("last_maintenance");
        if (lastMaintenance != null) {
            computer.setLastMaintenance(lastMaintenance.toLocalDate());
        }
        
        Date nextMaintenance = rs.getDate("next_maintenance");
        if (nextMaintenance != null) {
            computer.setNextMaintenance(nextMaintenance.toLocalDate());
        }
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            computer.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            computer.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return computer;
    }
}
