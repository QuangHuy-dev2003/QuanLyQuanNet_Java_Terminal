package repository;

import model.Computer;
import model.ComputerStatus;
import java.util.List;

/**
 * Repository interface cho quản lý máy tính
 */
public interface ComputerRepository {
    
    /**
     * Lưu máy tính mới
     */
    boolean save(Computer computer);
    
    /**
     * Cập nhật thông tin máy tính
     */
    boolean update(Computer computer);
    
    /**
     * Xóa máy tính theo ID
     */
    boolean deleteById(long id);
    
    /**
     * Tìm máy tính theo ID
     */
    Computer findById(long id);
    
    /**
     * Tìm máy tính theo mã máy
     */
    Computer findByCode(String computerCode);
    
    /**
     * Lấy tất cả máy tính
     */
    List<Computer> findAll();
    
    /**
     * Lấy máy tính theo trạng thái
     */
    List<Computer> findByStatus(ComputerStatus status);
    
    /**
     * Lấy máy tính đang hoạt động
     */
    List<Computer> findActiveComputers();
    
    /**
     * Lấy máy tính theo vị trí
     */
    List<Computer> findByLocation(String location);
    
    /**
     * Cập nhật trạng thái máy tính
     */
    boolean updateStatus(long computerId, ComputerStatus status);
    
    /**
     * Cập nhật lịch bảo trì
     */
    boolean updateMaintenanceSchedule(long computerId, java.time.LocalDate lastMaintenance, java.time.LocalDate nextMaintenance);
    
    /**
     * Kiểm tra mã máy đã tồn tại chưa
     */
    boolean existsByCode(String computerCode);
    
    /**
     * Đếm số máy tính theo trạng thái
     */
    long countByStatus(ComputerStatus status);
    
    /**
     * Lấy máy tính cần bảo trì
     */
    List<Computer> findComputersNeedingMaintenance();
}
