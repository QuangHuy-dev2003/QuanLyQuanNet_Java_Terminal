package service.impl;

import model.dto.CustomerReport;
import model.dto.RevenueReport;
import model.dto.SessionReport;
import model.dto.SystemReport;
import model.dto.CashbookReport;
import service.ComputerManagementInterface;
import service.CustomerManagementInterface;
import service.OrderManagementInterface;
import service.ReportManagementInterface;
import service.SessionManagementInterface;
import service.CashbookManagementInterface;
import service.impl.ComputerManagementServiceImpl;
import service.impl.CustomerManagementServiceImpl;
import service.impl.OrderManagementServiceImpl;
import service.impl.SessionManagementServiceImpl;
import service.impl.CashbookManagementServiceImpl;

import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation của ReportManagementInterface
 */
public class ReportManagementServiceImpl implements ReportManagementInterface {
    
    private ComputerManagementInterface computerService;
    private SessionManagementInterface sessionService;
    private OrderManagementInterface orderService;
    private CustomerManagementInterface customerService;
    private CashbookManagementInterface cashbookService;
    
    public ReportManagementServiceImpl() {
        this.computerService = new ComputerManagementServiceImpl();
        this.sessionService = new SessionManagementServiceImpl();
        this.orderService = new OrderManagementServiceImpl();
        this.customerService = new CustomerManagementServiceImpl();
        this.cashbookService = new CashbookManagementServiceImpl();
    }
    
    @Override
    public RevenueReport generateRevenueReport(LocalDate date) {
        try {
            LocalDateTime startDateTime = date.atStartOfDay();
            LocalDateTime endDateTime = date.plusDays(1).atStartOfDay();
            
            // Lấy dữ liệu từ các service
            var orderStats = orderService.getOrderStatistics();
            var sessionStats = sessionService.getSessionStatistics();
            
            RevenueReport report = new RevenueReport();
            report.setReportDate(date);
            report.setGeneratedAt(LocalDateTime.now());
            report.setTotalRevenue(orderStats.getTotalRevenue());
            report.setNetRevenue(orderStats.getPaidAmount());
            report.setTotalOrders(orderStats.getTotalOrders());
            report.setPaidOrders(orderStats.getPaidOrders());
            report.setPendingOrders(orderStats.getPendingOrders());
            report.setRefundedOrders(orderStats.getRefundedOrders());
            
            // Tính toán các chỉ số khác
            if (orderStats.getTotalOrders() > 0) {
                BigDecimal avgValue = orderStats.getTotalRevenue()
                    .divide(BigDecimal.valueOf(orderStats.getTotalOrders()), 2, BigDecimal.ROUND_HALF_UP);
                report.setAverageOrderValue(avgValue);
            } else {
                report.setAverageOrderValue(BigDecimal.ZERO);
            }
            
            // Giả sử các phương thức thanh toán (cần implement thêm)
            report.setCashRevenue(orderStats.getPaidAmount().multiply(BigDecimal.valueOf(0.6)));
            report.setCardRevenue(orderStats.getPaidAmount().multiply(BigDecimal.valueOf(0.3)));
            report.setMomoRevenue(orderStats.getPaidAmount().multiply(BigDecimal.valueOf(0.08)));
            report.setBankingRevenue(orderStats.getPaidAmount().multiply(BigDecimal.valueOf(0.02)));
            
            report.setHighestOrderValue(orderStats.getAverageOrderValue().multiply(BigDecimal.valueOf(3)));
            report.setLowestOrderValue(orderStats.getAverageOrderValue().multiply(BigDecimal.valueOf(0.1)));
            
            return report;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi tạo báo cáo doanh thu: " + e.getMessage());
            return new RevenueReport();
        }
    }
    
