package service;

import model.dto.CustomerReport;
import model.dto.RevenueReport;
import model.dto.SessionReport;
import model.dto.SystemReport;
import model.dto.CashbookReport;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Interface quản lý báo cáo thống kê
 */
public interface ReportManagementInterface {
    
    /**
     * Tạo báo cáo doanh thu theo ngày
     */
    RevenueReport generateRevenueReport(LocalDate date);
    
    /**
     * Tạo báo cáo doanh thu theo khoảng thời gian
     */
    RevenueReport generateRevenueReport(LocalDate startDate, LocalDate endDate);
    
    /**
     * Tạo báo cáo phiên sử dụng theo ngày
     */
    SessionReport generateSessionReport(LocalDate date);
    
    /**
     * Tạo báo cáo phiên sử dụng theo khoảng thời gian
     */
    SessionReport generateSessionReport(LocalDate startDate, LocalDate endDate);
    
    /**
     * Tạo báo cáo khách hàng theo ngày
     */
    CustomerReport generateCustomerReport(LocalDate date);
    
    /**
     * Tạo báo cáo khách hàng theo khoảng thời gian
     */
    CustomerReport generateCustomerReport(LocalDate startDate, LocalDate endDate);
    
    /**
     * Tạo báo cáo tổng quan hệ thống
     */
    SystemReport generateSystemReport();
    
    /**
     * Tạo báo cáo tổng quan theo ngày
     */
    SystemReport generateSystemReport(LocalDate date);
    
    /**
     * Tạo báo cáo tổng quan theo khoảng thời gian
     */
    SystemReport generateSystemReport(LocalDate startDate, LocalDate endDate);
    
    /**
     * Lấy báo cáo doanh thu hàng ngày trong tháng
     */
    List<RevenueReport> getDailyRevenueReports(int year, int month);
    
    /**
     * Lấy báo cáo doanh thu hàng tuần trong tháng
     */
    List<RevenueReport> getWeeklyRevenueReports(int year, int month);
    
    /**
     * Lấy báo cáo doanh thu hàng tháng trong năm
     */
    List<RevenueReport> getMonthlyRevenueReports(int year);
    
    /**
     * Lấy báo cáo phiên sử dụng hàng ngày trong tháng
     */
    List<SessionReport> getDailySessionReports(int year, int month);
    
    /**
     * Lấy báo cáo khách hàng hàng ngày trong tháng
     */
    List<CustomerReport> getDailyCustomerReports(int year, int month);
    
    /**
     * Xuất báo cáo doanh thu ra file
     */
    boolean exportRevenueReport(RevenueReport report, String filePath);
    
    /**
     * Xuất báo cáo phiên sử dụng ra file
     */
    boolean exportSessionReport(SessionReport report, String filePath);
    
    /**
     * Xuất báo cáo khách hàng ra file
     */
    boolean exportCustomerReport(CustomerReport report, String filePath);
    
    /**
     * Xuất báo cáo tổng quan ra file
     */
    boolean exportSystemReport(SystemReport report, String filePath);
    
    /**
     * Lấy báo cáo so sánh theo tháng
     */
    List<RevenueReport> getMonthlyComparison(int year);
    
    /**
     * Lấy báo cáo so sánh theo năm
     */
    List<RevenueReport> getYearlyComparison(int startYear, int endYear);
    
    /**
     * Lấy báo cáo top khách hàng chi tiêu cao
     */
    List<CustomerReport> getTopSpendingCustomersReport(int limit);
    
    /**
     * Lấy báo cáo top phiên sử dụng dài nhất
     */
    List<SessionReport> getLongestSessionsReport(int limit);
    
    /**
     * Lấy báo cáo hiệu suất máy tính
     */
    SystemReport getComputerPerformanceReport();
    
    /**
     * Lấy báo cáo xu hướng doanh thu
     */
    List<RevenueReport> getRevenueTrendReport(LocalDate startDate, LocalDate endDate);
    
    /**
     * Lấy báo cáo phân tích khách hàng
     */
    CustomerReport getCustomerAnalysisReport();
    
    /**
     * Lấy báo cáo hiệu quả hoạt động
     */
    SystemReport getOperationalEfficiencyReport();
    
    // ============================================
    // BÁO CÁO THU CHI
    // ============================================
    
    /**
     * Tạo báo cáo thu chi theo ngày
     */
    CashbookReport generateCashbookReport(LocalDate date);
    
    /**
     * Tạo báo cáo thu chi theo khoảng thời gian
     */
    CashbookReport generateCashbookReport(LocalDate startDate, LocalDate endDate);
    
    /**
     * Lấy báo cáo thu chi hàng ngày trong tháng
     */
    List<CashbookReport> getDailyCashbookReports(int year, int month);
    
    /**
     * Lấy báo cáo thu chi hàng tháng trong năm
     */
    List<CashbookReport> getMonthlyCashbookReports(int year);
    
    /**
     * Xuất báo cáo thu chi ra file
     */
    boolean exportCashbookReport(CashbookReport report, String filePath);
    
    /**
     * Lấy báo cáo so sánh thu chi theo tháng
     */
    List<CashbookReport> getCashbookMonthlyComparison(int year);
    
    /**
     * Lấy báo cáo xu hướng thu chi
     */
    List<CashbookReport> getCashbookTrendReport(LocalDate startDate, LocalDate endDate);
}
