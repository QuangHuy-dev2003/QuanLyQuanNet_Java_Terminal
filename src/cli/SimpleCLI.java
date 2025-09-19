package cli;

import model.Computer;
import model.ComputerSession;
import model.ComputerStatus;
import model.Customer;
import model.MembershipType;
import model.Order;
import model.OrderType;
import model.PaymentMethod;
import model.PaymentStatus;
import model.SessionStatus;
import model.dto.ComputerStatistics;
import model.dto.CustomerReport;
import model.dto.CustomerStatistics;
import model.dto.OrderStatistics;
import model.dto.RevenueReport;
import model.dto.SessionReport;
import model.dto.SessionStatistics;
import model.dto.SystemReport;
import model.dto.DailySummary;
import model.dto.PeriodSummary;
import model.CashEntry;
import model.ExpenseCategory;
import model.DailyClosing;
import service.ComputerManagementInterface;
import service.CustomerManagementInterface;
import service.OrderManagementInterface;
import service.ReportManagementInterface;
import service.SessionManagementInterface;
import service.CashbookManagementInterface;
import service.impl.ComputerManagementServiceImpl;
import service.impl.CustomerManagementServiceImpl;
import service.impl.OrderManagementServiceImpl;
import service.impl.ReportManagementServiceImpl;
import service.impl.SessionManagementServiceImpl;
import service.impl.CashbookManagementServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Simple CLI cho hệ thống Quản lý quán nét (không dấu, không icon)
 */
public class SimpleCLI {
    private Scanner scanner;
    private ComputerManagementInterface computerService;
    private SessionManagementInterface sessionService;
    private OrderManagementInterface orderService;
    private CustomerManagementInterface customerService;
    private ReportManagementInterface reportService;
    private CashbookManagementInterface cashbookService;
    
