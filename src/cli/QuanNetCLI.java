package cli;

import model.Computer;
import model.ComputerStatus;
import model.dto.ComputerStatistics;
import service.ComputerManagementInterface;
import service.impl.ComputerManagementServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Command Line Interface cho hệ thống Quản lý quán nét
 * Cung cấp giao diện dòng lệnh để tương tác với hệ thống
 */
public class QuanNetCLI {
    private Scanner scanner;
    private ComputerManagementInterface computerService;
    
    public QuanNetCLI() {
        this.scanner = new Scanner(System.in);
        this.computerService = new ComputerManagementServiceImpl();
    }
    
    /**
     * Khởi động CLI interface
     */
    public void start() {
        showWelcomeScreen();
        
        while (true) {
            showMainMenu();
            int choice = getIntInput("Chon chuc nang: ");
            
            switch (choice) {
                case 1:
                    manageComputers();
                    break;
                case 2:
                    manageSessions();
                    break;
                case 3:
                    manageOrders();
                    break;
                case 4:
                    manageCustomers();
                    break;
                case 5:
                    showReports();
                    break;
                case 6:
                    manageCashbook();
                    break;
                case 7:
                    closeDay();
                    break;
                case 0:
                    System.out.println("\n" + "=".repeat(60));
                    System.out.println("    Cam on ban da su dung he thong!");
                    System.out.println("    Hen gap lai lan sau!");
                    System.out.println("=".repeat(60));
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
    
    /**
     * Hiển thị màn hình chào mừng
     */
    private void showWelcomeScreen() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("    HE THONG QUAN LY QUAN NET");
        System.out.println("=".repeat(70));
        System.out.println("    - Quan ly may tinh va phien su dung");
        System.out.println("    - Quan ly dich vu va hoa don");
        System.out.println("    - Quan ly khach hang va thanh vien");
        System.out.println("    - Bao cao thong ke va tai chinh");
        System.out.println("    - Khoa so ngay va quan ly thu chi");
        System.out.println("=".repeat(70));
    }
    
    /**
     * Hiển thị menu chính
     */
    private void showMainMenu() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("MENU CHINH - QUAN LY QUAN NET");
        System.out.println("-".repeat(60));
        System.out.println("1. Quan ly may tinh");
        System.out.println("2. Quan ly phien su dung");
        System.out.println("3. Quan ly hoa don");
        System.out.println("4. Quan ly khach hang");
        System.out.println("5. Bao cao thong ke");
        System.out.println("6. Quan ly thu chi");
        System.out.println("7. Khoa so ngay");
        System.out.println("0. Thoat he thong");
        System.out.println("-".repeat(60));
    }
    
    /**
     * Quản lý máy tính
     */
    private void manageComputers() {
        while (true) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("QUAN LY MAY TINH");
            System.out.println("-".repeat(50));
            System.out.println("1. Them may moi");
            System.out.println("2. Cap nhat thong tin may");
            System.out.println("3. Thay doi trang thai may");
            System.out.println("4. Xem danh sach may");
            System.out.println("5. Len lich bao tri");
            System.out.println("6. Hoan thanh bao tri");
            System.out.println("7. Thong ke may tinh");
            System.out.println("0. Quay lai");
            System.out.println("-".repeat(50));
            
            int choice = getIntInput("Chon chuc nang: ");
            
            switch (choice) {
                case 1:
                    addNewComputer();
                    break;
                case 2:
                    updateComputer();
                    break;
                case 3:
                    changeComputerStatus();
                    break;
                case 4:
                    listComputers();
                    break;
                case 5:
                    scheduleMaintenance();
                    break;
                case 6:
                    completeMaintenance();
                    break;
                case 7:
                    showComputerStatistics();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
    
    /**
     * Quản lý phiên sử dụng
     */
    private void manageSessions() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("⏱️  QUẢN LÝ PHIÊN SỬ DỤNG");
        System.out.println("─".repeat(50));
        System.out.println("1️⃣  Bắt đầu phiên mới");
        System.out.println("2️⃣  Kết thúc phiên");
        System.out.println("3️⃣  Tạm dừng/tiếp tục phiên");
        System.out.println("4️⃣  Xem phiên đang hoạt động");
        System.out.println("5️⃣  Lịch sử phiên");
        System.out.println("0️⃣  Quay lại");
        System.out.println("─".repeat(50));
        
        int choice = getIntInput("Chọn chức năng: ");
        
        switch (choice) {
            case 1:
                System.out.println("▶️ Chức năng bắt đầu phiên - Đang phát triển...");
                break;
            case 2:
                System.out.println("⏹️ Chức năng kết thúc phiên - Đang phát triển...");
                break;
            case 3:
                System.out.println("⏸️ Chức năng tạm dừng/tiếp tục - Đang phát triển...");
                break;
            case 4:
                System.out.println("👀 Chức năng xem phiên hoạt động - Đang phát triển...");
                break;
            case 5:
                System.out.println("📜 Chức năng lịch sử phiên - Đang phát triển...");
                break;
            case 0:
                return;
            default:
                System.out.println("❌ Lựa chọn không hợp lệ!");
        }
    }
    
    /**
     * Quản lý hóa đơn
     */
    private void manageOrders() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("🧾 QUẢN LÝ HÓA ĐƠN");
        System.out.println("─".repeat(50));
        System.out.println("1️⃣  Tạo hóa đơn nét");
        System.out.println("2️⃣  Tạo hóa đơn dịch vụ");
        System.out.println("3️⃣  Tạo hóa đơn hỗn hợp");
        System.out.println("4️⃣  Xem hóa đơn");
        System.out.println("5️⃣  Hoàn trả hóa đơn");
        System.out.println("0️⃣  Quay lại");
        System.out.println("─".repeat(50));
        
        int choice = getIntInput("Chọn chức năng: ");
        
        switch (choice) {
            case 1:
                System.out.println("💻 Chức năng tạo hóa đơn nét - Đang phát triển...");
                break;
            case 2:
                System.out.println("🍽️ Chức năng tạo hóa đơn dịch vụ - Đang phát triển...");
                break;
            case 3:
                System.out.println("🔄 Chức năng tạo hóa đơn hỗn hợp - Đang phát triển...");
                break;
            case 4:
                System.out.println("👀 Chức năng xem hóa đơn - Đang phát triển...");
                break;
            case 5:
                System.out.println("↩️ Chức năng hoàn trả - Đang phát triển...");
                break;
            case 0:
                return;
            default:
                System.out.println("❌ Lựa chọn không hợp lệ!");
        }
    }
    
    /**
     * Quản lý khách hàng
     */
    private void manageCustomers() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("👥 QUẢN LÝ KHÁCH HÀNG");
        System.out.println("─".repeat(50));
        System.out.println("1️⃣  Đăng ký khách hàng mới");
        System.out.println("2️⃣  Cập nhật thông tin khách hàng");
        System.out.println("3️⃣  Quản lý thẻ thành viên");
        System.out.println("4️⃣  Xem lịch sử khách hàng");
        System.out.println("5️⃣  Tìm kiếm khách hàng");
        System.out.println("0️⃣  Quay lại");
        System.out.println("─".repeat(50));
        
        int choice = getIntInput("Chọn chức năng: ");
        
        switch (choice) {
            case 1:
                System.out.println("📝 Chức năng đăng ký khách hàng - Đang phát triển...");
                break;
            case 2:
                System.out.println("✏️ Chức năng cập nhật khách hàng - Đang phát triển...");
                break;
            case 3:
                System.out.println("💳 Chức năng quản lý thẻ thành viên - Đang phát triển...");
                break;
            case 4:
                System.out.println("📜 Chức năng lịch sử khách hàng - Đang phát triển...");
                break;
            case 5:
                System.out.println("🔍 Chức năng tìm kiếm khách hàng - Đang phát triển...");
                break;
            case 0:
                return;
            default:
                System.out.println("❌ Lựa chọn không hợp lệ!");
        }
    }
    
