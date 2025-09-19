package service.impl;

import model.CashEntry;
import model.ExpenseCategory;
import model.DailyClosing;
import model.dto.DailySummary;
import model.dto.PeriodSummary;
import repository.CashEntryRepository;
import repository.ExpenseCategoryRepository;
import repository.DailyClosingRepository;
import repository.impl.CashEntryRepositoryImpl;
import repository.impl.ExpenseCategoryRepositoryImpl;
import repository.impl.DailyClosingRepositoryImpl;
import service.CashbookManagementInterface;
import service.OrderManagementInterface;
import service.impl.OrderManagementServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Implementation của CashbookManagementInterface
 */
public class CashbookManagementServiceImpl implements CashbookManagementInterface {
    
    private CashEntryRepository cashEntryRepository;
    private ExpenseCategoryRepository expenseCategoryRepository;
    private DailyClosingRepository dailyClosingRepository;
    private OrderManagementInterface orderService;
    
    public CashbookManagementServiceImpl() {
        this.cashEntryRepository = new CashEntryRepositoryImpl();
        this.expenseCategoryRepository = new ExpenseCategoryRepositoryImpl();
        this.dailyClosingRepository = new DailyClosingRepositoryImpl();
        this.orderService = new OrderManagementServiceImpl();
    }
    
    // ============================================
    // QUẢN LÝ GIAO DỊCH THU CHI
    // ============================================
    