    public SimpleCLI() {
        this.scanner = new Scanner(System.in);
        this.computerService = new ComputerManagementServiceImpl();
        this.sessionService = new SessionManagementServiceImpl();
        this.orderService = new OrderManagementServiceImpl();
        this.customerService = new CustomerManagementServiceImpl();
        this.reportService = new ReportManagementServiceImpl();
        this.cashbookService = new CashbookManagementServiceImpl();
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
                    manageReports();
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
        int width = 70;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("HE THONG QUAN LY QUAN NET", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(4) + "• Quan ly may tinh va phien su dung" + " ".repeat(width - 4 - 40) + "│");
        System.out.println("│" + " ".repeat(4) + "• Quan ly dich vu va hoa don" + " ".repeat(width - 4 - 33) + "│");
        System.out.println("│" + " ".repeat(4) + "• Quan ly khach hang va thanh vien" + " ".repeat(width - 4 - 38) + "│");
        System.out.println("│" + " ".repeat(4) + "• Bao cao thong ke va tai chinh" + " ".repeat(width - 4 - 35) + "│");
        System.out.println("│" + " ".repeat(4) + "• Khoa so ngay va quan ly thu chi" + " ".repeat(width - 4 - 36) + "│");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Hiển thị menu chính
     */
    private void showMainMenu() {
        int width = 60;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("MENU CHINH - QUAN LY QUAN NET", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "1. Quan ly may tinh" + " ".repeat(width - 2 - 2 - 20) + "│");
        System.out.println("│" + " ".repeat(2) + "2. Quan ly phien su dung" + " ".repeat(width - 2 - 2 - 25) + "│");
        System.out.println("│" + " ".repeat(2) + "3. Quan ly hoa don" + " ".repeat(width - 2 - 2 - 18) + "│");
        System.out.println("│" + " ".repeat(2) + "4. Quan ly khach hang" + " ".repeat(width - 2 - 2 - 21) + "│");
        System.out.println("│" + " ".repeat(2) + "5. Bao cao thong ke" + " ".repeat(width - 2 - 2 - 22) + "│");
        System.out.println("│" + " ".repeat(2) + "6. Quan ly thu chi" + " ".repeat(width - 2 - 2 - 18) + "│");
        System.out.println("│" + " ".repeat(2) + "7. Khoa so ngay" + " ".repeat(width - 2 - 2 - 15) + "│");
        System.out.println("│" + " ".repeat(2) + "0. Thoat he thong" + " ".repeat(width - 2 - 2 - 17) + "│");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Quản lý phiên sử dụng
     */
    private void manageSessions() {
        while (true) {
            int width = 50;
            System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
            System.out.println("│" + centerText("QUAN LY PHIEN SU DUNG", width - 2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "1. Bat dau phien moi" + " ".repeat(width - 2 - 2 - 20) + "│");
            System.out.println("│" + " ".repeat(2) + "2. Ket thuc phien" + " ".repeat(width - 2 - 2 - 18) + "│");
            System.out.println("│" + " ".repeat(2) + "3. Huy phien" + " ".repeat(width - 2 - 2 - 12) + "│");
            System.out.println("│" + " ".repeat(2) + "4. Xem danh sach phien" + " ".repeat(width - 2 - 2 - 22) + "│");
            System.out.println("│" + " ".repeat(2) + "5. Xem phien dang hoat dong" + " ".repeat(width - 2 - 2 - 26) + "│");
            System.out.println("│" + " ".repeat(2) + "6. Thong ke phien su dung" + " ".repeat(width - 2 - 2 - 24) + "│");
            System.out.println("│" + " ".repeat(2) + "0. Quay lai" + " ".repeat(width - 2 - 2 - 11) + "│");
            System.out.println("└" + "─".repeat(width - 2) + "┘");
            
            int choice = getIntInput("Chon chuc nang: ");
            
            switch (choice) {
                case 1:
                    startNewSession();
                    break;
                case 2:
                    endSession();
                    break;
                case 3:
                    cancelSession();
                    break;
                case 4:
                    listSessions();
                    break;
                case 5:
                    listActiveSessions();
                    break;
                case 6:
                    showSessionStatistics();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
    
    /**
     * Quản lý hóa đơn
     */
    private void manageOrders() {
        while (true) {
            int width = 50;
            System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
            System.out.println("│" + centerText("QUAN LY HOA DON", width - 2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "1. Tao hoa don moi" + " ".repeat(width - 2 - 2 - 18) + "│");
            System.out.println("│" + " ".repeat(2) + "2. Thanh toan hoa don" + " ".repeat(width - 2 - 2 - 20) + "│");
            System.out.println("│" + " ".repeat(2) + "3. Hoan tien hoa don" + " ".repeat(width - 2 - 2 - 20) + "│");
            System.out.println("│" + " ".repeat(2) + "4. Xem danh sach hoa don" + " ".repeat(width - 2 - 2 - 24) + "│");
            System.out.println("│" + " ".repeat(2) + "5. Xem hoa don cho thanh toan" + " ".repeat(width - 2 - 2 - 28) + "│");
            System.out.println("│" + " ".repeat(2) + "6. Xem hoa don da thanh toan" + " ".repeat(width - 2 - 2 - 28) + "│");
            System.out.println("│" + " ".repeat(2) + "7. Thong ke hoa don" + " ".repeat(width - 2 - 2 - 20) + "│");
            System.out.println("│" + " ".repeat(2) + "0. Quay lai" + " ".repeat(width - 2 - 2 - 11) + "│");
            System.out.println("└" + "─".repeat(width - 2) + "┘");
            
            int choice = getIntInput("Chon chuc nang: ");
            
            switch (choice) {
                case 1:
                    createNewOrder();
                    break;
                case 2:
                    processPayment();
                    break;
                case 3:
                    refundOrder();
                    break;
                case 4:
                    listOrders();
                    break;
                case 5:
                    listPendingOrders();
                    break;
                case 6:
                    listPaidOrders();
                    break;
                case 7:
                    showOrderStatistics();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
    
    /**
     * Quản lý khách hàng
     */
    private void manageCustomers() {
        while (true) {
            int width = 50;
            System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
            System.out.println("│" + centerText("QUAN LY KHACH HANG", width - 2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "1. Them khach hang moi" + " ".repeat(width - 2 - 2 - 20) + "│");
            System.out.println("│" + " ".repeat(2) + "2. Cap nhat thong tin khach hang" + " ".repeat(width - 2 - 2 - 28) + "│");
            System.out.println("│" + " ".repeat(2) + "3. Tim kiem khach hang" + " ".repeat(width - 2 - 2 - 22) + "│");
            System.out.println("│" + " ".repeat(2) + "4. Xem danh sach khach hang" + " ".repeat(width - 2 - 2 - 26) + "│");
            System.out.println("│" + " ".repeat(2) + "5. Xem khach hang VIP" + " ".repeat(width - 2 - 2 - 20) + "│");
            System.out.println("│" + " ".repeat(2) + "6. Xem khach hang co sinh nhat" + " ".repeat(width - 2 - 2 - 28) + "│");
            System.out.println("│" + " ".repeat(2) + "7. Cap nhat diem thuong" + " ".repeat(width - 2 - 2 - 22) + "│");
            System.out.println("│" + " ".repeat(2) + "8. Thong ke khach hang" + " ".repeat(width - 2 - 2 - 22) + "│");
            System.out.println("│" + " ".repeat(2) + "0. Quay lai" + " ".repeat(width - 2 - 2 - 11) + "│");
            System.out.println("└" + "─".repeat(width - 2) + "┘");
            
            int choice = getIntInput("Chon chuc nang: ");
            
            switch (choice) {
                case 1:
                    addNewCustomer();
                    break;
                case 2:
                    updateCustomer();
                    break;
                case 3:
                    searchCustomer();
                    break;
                case 4:
                    listCustomers();
                    break;
                case 5:
                    listVipCustomers();
                    break;
                case 6:
                    listCustomersWithBirthday();
                    break;
                case 7:
                    updateCustomerPoints();
                    break;
                case 8:
                    showCustomerStatistics();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
    
    /**
     * Quản lý báo cáo thống kê
     */
    private void manageReports() {
        while (true) {
            int width = 50;
            System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
            System.out.println("│" + centerText("BAO CAO THONG KE", width - 2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "1. Bao cao doanh thu" + " ".repeat(width - 2 - 2 - 20) + "│");
            System.out.println("│" + " ".repeat(2) + "2. Bao cao phien su dung" + " ".repeat(width - 2 - 2 - 24) + "│");
            System.out.println("│" + " ".repeat(2) + "3. Bao cao khach hang" + " ".repeat(width - 2 - 2 - 22) + "│");
            System.out.println("│" + " ".repeat(2) + "4. Bao cao tong quan" + " ".repeat(width - 2 - 2 - 20) + "│");
            System.out.println("│" + " ".repeat(2) + "5. Bao cao hang ngay" + " ".repeat(width - 2 - 2 - 20) + "│");
            System.out.println("│" + " ".repeat(2) + "6. Bao cao hang thang" + " ".repeat(width - 2 - 2 - 22) + "│");
            System.out.println("│" + " ".repeat(2) + "7. Xuat bao cao ra file" + " ".repeat(width - 2 - 2 - 22) + "│");
            System.out.println("│" + " ".repeat(2) + "8. So sanh doanh thu" + " ".repeat(width - 2 - 2 - 20) + "│");
            System.out.println("│" + " ".repeat(2) + "0. Quay lai" + " ".repeat(width - 2 - 2 - 11) + "│");
            System.out.println("└" + "─".repeat(width - 2) + "┘");
            
            int choice = getIntInput("Chon chuc nang: ");
            
            switch (choice) {
                case 1:
                    showRevenueReport();
                    break;
                case 2:
                    showSessionReport();
                    break;
                case 3:
                    showCustomerReport();
                    break;
                case 4:
                    showSystemReport();
                    break;
                case 5:
                    showDailyReports();
                    break;
                case 6:
                    showMonthlyReports();
                    break;
                case 7:
                    exportReports();
                    break;
                case 8:
                    showRevenueComparison();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
    
    /**
     * Quản lý máy tính
     */
    private void manageComputers() {
        while (true) {
            int width = 50;
            System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
            System.out.println("│" + centerText("QUAN LY MAY TINH", width - 2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "1. Them may moi" + " ".repeat(width - 2 - 2 - 16) + "│");
            System.out.println("│" + " ".repeat(2) + "2. Cap nhat thong tin may" + " ".repeat(width - 2 - 2 - 26) + "│");
            System.out.println("│" + " ".repeat(2) + "3. Thay doi trang thai may" + " ".repeat(width - 2 - 2 - 25) + "│");
            System.out.println("│" + " ".repeat(2) + "4. Xem danh sach may" + " ".repeat(width - 2 - 2 - 21) + "│");
            System.out.println("│" + " ".repeat(2) + "5. Len lich bao tri" + " ".repeat(width - 2 - 2 - 19) + "│");
            System.out.println("│" + " ".repeat(2) + "6. Hoan thanh bao tri" + " ".repeat(width - 2 - 2 - 22) + "│");
            System.out.println("│" + " ".repeat(2) + "7. Thong ke may tinh" + " ".repeat(width - 2 - 2 - 20) + "│");
            System.out.println("│" + " ".repeat(2) + "0. Quay lai" + " ".repeat(width - 2 - 2 - 11) + "│");
            System.out.println("└" + "─".repeat(width - 2) + "┘");
            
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
     * Thêm máy tính mới
     */
    private void addNewComputer() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("THEM MAY TINH MOI", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        String computerCode = getStringInput("│ Ma may tinh: ");
        if (computerService.isComputerCodeExists(computerCode)) {
            System.out.println("└" + "─".repeat(width - 2) + "┘");
            showWarningBox("Ma may tinh da ton tai!");
            return;
        }
        
        String name = getStringInput("│ Ten may: ");
        String location = getStringInput("│ Vi tri: ");
        String specifications = getStringInput("│ Cau hinh: ");
        double hourlyRate = getDoubleInput("│ Gia theo gio: ");
        
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        Computer computer = new Computer(computerCode, name, location, BigDecimal.valueOf(hourlyRate));
        computer.setSpecifications(specifications);
        
        if (computerService.addComputer(computer)) {
            showSuccessBox("Them may tinh thanh cong!");
        } else {
            showErrorBox("Loi khi them may tinh!");
        }
    }
    
    /**
     * Cập nhật thông tin máy tính
     */
    private void updateComputer() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("CAP NHAT THONG TIN MAY TINH");
        System.out.println("-".repeat(50));
        
        listComputers();
        long computerId = getLongInput("ID may can cap nhat: ");
        
        Computer computer = computerService.getComputerById(computerId);
        if (computer == null) {
            System.out.println("Khong tim thay may tinh!");
            return;
        }
        
        System.out.println("Thong tin hien tai:");
        System.out.println("Ten: " + computer.getName());
        System.out.println("Vi tri: " + computer.getLocation());
        System.out.println("Cau hinh: " + computer.getSpecifications());
        System.out.println("Gia/gio: " + computer.getHourlyRate());
        
        String newName = getStringInput("Ten moi (Enter de giu nguyen): ");
        if (!newName.trim().isEmpty()) {
            computer.setName(newName);
        }
        
        String newLocation = getStringInput("Vi tri moi (Enter de giu nguyen): ");
        if (!newLocation.trim().isEmpty()) {
            computer.setLocation(newLocation);
        }
        
        String newSpecs = getStringInput("Cau hinh moi (Enter de giu nguyen): ");
        if (!newSpecs.trim().isEmpty()) {
            computer.setSpecifications(newSpecs);
        }
        
        String newRateStr = getStringInput("Gia moi (Enter de giu nguyen): ");
        if (!newRateStr.trim().isEmpty()) {
            try {
                double newRate = Double.parseDouble(newRateStr);
                computer.setHourlyRate(BigDecimal.valueOf(newRate));
            } catch (NumberFormatException e) {
                System.out.println("Gia khong hop le!");
                return;
            }
        }
        
        if (computerService.updateComputer(computer)) {
            System.out.println("Cap nhat may tinh thanh cong!");
        } else {
            System.out.println("Loi khi cap nhat may tinh!");
        }
    }
    
    /**
     * Thay đổi trạng thái máy tính
     */
    private void changeComputerStatus() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("THAY DOI TRANG THAI MAY TINH");
        System.out.println("-".repeat(50));
        
        listComputers();
        long computerId = getLongInput("ID may: ");
        
        Computer computer = computerService.getComputerById(computerId);
        if (computer == null) {
            System.out.println("Khong tim thay may tinh!");
            return;
        }
        
        System.out.println("Trang thai hien tai: " + computer.getStatus().getDisplayName());
        System.out.println("Trang thai moi:");
        System.out.println("1. San sang");
        System.out.println("2. Dang su dung");
        System.out.println("3. Bao tri");
        System.out.println("4. Tat may");
        
        int statusChoice = getIntInput("Chon trang thai: ");
        ComputerStatus newStatus;
        
        switch (statusChoice) {
            case 1: newStatus = ComputerStatus.AVAILABLE; break;
            case 2: newStatus = ComputerStatus.OCCUPIED; break;
            case 3: newStatus = ComputerStatus.MAINTENANCE; break;
            case 4: newStatus = ComputerStatus.OFFLINE; break;
            default:
                System.out.println("Lua chon khong hop le!");
                return;
        }
        
        if (computerService.changeComputerStatus(computerId, newStatus)) {
            System.out.println("Thay doi trang thai thanh cong!");
        } else {
            System.out.println("Loi khi thay doi trang thai!");
        }
    }
    
    /**
     * Hiển thị danh sách máy tính
     */
    private void listComputers() {
        int width = 80;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("DANH SACH MAY TINH", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        List<Computer> computers = computerService.getAllComputers();
        if (computers.isEmpty()) {
            System.out.println("│" + centerText("Khong co may tinh nao!", width - 2) + "│");
        } else {
            System.out.println("│" + " ".repeat(2) + "ID" + " ".repeat(2) + "│" + " ".repeat(2) + "Ma may" + " ".repeat(6) + "│" + " ".repeat(2) + "Ten may" + " ".repeat(11) + "│" + " ".repeat(2) + "Vi tri" + " ".repeat(7) + "│" + " ".repeat(2) + "Gia/gio" + " ".repeat(4) + "│" + " ".repeat(2) + "Trang thai" + " ".repeat(4) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            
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
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "Tong cong: " + computers.size() + " may tinh" + " ".repeat(width - 2 - 2 - 20 - computers.size()/10) + "│");
        }
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Lên lịch bảo trì
     */
    private void scheduleMaintenance() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("LEN LICH BAO TRI");
        System.out.println("-".repeat(50));
        
        listComputers();
        long computerId = getLongInput("ID may can bao tri: ");
        
        Computer computer = computerService.getComputerById(computerId);
        if (computer == null) {
            System.out.println("Khong tim thay may tinh!");
            return;
        }
        
        System.out.println("May tinh: " + computer.getComputerCode() + " - " + computer.getName());
        System.out.println("Lich bao tri hien tai: " + 
            (computer.getNextMaintenance() != null ? computer.getNextMaintenance() : "Chua co"));
        
        String dateStr = getStringInput("Ngay bao tri (yyyy-MM-dd): ");
        try {
            LocalDate maintenanceDate = LocalDate.parse(dateStr);
            if (computerService.scheduleMaintenance(computerId, maintenanceDate)) {
                System.out.println("Len lich bao tri thanh cong!");
            } else {
                System.out.println("Loi khi len lich bao tri!");
            }
        } catch (Exception e) {
            System.out.println("Dinh dang ngay khong hop le!");
        }
    }
    
    /**
     * Hoàn thành bảo trì
     */
    private void completeMaintenance() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("HOAN THANH BAO TRI");
        System.out.println("-".repeat(50));
        
        List<Computer> maintenanceComputers = computerService.getComputersNeedingMaintenance();
        if (maintenanceComputers.isEmpty()) {
            System.out.println("Khong co may tinh nao can bao tri!");
            return;
        }
        
        System.out.println("May tinh can bao tri:");
        for (Computer computer : maintenanceComputers) {
            System.out.println("ID: " + computer.getId() + " - " + computer.getComputerCode() + 
                " - " + computer.getName() + " (Ngay: " + computer.getNextMaintenance() + ")");
        }
        
        long computerId = getLongInput("ID may da bao tri xong: ");
        if (computerService.completeMaintenance(computerId)) {
            System.out.println("Hoan thanh bao tri thanh cong!");
        } else {
            System.out.println("Loi khi hoan thanh bao tri!");
        }
    }
    
    /**
     * Hiển thị thống kê máy tính
     */
    private void showComputerStatistics() {
        int width = 60;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("THONG KE MAY TINH", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        ComputerStatistics stats = computerService.getComputerStatistics();
        
        System.out.println("│" + " ".repeat(2) + "Tong so may tinh: " + String.format("%-" + (width - 2 - 2 - 20) + "d", stats.getTotalComputers()) + "│");
        System.out.println("│" + " ".repeat(2) + "San sang: " + String.format("%-" + (width - 2 - 2 - 12) + "d", stats.getAvailableComputers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Dang su dung: " + String.format("%-" + (width - 2 - 2 - 16) + "d", stats.getOccupiedComputers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Bao tri: " + String.format("%-" + (width - 2 - 2 - 12) + "d", stats.getMaintenanceComputers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Tat may: " + String.format("%-" + (width - 2 - 2 - 12) + "d", stats.getOfflineComputers()) + "│");
        
        if (stats.getTotalComputers() > 0) {
            double utilizationRate = (double) stats.getOccupiedComputers() / stats.getTotalComputers() * 100;
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "Ty le su dung: " + String.format("%-" + (width - 2 - 2 - 18) + ".1f", utilizationRate) + "% │");
        }
        
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    // ============================================
    // SESSION MANAGEMENT METHODS
    // ============================================
    
    /**
     * Bắt đầu phiên sử dụng mới
     */
    private void startNewSession() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("BAT DAU PHIEN MOI", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        // Hiển thị danh sách máy tính có sẵn
        List<Computer> availableComputers = computerService.getAvailableComputers();
        if (availableComputers.isEmpty()) {
            System.out.println("└" + "─".repeat(width - 2) + "┘");
            showWarningBox("Khong co may tinh nao san sang!");
            return;
        }
        
        System.out.println("│ Danh sach may tinh san sang:");
        for (Computer computer : availableComputers) {
            System.out.println("│ " + computer.getId() + ". " + computer.getName() + " - " + computer.getLocation());
        }
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        long computerId = getLongInput("Chon may tinh (ID): ");
        Computer selectedComputer = computerService.getComputerById(computerId);
        
        if (selectedComputer == null) {
            showErrorBox("May tinh khong ton tai!");
            return;
        }
        
        if (sessionService.isComputerInUse(computerId)) {
            showWarningBox("May tinh dang duoc su dung!");
            return;
        }
        
        Long customerId = null;
        String customerInput = getStringInput("Ma khach hang (de trong neu khach le): ");
        if (!customerInput.trim().isEmpty()) {
            try {
                customerId = Long.parseLong(customerInput);
            } catch (NumberFormatException e) {
                showWarningBox("Ma khach hang khong hop le!");
                return;
            }
        }
        
        String sessionCode = sessionService.generateSessionCode();
        
        if (sessionService.startSession(sessionCode, computerId, customerId, selectedComputer.getHourlyRate(), 1)) {
            showSuccessBox("Bat dau phien thanh cong! Ma phien: " + sessionCode);
        } else {
            showErrorBox("Loi khi bat dau phien!");
        }
    }
    
    /**
     * Kết thúc phiên sử dụng
     */
    private void endSession() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("KET THUC PHIEN", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        String sessionCode = getStringInput("│ Ma phien: ");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        ComputerSession session = sessionService.findSessionByCode(sessionCode);
        if (session == null) {
            showErrorBox("Khong tim thay phien su dung!");
            return;
        }
        
        if (session.getStatus() != SessionStatus.ACTIVE) {
            showWarningBox("Phien su dung khong dang hoat dong!");
            return;
        }
        
        if (sessionService.endSession(session.getId())) {
            // Tính toán chi phí
            sessionService.calculateSessionCost(session.getId());
            session = sessionService.findSessionById(session.getId());
            
            showSuccessBox("Ket thuc phien thanh cong!");
            System.out.println("Thoi gian su dung: " + session.getTotalHours() + " gio");
            System.out.println("Tong tien: " + formatCurrency(session.getTotalAmount().doubleValue()));
        } else {
            showErrorBox("Loi khi ket thuc phien!");
        }
    }
    
    /**
     * Hủy phiên sử dụng
     */
    private void cancelSession() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("HUY PHIEN", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        String sessionCode = getStringInput("│ Ma phien: ");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        ComputerSession session = sessionService.findSessionByCode(sessionCode);
        if (session == null) {
            showErrorBox("Khong tim thay phien su dung!");
            return;
        }
        
        if (session.getStatus() != SessionStatus.ACTIVE) {
            showWarningBox("Phien su dung khong dang hoat dong!");
            return;
        }
        
        if (sessionService.cancelSession(session.getId())) {
            showSuccessBox("Huy phien thanh cong!");
        } else {
            showErrorBox("Loi khi huy phien!");
        }
    }
    
    /**
     * Hiển thị danh sách phiên sử dụng
     */
    private void listSessions() {
        int width = 80;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("DANH SACH PHIEN SU DUNG", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        List<ComputerSession> sessions = sessionService.getAllSessions();
        if (sessions.isEmpty()) {
            System.out.println("│" + centerText("Khong co phien su dung nao!", width - 2) + "│");
        } else {
            System.out.println("│" + " ".repeat(2) + "ID" + " ".repeat(2) + "│" + " ".repeat(2) + "Ma phien" + " ".repeat(4) + "│" + " ".repeat(2) + "May tinh" + " ".repeat(4) + "│" + " ".repeat(2) + "Khach hang" + " ".repeat(2) + "│" + " ".repeat(2) + "Thoi gian" + " ".repeat(4) + "│" + " ".repeat(2) + "Tong tien" + " ".repeat(2) + "│" + " ".repeat(2) + "Trang thai" + " ".repeat(2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            
            for (ComputerSession session : sessions) {
                System.out.printf("│ %-4d │ %-12s │ %-12d │ %-12s │ %-12s │ %-12s │ %-12s │%n",
                    session.getId(),
                    session.getSessionCode(),
                    session.getComputerId(),
                    session.getCustomerId() != null ? session.getCustomerId().toString() : "Khach le",
                    session.getTotalHours() != null ? session.getTotalHours().toString() + "h" : "0h",
                    session.getTotalAmount() != null ? formatCurrency(session.getTotalAmount().doubleValue()) : "0 VND",
                    session.getStatus().getDisplayName()
                );
            }
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "Tong cong: " + sessions.size() + " phien su dung" + " ".repeat(width - 2 - 2 - 20 - sessions.size()/10) + "│");
        }
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Hiển thị phiên sử dụng đang hoạt động
     */
    private void listActiveSessions() {
        int width = 80;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("PHIEN DANG HOAT DONG", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        List<ComputerSession> activeSessions = sessionService.getSessionsByStatus(SessionStatus.ACTIVE);
        if (activeSessions.isEmpty()) {
            System.out.println("│" + centerText("Khong co phien nao dang hoat dong!", width - 2) + "│");
        } else {
            System.out.println("│" + " ".repeat(2) + "ID" + " ".repeat(2) + "│" + " ".repeat(2) + "Ma phien" + " ".repeat(4) + "│" + " ".repeat(2) + "May tinh" + " ".repeat(4) + "│" + " ".repeat(2) + "Khach hang" + " ".repeat(2) + "│" + " ".repeat(2) + "Bat dau" + " ".repeat(6) + "│" + " ".repeat(2) + "Gia/gio" + " ".repeat(4) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            
            for (ComputerSession session : activeSessions) {
                System.out.printf("│ %-4d │ %-12s │ %-12d │ %-12s │ %-12s │ %-12s │%n",
                    session.getId(),
                    session.getSessionCode(),
                    session.getComputerId(),
                    session.getCustomerId() != null ? session.getCustomerId().toString() : "Khach le",
                    session.getStartTime().toString().substring(0, 16),
                    formatCurrency(session.getHourlyRate().doubleValue())
                );
            }
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "Tong cong: " + activeSessions.size() + " phien dang hoat dong" + " ".repeat(width - 2 - 2 - 25 - activeSessions.size()/10) + "│");
        }
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Hiển thị thống kê phiên sử dụng
     */
    private void showSessionStatistics() {
        int width = 60;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("THONG KE PHIEN SU DUNG", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        SessionStatistics stats = sessionService.getSessionStatistics();
        
        System.out.println("│" + " ".repeat(2) + "Tong so phien: " + String.format("%-" + (width - 2 - 2 - 18) + "d", stats.getTotalSessions()) + "│");
        System.out.println("│" + " ".repeat(2) + "Dang hoat dong: " + String.format("%-" + (width - 2 - 2 - 20) + "d", stats.getActiveSessions()) + "│");
        System.out.println("│" + " ".repeat(2) + "Da hoan thanh: " + String.format("%-" + (width - 2 - 2 - 20) + "d", stats.getCompletedSessions()) + "│");
        System.out.println("│" + " ".repeat(2) + "Da huy: " + String.format("%-" + (width - 2 - 2 - 12) + "d", stats.getCancelledSessions()) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "Tong doanh thu: " + String.format("%-" + (width - 2 - 2 - 20) + "s", formatCurrency(stats.getTotalRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong gio su dung: " + String.format("%-" + (width - 2 - 2 - 22) + "s", stats.getTotalHours().toString() + "h") + "│");
        System.out.println("│" + " ".repeat(2) + "Thoi gian TB/phien: " + String.format("%-" + (width - 2 - 2 - 26) + "s", stats.getAverageSessionDuration().toString() + "h") + "│");
        
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    // ============================================
    // ORDER MANAGEMENT METHODS
    // ============================================
    
    /**
     * Tạo hóa đơn mới
     */
    private void createNewOrder() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("TAO HOA DON MOI", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        Long customerId = null;
        String customerInput = getStringInput("│ Ma khach hang (de trong neu khach le): ");
        if (!customerInput.trim().isEmpty()) {
            try {
                customerId = Long.parseLong(customerInput);
            } catch (NumberFormatException e) {
                System.out.println("└" + "─".repeat(width - 2) + "┘");
                showWarningBox("Ma khach hang khong hop le!");
                return;
            }
        }
        
        Long sessionId = null;
        String sessionInput = getStringInput("│ Ma phien su dung (de trong neu khong co): ");
        if (!sessionInput.trim().isEmpty()) {
            try {
                sessionId = Long.parseLong(sessionInput);
            } catch (NumberFormatException e) {
                System.out.println("└" + "─".repeat(width - 2) + "┘");
                showWarningBox("Ma phien su dung khong hop le!");
                return;
            }
        }
        
        System.out.println("│ Loai hoa don:");
        System.out.println("│ 1. Hoa don net");
        System.out.println("│ 2. Hoa don dich vu");
        System.out.println("│ 3. Hoa don hon hop");
        int orderTypeChoice = getIntInput("│ Chon loai hoa don: ");
        
        OrderType orderType;
        switch (orderTypeChoice) {
            case 1: orderType = OrderType.NET; break;
            case 2: orderType = OrderType.SERVICE; break;
            case 3: orderType = OrderType.MIXED; break;
            default:
                System.out.println("└" + "─".repeat(width - 2) + "┘");
                showErrorBox("Lua chon loai hoa don khong hop le!");
                return;
        }
        
        double totalAmount = getDoubleInput("│ Tong tien: ");
        String note = getStringInput("│ Ghi chu (de trong neu khong co): ");
        
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        String orderCode = orderService.generateOrderCode();
        
        if (orderService.createOrder(orderCode, customerId, sessionId, orderType, 
                                   BigDecimal.valueOf(totalAmount), 1)) {
            showSuccessBox("Tao hoa don thanh cong! Ma hoa don: " + orderCode);
        } else {
            showErrorBox("Loi khi tao hoa don!");
        }
    }
    
    /**
     * Thanh toán hóa đơn
     */
    private void processPayment() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("THANH TOAN HOA DON", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        String orderCode = getStringInput("│ Ma hoa don: ");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        Order order = orderService.findOrderByCode(orderCode);
        if (order == null) {
            showErrorBox("Khong tim thay hoa don!");
            return;
        }
        
        if (order.getPaymentStatus() != PaymentStatus.PENDING) {
            showWarningBox("Hoa don khong o trang thai cho thanh toan!");
            return;
        }
        
        System.out.println("Phuong thuc thanh toan:");
        System.out.println("1. Tien mat");
        System.out.println("2. The");
        System.out.println("3. Vi MoMo");
        System.out.println("4. Chuyen khoan");
        int paymentChoice = getIntInput("Chon phuong thuc: ");
        
        PaymentMethod paymentMethod;
        switch (paymentChoice) {
            case 1: paymentMethod = PaymentMethod.CASH; break;
            case 2: paymentMethod = PaymentMethod.CARD; break;
            case 3: paymentMethod = PaymentMethod.MOMO; break;
            case 4: paymentMethod = PaymentMethod.BANKING; break;
            default:
                showErrorBox("Lua chon phuong thuc thanh toan khong hop le!");
                return;
        }
        
        String note = getStringInput("Ghi chu thanh toan (de trong neu khong co): ");
        
        if (orderService.processPayment(order.getId(), paymentMethod, note)) {
            showSuccessBox("Thanh toan hoa don thanh cong!");
        } else {
            showErrorBox("Loi khi thanh toan hoa don!");
        }
    }
    
    /**
     * Hoàn tiền hóa đơn
     */
    private void refundOrder() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("HOAN TIEN HOA DON", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        String orderCode = getStringInput("│ Ma hoa don: ");
        String reason = getStringInput("│ Ly do hoan tien: ");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        Order order = orderService.findOrderByCode(orderCode);
        if (order == null) {
            showErrorBox("Khong tim thay hoa don!");
            return;
        }
        
        if (order.getPaymentStatus() != PaymentStatus.PAID) {
            showWarningBox("Hoa don chua duoc thanh toan!");
            return;
        }
        
        if (orderService.refundOrder(order.getId(), reason)) {
            showSuccessBox("Hoan tien hoa don thanh cong!");
        } else {
            showErrorBox("Loi khi hoan tien hoa don!");
        }
    }
    
    /**
     * Hiển thị danh sách hóa đơn
     */
    private void listOrders() {
        int width = 80;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("DANH SACH HOA DON", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        List<Order> orders = orderService.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("│" + centerText("Khong co hoa don nao!", width - 2) + "│");
        } else {
            System.out.println("│" + " ".repeat(2) + "ID" + " ".repeat(2) + "│" + " ".repeat(2) + "Ma hoa don" + " ".repeat(2) + "│" + " ".repeat(2) + "Khach hang" + " ".repeat(2) + "│" + " ".repeat(2) + "Loai" + " ".repeat(4) + "│" + " ".repeat(2) + "Tong tien" + " ".repeat(2) + "│" + " ".repeat(2) + "Trang thai" + " ".repeat(2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            
            for (Order order : orders) {
                System.out.printf("│ %-4d │ %-12s │ %-12s │ %-12s │ %-12s │ %-12s │%n",
                    order.getId(),
                    order.getOrderCode(),
                    order.getCustomerId() != null ? order.getCustomerId().toString() : "Khach le",
                    order.getOrderType().getDisplayName(),
                    formatCurrency(order.getFinalAmount().doubleValue()),
                    order.getPaymentStatus().getDisplayName()
                );
            }
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "Tong cong: " + orders.size() + " hoa don" + " ".repeat(width - 2 - 2 - 15 - orders.size()/10) + "│");
        }
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Hiển thị hóa đơn chờ thanh toán
     */
    private void listPendingOrders() {
        int width = 80;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("HOA DON CHO THANH TOAN", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        List<Order> pendingOrders = orderService.getPendingOrders();
        if (pendingOrders.isEmpty()) {
            System.out.println("│" + centerText("Khong co hoa don nao cho thanh toan!", width - 2) + "│");
        } else {
            System.out.println("│" + " ".repeat(2) + "ID" + " ".repeat(2) + "│" + " ".repeat(2) + "Ma hoa don" + " ".repeat(2) + "│" + " ".repeat(2) + "Khach hang" + " ".repeat(2) + "│" + " ".repeat(2) + "Loai" + " ".repeat(4) + "│" + " ".repeat(2) + "Tong tien" + " ".repeat(2) + "│" + " ".repeat(2) + "Ngay tao" + " ".repeat(4) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            
            for (Order order : pendingOrders) {
                System.out.printf("│ %-4d │ %-12s │ %-12s │ %-12s │ %-12s │ %-12s │%n",
                    order.getId(),
                    order.getOrderCode(),
                    order.getCustomerId() != null ? order.getCustomerId().toString() : "Khach le",
                    order.getOrderType().getDisplayName(),
                    formatCurrency(order.getFinalAmount().doubleValue()),
                    order.getCreatedAt().toString().substring(0, 16)
                );
            }
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "Tong cong: " + pendingOrders.size() + " hoa don cho thanh toan" + " ".repeat(width - 2 - 2 - 25 - pendingOrders.size()/10) + "│");
        }
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Hiển thị hóa đơn đã thanh toán
     */
    private void listPaidOrders() {
        int width = 80;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("HOA DON DA THANH TOAN", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        List<Order> paidOrders = orderService.getPaidOrders();
        if (paidOrders.isEmpty()) {
            System.out.println("│" + centerText("Khong co hoa don nao da thanh toan!", width - 2) + "│");
        } else {
            System.out.println("│" + " ".repeat(2) + "ID" + " ".repeat(2) + "│" + " ".repeat(2) + "Ma hoa don" + " ".repeat(2) + "│" + " ".repeat(2) + "Khach hang" + " ".repeat(2) + "│" + " ".repeat(2) + "Loai" + " ".repeat(4) + "│" + " ".repeat(2) + "Tong tien" + " ".repeat(2) + "│" + " ".repeat(2) + "Phuong thuc" + " ".repeat(2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            
            for (Order order : paidOrders) {
                System.out.printf("│ %-4d │ %-12s │ %-12s │ %-12s │ %-12s │ %-12s │%n",
                    order.getId(),
                    order.getOrderCode(),
                    order.getCustomerId() != null ? order.getCustomerId().toString() : "Khach le",
                    order.getOrderType().getDisplayName(),
                    formatCurrency(order.getFinalAmount().doubleValue()),
                    order.getPaymentMethod().getDisplayName()
                );
            }
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "Tong cong: " + paidOrders.size() + " hoa don da thanh toan" + " ".repeat(width - 2 - 2 - 25 - paidOrders.size()/10) + "│");
        }
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Hiển thị thống kê hóa đơn
     */
    private void showOrderStatistics() {
        int width = 60;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("THONG KE HOA DON", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        OrderStatistics stats = orderService.getOrderStatistics();
        
        System.out.println("│" + " ".repeat(2) + "Tong so hoa don: " + String.format("%-" + (width - 2 - 2 - 20) + "d", stats.getTotalOrders()) + "│");
        System.out.println("│" + " ".repeat(2) + "Cho thanh toan: " + String.format("%-" + (width - 2 - 2 - 20) + "d", stats.getPendingOrders()) + "│");
        System.out.println("│" + " ".repeat(2) + "Da thanh toan: " + String.format("%-" + (width - 2 - 2 - 20) + "d", stats.getPaidOrders()) + "│");
        System.out.println("│" + " ".repeat(2) + "Da hoan tien: " + String.format("%-" + (width - 2 - 2 - 20) + "d", stats.getRefundedOrders()) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "Tong doanh thu: " + String.format("%-" + (width - 2 - 2 - 20) + "s", formatCurrency(stats.getTotalRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Tien cho thanh toan: " + String.format("%-" + (width - 2 - 2 - 25) + "s", formatCurrency(stats.getPendingAmount().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Tien da thanh toan: " + String.format("%-" + (width - 2 - 2 - 25) + "s", formatCurrency(stats.getPaidAmount().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Tien da hoan: " + String.format("%-" + (width - 2 - 2 - 20) + "s", formatCurrency(stats.getRefundedAmount().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Gia tri TB/hoa don: " + String.format("%-" + (width - 2 - 2 - 25) + "s", formatCurrency(stats.getAverageOrderValue().doubleValue())) + "│");
        
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    // ============================================
    // CUSTOMER MANAGEMENT METHODS
    // ============================================
    
    /**
     * Thêm khách hàng mới
     */
    private void addNewCustomer() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("THEM KHACH HANG MOI", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        String fullName = getStringInput("│ Ho ten: ");
        String phone = getStringInput("│ So dien thoai: ");
        String email = getStringInput("│ Email (de trong neu khong co): ");
        
        System.out.println("│ Ngay sinh (dd/mm/yyyy) hoac de trong:");
        String birthDateStr = getStringInput("│ ");
        LocalDate dateOfBirth = null;
        if (!birthDateStr.trim().isEmpty()) {
            try {
                String[] parts = birthDateStr.split("/");
                if (parts.length == 3) {
                    dateOfBirth = LocalDate.of(
                        Integer.parseInt(parts[2]),
                        Integer.parseInt(parts[1]),
                        Integer.parseInt(parts[0])
                    );
                }
            } catch (Exception e) {
                System.out.println("└" + "─".repeat(width - 2) + "┘");
                showWarningBox("Dinh dang ngay sinh khong hop le!");
                return;
            }
        }
        
        String address = getStringInput("│ Dia chi (de trong neu khong co): ");
        
        System.out.println("│ Loai thanh vien:");
        System.out.println("│ 1. Thanh vien thuong");
        System.out.println("│ 2. Thanh vien VIP");
        System.out.println("│ 3. Thanh vien Premium");
        int membershipChoice = getIntInput("│ Chon loai thanh vien: ");
        
        MembershipType membershipType;
        switch (membershipChoice) {
            case 1: membershipType = MembershipType.REGULAR; break;
            case 2: membershipType = MembershipType.VIP; break;
            case 3: membershipType = MembershipType.PREMIUM; break;
            default:
                System.out.println("└" + "─".repeat(width - 2) + "┘");
                showErrorBox("Lua chon loai thanh vien khong hop le!");
                return;
        }
        
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        String customerCode = customerService.generateCustomerCode();
        
        if (customerService.addCustomer(customerCode, fullName, phone, email, 
                                      dateOfBirth, address, membershipType)) {
            showSuccessBox("Them khach hang thanh cong! Ma khach hang: " + customerCode);
        } else {
            showErrorBox("Loi khi them khach hang!");
        }
    }
    
    /**
     * Cập nhật thông tin khách hàng
     */
    private void updateCustomer() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("CAP NHAT KHACH HANG", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        String customerCode = getStringInput("│ Ma khach hang: ");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        Customer customer = customerService.findCustomerByCode(customerCode);
        if (customer == null) {
            showErrorBox("Khong tim thay khach hang!");
            return;
        }
        
        System.out.println("Thong tin hien tai:");
        System.out.println("Ho ten: " + customer.getFullName());
        System.out.println("So dien thoai: " + customer.getPhone());
        System.out.println("Email: " + (customer.getEmail() != null ? customer.getEmail() : "Khong co"));
        System.out.println("Dia chi: " + (customer.getAddress() != null ? customer.getAddress() : "Khong co"));
        System.out.println("Loai thanh vien: " + customer.getMembershipType().getDisplayName());
        System.out.println("Diem thuong: " + customer.getPoints());
        System.out.println("Tong chi tieu: " + formatCurrency(customer.getTotalSpent().doubleValue()));
        
        System.out.println("\nNhap thong tin moi (de trong neu khong thay doi):");
        String newFullName = getStringInput("Ho ten moi: ");
        if (!newFullName.trim().isEmpty()) {
            customer.setFullName(newFullName);
        }
        
        String newPhone = getStringInput("So dien thoai moi: ");
        if (!newPhone.trim().isEmpty()) {
            customer.setPhone(newPhone);
        }
        
        String newEmail = getStringInput("Email moi: ");
        if (!newEmail.trim().isEmpty()) {
            customer.setEmail(newEmail);
        }
        
        String newAddress = getStringInput("Dia chi moi: ");
        if (!newAddress.trim().isEmpty()) {
            customer.setAddress(newAddress);
        }
        
        if (customerService.updateCustomer(customer)) {
            showSuccessBox("Cap nhat khach hang thanh cong!");
        } else {
            showErrorBox("Loi khi cap nhat khach hang!");
        }
    }
    
    /**
     * Tìm kiếm khách hàng
     */
    private void searchCustomer() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("TIM KIEM KHACH HANG", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        System.out.println("│ Tim kiem theo:");
        System.out.println("│ 1. Ten");
        System.out.println("│ 2. So dien thoai");
        System.out.println("│ 3. Ma khach hang");
        int searchChoice = getIntInput("│ Chon phuong thuc tim kiem: ");
        
        List<Customer> customers = List.of();
        
        switch (searchChoice) {
            case 1:
                String name = getStringInput("│ Nhap ten: ");
                customers = customerService.searchCustomersByName(name);
                break;
            case 2:
                String phone = getStringInput("│ Nhap so dien thoai: ");
                customers = customerService.searchCustomersByPhone(phone);
                break;
            case 3:
                String customerCode = getStringInput("│ Nhap ma khach hang: ");
                Customer customer = customerService.findCustomerByCode(customerCode);
                if (customer != null) {
                    customers = List.of(customer);
                }
                break;
            default:
                System.out.println("└" + "─".repeat(width - 2) + "┘");
                showErrorBox("Lua chon khong hop le!");
                return;
        }
        
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        if (customers.isEmpty()) {
            showWarningBox("Khong tim thay khach hang nao!");
        } else {
            displayCustomers(customers, "KET QUA TIM KIEM");
        }
    }
    
    /**
     * Hiển thị danh sách khách hàng
     */
    private void listCustomers() {
        displayCustomers(customerService.getAllCustomers(), "DANH SACH KHACH HANG");
    }
    
    /**
     * Hiển thị khách hàng VIP
     */
    private void listVipCustomers() {
        displayCustomers(customerService.getVipCustomers(), "KHACH HANG VIP");
    }
    
    /**
     * Hiển thị khách hàng có sinh nhật
     */
    private void listCustomersWithBirthday() {
        displayCustomers(customerService.getCustomersWithBirthdayThisMonth(), "KHACH HANG CO SINH NHAT TRONG THANG");
    }
    
    /**
     * Cập nhật điểm thưởng
     */
    private void updateCustomerPoints() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("CAP NHAT DIEM THUONG", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        String customerCode = getStringInput("│ Ma khach hang: ");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        Customer customer = customerService.findCustomerByCode(customerCode);
        if (customer == null) {
            showErrorBox("Khong tim thay khach hang!");
            return;
        }
        
        System.out.println("Diem thuong hien tai: " + customer.getPoints());
        System.out.println("1. Them diem");
        System.out.println("2. Su dung diem");
        System.out.println("3. Cap nhat diem");
        int choice = getIntInput("Chon hanh dong: ");
        
        int points = getIntInput("Nhap so diem: ");
        
        boolean success = false;
        switch (choice) {
            case 1:
                success = customerService.addCustomerPoints(customer.getId(), points);
                break;
            case 2:
                success = customerService.useCustomerPoints(customer.getId(), points);
                break;
            case 3:
                success = customerService.updateCustomerPoints(customer.getId(), points);
                break;
            default:
                showErrorBox("Lua chon khong hop le!");
                return;
        }
        
        if (success) {
            showSuccessBox("Cap nhat diem thuong thanh cong!");
        } else {
            showErrorBox("Loi khi cap nhat diem thuong!");
        }
    }
    
    /**
     * Hiển thị thống kê khách hàng
     */
    private void showCustomerStatistics() {
        int width = 60;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("THONG KE KHACH HANG", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        CustomerStatistics stats = customerService.getCustomerStatistics();
        
        System.out.println("│" + " ".repeat(2) + "Tong so khach hang: " + String.format("%-" + (width - 2 - 2 - 22) + "d", stats.getTotalCustomers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Dang hoat dong: " + String.format("%-" + (width - 2 - 2 - 20) + "d", stats.getActiveCustomers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Khong hoat dong: " + String.format("%-" + (width - 2 - 2 - 22) + "d", stats.getInactiveCustomers()) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "Thanh vien thuong: " + String.format("%-" + (width - 2 - 2 - 22) + "d", stats.getRegularMembers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Thanh vien VIP: " + String.format("%-" + (width - 2 - 2 - 20) + "d", stats.getVipMembers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Thanh vien Premium: " + String.format("%-" + (width - 2 - 2 - 24) + "d", stats.getPremiumMembers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Khach hang moi thang nay: " + String.format("%-" + (width - 2 - 2 - 28) + "d", stats.getNewCustomersThisMonth()) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "Tong doanh thu: " + String.format("%-" + (width - 2 - 2 - 20) + "s", formatCurrency(stats.getTotalRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Chi tieu TB/khach: " + String.format("%-" + (width - 2 - 2 - 24) + "s", formatCurrency(stats.getAverageSpending().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong diem thuong: " + String.format("%-" + (width - 2 - 2 - 22) + "d", stats.getTotalPoints()) + "│");
        System.out.println("│" + " ".repeat(2) + "Diem TB/khach: " + String.format("%-" + (width - 2 - 2 - 20) + "d", stats.getAveragePoints()) + "│");
        
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Hiển thị danh sách khách hàng với format đẹp
     */
    private void displayCustomers(List<Customer> customers, String title) {
        int width = 100;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText(title, width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        if (customers.isEmpty()) {
            System.out.println("│" + centerText("Khong co khach hang nao!", width - 2) + "│");
        } else {
            System.out.println("│" + " ".repeat(2) + "ID" + " ".repeat(2) + "│" + " ".repeat(2) + "Ma KH" + " ".repeat(2) + "│" + " ".repeat(2) + "Ho ten" + " ".repeat(8) + "│" + " ".repeat(2) + "SDT" + " ".repeat(6) + "│" + " ".repeat(2) + "Loai TV" + " ".repeat(4) + "│" + " ".repeat(2) + "Diem" + " ".repeat(2) + "│" + " ".repeat(2) + "Chi tieu" + " ".repeat(2) + "│" + " ".repeat(2) + "Trang thai" + " ".repeat(2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            
            for (Customer customer : customers) {
                System.out.printf("│ %-4d │ %-8s │ %-12s │ %-10s │ %-10s │ %-6d │ %-10s │ %-12s │%n",
                    customer.getId(),
                    customer.getCustomerCode(),
                    customer.getFullName().length() > 12 ? customer.getFullName().substring(0, 12) : customer.getFullName(),
                    customer.getPhone(),
                    customer.getMembershipType().getDisplayName(),
                    customer.getPoints(),
                    formatCurrency(customer.getTotalSpent().doubleValue()),
                    customer.isActive() ? "Hoat dong" : "Khong hoat dong"
                );
            }
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "Tong cong: " + customers.size() + " khach hang" + " ".repeat(width - 2 - 2 - 15 - customers.size()/10) + "│");
        }
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    // ============================================
    // REPORT MANAGEMENT METHODS
    // ============================================
    
    /**
     * Hiển thị báo cáo doanh thu
     */
    private void showRevenueReport() {
        int width = 70;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("BAO CAO DOANH THU", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        RevenueReport report = reportService.generateRevenueReport(LocalDate.now());
        
        System.out.println("│" + " ".repeat(2) + "Ngay bao cao: " + String.format("%-" + (width - 2 - 2 - 20) + "s", report.getReportDate().toString()) + "│");
        System.out.println("│" + " ".repeat(2) + "Thoi gian tao: " + String.format("%-" + (width - 2 - 2 - 20) + "s", report.getGeneratedAt().toString().substring(0, 16)) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "TONG QUAN:" + " ".repeat(width - 2 - 2 - 10) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong doanh thu: " + String.format("%-" + (width - 2 - 2 - 20) + "s", formatCurrency(report.getTotalRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Doanh thu thuc: " + String.format("%-" + (width - 2 - 2 - 20) + "s", formatCurrency(report.getNetRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong so hoa don: " + String.format("%-" + (width - 2 - 2 - 22) + "d", report.getTotalOrders()) + "│");
        System.out.println("│" + " ".repeat(2) + "Hoa don da thanh toan: " + String.format("%-" + (width - 2 - 2 - 26) + "d", report.getPaidOrders()) + "│");
        System.out.println("│" + " ".repeat(2) + "Hoa don cho thanh toan: " + String.format("%-" + (width - 2 - 2 - 28) + "d", report.getPendingOrders()) + "│");
        System.out.println("│" + " ".repeat(2) + "Hoa don da hoan: " + String.format("%-" + (width - 2 - 2 - 22) + "d", report.getRefundedOrders()) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "PHAN BO THEO PHUONG THUC:" + " ".repeat(width - 2 - 2 - 28) + "│");
        System.out.println("│" + " ".repeat(2) + "Tien mat: " + String.format("%-" + (width - 2 - 2 - 15) + "s", formatCurrency(report.getCashRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "The: " + String.format("%-" + (width - 2 - 2 - 10) + "s", formatCurrency(report.getCardRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "MoMo: " + String.format("%-" + (width - 2 - 2 - 12) + "s", formatCurrency(report.getMomoRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Chuyen khoan: " + String.format("%-" + (width - 2 - 2 - 18) + "s", formatCurrency(report.getBankingRevenue().doubleValue())) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "CHI TIET:" + " ".repeat(width - 2 - 2 - 10) + "│");
        System.out.println("│" + " ".repeat(2) + "Gia tri TB/hoa don: " + String.format("%-" + (width - 2 - 2 - 24) + "s", formatCurrency(report.getAverageOrderValue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Hoa don cao nhat: " + String.format("%-" + (width - 2 - 2 - 22) + "s", formatCurrency(report.getHighestOrderValue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Hoa don thap nhat: " + String.format("%-" + (width - 2 - 2 - 24) + "s", formatCurrency(report.getLowestOrderValue().doubleValue())) + "│");
        
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Hiển thị báo cáo phiên sử dụng
     */
    private void showSessionReport() {
        int width = 70;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("BAO CAO PHIEN SU DUNG", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        SessionReport report = reportService.generateSessionReport(LocalDate.now());
        
        System.out.println("│" + " ".repeat(2) + "Ngay bao cao: " + String.format("%-" + (width - 2 - 2 - 20) + "s", report.getReportDate().toString()) + "│");
        System.out.println("│" + " ".repeat(2) + "Thoi gian tao: " + String.format("%-" + (width - 2 - 2 - 20) + "s", report.getGeneratedAt().toString().substring(0, 16)) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "TONG QUAN:" + " ".repeat(width - 2 - 2 - 10) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong so phien: " + String.format("%-" + (width - 2 - 2 - 20) + "d", report.getTotalSessions()) + "│");
        System.out.println("│" + " ".repeat(2) + "Phien dang hoat dong: " + String.format("%-" + (width - 2 - 2 - 26) + "d", report.getActiveSessions()) + "│");
        System.out.println("│" + " ".repeat(2) + "Phien da hoan thanh: " + String.format("%-" + (width - 2 - 2 - 26) + "d", report.getCompletedSessions()) + "│");
        System.out.println("│" + " ".repeat(2) + "Phien da huy: " + String.format("%-" + (width - 2 - 2 - 18) + "d", report.getCancelledSessions()) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "THOI GIAN:" + " ".repeat(width - 2 - 2 - 10) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong thoi gian: " + String.format("%-" + (width - 2 - 2 - 20) + "s", report.getTotalHours() + " gio") + "│");
        System.out.println("│" + " ".repeat(2) + "Thoi gian TB/phien: " + String.format("%-" + (width - 2 - 2 - 24) + "s", report.getAverageSessionDuration() + " gio") + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "DOANH THU:" + " ".repeat(width - 2 - 2 - 10) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong doanh thu phien: " + String.format("%-" + (width - 2 - 2 - 26) + "s", formatCurrency(report.getTotalSessionRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Doanh thu TB/phien: " + String.format("%-" + (width - 2 - 2 - 24) + "s", formatCurrency(report.getAverageSessionRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Phien cao nhat: " + String.format("%-" + (width - 2 - 2 - 20) + "s", formatCurrency(report.getHighestSessionRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Phien thap nhat: " + String.format("%-" + (width - 2 - 2 - 22) + "s", formatCurrency(report.getLowestSessionRevenue().doubleValue())) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "KHACH HANG:" + " ".repeat(width - 2 - 2 - 12) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong so khach: " + String.format("%-" + (width - 2 - 2 - 20) + "d", report.getTotalCustomers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Khach moi: " + String.format("%-" + (width - 2 - 2 - 15) + "d", report.getNewCustomers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Khach quay lai: " + String.format("%-" + (width - 2 - 2 - 20) + "d", report.getReturningCustomers()) + "│");
        
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Hiển thị báo cáo khách hàng
     */
    private void showCustomerReport() {
        int width = 70;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("BAO CAO KHACH HANG", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        CustomerReport report = reportService.generateCustomerReport(LocalDate.now());
        
        System.out.println("│" + " ".repeat(2) + "Ngay bao cao: " + String.format("%-" + (width - 2 - 2 - 20) + "s", report.getReportDate().toString()) + "│");
        System.out.println("│" + " ".repeat(2) + "Thoi gian tao: " + String.format("%-" + (width - 2 - 2 - 20) + "s", report.getGeneratedAt().toString().substring(0, 16)) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "TONG QUAN:" + " ".repeat(width - 2 - 2 - 10) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong so khach hang: " + String.format("%-" + (width - 2 - 2 - 24) + "d", report.getTotalCustomers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Dang hoat dong: " + String.format("%-" + (width - 2 - 2 - 20) + "d", report.getActiveCustomers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Khong hoat dong: " + String.format("%-" + (width - 2 - 2 - 22) + "d", report.getInactiveCustomers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Khach hang moi: " + String.format("%-" + (width - 2 - 2 - 20) + "d", report.getNewCustomers()) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "LOAI THANH VIEN:" + " ".repeat(width - 2 - 2 - 16) + "│");
        System.out.println("│" + " ".repeat(2) + "Thanh vien thuong: " + String.format("%-" + (width - 2 - 2 - 22) + "d", report.getRegularMembers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Thanh vien VIP: " + String.format("%-" + (width - 2 - 2 - 20) + "d", report.getVipMembers()) + "│");
        System.out.println("│" + " ".repeat(2) + "Thanh vien Premium: " + String.format("%-" + (width - 2 - 2 - 24) + "d", report.getPremiumMembers()) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "CHI TIEU:" + " ".repeat(width - 2 - 2 - 10) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong chi tieu: " + String.format("%-" + (width - 2 - 2 - 20) + "s", formatCurrency(report.getTotalCustomerSpending().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Chi tieu TB/khach: " + String.format("%-" + (width - 2 - 2 - 24) + "s", formatCurrency(report.getAverageSpendingPerCustomer().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Chi tieu cao nhat: " + String.format("%-" + (width - 2 - 2 - 24) + "s", formatCurrency(report.getHighestCustomerSpending().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Chi tieu thap nhat: " + String.format("%-" + (width - 2 - 2 - 26) + "s", formatCurrency(report.getLowestCustomerSpending().doubleValue())) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "DIEM THUONG:" + " ".repeat(width - 2 - 2 - 12) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong diem: " + String.format("%-" + (width - 2 - 2 - 15) + "d", report.getTotalPoints()) + "│");
        System.out.println("│" + " ".repeat(2) + "Diem TB/khach: " + String.format("%-" + (width - 2 - 2 - 20) + "d", report.getAveragePointsPerCustomer()) + "│");
        System.out.println("│" + " ".repeat(2) + "Khach co sinh nhat: " + String.format("%-" + (width - 2 - 2 - 24) + "d", report.getCustomersWithBirthday()) + "│");
        System.out.println("│" + " ".repeat(2) + "Top chi tieu: " + String.format("%-" + (width - 2 - 2 - 18) + "d", report.getTopSpendingCustomers()) + "│");
        
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Hiển thị báo cáo tổng quan hệ thống
     */
    private void showSystemReport() {
        int width = 70;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("BAO CAO TONG QUAN HE THONG", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        SystemReport report = reportService.generateSystemReport();
        
        System.out.println("│" + " ".repeat(2) + "Ngay bao cao: " + String.format("%-" + (width - 2 - 2 - 20) + "s", report.getReportDate().toString()) + "│");
        System.out.println("│" + " ".repeat(2) + "Thoi gian tao: " + String.format("%-" + (width - 2 - 2 - 20) + "s", report.getGeneratedAt().toString().substring(0, 16)) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "MAY TINH:" + " ".repeat(width - 2 - 2 - 10) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong so may: " + String.format("%-" + (width - 2 - 2 - 18) + "d", report.getTotalComputers()) + "│");
        System.out.println("│" + " ".repeat(2) + "May co san: " + String.format("%-" + (width - 2 - 2 - 18) + "d", report.getAvailableComputers()) + "│");
        System.out.println("│" + " ".repeat(2) + "May dang su dung: " + String.format("%-" + (width - 2 - 2 - 22) + "d", report.getOccupiedComputers()) + "│");
        System.out.println("│" + " ".repeat(2) + "May bao tri: " + String.format("%-" + (width - 2 - 2 - 18) + "d", report.getMaintenanceComputers()) + "│");
        System.out.println("│" + " ".repeat(2) + "May offline: " + String.format("%-" + (width - 2 - 2 - 18) + "d", report.getOfflineComputers()) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "PHIEN SU DUNG:" + " ".repeat(width - 2 - 2 - 14) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong so phien: " + String.format("%-" + (width - 2 - 2 - 20) + "d", report.getTotalSessions()) + "│");
        System.out.println("│" + " ".repeat(2) + "Phien dang hoat dong: " + String.format("%-" + (width - 2 - 2 - 26) + "d", report.getActiveSessions()) + "│");
        System.out.println("│" + " ".repeat(2) + "Thoi gian TB/phien: " + String.format("%-" + (width - 2 - 2 - 24) + "s", report.getAverageSessionDuration() + " gio") + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "HOA DON:" + " ".repeat(width - 2 - 2 - 10) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong so hoa don: " + String.format("%-" + (width - 2 - 2 - 22) + "d", report.getTotalOrders()) + "│");
        System.out.println("│" + " ".repeat(2) + "Gia tri TB/hoa don: " + String.format("%-" + (width - 2 - 2 - 24) + "s", formatCurrency(report.getAverageOrderValue().doubleValue())) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "KHACH HANG:" + " ".repeat(width - 2 - 2 - 12) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong so khach hang: " + String.format("%-" + (width - 2 - 2 - 24) + "d", report.getTotalCustomers()) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "DOANH THU:" + " ".repeat(width - 2 - 2 - 10) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong doanh thu: " + String.format("%-" + (width - 2 - 2 - 20) + "s", formatCurrency(report.getTotalRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Doanh thu phien: " + String.format("%-" + (width - 2 - 2 - 22) + "s", formatCurrency(report.getTotalSessionRevenue().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Doanh thu hoa don: " + String.format("%-" + (width - 2 - 2 - 24) + "s", formatCurrency(report.getTotalOrderRevenue().doubleValue())) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "HIEU SUAT:" + " ".repeat(width - 2 - 2 - 10) + "│");
        System.out.println("│" + " ".repeat(2) + "Hieu suat he thong: " + String.format("%-" + (width - 2 - 2 - 24) + "s", report.getSystemUtilization() + "%") + "│");
        System.out.println("│" + " ".repeat(2) + "Do hai long khach hang: " + String.format("%-" + (width - 2 - 2 - 28) + "s", report.getCustomerSatisfaction() + "%") + "│");
        
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Hiển thị báo cáo hàng ngày
     */
    private void showDailyReports() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("BAO CAO HANG NGAY", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        int year = getIntInput("│ Nam: ");
        int month = getIntInput("│ Thang: ");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        List<RevenueReport> reports = reportService.getDailyRevenueReports(year, month);
        
        if (reports.isEmpty()) {
            showWarningBox("Khong co du lieu bao cao!");
            return;
        }
        
        int reportWidth = 80;
        System.out.println("\n" + "┌" + "─".repeat(reportWidth - 2) + "┐");
        System.out.println("│" + centerText("BAO CAO DOANH THU HANG NGAY - " + month + "/" + year, reportWidth - 2) + "│");
        System.out.println("├" + "─".repeat(reportWidth - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "Ngay" + " ".repeat(8) + "│" + " ".repeat(2) + "Doanh thu" + " ".repeat(6) + "│" + " ".repeat(2) + "Hoa don" + " ".repeat(4) + "│" + " ".repeat(2) + "TB/hoa don" + " ".repeat(2) + "│");
        System.out.println("├" + "─".repeat(reportWidth - 2) + "┤");
        
        for (RevenueReport report : reports) {
            System.out.printf("│ %-10s │ %-12s │ %-8d │ %-12s │%n",
                report.getReportDate().toString(),
                formatCurrency(report.getTotalRevenue().doubleValue()),
                report.getTotalOrders(),
                formatCurrency(report.getAverageOrderValue().doubleValue())
            );
        }
        
        System.out.println("└" + "─".repeat(reportWidth - 2) + "┘");
    }
    
    /**
     * Hiển thị báo cáo hàng tháng
     */
    private void showMonthlyReports() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("BAO CAO HANG THANG", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        int year = getIntInput("│ Nam: ");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        List<RevenueReport> reports = reportService.getMonthlyRevenueReports(year);
        
        if (reports.isEmpty()) {
            showWarningBox("Khong co du lieu bao cao!");
            return;
        }
        
        int reportWidth = 80;
        System.out.println("\n" + "┌" + "─".repeat(reportWidth - 2) + "┐");
        System.out.println("│" + centerText("BAO CAO DOANH THU HANG THANG - " + year, reportWidth - 2) + "│");
        System.out.println("├" + "─".repeat(reportWidth - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "Thang" + " ".repeat(6) + "│" + " ".repeat(2) + "Doanh thu" + " ".repeat(6) + "│" + " ".repeat(2) + "Hoa don" + " ".repeat(4) + "│" + " ".repeat(2) + "TB/hoa don" + " ".repeat(2) + "│");
        System.out.println("├" + "─".repeat(reportWidth - 2) + "┤");
        
        for (int i = 0; i < reports.size(); i++) {
            RevenueReport report = reports.get(i);
            System.out.printf("│ %-10s │ %-12s │ %-8d │ %-12s │%n",
                "Thang " + (i + 1),
                formatCurrency(report.getTotalRevenue().doubleValue()),
                report.getTotalOrders(),
                formatCurrency(report.getAverageOrderValue().doubleValue())
            );
        }
        
        System.out.println("└" + "─".repeat(reportWidth - 2) + "┘");
    }
    
    /**
     * Xuất báo cáo ra file
     */
    private void exportReports() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("XUAT BAO CAO RA FILE", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        System.out.println("│ Chon loai bao cao:");
        System.out.println("│ 1. Bao cao doanh thu");
        System.out.println("│ 2. Bao cao phien su dung");
        System.out.println("│ 3. Bao cao khach hang");
        System.out.println("│ 4. Bao cao tong quan");
        int choice = getIntInput("│ Chon loai bao cao: ");
        
        String filePath = getStringInput("│ Duong dan file (vi du: report.txt): ");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
        
        boolean success = false;
        switch (choice) {
            case 1:
                RevenueReport revenueReport = reportService.generateRevenueReport(LocalDate.now());
                success = reportService.exportRevenueReport(revenueReport, filePath);
                break;
            case 2:
                SessionReport sessionReport = reportService.generateSessionReport(LocalDate.now());
                success = reportService.exportSessionReport(sessionReport, filePath);
                break;
            case 3:
                CustomerReport customerReport = reportService.generateCustomerReport(LocalDate.now());
                success = reportService.exportCustomerReport(customerReport, filePath);
                break;
            case 4:
                SystemReport systemReport = reportService.generateSystemReport();
                success = reportService.exportSystemReport(systemReport, filePath);
                break;
            default:
                showErrorBox("Lua chon khong hop le!");
                return;
        }
        
        if (success) {
            showSuccessBox("Xuat bao cao thanh cong! File: " + filePath);
        } else {
            showErrorBox("Loi khi xuat bao cao!");
        }
    }
    
    /**
     * Hiển thị so sánh doanh thu
     */
    private void showRevenueComparison() {
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("SO SANH DOANH THU", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        System.out.println("│ Chon kieu so sanh:");
        System.out.println("│ 1. So sanh theo thang");
        System.out.println("│ 2. So sanh theo nam");
        int choice = getIntInput("│ Chon kieu so sanh: ");
        
        if (choice == 1) {
            int year = getIntInput("│ Nam: ");
            System.out.println("└" + "─".repeat(width - 2) + "┘");
            
            List<RevenueReport> reports = reportService.getMonthlyComparison(year);
            displayRevenueComparison(reports, "SO SANH DOANH THU THEO THANG - " + year);
        } else if (choice == 2) {
            int startYear = getIntInput("│ Nam bat dau: ");
            int endYear = getIntInput("│ Nam ket thuc: ");
            System.out.println("└" + "─".repeat(width - 2) + "┘");
            
            List<RevenueReport> reports = reportService.getYearlyComparison(startYear, endYear);
            displayRevenueComparison(reports, "SO SANH DOANH THU THEO NAM - " + startYear + " - " + endYear);
        } else {
            System.out.println("└" + "─".repeat(width - 2) + "┘");
            showErrorBox("Lua chon khong hop le!");
        }
    }
    
    /**
     * Hiển thị bảng so sánh doanh thu
     */
    private void displayRevenueComparison(List<RevenueReport> reports, String title) {
        if (reports.isEmpty()) {
            showWarningBox("Khong co du lieu de so sanh!");
            return;
        }
        
        int reportWidth = 80;
        System.out.println("\n" + "┌" + "─".repeat(reportWidth - 2) + "┐");
        System.out.println("│" + centerText(title, reportWidth - 2) + "│");
        System.out.println("├" + "─".repeat(reportWidth - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "Thoi gian" + " ".repeat(6) + "│" + " ".repeat(2) + "Doanh thu" + " ".repeat(6) + "│" + " ".repeat(2) + "Hoa don" + " ".repeat(4) + "│" + " ".repeat(2) + "TB/hoa don" + " ".repeat(2) + "│" + " ".repeat(2) + "Tang truong" + " ".repeat(2) + "│");
        System.out.println("├" + "─".repeat(reportWidth - 2) + "┤");
        
        BigDecimal previousRevenue = BigDecimal.ZERO;
        for (int i = 0; i < reports.size(); i++) {
            RevenueReport report = reports.get(i);
            String timeLabel = reports.size() == 12 ? "Thang " + (i + 1) : "Nam " + (2020 + i);
            
            BigDecimal growth = BigDecimal.ZERO;
            if (i > 0 && previousRevenue.compareTo(BigDecimal.ZERO) > 0) {
                growth = report.getTotalRevenue().subtract(previousRevenue)
                    .divide(previousRevenue, 4, BigDecimal.ROUND_HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
            }
            
            System.out.printf("│ %-10s │ %-12s │ %-8d │ %-12s │ %-12s │%n",
                timeLabel,
                formatCurrency(report.getTotalRevenue().doubleValue()),
                report.getTotalOrders(),
                formatCurrency(report.getAverageOrderValue().doubleValue()),
                growth.compareTo(BigDecimal.ZERO) >= 0 ? "+" + growth.setScale(1, BigDecimal.ROUND_HALF_UP) + "%" : growth.setScale(1, BigDecimal.ROUND_HALF_UP) + "%"
            );
            
            previousRevenue = report.getTotalRevenue();
        }
        
        System.out.println("└" + "─".repeat(reportWidth - 2) + "┘");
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
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
    }
    
    /**
     * Lấy input số thực từ người dùng
     */
    private double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so thuc hop le!");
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
                System.out.println("Vui long nhap so nguyen hop le!");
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
    
    /**
     * Format tiền tệ
     */
    private String formatCurrency(double amount) {
        return String.format("%,.0f VND", amount);
    }
    
    /**
     * Cắt chuỗi nếu quá dài
     */
    private String truncateString(String str, int maxLength) {
        if (str == null) return "";
        if (str.length() <= maxLength) return str;
        return str.substring(0, maxLength - 3) + "...";
    }
    
    /**
     * Tạo box thông báo đẹp
     */
    private void showMessageBox(String message, boolean isSuccess) {
        int width = Math.max(message.length() + 4, 30);
        System.out.println("┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + " ".repeat((width - message.length()) / 2) + message + " ".repeat((width - message.length() + 1) / 2) + "│");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Tạo box lỗi
     */
    private void showErrorBox(String message) {
        showMessageBox("❌ " + message, false);
    }
    
    /**
     * Tạo box thành công
     */
    private void showSuccessBox(String message) {
        showMessageBox("✅ " + message, true);
    }
    
    /**
     * Tạo box cảnh báo
     */
    private void showWarningBox(String message) {
        showMessageBox("⚠️  " + message, false);
    }
    
    /**
     * Căn giữa text trong một độ rộng cố định
     */
    private String centerText(String text, int width) {
        if (text.length() >= width) {
            return text.substring(0, width);
        }
        int padding = (width - text.length()) / 2;
        return " ".repeat(padding) + text + " ".repeat(width - text.length() - padding);
    }
    
    // ============================================
    // CASHBOOK MANAGEMENT METHODS
    // ============================================
    
    /**
     * Quản lý thu chi
     */
    private void manageCashbook() {
        while (true) {
            int width = 60;
            System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
            System.out.println("│" + centerText("QUAN LY THU CHI", width - 2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "1. Ghi thu" + " ".repeat(width - 2 - 2 - 10) + "│");
            System.out.println("│" + " ".repeat(2) + "2. Ghi chi" + " ".repeat(width - 2 - 2 - 9) + "│");
            System.out.println("│" + " ".repeat(2) + "3. Xem so thu chi" + " ".repeat(width - 2 - 2 - 16) + "│");
            System.out.println("│" + " ".repeat(2) + "4. Bao cao thu chi" + " ".repeat(width - 2 - 2 - 17) + "│");
            System.out.println("│" + " ".repeat(2) + "5. Quan ly danh muc chi phi" + " ".repeat(width - 2 - 2 - 25) + "│");
            System.out.println("│" + " ".repeat(2) + "6. So du hien tai" + " ".repeat(width - 2 - 2 - 16) + "│");
            System.out.println("│" + " ".repeat(2) + "0. Quay lai" + " ".repeat(width - 2 - 2 - 11) + "│");
            System.out.println("└" + "─".repeat(width - 2) + "┘");
            
            int choice = getIntInput("Chon chuc nang: ");
            
            switch (choice) {
                case 1:
                    recordIncome();
                    break;
                case 2:
                    recordExpense();
                    break;
                case 3:
                    viewCashEntries();
                    break;
                case 4:
                    showCashbookReport();
                    break;
                case 5:
                    manageExpenseCategories();
                    break;
                case 6:
                    showCurrentBalance();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
    
    /**
     * Ghi thu
     */
    private void recordIncome() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("GHI THU");
        System.out.println("─".repeat(50));
        
        double amount = getDoubleInput("Nhap so tien thu: ");
        String description = getStringInput("Nhap mo ta: ");
        
        // Giả sử user ID = 1 (admin)
        boolean success = cashbookService.recordIncome(amount, description, 1);
        
        if (success) {
            showSuccessBox("Ghi thu thanh cong!");
        } else {
            showErrorBox("Ghi thu that bai!");
        }
    }
    
    /**
     * Ghi chi
     */
    private void recordExpense() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("GHI CHI");
        System.out.println("─".repeat(50));
        
        // Hiển thị danh mục chi phí
        List<ExpenseCategory> categories = cashbookService.getActiveExpenseCategories();
        if (categories.isEmpty()) {
            showErrorBox("Khong co danh muc chi phi nao!");
            return;
        }
        
        System.out.println("Danh muc chi phi:");
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i).getName());
        }
        
        int categoryIndex = getIntInput("Chon danh muc chi phi: ") - 1;
        if (categoryIndex < 0 || categoryIndex >= categories.size()) {
            showErrorBox("Danh muc khong hop le!");
            return;
        }
        
        ExpenseCategory selectedCategory = categories.get(categoryIndex);
        double amount = getDoubleInput("Nhap so tien chi: ");
        String description = getStringInput("Nhap mo ta: ");
        
        // Giả sử user ID = 1 (admin)
        boolean success = cashbookService.recordExpense(selectedCategory.getId(), amount, description, 1);
        
        if (success) {
            showSuccessBox("Ghi chi thanh cong!");
        } else {
            showErrorBox("Ghi chi that bai!");
        }
    }
    
    /**
     * Xem sổ thu chi
     */
    private void viewCashEntries() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("XEM SO THU CHI");
        System.out.println("─".repeat(50));
        
        System.out.println("1. Xem theo ngay");
        System.out.println("2. Xem theo khoang thoi gian");
        System.out.println("3. Xem tat ca");
        
        int choice = getIntInput("Chon loai xem: ");
        
        List<CashEntry> entries = List.of();
        
        switch (choice) {
            case 1:
                LocalDate date = LocalDate.now();
                String dateStr = getStringInput("Nhap ngay (yyyy-mm-dd) hoac Enter de chon hom nay: ");
                if (!dateStr.isEmpty()) {
                    try {
                        date = LocalDate.parse(dateStr);
                    } catch (Exception e) {
                        showErrorBox("Dinh dang ngay khong hop le!");
                        return;
                    }
                }
                entries = cashbookService.getCashEntriesByDate(date);
                break;
            case 2:
                String startDateStr = getStringInput("Nhap ngay bat dau (yyyy-mm-dd): ");
                String endDateStr = getStringInput("Nhap ngay ket thuc (yyyy-mm-dd): ");
                try {
                    LocalDate startDate = LocalDate.parse(startDateStr);
                    LocalDate endDate = LocalDate.parse(endDateStr);
                    entries = cashbookService.getCashEntriesByDateRange(startDate, endDate);
                } catch (Exception e) {
                    showErrorBox("Dinh dang ngay khong hop le!");
                    return;
                }
                break;
            case 3:
                entries = cashbookService.getCashEntriesByType("IN");
                entries.addAll(cashbookService.getCashEntriesByType("OUT"));
                break;
            default:
                showErrorBox("Lua chon khong hop le!");
                return;
        }
        
        displayCashEntries(entries);
    }
    
    /**
     * Hiển thị danh sách giao dịch thu chi
     */
    private void displayCashEntries(List<CashEntry> entries) {
        int width = 100;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("SO THU CHI", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        if (entries.isEmpty()) {
            System.out.println("│" + centerText("Khong co giao dich nao!", width - 2) + "│");
        } else {
            System.out.println("│" + " ".repeat(2) + "ID" + " ".repeat(2) + "│" + " ".repeat(2) + "Loai" + " ".repeat(2) + "│" + " ".repeat(2) + "So tien" + " ".repeat(4) + "│" + " ".repeat(2) + "Mo ta" + " ".repeat(8) + "│" + " ".repeat(2) + "Thoi gian" + " ".repeat(2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            
            for (CashEntry entry : entries) {
                String type = "IN".equals(entry.getEntryType()) ? "THU" : "CHI";
                String amount = formatCurrency(entry.getAmount().doubleValue());
                String description = truncateString(entry.getDescription(), 20);
                String time = entry.getCreatedAt().toString().substring(0, 16);
                
                System.out.printf("│ %-4d │ %-6s │ %-12s │ %-20s │ %-16s │%n",
                    entry.getId(), type, amount, description, time);
            }
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "Tong cong: " + entries.size() + " giao dich" + " ".repeat(width - 2 - 2 - 15 - entries.size()/10) + "│");
        }
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Báo cáo thu chi
     */
    private void showCashbookReport() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("BAO CAO THU CHI");
        System.out.println("─".repeat(50));
        
        System.out.println("1. Bao cao ngay");
        System.out.println("2. Bao cao khoang thoi gian");
        
        int choice = getIntInput("Chon loai bao cao: ");
        
        switch (choice) {
            case 1:
                showDailyCashbookReport();
                break;
            case 2:
                showPeriodCashbookReport();
                break;
            default:
                showErrorBox("Lua chon khong hop le!");
        }
    }
    
    /**
     * Báo cáo thu chi ngày
     */
    private void showDailyCashbookReport() {
        LocalDate date = LocalDate.now();
        String dateStr = getStringInput("Nhap ngay (yyyy-mm-dd) hoac Enter de chon hom nay: ");
        if (!dateStr.isEmpty()) {
            try {
                date = LocalDate.parse(dateStr);
            } catch (Exception e) {
                showErrorBox("Dinh dang ngay khong hop le!");
                return;
            }
        }
        
        DailySummary summary = cashbookService.getDailySummary(date);
        
        int width = 70;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("BAO CAO THU CHI NGAY", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "Ngay: " + String.format("%-" + (width - 2 - 2 - 10) + "s", date.toString()) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "So du dau ngay: " + String.format("%-" + (width - 2 - 2 - 20) + "s", formatCurrency(summary.getOpeningBalance().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong thu: " + String.format("%-" + (width - 2 - 2 - 15) + "s", formatCurrency(summary.getTotalIncome().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "Tong chi: " + String.format("%-" + (width - 2 - 2 - 15) + "s", formatCurrency(summary.getTotalExpense().doubleValue())) + "│");
        System.out.println("│" + " ".repeat(2) + "So du cuoi ngay: " + String.format("%-" + (width - 2 - 2 - 22) + "s", formatCurrency(summary.getClosingBalance().doubleValue())) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "So giao dich thu: " + String.format("%-" + (width - 2 - 2 - 22) + "d", summary.getTotalIncomeEntries()) + "│");
        System.out.println("│" + " ".repeat(2) + "So giao dich chi: " + String.format("%-" + (width - 2 - 2 - 22) + "d", summary.getTotalExpenseEntries()) + "│");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Báo cáo thu chi khoảng thời gian
     */
    private void showPeriodCashbookReport() {
        String startDateStr = getStringInput("Nhap ngay bat dau (yyyy-mm-dd): ");
        String endDateStr = getStringInput("Nhap ngay ket thuc (yyyy-mm-dd): ");
        
        try {
            LocalDate startDate = LocalDate.parse(startDateStr);
            LocalDate endDate = LocalDate.parse(endDateStr);
            
            PeriodSummary summary = cashbookService.getPeriodSummary(startDate, endDate);
            
            int width = 70;
            System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
            System.out.println("│" + centerText("BAO CAO THU CHI KHOANG THOI GIAN", width - 2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "Tu ngay: " + String.format("%-" + (width - 2 - 2 - 15) + "s", startDate.toString()) + "│");
            System.out.println("│" + " ".repeat(2) + "Den ngay: " + String.format("%-" + (width - 2 - 2 - 15) + "s", endDate.toString()) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "Tong thu: " + String.format("%-" + (width - 2 - 2 - 15) + "s", formatCurrency(summary.getTotalIncome().doubleValue())) + "│");
            System.out.println("│" + " ".repeat(2) + "Tong chi: " + String.format("%-" + (width - 2 - 2 - 15) + "s", formatCurrency(summary.getTotalExpense().doubleValue())) + "│");
            System.out.println("│" + " ".repeat(2) + "Loi nhuan: " + String.format("%-" + (width - 2 - 2 - 15) + "s", formatCurrency(summary.getNetAmount().doubleValue())) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "Thu TB/ngay: " + String.format("%-" + (width - 2 - 2 - 18) + "s", formatCurrency(summary.getAverageDailyIncome().doubleValue())) + "│");
            System.out.println("│" + " ".repeat(2) + "Chi TB/ngay: " + String.format("%-" + (width - 2 - 2 - 18) + "s", formatCurrency(summary.getAverageDailyExpense().doubleValue())) + "│");
            System.out.println("└" + "─".repeat(width - 2) + "┘");
        } catch (Exception e) {
            showErrorBox("Dinh dang ngay khong hop le!");
        }
    }
    
    /**
     * Quản lý danh mục chi phí
     */
    private void manageExpenseCategories() {
        while (true) {
            int width = 60;
            System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
            System.out.println("│" + centerText("QUAN LY DANH MUC CHI PHI", width - 2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            System.out.println("│" + " ".repeat(2) + "1. Them danh muc moi" + " ".repeat(width - 2 - 2 - 20) + "│");
            System.out.println("│" + " ".repeat(2) + "2. Xem danh sach danh muc" + " ".repeat(width - 2 - 2 - 25) + "│");
            System.out.println("│" + " ".repeat(2) + "3. Cap nhat danh muc" + " ".repeat(width - 2 - 2 - 22) + "│");
            System.out.println("│" + " ".repeat(2) + "4. Xoa danh muc" + " ".repeat(width - 2 - 2 - 16) + "│");
            System.out.println("│" + " ".repeat(2) + "0. Quay lai" + " ".repeat(width - 2 - 2 - 11) + "│");
            System.out.println("└" + "─".repeat(width - 2) + "┘");
            
            int choice = getIntInput("Chon chuc nang: ");
            
            switch (choice) {
                case 1:
                    addExpenseCategory();
                    break;
                case 2:
                    listExpenseCategories();
                    break;
                case 3:
                    updateExpenseCategory();
                    break;
                case 4:
                    deleteExpenseCategory();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
    
    /**
     * Thêm danh mục chi phí mới
     */
    private void addExpenseCategory() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("THEM DANH MUC CHI PHI");
        System.out.println("─".repeat(50));
        
        String name = getStringInput("Nhap ten danh muc: ");
        String description = getStringInput("Nhap mo ta: ");
        
        ExpenseCategory category = new ExpenseCategory(name, description);
        boolean success = cashbookService.addExpenseCategory(category);
        
        if (success) {
            showSuccessBox("Them danh muc thanh cong!");
        } else {
            showErrorBox("Them danh muc that bai!");
        }
    }
    
    /**
     * Hiển thị danh sách danh mục chi phí
     */
    private void listExpenseCategories() {
        List<ExpenseCategory> categories = cashbookService.getAllExpenseCategories();
        
        int width = 80;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("DANH SACH DANH MUC CHI PHI", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        
        if (categories.isEmpty()) {
            System.out.println("│" + centerText("Khong co danh muc nao!", width - 2) + "│");
        } else {
            System.out.println("│" + " ".repeat(2) + "ID" + " ".repeat(2) + "│" + " ".repeat(2) + "Ten" + " ".repeat(8) + "│" + " ".repeat(2) + "Mo ta" + " ".repeat(15) + "│" + " ".repeat(2) + "Trang thai" + " ".repeat(2) + "│");
            System.out.println("├" + "─".repeat(width - 2) + "┤");
            
            for (ExpenseCategory category : categories) {
                String status = category.isActive() ? "Hoat dong" : "Khong hoat dong";
                String description = truncateString(category.getDescription(), 20);
                
                System.out.printf("│ %-4d │ %-12s │ %-20s │ %-12s │%n",
                    category.getId(), category.getName(), description, status);
            }
        }
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Cập nhật danh mục chi phí
     */
    private void updateExpenseCategory() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("CAP NHAT DANH MUC CHI PHI");
        System.out.println("─".repeat(50));
        
        int categoryId = getIntInput("Nhap ID danh muc can cap nhat: ");
        ExpenseCategory category = cashbookService.getExpenseCategoryById(categoryId);
        
        if (category == null) {
            showErrorBox("Khong tim thay danh muc!");
            return;
        }
        
        System.out.println("Danh muc hien tai: " + category.getName());
        String newName = getStringInput("Nhap ten moi (Enter de giu nguyen): ");
        if (!newName.isEmpty()) {
            category.setName(newName);
        }
        
        String newDescription = getStringInput("Nhap mo ta moi (Enter de giu nguyen): ");
        if (!newDescription.isEmpty()) {
            category.setDescription(newDescription);
        }
        
        boolean success = cashbookService.updateExpenseCategory(category);
        
        if (success) {
            showSuccessBox("Cap nhat danh muc thanh cong!");
        } else {
            showErrorBox("Cap nhat danh muc that bai!");
        }
    }
    
    /**
     * Xóa danh mục chi phí
     */
    private void deleteExpenseCategory() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("XOA DANH MUC CHI PHI");
        System.out.println("─".repeat(50));
        
        int categoryId = getIntInput("Nhap ID danh muc can xoa: ");
        ExpenseCategory category = cashbookService.getExpenseCategoryById(categoryId);
        
        if (category == null) {
            showErrorBox("Khong tim thay danh muc!");
            return;
        }
        
        System.out.println("Ban co chac chan muon xoa danh muc: " + category.getName() + "?");
        String confirm = getStringInput("Nhap 'yes' de xac nhan: ");
        
        if ("yes".equalsIgnoreCase(confirm)) {
            boolean success = cashbookService.deleteExpenseCategory(categoryId);
            
            if (success) {
                showSuccessBox("Xoa danh muc thanh cong!");
            } else {
                showErrorBox("Xoa danh muc that bai!");
            }
        } else {
            System.out.println("Huy thao tac xoa!");
        }
    }
    
    /**
     * Hiển thị số dư hiện tại
     */
    private void showCurrentBalance() {
        double balance = cashbookService.getCurrentBalance();
        
        int width = 50;
        System.out.println("\n" + "┌" + "─".repeat(width - 2) + "┐");
        System.out.println("│" + centerText("SO DU HIEN TAI", width - 2) + "│");
        System.out.println("├" + "─".repeat(width - 2) + "┤");
        System.out.println("│" + " ".repeat(2) + "So du: " + String.format("%-" + (width - 2 - 2 - 10) + "s", formatCurrency(balance)) + "│");
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }
    
    /**
     * Khóa sổ ngày
     */
    private void closeDay() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("KHOA SO NGAY");
        System.out.println("─".repeat(50));
        
        LocalDate date = LocalDate.now();
        String dateStr = getStringInput("Nhap ngay can khoa so (yyyy-mm-dd) hoac Enter de chon hom nay: ");
        if (!dateStr.isEmpty()) {
            try {
                date = LocalDate.parse(dateStr);
            } catch (Exception e) {
                showErrorBox("Dinh dang ngay khong hop le!");
                return;
            }
        }
        
        // Kiểm tra ngày đã khóa sổ chưa
        if (cashbookService.isDateClosed(date)) {
            showErrorBox("Ngay " + date + " da duoc khoa so!");
            return;
        }
        
        // Hiển thị tóm tắt trước khi khóa sổ
        DailySummary summary = cashbookService.getDailySummary(date);
        System.out.println("\nTom tat ngay " + date + ":");
        System.out.println("- So du dau ngay: " + formatCurrency(summary.getOpeningBalance().doubleValue()));
        System.out.println("- Tong thu: " + formatCurrency(summary.getTotalIncome().doubleValue()));
        System.out.println("- Tong chi: " + formatCurrency(summary.getTotalExpense().doubleValue()));
        System.out.println("- So du cuoi ngay: " + formatCurrency(summary.getClosingBalance().doubleValue()));
        
        String confirm = getStringInput("\nBan co chac chan muon khoa so ngay nay? (yes/no): ");
        
        if ("yes".equalsIgnoreCase(confirm)) {
            // Giả sử user ID = 1 (admin)
            boolean success = cashbookService.closeDay(date, 1);
            
            if (success) {
                showSuccessBox("Khoa so ngay " + date + " thanh cong!");
            } else {
                showErrorBox("Khoa so ngay that bai!");
            }
        } else {
            System.out.println("Huy thao tac khoa so!");
        }
    }
}