    /**
     * Hiển thị báo cáo
     */
    private void showReports() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("📊 BÁO CÁO THỐNG KÊ");
        System.out.println("─".repeat(50));
        System.out.println("1️⃣  Báo cáo doanh thu");
        System.out.println("2️⃣  Thống kê máy tính");
        System.out.println("3️⃣  Báo cáo khách hàng");
        System.out.println("4️⃣  Báo cáo tài chính");
        System.out.println("5️⃣  Dashboard tổng quan");
        System.out.println("0️⃣  Quay lại");
        System.out.println("─".repeat(50));
        
        int choice = getIntInput("Chọn báo cáo: ");
        
        switch (choice) {
            case 1:
                System.out.println("💰 Chức năng báo cáo doanh thu - Đang phát triển...");
                break;
            case 2:
                System.out.println("💻 Chức năng thống kê máy tính - Đang phát triển...");
                break;
            case 3:
                System.out.println("👥 Chức năng báo cáo khách hàng - Đang phát triển...");
                break;
            case 4:
                System.out.println("💸 Chức năng báo cáo tài chính - Đang phát triển...");
                break;
            case 5:
                System.out.println("📈 Chức năng dashboard - Đang phát triển...");
                break;
            case 0:
                return;
            default:
                System.out.println("❌ Lựa chọn không hợp lệ!");
        }
    }
    
    /**
     * Quản lý thu chi
     */
    private void manageCashbook() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("💰 QUẢN LÝ THU CHI");
        System.out.println("─".repeat(50));
        System.out.println("1️⃣  Ghi thu");
        System.out.println("2️⃣  Ghi chi");
        System.out.println("3️⃣  Xem sổ thu chi");
        System.out.println("4️⃣  Báo cáo thu chi");
        System.out.println("0️⃣  Quay lại");
        System.out.println("─".repeat(50));
        
        int choice = getIntInput("Chọn chức năng: ");
        
        switch (choice) {
            case 1:
                System.out.println("📈 Chức năng ghi thu - Đang phát triển...");
                break;
            case 2:
                System.out.println("📉 Chức năng ghi chi - Đang phát triển...");
                break;
            case 3:
                System.out.println("📖 Chức năng xem sổ thu chi - Đang phát triển...");
                break;
            case 4:
                System.out.println("📊 Chức năng báo cáo thu chi - Đang phát triển...");
                break;
            case 0:
                return;
            default:
                System.out.println("❌ Lựa chọn không hợp lệ!");
        }
    }
    
    /**
     * Khóa sổ ngày
     */
    private void closeDay() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("🔒 KHÓA SỔ NGÀY");
        System.out.println("─".repeat(50));
        System.out.println("Chức năng khóa sổ ngày - Đang phát triển...");
        System.out.println("─".repeat(50));
    }
    
    // ============================================
    // UTILITY METHODS
    // ============================================
    
    /**
     * Lấy input số nguyên từ người dùng
     */
    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Vui lòng nhập số nguyên hợp lệ!");
            }
        }
    }
    
    /**
     * Lấy input chuỗi từ người dùng
     */
    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    // ============================================
    // COMPUTER MANAGEMENT METHODS
    // ============================================
    
    /**
     * Thêm máy tính mới
     */
    private void addNewComputer() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("THEM MAY TINH MOI");
        System.out.println("-".repeat(50));
        
        String computerCode = getStringInput("Ma may tinh: ");
        if (computerService.isComputerCodeExists(computerCode)) {
            System.out.println("Ma may tinh da ton tai!");
            return;
        }
        
        String name = getStringInput("Ten may: ");
        String location = getStringInput("Vi tri: ");
        String specifications = getStringInput("Cau hinh: ");
        double hourlyRate = getDoubleInput("Gia theo gio: ");
        
        Computer computer = new Computer(computerCode, name, location, BigDecimal.valueOf(hourlyRate));
        computer.setSpecifications(specifications);
        
        if (computerService.addComputer(computer)) {
            System.out.println("Them may tinh thanh cong!");
        } else {
            System.out.println("Loi khi them may tinh!");
        }
    }
    
    /**
     * Cập nhật thông tin máy tính
     */
    private void updateComputer() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("✏️ CẬP NHẬT THÔNG TIN MÁY TÍNH");
        System.out.println("─".repeat(50));
        
        listComputers();
        long computerId = getLongInput("ID máy cần cập nhật: ");
        
        Computer computer = computerService.getComputerById(computerId);
        if (computer == null) {
            System.out.println("❌ Không tìm thấy máy tính!");
            return;
        }
        
        System.out.println("Thông tin hiện tại:");
        System.out.println("Tên: " + computer.getName());
        System.out.println("Vị trí: " + computer.getLocation());
        System.out.println("Cấu hình: " + computer.getSpecifications());
        System.out.println("Giá/giờ: " + computer.getHourlyRate());
        
        String newName = getStringInput("Tên mới (Enter để giữ nguyên): ");
        if (!newName.trim().isEmpty()) {
            computer.setName(newName);
        }
        
        String newLocation = getStringInput("Vị trí mới (Enter để giữ nguyên): ");
        if (!newLocation.trim().isEmpty()) {
            computer.setLocation(newLocation);
        }
        
        String newSpecs = getStringInput("Cấu hình mới (Enter để giữ nguyên): ");
        if (!newSpecs.trim().isEmpty()) {
            computer.setSpecifications(newSpecs);
        }
        
        String newRateStr = getStringInput("Giá mới (Enter để giữ nguyên): ");
        if (!newRateStr.trim().isEmpty()) {
            try {
                double newRate = Double.parseDouble(newRateStr);
                computer.setHourlyRate(BigDecimal.valueOf(newRate));
            } catch (NumberFormatException e) {
                System.out.println("❌ Giá không hợp lệ!");
                return;
            }
        }
        
        if (computerService.updateComputer(computer)) {
            System.out.println("✅ Cập nhật máy tính thành công!");
        } else {
            System.out.println("❌ Lỗi khi cập nhật máy tính!");
        }
    }
    
    /**
     * Thay đổi trạng thái máy tính
     */
    private void changeComputerStatus() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("🔄 THAY ĐỔI TRẠNG THÁI MÁY TÍNH");
        System.out.println("─".repeat(50));
        
        listComputers();
        long computerId = getLongInput("ID máy: ");
        
        Computer computer = computerService.getComputerById(computerId);
        if (computer == null) {
            System.out.println("❌ Không tìm thấy máy tính!");
            return;
        }
        
        System.out.println("Trạng thái hiện tại: " + computer.getStatus().getDisplayName());
        System.out.println("Trạng thái mới:");
        System.out.println("1️⃣  Sẵn sàng");
        System.out.println("2️⃣  Đang sử dụng");
        System.out.println("3️⃣  Bảo trì");
        System.out.println("4️⃣  Tắt máy");
        
        int statusChoice = getIntInput("Chọn trạng thái: ");
        ComputerStatus newStatus;
        
        switch (statusChoice) {
            case 1: newStatus = ComputerStatus.AVAILABLE; break;
            case 2: newStatus = ComputerStatus.OCCUPIED; break;
            case 3: newStatus = ComputerStatus.MAINTENANCE; break;
            case 4: newStatus = ComputerStatus.OFFLINE; break;
            default:
                System.out.println("❌ Lựa chọn không hợp lệ!");
                return;
        }
        
        if (computerService.changeComputerStatus(computerId, newStatus)) {
            System.out.println("✅ Thay đổi trạng thái thành công!");
        } else {
            System.out.println("❌ Lỗi khi thay đổi trạng thái!");
        }
    }
    
    /**
     * Hiển thị danh sách máy tính
     */
    private void listComputers() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("💻 DANH SÁCH MÁY TÍNH");
        System.out.println("=".repeat(80));
        
        List<Computer> computers = computerService.getAllComputers();
        if (computers.isEmpty()) {
            System.out.println("📭 Không có máy tính nào!");
        } else {
            System.out.printf("│ %-4s │ %-12s │ %-20s │ %-15s │ %-12s │ %-15s │%n", 
                "ID", "Mã máy", "Tên máy", "Vị trí", "Giá/giờ", "Trạng thái");
            System.out.println("├──────┼──────────────┼──────────────────────┼─────────────────┼──────────────┼─────────────────┤");
            
            for (Computer computer : computers) {
                System.out.printf("│ %-4d │ %-12s │ %-20s │ %-15s │ %-12s │ %-15s │%n",
                    computer.getId(),
                    computer.getComputerCode(),
                    truncateString(computer.getName(), 20),
                    truncateString(computer.getLocation(), 15),
                    formatCurrency(computer.getHourlyRate().doubleValue()),
                    computer.getStatus().getDisplayName()
                );
            }
            System.out.println("└──────┴──────────────┴──────────────────────┴─────────────────┴──────────────┴─────────────────┘");
            System.out.println("📊 Tổng cộng: " + computers.size() + " máy tính");
        }
        System.out.println("=".repeat(80));
    }
    
    /**
     * Lên lịch bảo trì
     */
    private void scheduleMaintenance() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("🔧 LÊN LỊCH BẢO TRÌ");
        System.out.println("─".repeat(50));
        
        listComputers();
        long computerId = getLongInput("ID máy cần bảo trì: ");
        
        Computer computer = computerService.getComputerById(computerId);
        if (computer == null) {
            System.out.println("❌ Không tìm thấy máy tính!");
            return;
        }
        
        System.out.println("Máy tính: " + computer.getComputerCode() + " - " + computer.getName());
        System.out.println("Lịch bảo trì hiện tại: " + 
            (computer.getNextMaintenance() != null ? computer.getNextMaintenance() : "Chưa có"));
        
        String dateStr = getStringInput("Ngày bảo trì (yyyy-MM-dd): ");
        try {
            LocalDate maintenanceDate = LocalDate.parse(dateStr);
            if (computerService.scheduleMaintenance(computerId, maintenanceDate)) {
                System.out.println("✅ Lên lịch bảo trì thành công!");
            } else {
                System.out.println("❌ Lỗi khi lên lịch bảo trì!");
            }
        } catch (Exception e) {
            System.out.println("❌ Định dạng ngày không hợp lệ!");
        }
    }
    
    /**
     * Hoàn thành bảo trì
     */
    private void completeMaintenance() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("✅ HOÀN THÀNH BẢO TRÌ");
        System.out.println("─".repeat(50));
        
        List<Computer> maintenanceComputers = computerService.getComputersNeedingMaintenance();
        if (maintenanceComputers.isEmpty()) {
            System.out.println("📭 Không có máy tính nào cần bảo trì!");
            return;
        }
        
        System.out.println("Máy tính cần bảo trì:");
        for (Computer computer : maintenanceComputers) {
            System.out.println("ID: " + computer.getId() + " - " + computer.getComputerCode() + 
                " - " + computer.getName() + " (Ngày: " + computer.getNextMaintenance() + ")");
        }
        
        long computerId = getLongInput("ID máy đã bảo trì xong: ");
        if (computerService.completeMaintenance(computerId)) {
            System.out.println("✅ Hoàn thành bảo trì thành công!");
        } else {
            System.out.println("❌ Lỗi khi hoàn thành bảo trì!");
        }
    }
    
    /**
     * Hiển thị thống kê máy tính
     */
    private void showComputerStatistics() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📊 THỐNG KÊ MÁY TÍNH");
        System.out.println("=".repeat(60));
        
        ComputerStatistics stats = computerService.getComputerStatistics();
        
        System.out.println("📈 Tổng số máy tính: " + stats.getTotalComputers());
        System.out.println("✅ Sẵn sàng: " + stats.getAvailableComputers());
        System.out.println("🔄 Đang sử dụng: " + stats.getOccupiedComputers());
        System.out.println("🔧 Bảo trì: " + stats.getMaintenanceComputers());
        System.out.println("❌ Tắt máy: " + stats.getOfflineComputers());
        
        if (stats.getTotalComputers() > 0) {
            double utilizationRate = (double) stats.getOccupiedComputers() / stats.getTotalComputers() * 100;
            System.out.println("📊 Tỷ lệ sử dụng: " + String.format("%.1f", utilizationRate) + "%");
        }
        
        System.out.println("=".repeat(60));
    }
    
    // ============================================
    // UTILITY METHODS
    // ============================================
    
    /**
     * Lấy input số thực từ người dùng
     */
    private double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Vui lòng nhập số thực hợp lệ!");
            }
        }
    }
    
    /**
     * Lấy input số nguyên dài từ người dùng
     */
    private long getLongInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Long.parseLong(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Vui lòng nhập số nguyên hợp lệ!");
            }
        }
    }
    
    /**
     * Format tiền tệ
     */
    private String formatCurrency(double amount) {
        return String.format("%,.0f VNĐ", amount);
    }
    
    /**
     * Cắt chuỗi nếu quá dài
     */
    private String truncateString(String str, int maxLength) {
        if (str == null) return "";
        if (str.length() <= maxLength) return str;
        return str.substring(0, maxLength - 3) + "...";
    }
}