    @Override
    public boolean recordIncomeFromOrder(long orderId, long userId) {
        try {
            // Lấy thông tin hóa đơn từ order service
            var order = orderService.findOrderById(orderId);
            if (order == null) {
                System.err.println("Không tìm thấy hóa đơn với ID: " + orderId);
                return false;
            }
            
            // Tạo giao dịch thu từ hóa đơn
            CashEntry entry = new CashEntry();
            entry.setEntryType("IN");
            entry.setAmount(order.getFinalAmount());
            entry.setSourceOrderId(orderId);
            entry.setDescription("Thu từ hóa đơn " + order.getOrderCode());
            entry.setCreatedBy(userId);
            entry.setCreatedAt(LocalDateTime.now());
            
            return cashEntryRepository.addCashEntry(entry);
        } catch (Exception e) {
            System.err.println("Lỗi khi ghi thu từ hóa đơn: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean recordIncome(double amount, String description, long userId) {
        try {
            CashEntry entry = new CashEntry();
            entry.setEntryType("IN");
            entry.setAmount(BigDecimal.valueOf(amount));
            entry.setDescription(description);
            entry.setCreatedBy(userId);
            entry.setCreatedAt(LocalDateTime.now());
            
            return cashEntryRepository.addCashEntry(entry);
        } catch (Exception e) {
            System.err.println("Lỗi khi ghi thu thủ công: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean recordExpense(int categoryId, double amount, String description, long userId) {
        try {
            // Kiểm tra danh mục chi phí có tồn tại không
            ExpenseCategory category = expenseCategoryRepository.getExpenseCategoryById(categoryId);
            if (category == null) {
                System.err.println("Không tìm thấy danh mục chi phí với ID: " + categoryId);
                return false;
            }
            
            CashEntry entry = new CashEntry();
            entry.setEntryType("OUT");
            entry.setAmount(BigDecimal.valueOf(amount));
            entry.setExpenseCategoryId(categoryId);
            entry.setDescription(description);
            entry.setCreatedBy(userId);
            entry.setCreatedAt(LocalDateTime.now());
            
            return cashEntryRepository.addCashEntry(entry);
        } catch (Exception e) {
            System.err.println("Lỗi khi ghi chi: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean updateCashEntry(CashEntry cashEntry) {
        try {
            return cashEntryRepository.updateCashEntry(cashEntry);
        } catch (Exception e) {
            System.err.println("Lỗi khi cập nhật giao dịch thu chi: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean deleteCashEntry(long entryId) {
        try {
            return cashEntryRepository.deleteCashEntry(entryId);
        } catch (Exception e) {
            System.err.println("Lỗi khi xóa giao dịch thu chi: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public CashEntry getCashEntryById(long entryId) {
        try {
            return cashEntryRepository.getCashEntryById(entryId);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy giao dịch thu chi: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public List<CashEntry> getCashEntriesByDate(LocalDate date) {
        try {
            return cashEntryRepository.getCashEntriesByDate(date);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy giao dịch theo ngày: " + e.getMessage());
            return List.of();
        }
    }
    
    @Override
    public List<CashEntry> getCashEntriesByDateRange(LocalDate startDate, LocalDate endDate) {
        try {
            return cashEntryRepository.getCashEntriesByDateRange(startDate, endDate);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy giao dịch theo khoảng thời gian: " + e.getMessage());
            return List.of();
        }
    }
    
    @Override
    public List<CashEntry> getCashEntriesByType(String entryType) {
        try {
            return cashEntryRepository.getCashEntriesByType(entryType);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy giao dịch theo loại: " + e.getMessage());
            return List.of();
        }
    }
    
    // ============================================
    // QUẢN LÝ DANH MỤC CHI PHÍ
    // ============================================
    
    @Override
    public boolean addExpenseCategory(ExpenseCategory category) {
        try {
            return expenseCategoryRepository.addExpenseCategory(category);
        } catch (Exception e) {
            System.err.println("Lỗi khi thêm danh mục chi phí: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean updateExpenseCategory(ExpenseCategory category) {
        try {
            return expenseCategoryRepository.updateExpenseCategory(category);
        } catch (Exception e) {
            System.err.println("Lỗi khi cập nhật danh mục chi phí: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean deleteExpenseCategory(int categoryId) {
        try {
            return expenseCategoryRepository.deleteExpenseCategory(categoryId);
        } catch (Exception e) {
            System.err.println("Lỗi khi xóa danh mục chi phí: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public ExpenseCategory getExpenseCategoryById(int categoryId) {
        try {
            return expenseCategoryRepository.getExpenseCategoryById(categoryId);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy danh mục chi phí: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public List<ExpenseCategory> getAllExpenseCategories() {
        try {
            return expenseCategoryRepository.getAllExpenseCategories();
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy danh sách danh mục chi phí: " + e.getMessage());
            return List.of();
        }
    }
    
    @Override
    public List<ExpenseCategory> getActiveExpenseCategories() {
        try {
            return expenseCategoryRepository.getActiveExpenseCategories();
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy danh mục chi phí đang hoạt động: " + e.getMessage());
            return List.of();
        }
    }
    
    // ============================================
    // QUẢN LÝ KHÓA SỔ NGÀY
    // ============================================
    
    @Override
    public boolean closeDay(LocalDate date, long userId) {
        try {
            // Kiểm tra ngày đã khóa sổ chưa
            if (dailyClosingRepository.isDateClosed(date)) {
                System.err.println("Ngày " + date + " đã được khóa sổ!");
                return false;
            }
            
            // Tính toán các chỉ số
            double totalIncome = cashEntryRepository.getTotalIncomeByDate(date);
            double totalExpense = cashEntryRepository.getTotalExpenseByDate(date);
            double openingBalance = getOpeningBalanceForDate(date);
            double closingBalance = openingBalance + totalIncome - totalExpense;
            
            // Lấy thống kê hóa đơn và phiên (giả sử)
            int totalOrders = 0; // Cần implement từ order service
            int totalSessions = 0; // Cần implement từ session service
            
            // Tạo khóa sổ ngày
            DailyClosing closing = new DailyClosing();
            closing.setCloseDate(date);
            closing.setOpeningBalance(BigDecimal.valueOf(openingBalance));
            closing.setTotalRevenue(BigDecimal.valueOf(totalIncome));
            closing.setTotalExpense(BigDecimal.valueOf(totalExpense));
            closing.setClosingBalance(BigDecimal.valueOf(closingBalance));
            closing.setTotalOrders(totalOrders);
            closing.setTotalSessions(totalSessions);
            closing.setClosedBy(userId);
            closing.setClosedAt(LocalDateTime.now());
            
            return dailyClosingRepository.addDailyClosing(closing);
        } catch (Exception e) {
            System.err.println("Lỗi khi khóa sổ ngày: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean isDateClosed(LocalDate date) {
        try {
            return dailyClosingRepository.isDateClosed(date);
        } catch (Exception e) {
            System.err.println("Lỗi khi kiểm tra ngày đã khóa sổ: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public DailyClosing getDailyClosingByDate(LocalDate date) {
        try {
            return dailyClosingRepository.getDailyClosingByDate(date);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khóa sổ theo ngày: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public DailyClosing getLatestDailyClosing() {
        try {
            return dailyClosingRepository.getLatestDailyClosing();
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khóa sổ gần nhất: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public List<DailyClosing> getDailyClosingsByDateRange(LocalDate startDate, LocalDate endDate) {
        try {
            return dailyClosingRepository.getDailyClosingsByDateRange(startDate, endDate);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khóa sổ theo khoảng thời gian: " + e.getMessage());
            return List.of();
        }
    }
    
    // ============================================
    // THỐNG KÊ VÀ BÁO CÁO
    // ============================================
    
    @Override
    public double getTotalIncomeByDate(LocalDate date) {
        try {
            return cashEntryRepository.getTotalIncomeByDate(date);
        } catch (Exception e) {
            System.err.println("Lỗi khi tính tổng thu theo ngày: " + e.getMessage());
            return 0.0;
        }
    }
    
    @Override
    public double getTotalExpenseByDate(LocalDate date) {
        try {
            return cashEntryRepository.getTotalExpenseByDate(date);
        } catch (Exception e) {
            System.err.println("Lỗi khi tính tổng chi theo ngày: " + e.getMessage());
            return 0.0;
        }
    }
    
    @Override
    public double getTotalIncomeByDateRange(LocalDate startDate, LocalDate endDate) {
        try {
            return cashEntryRepository.getTotalIncomeByDateRange(startDate, endDate);
        } catch (Exception e) {
            System.err.println("Lỗi khi tính tổng thu theo khoảng thời gian: " + e.getMessage());
            return 0.0;
        }
    }
    
    @Override
    public double getTotalExpenseByDateRange(LocalDate startDate, LocalDate endDate) {
        try {
            return cashEntryRepository.getTotalExpenseByDateRange(startDate, endDate);
        } catch (Exception e) {
            System.err.println("Lỗi khi tính tổng chi theo khoảng thời gian: " + e.getMessage());
            return 0.0;
        }
    }
    
    @Override
    public double getCurrentBalance() {
        try {
            return cashEntryRepository.getCurrentBalance();
        } catch (Exception e) {
            System.err.println("Lỗi khi tính số dư hiện tại: " + e.getMessage());
            return 0.0;
        }
    }
    
    @Override
    public double getBalanceAtDate(LocalDate date) {
        try {
            return cashEntryRepository.getBalanceAtDate(date);
        } catch (Exception e) {
            System.err.println("Lỗi khi tính số dư tại ngày: " + e.getMessage());
            return 0.0;
        }
    }
    
    @Override
    public double getOpeningBalanceForDate(LocalDate date) {
        try {
            // Lấy khóa sổ gần nhất trước ngày này
            DailyClosing latestClosing = dailyClosingRepository.getLatestDailyClosing();
            if (latestClosing != null && !latestClosing.getCloseDate().isAfter(date)) {
                return latestClosing.getClosingBalance().doubleValue();
            }
            return 0.0;
        } catch (Exception e) {
            System.err.println("Lỗi khi tính số dư mở đầu: " + e.getMessage());
            return 0.0;
        }
    }
    
    @Override
    public DailySummary getDailySummary(LocalDate date) {
        try {
            double openingBalance = getOpeningBalanceForDate(date);
            double totalIncome = getTotalIncomeByDate(date);
            double totalExpense = getTotalExpenseByDate(date);
            double closingBalance = openingBalance + totalIncome - totalExpense;
            
            List<CashEntry> incomeEntries = cashEntryRepository.getCashEntriesByType("IN");
            List<CashEntry> expenseEntries = cashEntryRepository.getCashEntriesByType("OUT");
            
            DailySummary summary = new DailySummary();
            summary.setDate(date);
            summary.setOpeningBalance(BigDecimal.valueOf(openingBalance));
            summary.setTotalIncome(BigDecimal.valueOf(totalIncome));
            summary.setTotalExpense(BigDecimal.valueOf(totalExpense));
            summary.setClosingBalance(BigDecimal.valueOf(closingBalance));
            summary.setTotalIncomeEntries(incomeEntries.size());
            summary.setTotalExpenseEntries(expenseEntries.size());
            summary.setGeneratedAt(LocalDateTime.now());
            
            return summary;
        } catch (Exception e) {
            System.err.println("Lỗi khi tạo báo cáo tổng hợp ngày: " + e.getMessage());
            return new DailySummary();
        }
    }
    
    @Override
    public PeriodSummary getPeriodSummary(LocalDate startDate, LocalDate endDate) {
        try {
            double totalIncome = getTotalIncomeByDateRange(startDate, endDate);
            double totalExpense = getTotalExpenseByDateRange(startDate, endDate);
            double netAmount = totalIncome - totalExpense;
            
            List<CashEntry> incomeEntries = cashEntryRepository.getCashEntriesByType("IN");
            List<CashEntry> expenseEntries = cashEntryRepository.getCashEntriesByType("OUT");
            
            PeriodSummary summary = new PeriodSummary();
            summary.setStartDate(startDate);
            summary.setEndDate(endDate);
            summary.setTotalIncome(BigDecimal.valueOf(totalIncome));
            summary.setTotalExpense(BigDecimal.valueOf(totalExpense));
            summary.setNetAmount(BigDecimal.valueOf(netAmount));
            summary.setTotalIncomeEntries(incomeEntries.size());
            summary.setTotalExpenseEntries(expenseEntries.size());
            summary.setGeneratedAt(LocalDateTime.now());
            
            // Tính trung bình hàng ngày
            long days = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate) + 1;
            summary.setAverageDailyIncome(BigDecimal.valueOf(totalIncome).divide(BigDecimal.valueOf(days), 2, BigDecimal.ROUND_HALF_UP));
            summary.setAverageDailyExpense(BigDecimal.valueOf(totalExpense).divide(BigDecimal.valueOf(days), 2, BigDecimal.ROUND_HALF_UP));
            
            return summary;
        } catch (Exception e) {
            System.err.println("Lỗi khi tạo báo cáo tổng hợp khoảng thời gian: " + e.getMessage());
            return new PeriodSummary();
        }
    }
}
