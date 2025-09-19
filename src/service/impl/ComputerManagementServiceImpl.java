package service.impl;

import model.Computer;
import model.ComputerStatus;
import model.dto.ComputerStatistics;
import model.dto.ComputerUsageReport;
import repository.ComputerRepository;
import repository.impl.ComputerRepositoryImpl;
import service.ComputerManagementInterface;

import java.time.LocalDate;
import java.util.List;

/**
 * Implementation của ComputerManagementInterface
 */
public class ComputerManagementServiceImpl implements ComputerManagementInterface {
    
    private final ComputerRepository computerRepository;
    
    public ComputerManagementServiceImpl() {
        this.computerRepository = new ComputerRepositoryImpl();
    }
    
    @Override
    public boolean addComputer(Computer computer) {
        try {
            // Kiểm tra mã máy đã tồn tại chưa
            if (computerRepository.existsByCode(computer.getComputerCode())) {
                System.err.println("❌ Mã máy tính đã tồn tại: " + computer.getComputerCode());
                return false;
            }
            
            // Lưu máy tính
            boolean result = computerRepository.save(computer);
            if (result) {
                System.out.println("✅ Thêm máy tính thành công: " + computer.getComputerCode());
            } else {
                System.err.println("❌ Lỗi khi thêm máy tính");
            }
            return result;
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi thêm máy tính: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean updateComputer(Computer computer) {
        try {
            // Kiểm tra máy tính có tồn tại không
            Computer existingComputer = computerRepository.findById(computer.getId());
            if (existingComputer == null) {
                System.err.println("❌ Không tìm thấy máy tính với ID: " + computer.getId());
                return false;
            }
            
            // Cập nhật máy tính
            boolean result = computerRepository.update(computer);
            if (result) {
                System.out.println("✅ Cập nhật máy tính thành công: " + computer.getComputerCode());
            } else {
                System.err.println("❌ Lỗi khi cập nhật máy tính");
            }
            return result;
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi cập nhật máy tính: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean deleteComputer(long computerId) {
        try {
            // Kiểm tra máy tính có tồn tại không
            Computer computer = computerRepository.findById(computerId);
            if (computer == null) {
                System.err.println("❌ Không tìm thấy máy tính với ID: " + computerId);
                return false;
            }
            
            // Kiểm tra máy tính có đang được sử dụng không
            if (computer.getStatus() == ComputerStatus.OCCUPIED) {
                System.err.println("❌ Không thể xóa máy tính đang được sử dụng: " + computer.getComputerCode());
                return false;
            }
            
            // Xóa máy tính (soft delete)
            boolean result = computerRepository.deleteById(computerId);
            if (result) {
                System.out.println("✅ Xóa máy tính thành công: " + computer.getComputerCode());
            } else {
                System.err.println("❌ Lỗi khi xóa máy tính");
            }
            return result;
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi xóa máy tính: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public List<Computer> getAllComputers() {
        try {
            return computerRepository.findAll();
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi lấy danh sách máy tính: " + e.getMessage());
            return List.of();
        }
    }
    
    @Override
    public List<Computer> getComputersByStatus(ComputerStatus status) {
        try {
            return computerRepository.findByStatus(status);
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi lấy máy tính theo trạng thái: " + e.getMessage());
            return List.of();
        }
    }
    
    @Override
    public Computer getComputerById(long computerId) {
        try {
            return computerRepository.findById(computerId);
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi lấy máy tính theo ID: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public Computer getComputerByCode(String computerCode) {
        try {
            return computerRepository.findByCode(computerCode);
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi lấy máy tính theo mã: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public boolean changeComputerStatus(long computerId, ComputerStatus status) {
        try {
            // Kiểm tra máy tính có tồn tại không
            Computer computer = computerRepository.findById(computerId);
            if (computer == null) {
                System.err.println("❌ Không tìm thấy máy tính với ID: " + computerId);
                return false;
            }
            
            // Cập nhật trạng thái
            boolean result = computerRepository.updateStatus(computerId, status);
            if (result) {
                System.out.println("✅ Cập nhật trạng thái máy tính thành công: " + computer.getComputerCode() + " -> " + status.getDisplayName());
            } else {
                System.err.println("❌ Lỗi khi cập nhật trạng thái máy tính");
            }
            return result;
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi cập nhật trạng thái máy tính: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean scheduleMaintenance(long computerId, LocalDate nextMaintenance) {
        try {
            // Kiểm tra máy tính có tồn tại không
            Computer computer = computerRepository.findById(computerId);
            if (computer == null) {
                System.err.println("❌ Không tìm thấy máy tính với ID: " + computerId);
                return false;
            }
            
            // Lên lịch bảo trì
            LocalDate lastMaintenance = computer.getLastMaintenance() != null ? computer.getLastMaintenance() : LocalDate.now();
            boolean result = computerRepository.updateMaintenanceSchedule(computerId, lastMaintenance, nextMaintenance);
            
            if (result) {
                // Chuyển trạng thái sang MAINTENANCE nếu cần
                if (nextMaintenance.isBefore(LocalDate.now().plusDays(1))) {
                    computerRepository.updateStatus(computerId, ComputerStatus.MAINTENANCE);
                }
                System.out.println("✅ Lên lịch bảo trì thành công: " + computer.getComputerCode() + " -> " + nextMaintenance);
            } else {
                System.err.println("❌ Lỗi khi lên lịch bảo trì");
            }
            return result;
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi lên lịch bảo trì: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean completeMaintenance(long computerId) {
        try {
            // Kiểm tra máy tính có tồn tại không
            Computer computer = computerRepository.findById(computerId);
            if (computer == null) {
                System.err.println("❌ Không tìm thấy máy tính với ID: " + computerId);
                return false;
            }
            
            // Hoàn thành bảo trì
            LocalDate today = LocalDate.now();
            LocalDate nextMaintenance = today.plusMonths(3); // Bảo trì tiếp theo sau 3 tháng
            boolean result = computerRepository.updateMaintenanceSchedule(computerId, today, nextMaintenance);
            
            if (result) {
                // Chuyển trạng thái về AVAILABLE
                computerRepository.updateStatus(computerId, ComputerStatus.AVAILABLE);
                System.out.println("✅ Hoàn thành bảo trì thành công: " + computer.getComputerCode());
            } else {
                System.err.println("❌ Lỗi khi hoàn thành bảo trì");
            }
            return result;
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi hoàn thành bảo trì: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public ComputerStatistics getComputerStatistics() {
        try {
            ComputerStatistics stats = new ComputerStatistics();
            
            List<Computer> allComputers = computerRepository.findAll();
            stats.setTotalComputers(allComputers.size());
            stats.setAvailableComputers((int) computerRepository.countByStatus(ComputerStatus.AVAILABLE));
            stats.setOccupiedComputers((int) computerRepository.countByStatus(ComputerStatus.OCCUPIED));
            stats.setMaintenanceComputers((int) computerRepository.countByStatus(ComputerStatus.MAINTENANCE));
            stats.setOfflineComputers((int) computerRepository.countByStatus(ComputerStatus.OFFLINE));
            
            return stats;
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi lấy thống kê máy tính: " + e.getMessage());
            return new ComputerStatistics();
        }
    }
    
    @Override
    public List<ComputerUsageReport> getComputerUsageReport(LocalDate from, LocalDate to) {
        // TODO: Implement computer usage report
        System.out.println("📊 Chức năng báo cáo sử dụng máy tính - Đang phát triển...");
        return List.of();
    }
    
    @Override
    public List<Computer> getComputersNeedingMaintenance() {
        try {
            return computerRepository.findComputersNeedingMaintenance();
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi lấy máy tính cần bảo trì: " + e.getMessage());
            return List.of();
        }
    }
    
    @Override
    public boolean isComputerCodeExists(String computerCode) {
        try {
            return computerRepository.existsByCode(computerCode);
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi kiểm tra mã máy tính: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public List<Computer> getAvailableComputers() {
        try {
            return computerRepository.findByStatus(ComputerStatus.AVAILABLE);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy danh sách máy tính có sẵn: " + e.getMessage());
        }
        return List.of();
    }
}