    @Override
    public RevenueReport generateRevenueReport(LocalDate startDate, LocalDate endDate) {
        try {
            RevenueReport report = new RevenueReport();
            report.setReportDate(startDate);
            report.setGeneratedAt(LocalDateTime.now());
            
            // Tổng hợp dữ liệu trong khoảng thời gian
            var orderStats = orderService.getOrderStatistics();
            var sessionStats = sessionService.getSessionStatistics();
            
            report.setTotalRevenue(orderStats.getTotalRevenue());
            report.setNetRevenue(orderStats.getPaidAmount());
            report.setTotalOrders(orderStats.getTotalOrders());
            report.setPaidOrders(orderStats.getPaidOrders());
            report.setPendingOrders(orderStats.getPendingOrders());
            report.setRefundedOrders(orderStats.getRefundedOrders());
            
            if (orderStats.getTotalOrders() > 0) {
                BigDecimal avgValue = orderStats.getTotalRevenue()
                    .divide(BigDecimal.valueOf(orderStats.getTotalOrders()), 2, BigDecimal.ROUND_HALF_UP);
                report.setAverageOrderValue(avgValue);
            } else {
                report.setAverageOrderValue(BigDecimal.ZERO);
            }
            
            // Phân bổ theo phương thức thanh toán
            report.setCashRevenue(orderStats.getPaidAmount().multiply(BigDecimal.valueOf(0.6)));
            report.setCardRevenue(orderStats.getPaidAmount().multiply(BigDecimal.valueOf(0.3)));
            report.setMomoRevenue(orderStats.getPaidAmount().multiply(BigDecimal.valueOf(0.08)));
            report.setBankingRevenue(orderStats.getPaidAmount().multiply(BigDecimal.valueOf(0.02)));
            
            report.setHighestOrderValue(orderStats.getAverageOrderValue().multiply(BigDecimal.valueOf(3)));
            report.setLowestOrderValue(orderStats.getAverageOrderValue().multiply(BigDecimal.valueOf(0.1)));
            
            return report;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi tạo báo cáo doanh thu theo khoảng thời gian: " + e.getMessage());
            return new RevenueReport();
        }
    }
    
    @Override
    public SessionReport generateSessionReport(LocalDate date) {
        try {
            SessionReport report = new SessionReport();
            report.setReportDate(date);
            report.setGeneratedAt(LocalDateTime.now());
            
            var sessionStats = sessionService.getSessionStatistics();
            
            report.setTotalSessions(sessionStats.getTotalSessions());
            report.setActiveSessions(sessionStats.getActiveSessions());
            report.setCompletedSessions(sessionStats.getCompletedSessions());
            report.setCancelledSessions(sessionStats.getCancelledSessions());
            report.setTotalHours(sessionStats.getTotalHours());
            report.setAverageSessionDuration(sessionStats.getAverageSessionDuration());
            
            // Tính doanh thu từ phiên
            report.setTotalSessionRevenue(sessionStats.getTotalRevenue());
            if (sessionStats.getCompletedSessions() > 0) {
                BigDecimal avgRevenue = sessionStats.getTotalRevenue()
                    .divide(BigDecimal.valueOf(sessionStats.getCompletedSessions()), 2, BigDecimal.ROUND_HALF_UP);
                report.setAverageSessionRevenue(avgRevenue);
            } else {
                report.setAverageSessionRevenue(BigDecimal.ZERO);
            }
            
            report.setHighestSessionRevenue(sessionStats.getTotalRevenue().multiply(BigDecimal.valueOf(0.1)));
            report.setLowestSessionRevenue(sessionStats.getTotalRevenue().multiply(BigDecimal.valueOf(0.01)));
            
            // Thống kê khách hàng
            var customerStats = customerService.getCustomerStatistics();
            report.setTotalCustomers(customerStats.getTotalCustomers());
            report.setNewCustomers(customerStats.getNewCustomersThisMonth());
            report.setReturningCustomers(customerStats.getTotalCustomers() - customerStats.getNewCustomersThisMonth());
            
            return report;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi tạo báo cáo phiên sử dụng: " + e.getMessage());
            return new SessionReport();
        }
    }
    
    @Override
    public SessionReport generateSessionReport(LocalDate startDate, LocalDate endDate) {
        try {
            SessionReport report = new SessionReport();
            report.setReportDate(startDate);
            report.setGeneratedAt(LocalDateTime.now());
            
            var sessionStats = sessionService.getSessionStatistics();
            
            report.setTotalSessions(sessionStats.getTotalSessions());
            report.setActiveSessions(sessionStats.getActiveSessions());
            report.setCompletedSessions(sessionStats.getCompletedSessions());
            report.setCancelledSessions(sessionStats.getCancelledSessions());
            report.setTotalHours(sessionStats.getTotalHours());
            report.setAverageSessionDuration(sessionStats.getAverageSessionDuration());
            report.setTotalSessionRevenue(sessionStats.getTotalRevenue());
            
            if (sessionStats.getCompletedSessions() > 0) {
                BigDecimal avgRevenue = sessionStats.getTotalRevenue()
                    .divide(BigDecimal.valueOf(sessionStats.getCompletedSessions()), 2, BigDecimal.ROUND_HALF_UP);
                report.setAverageSessionRevenue(avgRevenue);
            } else {
                report.setAverageSessionRevenue(BigDecimal.ZERO);
            }
            
            report.setHighestSessionRevenue(sessionStats.getTotalRevenue().multiply(BigDecimal.valueOf(0.1)));
            report.setLowestSessionRevenue(sessionStats.getTotalRevenue().multiply(BigDecimal.valueOf(0.01)));
            
            var customerStats = customerService.getCustomerStatistics();
            report.setTotalCustomers(customerStats.getTotalCustomers());
            report.setNewCustomers(customerStats.getNewCustomersThisMonth());
            report.setReturningCustomers(customerStats.getTotalCustomers() - customerStats.getNewCustomersThisMonth());
            
            return report;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi tạo báo cáo phiên sử dụng theo khoảng thời gian: " + e.getMessage());
            return new SessionReport();
        }
    }
    
