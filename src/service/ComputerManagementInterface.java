package service;

import model.Computer;
import model.ComputerStatus;
import model.dto.ComputerStatistics;
import model.dto.ComputerUsageReport;

import java.time.LocalDate;
import java.util.List;

/**
 * Interface cho quản lý máy tính
 */
public interface ComputerManagementInterface {
    
    /**
     * Thêm máy tính mới
     */
    boolean addComputer(Computer computer);
    
    /**
     * Cập nhật thông tin máy tính
     */
    boolean updateComputer(Computer computer);
    
    /**
     * Xóa máy tính
     */
    boolean deleteComputer(long computerId);
    
    /**
     * Lấy tất cả máy tính
     */
    List<Computer> getAllComputers();
    
    /**
     * Lấy máy tính theo trạng thái
     */
    List<Computer> getComputersByStatus(ComputerStatus status);
    
    /**
     * Lấy máy tính theo ID
     */
    Computer getComputerById(long computerId);
    
    /**
     * Lấy máy tính theo mã
     */
    Computer getComputerByCode(String computerCode);
    
    /**
     * Thay đổi trạng thái máy tính
     */
    boolean changeComputerStatus(long computerId, ComputerStatus status);
    
    /**
     * Lên lịch bảo trì
     */
    boolean scheduleMaintenance(long computerId, LocalDate nextMaintenance);
    
    /**
     * Hoàn thành bảo trì
     */
    boolean completeMaintenance(long computerId);
    
    /**
     * Lấy thống kê máy tính
     */
    ComputerStatistics getComputerStatistics();
    
    /**
     * Lấy báo cáo sử dụng máy tính
     */
    List<ComputerUsageReport> getComputerUsageReport(LocalDate from, LocalDate to);
    
    /**
     * Lấy máy tính cần bảo trì
     */
    List<Computer> getComputersNeedingMaintenance();
    
    /**
     * Kiểm tra mã máy đã tồn tại
     */
    boolean isComputerCodeExists(String computerCode);
    
    /**
     * Lấy danh sách máy tính có sẵn (trạng thái AVAILABLE)
     */
    List<Computer> getAvailableComputers();
}
