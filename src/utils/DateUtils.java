package utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Utility class cho xử lý ngày tháng
 */
public class DateUtils {
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter DISPLAY_DATETIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    
    /**
     * Lấy ngày hiện tại
     */
    public static LocalDate getCurrentDate() {
        return LocalDate.now();
    }
    
    /**
     * Lấy thời gian hiện tại
     */
    public static LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }
    
    /**
     * Parse chuỗi thành LocalDate
     */
    public static LocalDate parseDate(String dateString) {
        try {
            return LocalDate.parse(dateString, DATE_FORMATTER);
        } catch (Exception e) {
            throw new IllegalArgumentException("Định dạng ngày không hợp lệ: " + dateString + ". Sử dụng định dạng yyyy-MM-dd");
        }
    }
    
    /**
     * Parse chuỗi thành LocalDateTime
     */
    public static LocalDateTime parseDateTime(String dateTimeString) {
        try {
            return LocalDateTime.parse(dateTimeString, DATETIME_FORMATTER);
        } catch (Exception e) {
            throw new IllegalArgumentException("Định dạng thời gian không hợp lệ: " + dateTimeString + ". Sử dụng định dạng yyyy-MM-dd HH:mm:ss");
        }
    }
    
    /**
     * Format LocalDate thành chuỗi
     */
    public static String formatDate(LocalDate date) {
        return date.format(DATE_FORMATTER);
    }
    
    /**
     * Format LocalDateTime thành chuỗi
     */
    public static String formatDateTime(LocalDateTime dateTime) {
        return dateTime.format(DATETIME_FORMATTER);
    }
    
    /**
     * Format LocalDate thành chuỗi hiển thị
     */
    public static String formatDisplayDate(LocalDate date) {
        return date.format(DISPLAY_DATE_FORMATTER);
    }
    
    /**
     * Format LocalDateTime thành chuỗi hiển thị
     */
    public static String formatDisplayDateTime(LocalDateTime dateTime) {
        return dateTime.format(DISPLAY_DATETIME_FORMATTER);
    }
    
    /**
     * Tính số ngày giữa hai ngày
     */
    public static long daysBetween(LocalDate startDate, LocalDate endDate) {
        return ChronoUnit.DAYS.between(startDate, endDate);
    }
    
    /**
     * Tính số giờ giữa hai thời điểm
     */
    public static long hoursBetween(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        return ChronoUnit.HOURS.between(startDateTime, endDateTime);
    }
    
    /**
     * Tính số phút giữa hai thời điểm
     */
    public static long minutesBetween(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        return ChronoUnit.MINUTES.between(startDateTime, endDateTime);
    }
    
    /**
     * Kiểm tra ngày có trong khoảng không
     */
    public static boolean isDateInRange(LocalDate date, LocalDate startDate, LocalDate endDate) {
        return !date.isBefore(startDate) && !date.isAfter(endDate);
    }
    
    /**
     * Lấy ngày đầu tháng
     */
    public static LocalDate getFirstDayOfMonth(LocalDate date) {
        return date.withDayOfMonth(1);
    }
    
    /**
     * Lấy ngày cuối tháng
     */
    public static LocalDate getLastDayOfMonth(LocalDate date) {
        return date.withDayOfMonth(date.lengthOfMonth());
    }
    
    /**
     * Lấy ngày đầu tuần (Thứ 2)
     */
    public static LocalDate getFirstDayOfWeek(LocalDate date) {
        return date.minusDays(date.getDayOfWeek().getValue() - 1);
    }
    
    /**
     * Lấy ngày cuối tuần (Chủ nhật)
     */
    public static LocalDate getLastDayOfWeek(LocalDate date) {
        return date.plusDays(7 - date.getDayOfWeek().getValue());
    }
    
    /**
     * Kiểm tra ngày có phải cuối tuần không
     */
    public static boolean isWeekend(LocalDate date) {
        return date.getDayOfWeek().getValue() >= 6; // Thứ 7 hoặc Chủ nhật
    }
    
    /**
     * Kiểm tra ngày có phải ngày làm việc không
     */
    public static boolean isWorkingDay(LocalDate date) {
        return !isWeekend(date);
    }
    
    /**
     * Lấy ngày làm việc tiếp theo
     */
    public static LocalDate getNextWorkingDay(LocalDate date) {
        LocalDate nextDay = date.plusDays(1);
        while (isWeekend(nextDay)) {
            nextDay = nextDay.plusDays(1);
        }
        return nextDay;
    }
    
    /**
     * Lấy ngày làm việc trước đó
     */
    public static LocalDate getPreviousWorkingDay(LocalDate date) {
        LocalDate prevDay = date.minusDays(1);
        while (isWeekend(prevDay)) {
            prevDay = prevDay.minusDays(1);
        }
        return prevDay;
    }
    
    /**
     * Tính tuổi từ ngày sinh
     */
    public static int calculateAge(LocalDate birthDate) {
        return (int) ChronoUnit.YEARS.between(birthDate, LocalDate.now());
    }
    
    /**
     * Kiểm tra ngày có hợp lệ không
     */
    public static boolean isValidDate(int year, int month, int day) {
        try {
            LocalDate.of(year, month, day);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Lấy tháng hiện tại
     */
    public static int getCurrentMonth() {
        return LocalDate.now().getMonthValue();
    }
    
    /**
     * Lấy năm hiện tại
     */
    public static int getCurrentYear() {
        return LocalDate.now().getYear();
    }
    
    /**
     * Lấy quý hiện tại
     */
    public static int getCurrentQuarter() {
        int month = getCurrentMonth();
        return (month - 1) / 3 + 1;
    }
    
    /**
     * Lấy ngày đầu quý
     */
    public static LocalDate getFirstDayOfQuarter(LocalDate date) {
        int quarter = (date.getMonthValue() - 1) / 3;
        int firstMonth = quarter * 3 + 1;
        return LocalDate.of(date.getYear(), firstMonth, 1);
    }
    
    /**
     * Lấy ngày cuối quý
     */
    public static LocalDate getLastDayOfQuarter(LocalDate date) {
        int quarter = (date.getMonthValue() - 1) / 3;
        int lastMonth = quarter * 3 + 3;
        return LocalDate.of(date.getYear(), lastMonth, 1).withDayOfMonth(
            LocalDate.of(date.getYear(), lastMonth, 1).lengthOfMonth()
        );
    }
}