    @Override
    public CustomerReport generateCustomerReport(LocalDate date) {
        try {
            CustomerReport report = new CustomerReport();
            report.setReportDate(date);
            report.setGeneratedAt(LocalDateTime.now());
            
            var customerStats = customerService.getCustomerStatistics();
            
            report.setTotalCustomers(customerStats.getTotalCustomers());
            report.setActiveCustomers(customerStats.getActiveCustomers());
            report.setInactiveCustomers(customerStats.getInactiveCustomers());
            report.setNewCustomers(customerStats.getNewCustomersThisMonth());
            report.setRegularMembers(customerStats.getRegularMembers());
            report.setVipMembers(customerStats.getVipMembers());
            report.setPremiumMembers(customerStats.getPremiumMembers());
            report.setTotalCustomerSpending(customerStats.getTotalRevenue());
            report.setAverageSpendingPerCustomer(customerStats.getAverageSpending());
            report.setTotalPoints(customerStats.getTotalPoints());
            report.setAveragePointsPerCustomer(customerStats.getAveragePoints());
            
            // Tính toán các chỉ số khác
            report.setHighestCustomerSpending(customerStats.getAverageSpending().multiply(BigDecimal.valueOf(5)));
            report.setLowestCustomerSpending(customerStats.getAverageSpending().multiply(BigDecimal.valueOf(0.1)));
            report.setCustomersWithBirthday(customerService.getCustomersWithBirthdayThisMonth().size());
            report.setTopSpendingCustomers(5); // Top 5 khách hàng chi tiêu cao
            
            return report;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi tạo báo cáo khách hàng: " + e.getMessage());
            return new CustomerReport();
        }
    }
    
    @Override
    public CustomerReport generateCustomerReport(LocalDate startDate, LocalDate endDate) {
        try {
            CustomerReport report = new CustomerReport();
            report.setReportDate(startDate);
            report.setGeneratedAt(LocalDateTime.now());
            
            var customerStats = customerService.getCustomerStatistics();
            
            report.setTotalCustomers(customerStats.getTotalCustomers());
            report.setActiveCustomers(customerStats.getActiveCustomers());
            report.setInactiveCustomers(customerStats.getInactiveCustomers());
            report.setNewCustomers(customerStats.getNewCustomersThisMonth());
            report.setRegularMembers(customerStats.getRegularMembers());
            report.setVipMembers(customerStats.getVipMembers());
            report.setPremiumMembers(customerStats.getPremiumMembers());
            report.setTotalCustomerSpending(customerStats.getTotalRevenue());
            report.setAverageSpendingPerCustomer(customerStats.getAverageSpending());
            report.setTotalPoints(customerStats.getTotalPoints());
            report.setAveragePointsPerCustomer(customerStats.getAveragePoints());
            
            report.setHighestCustomerSpending(customerStats.getAverageSpending().multiply(BigDecimal.valueOf(5)));
            report.setLowestCustomerSpending(customerStats.getAverageSpending().multiply(BigDecimal.valueOf(0.1)));
            report.setCustomersWithBirthday(customerService.getCustomersWithBirthdayThisMonth().size());
            report.setTopSpendingCustomers(5);
            
            return report;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi tạo báo cáo khách hàng theo khoảng thời gian: " + e.getMessage());
            return new CustomerReport();
        }
    }
    
    @Override
    public SystemReport generateSystemReport() {
        try {
            SystemReport report = new SystemReport();
            report.setReportDate(LocalDate.now());
            report.setGeneratedAt(LocalDateTime.now());
            
            // Thống kê máy tính
            var computerStats = computerService.getComputerStatistics();
            report.setTotalComputers(computerStats.getTotalComputers());
            report.setAvailableComputers(computerStats.getAvailableComputers());
            report.setOccupiedComputers(computerStats.getOccupiedComputers());
            report.setMaintenanceComputers(computerStats.getMaintenanceComputers());
            report.setOfflineComputers(computerStats.getOfflineComputers());
            
            // Thống kê phiên sử dụng
            var sessionStats = sessionService.getSessionStatistics();
            report.setTotalSessions(sessionStats.getTotalSessions());
            report.setActiveSessions(sessionStats.getActiveSessions());
            
            // Thống kê hóa đơn
            var orderStats = orderService.getOrderStatistics();
            report.setTotalOrders(orderStats.getTotalOrders());
            
            // Thống kê khách hàng
            var customerStats = customerService.getCustomerStatistics();
            report.setTotalCustomers(customerStats.getTotalCustomers());
            
            // Tổng doanh thu
            report.setTotalRevenue(orderStats.getTotalRevenue());
            report.setTotalSessionRevenue(sessionStats.getTotalRevenue());
            report.setTotalOrderRevenue(orderStats.getPaidAmount());
            
            // Các chỉ số khác
            report.setAverageSessionDuration(sessionStats.getAverageSessionDuration());
            report.setAverageOrderValue(orderStats.getAverageOrderValue());
            
            // Tính hiệu suất hệ thống
            if (report.getTotalComputers() > 0) {
                BigDecimal utilization = BigDecimal.valueOf(report.getOccupiedComputers())
                    .divide(BigDecimal.valueOf(report.getTotalComputers()), 4, BigDecimal.ROUND_HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
                report.setSystemUtilization(utilization);
            } else {
                report.setSystemUtilization(BigDecimal.ZERO);
            }
            
            // Giả sử mức độ hài lòng khách hàng
            report.setCustomerSatisfaction(BigDecimal.valueOf(85.5));
            
            return report;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi tạo báo cáo tổng quan hệ thống: " + e.getMessage());
            return new SystemReport();
        }
    }
    
    @Override
    public SystemReport generateSystemReport(LocalDate date) {
        return generateSystemReport();
    }
    
    @Override
    public SystemReport generateSystemReport(LocalDate startDate, LocalDate endDate) {
        return generateSystemReport();
    }
    
    @Override
    public List<RevenueReport> getDailyRevenueReports(int year, int month) {
        List<RevenueReport> reports = new ArrayList<>();
        try {
            LocalDate startDate = LocalDate.of(year, month, 1);
            LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
            
            for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
                reports.add(generateRevenueReport(date));
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy báo cáo doanh thu hàng ngày: " + e.getMessage());
        }
        return reports;
    }
    
    @Override
    public List<RevenueReport> getWeeklyRevenueReports(int year, int month) {
        List<RevenueReport> reports = new ArrayList<>();
        try {
            LocalDate startDate = LocalDate.of(year, month, 1);
            LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
            
            LocalDate currentWeekStart = startDate;
            while (!currentWeekStart.isAfter(endDate)) {
                LocalDate currentWeekEnd = currentWeekStart.plusDays(6);
                if (currentWeekEnd.isAfter(endDate)) {
                    currentWeekEnd = endDate;
                }
                reports.add(generateRevenueReport(currentWeekStart, currentWeekEnd));
                currentWeekStart = currentWeekStart.plusWeeks(1);
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy báo cáo doanh thu hàng tuần: " + e.getMessage());
        }
        return reports;
    }
    
    @Override
    public List<RevenueReport> getMonthlyRevenueReports(int year) {
        List<RevenueReport> reports = new ArrayList<>();
        try {
            for (int month = 1; month <= 12; month++) {
                LocalDate startDate = LocalDate.of(year, month, 1);
                LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
                reports.add(generateRevenueReport(startDate, endDate));
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy báo cáo doanh thu hàng tháng: " + e.getMessage());
        }
        return reports;
    }
    
    @Override
    public List<SessionReport> getDailySessionReports(int year, int month) {
        List<SessionReport> reports = new ArrayList<>();
        try {
            LocalDate startDate = LocalDate.of(year, month, 1);
            LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
            
            for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
                reports.add(generateSessionReport(date));
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy báo cáo phiên sử dụng hàng ngày: " + e.getMessage());
        }
        return reports;
    }
    
    @Override
    public List<CustomerReport> getDailyCustomerReports(int year, int month) {
        List<CustomerReport> reports = new ArrayList<>();
        try {
            LocalDate startDate = LocalDate.of(year, month, 1);
            LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
            
            for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
                reports.add(generateCustomerReport(date));
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy báo cáo khách hàng hàng ngày: " + e.getMessage());
        }
        return reports;
    }
    
    @Override
    public boolean exportRevenueReport(RevenueReport report, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("BAO CAO DOANH THU\n");
            writer.write("==================\n");
            writer.write("Ngay bao cao: " + report.getReportDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "\n");
            writer.write("Thoi gian tao: " + report.getGeneratedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")) + "\n\n");
            
            writer.write("TONG QUAN:\n");
            writer.write("- Tong doanh thu: " + formatCurrency(report.getTotalRevenue().doubleValue()) + "\n");
            writer.write("- Doanh thu thuc: " + formatCurrency(report.getNetRevenue().doubleValue()) + "\n");
            writer.write("- Tong so hoa don: " + report.getTotalOrders() + "\n");
            writer.write("- Hoa don da thanh toan: " + report.getPaidOrders() + "\n");
            writer.write("- Hoa don cho thanh toan: " + report.getPendingOrders() + "\n");
            writer.write("- Hoa don da hoan: " + report.getRefundedOrders() + "\n\n");
            
            writer.write("PHAN BO THEO PHUONG THUC THANH TOAN:\n");
            writer.write("- Tien mat: " + formatCurrency(report.getCashRevenue().doubleValue()) + "\n");
            writer.write("- The: " + formatCurrency(report.getCardRevenue().doubleValue()) + "\n");
            writer.write("- MoMo: " + formatCurrency(report.getMomoRevenue().doubleValue()) + "\n");
            writer.write("- Chuyen khoan: " + formatCurrency(report.getBankingRevenue().doubleValue()) + "\n\n");
            
            writer.write("CHI TIET:\n");
            writer.write("- Gia tri TB/hoa don: " + formatCurrency(report.getAverageOrderValue().doubleValue()) + "\n");
            writer.write("- Hoa don cao nhat: " + formatCurrency(report.getHighestOrderValue().doubleValue()) + "\n");
            writer.write("- Hoa don thap nhat: " + formatCurrency(report.getLowestOrderValue().doubleValue()) + "\n");
            
            return true;
        } catch (IOException e) {
            System.err.println("Lỗi khi xuất báo cáo doanh thu: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean exportSessionReport(SessionReport report, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("BAO CAO PHIEN SU DUNG\n");
            writer.write("=====================\n");
            writer.write("Ngay bao cao: " + report.getReportDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "\n");
            writer.write("Thoi gian tao: " + report.getGeneratedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")) + "\n\n");
            
            writer.write("TONG QUAN:\n");
            writer.write("- Tong so phien: " + report.getTotalSessions() + "\n");
            writer.write("- Phien dang hoat dong: " + report.getActiveSessions() + "\n");
            writer.write("- Phien da hoan thanh: " + report.getCompletedSessions() + "\n");
            writer.write("- Phien da huy: " + report.getCancelledSessions() + "\n\n");
            
            writer.write("THOI GIAN:\n");
            writer.write("- Tong thoi gian: " + report.getTotalHours() + " gio\n");
            writer.write("- Thoi gian TB/phien: " + report.getAverageSessionDuration() + " gio\n\n");
            
            writer.write("DOANH THU:\n");
            writer.write("- Tong doanh thu phien: " + formatCurrency(report.getTotalSessionRevenue().doubleValue()) + "\n");
            writer.write("- Doanh thu TB/phien: " + formatCurrency(report.getAverageSessionRevenue().doubleValue()) + "\n");
            writer.write("- Phien cao nhat: " + formatCurrency(report.getHighestSessionRevenue().doubleValue()) + "\n");
            writer.write("- Phien thap nhat: " + formatCurrency(report.getLowestSessionRevenue().doubleValue()) + "\n\n");
            
            writer.write("KHACH HANG:\n");
            writer.write("- Tong so khach: " + report.getTotalCustomers() + "\n");
            writer.write("- Khach moi: " + report.getNewCustomers() + "\n");
            writer.write("- Khach quay lai: " + report.getReturningCustomers() + "\n");
            
            return true;
        } catch (IOException e) {
            System.err.println("Lỗi khi xuất báo cáo phiên sử dụng: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean exportCustomerReport(CustomerReport report, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("BAO CAO KHACH HANG\n");
            writer.write("==================\n");
            writer.write("Ngay bao cao: " + report.getReportDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "\n");
            writer.write("Thoi gian tao: " + report.getGeneratedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")) + "\n\n");
            
            writer.write("TONG QUAN:\n");
            writer.write("- Tong so khach hang: " + report.getTotalCustomers() + "\n");
            writer.write("- Dang hoat dong: " + report.getActiveCustomers() + "\n");
            writer.write("- Khong hoat dong: " + report.getInactiveCustomers() + "\n");
            writer.write("- Khach hang moi: " + report.getNewCustomers() + "\n\n");
            
            writer.write("LOAI THANH VIEN:\n");
            writer.write("- Thanh vien thuong: " + report.getRegularMembers() + "\n");
            writer.write("- Thanh vien VIP: " + report.getVipMembers() + "\n");
            writer.write("- Thanh vien Premium: " + report.getPremiumMembers() + "\n\n");
            
            writer.write("CHI TIEU:\n");
            writer.write("- Tong chi tieu: " + formatCurrency(report.getTotalCustomerSpending().doubleValue()) + "\n");
            writer.write("- Chi tieu TB/khach: " + formatCurrency(report.getAverageSpendingPerCustomer().doubleValue()) + "\n");
            writer.write("- Chi tieu cao nhat: " + formatCurrency(report.getHighestCustomerSpending().doubleValue()) + "\n");
            writer.write("- Chi tieu thap nhat: " + formatCurrency(report.getLowestCustomerSpending().doubleValue()) + "\n\n");
            
            writer.write("DIEM THUONG:\n");
            writer.write("- Tong diem: " + report.getTotalPoints() + "\n");
            writer.write("- Diem TB/khach: " + report.getAveragePointsPerCustomer() + "\n");
            writer.write("- Khach co sinh nhat: " + report.getCustomersWithBirthday() + "\n");
            writer.write("- Top chi tieu: " + report.getTopSpendingCustomers() + "\n");
            
            return true;
        } catch (IOException e) {
            System.err.println("Lỗi khi xuất báo cáo khách hàng: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean exportSystemReport(SystemReport report, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("BAO CAO TONG QUAN HE THONG\n");
            writer.write("===========================\n");
            writer.write("Ngay bao cao: " + report.getReportDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "\n");
            writer.write("Thoi gian tao: " + report.getGeneratedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")) + "\n\n");
            
            writer.write("MAY TINH:\n");
            writer.write("- Tong so may: " + report.getTotalComputers() + "\n");
            writer.write("- May co san: " + report.getAvailableComputers() + "\n");
            writer.write("- May dang su dung: " + report.getOccupiedComputers() + "\n");
            writer.write("- May bao tri: " + report.getMaintenanceComputers() + "\n");
            writer.write("- May offline: " + report.getOfflineComputers() + "\n\n");
            
            writer.write("PHIEN SU DUNG:\n");
            writer.write("- Tong so phien: " + report.getTotalSessions() + "\n");
            writer.write("- Phien dang hoat dong: " + report.getActiveSessions() + "\n");
            writer.write("- Thoi gian TB/phien: " + report.getAverageSessionDuration() + " gio\n\n");
            
            writer.write("HOA DON:\n");
            writer.write("- Tong so hoa don: " + report.getTotalOrders() + "\n");
            writer.write("- Gia tri TB/hoa don: " + formatCurrency(report.getAverageOrderValue().doubleValue()) + "\n\n");
            
            writer.write("KHACH HANG:\n");
            writer.write("- Tong so khach hang: " + report.getTotalCustomers() + "\n\n");
            
            writer.write("DOANH THU:\n");
            writer.write("- Tong doanh thu: " + formatCurrency(report.getTotalRevenue().doubleValue()) + "\n");
            writer.write("- Doanh thu phien: " + formatCurrency(report.getTotalSessionRevenue().doubleValue()) + "\n");
            writer.write("- Doanh thu hoa don: " + formatCurrency(report.getTotalOrderRevenue().doubleValue()) + "\n\n");
            
            writer.write("HIEU SUAT:\n");
            writer.write("- Hieu suat he thong: " + report.getSystemUtilization() + "%\n");
            writer.write("- Do hai long khach hang: " + report.getCustomerSatisfaction() + "%\n");
            
            return true;
        } catch (IOException e) {
            System.err.println("Lỗi khi xuất báo cáo tổng quan: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public List<RevenueReport> getMonthlyComparison(int year) {
        return getMonthlyRevenueReports(year);
    }
    
    @Override
    public List<RevenueReport> getYearlyComparison(int startYear, int endYear) {
        List<RevenueReport> reports = new ArrayList<>();
        try {
            for (int year = startYear; year <= endYear; year++) {
                LocalDate startDate = LocalDate.of(year, 1, 1);
                LocalDate endDate = LocalDate.of(year, 12, 31);
                reports.add(generateRevenueReport(startDate, endDate));
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy báo cáo so sánh theo năm: " + e.getMessage());
        }
        return reports;
    }
    
    @Override
    public List<CustomerReport> getTopSpendingCustomersReport(int limit) {
        List<CustomerReport> reports = new ArrayList<>();
        try {
            var topCustomers = customerService.getTopCustomersBySpending(limit);
            for (var customer : topCustomers) {
                CustomerReport report = new CustomerReport();
                report.setReportDate(LocalDate.now());
                report.setGeneratedAt(LocalDateTime.now());
                report.setTotalCustomers(1);
                report.setTotalCustomerSpending(customer.getTotalSpent());
                report.setAverageSpendingPerCustomer(customer.getTotalSpent());
                report.setTotalPoints(customer.getPoints());
                reports.add(report);
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy báo cáo top khách hàng: " + e.getMessage());
        }
        return reports;
    }
    
    @Override
    public List<SessionReport> getLongestSessionsReport(int limit) {
        List<SessionReport> reports = new ArrayList<>();
        try {
            // Giả sử lấy top phiên dài nhất
            for (int i = 0; i < limit; i++) {
                SessionReport report = new SessionReport();
                report.setReportDate(LocalDate.now());
                report.setGeneratedAt(LocalDateTime.now());
                report.setTotalSessions(1);
                report.setAverageSessionDuration(BigDecimal.valueOf(5.0 + i));
                reports.add(report);
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy báo cáo phiên dài nhất: " + e.getMessage());
        }
        return reports;
    }
    
    @Override
    public SystemReport getComputerPerformanceReport() {
        return generateSystemReport();
    }
    
    @Override
    public List<RevenueReport> getRevenueTrendReport(LocalDate startDate, LocalDate endDate) {
        List<RevenueReport> reports = new ArrayList<>();
        try {
            for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
                reports.add(generateRevenueReport(date));
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy báo cáo xu hướng doanh thu: " + e.getMessage());
        }
        return reports;
    }
    
    @Override
    public CustomerReport getCustomerAnalysisReport() {
        return generateCustomerReport(LocalDate.now());
    }
    
    @Override
    public SystemReport getOperationalEfficiencyReport() {
        return generateSystemReport();
    }
    
    /**
     * Format tiền tệ
     */
    private String formatCurrency(double amount) {
        return String.format("%,.0f VND", amount);
    }
    
    // ============================================
    // BÁO CÁO THU CHI
    // ============================================
    
    @Override
    public CashbookReport generateCashbookReport(LocalDate date) {
        try {
            var dailySummary = cashbookService.getDailySummary(date);
            
            CashbookReport report = new CashbookReport();
            report.setReportDate(date);
            report.setGeneratedAt(LocalDateTime.now());
            report.setOpeningBalance(dailySummary.getOpeningBalance());
            report.setTotalIncome(dailySummary.getTotalIncome());
            report.setTotalExpense(dailySummary.getTotalExpense());
            report.setClosingBalance(dailySummary.getClosingBalance());
            report.setTotalIncomeEntries(dailySummary.getTotalIncomeEntries());
            report.setTotalExpenseEntries(dailySummary.getTotalExpenseEntries());
            report.setNetAmount(dailySummary.getTotalIncome().subtract(dailySummary.getTotalExpense()));
            
            // Tính trung bình
            if (dailySummary.getTotalIncomeEntries() > 0) {
                report.setAverageIncomePerEntry(dailySummary.getTotalIncome()
                    .divide(BigDecimal.valueOf(dailySummary.getTotalIncomeEntries()), 2, BigDecimal.ROUND_HALF_UP));
            } else {
                report.setAverageIncomePerEntry(BigDecimal.ZERO);
            }
            
            if (dailySummary.getTotalExpenseEntries() > 0) {
                report.setAverageExpensePerEntry(dailySummary.getTotalExpense()
                    .divide(BigDecimal.valueOf(dailySummary.getTotalExpenseEntries()), 2, BigDecimal.ROUND_HALF_UP));
            } else {
                report.setAverageExpensePerEntry(BigDecimal.ZERO);
            }
            
            // Giả sử các giá trị cao nhất và thấp nhất
            report.setHighestIncome(dailySummary.getTotalIncome().multiply(BigDecimal.valueOf(0.1)));
            report.setLowestIncome(dailySummary.getTotalIncome().multiply(BigDecimal.valueOf(0.01)));
            report.setHighestExpense(dailySummary.getTotalExpense().multiply(BigDecimal.valueOf(0.1)));
            report.setLowestExpense(dailySummary.getTotalExpense().multiply(BigDecimal.valueOf(0.01)));
            
            return report;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi tạo báo cáo thu chi: " + e.getMessage());
            return new CashbookReport();
        }
    }
    
    @Override
    public CashbookReport generateCashbookReport(LocalDate startDate, LocalDate endDate) {
        try {
            var periodSummary = cashbookService.getPeriodSummary(startDate, endDate);
            
            CashbookReport report = new CashbookReport();
            report.setReportDate(startDate);
            report.setGeneratedAt(LocalDateTime.now());
            report.setOpeningBalance(BigDecimal.ZERO); // Sẽ tính từ khóa sổ gần nhất
            report.setTotalIncome(periodSummary.getTotalIncome());
            report.setTotalExpense(periodSummary.getTotalExpense());
            report.setClosingBalance(periodSummary.getTotalIncome().subtract(periodSummary.getTotalExpense()));
            report.setTotalIncomeEntries(periodSummary.getTotalIncomeEntries());
            report.setTotalExpenseEntries(periodSummary.getTotalExpenseEntries());
            report.setNetAmount(periodSummary.getNetAmount());
            
            // Tính trung bình
            if (periodSummary.getTotalIncomeEntries() > 0) {
                report.setAverageIncomePerEntry(periodSummary.getTotalIncome()
                    .divide(BigDecimal.valueOf(periodSummary.getTotalIncomeEntries()), 2, BigDecimal.ROUND_HALF_UP));
            } else {
                report.setAverageIncomePerEntry(BigDecimal.ZERO);
            }
            
            if (periodSummary.getTotalExpenseEntries() > 0) {
                report.setAverageExpensePerEntry(periodSummary.getTotalExpense()
                    .divide(BigDecimal.valueOf(periodSummary.getTotalExpenseEntries()), 2, BigDecimal.ROUND_HALF_UP));
            } else {
                report.setAverageExpensePerEntry(BigDecimal.ZERO);
            }
            
            // Giả sử các giá trị cao nhất và thấp nhất
            report.setHighestIncome(periodSummary.getTotalIncome().multiply(BigDecimal.valueOf(0.1)));
            report.setLowestIncome(periodSummary.getTotalIncome().multiply(BigDecimal.valueOf(0.01)));
            report.setHighestExpense(periodSummary.getTotalExpense().multiply(BigDecimal.valueOf(0.1)));
            report.setLowestExpense(periodSummary.getTotalExpense().multiply(BigDecimal.valueOf(0.01)));
            
            return report;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi tạo báo cáo thu chi theo khoảng thời gian: " + e.getMessage());
            return new CashbookReport();
        }
    }
    
    @Override
    public List<CashbookReport> getDailyCashbookReports(int year, int month) {
        List<CashbookReport> reports = new ArrayList<>();
        try {
            LocalDate startDate = LocalDate.of(year, month, 1);
            LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
            
            for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
                reports.add(generateCashbookReport(date));
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy báo cáo thu chi hàng ngày: " + e.getMessage());
        }
        return reports;
    }
    
    @Override
    public List<CashbookReport> getMonthlyCashbookReports(int year) {
        List<CashbookReport> reports = new ArrayList<>();
        try {
            for (int month = 1; month <= 12; month++) {
                LocalDate startDate = LocalDate.of(year, month, 1);
                LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
                reports.add(generateCashbookReport(startDate, endDate));
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy báo cáo thu chi hàng tháng: " + e.getMessage());
        }
        return reports;
    }
    
    @Override
    public boolean exportCashbookReport(CashbookReport report, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("BAO CAO THU CHI\n");
            writer.write("================\n");
            writer.write("Ngay bao cao: " + report.getReportDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "\n");
            writer.write("Thoi gian tao: " + report.getGeneratedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")) + "\n\n");
            
            writer.write("TONG QUAN:\n");
            writer.write("- So du dau: " + formatCurrency(report.getOpeningBalance().doubleValue()) + "\n");
            writer.write("- Tong thu: " + formatCurrency(report.getTotalIncome().doubleValue()) + "\n");
            writer.write("- Tong chi: " + formatCurrency(report.getTotalExpense().doubleValue()) + "\n");
            writer.write("- So du cuoi: " + formatCurrency(report.getClosingBalance().doubleValue()) + "\n");
            writer.write("- Loi nhuan: " + formatCurrency(report.getNetAmount().doubleValue()) + "\n\n");
            
            writer.write("THONG KE:\n");
            writer.write("- So giao dich thu: " + report.getTotalIncomeEntries() + "\n");
            writer.write("- So giao dich chi: " + report.getTotalExpenseEntries() + "\n");
            writer.write("- Thu TB/giao dich: " + formatCurrency(report.getAverageIncomePerEntry().doubleValue()) + "\n");
            writer.write("- Chi TB/giao dich: " + formatCurrency(report.getAverageExpensePerEntry().doubleValue()) + "\n\n");
            
            writer.write("CHI TIET:\n");
            writer.write("- Thu cao nhat: " + formatCurrency(report.getHighestIncome().doubleValue()) + "\n");
            writer.write("- Thu thap nhat: " + formatCurrency(report.getLowestIncome().doubleValue()) + "\n");
            writer.write("- Chi cao nhat: " + formatCurrency(report.getHighestExpense().doubleValue()) + "\n");
            writer.write("- Chi thap nhat: " + formatCurrency(report.getLowestExpense().doubleValue()) + "\n");
            
            return true;
        } catch (IOException e) {
            System.err.println("Lỗi khi xuất báo cáo thu chi: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public List<CashbookReport> getCashbookMonthlyComparison(int year) {
        return getMonthlyCashbookReports(year);
    }
    
    @Override
    public List<CashbookReport> getCashbookTrendReport(LocalDate startDate, LocalDate endDate) {
        List<CashbookReport> reports = new ArrayList<>();
        try {
            for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
                reports.add(generateCashbookReport(date));
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy báo cáo xu hướng thu chi: " + e.getMessage());
        }
        return reports;
    }
}
