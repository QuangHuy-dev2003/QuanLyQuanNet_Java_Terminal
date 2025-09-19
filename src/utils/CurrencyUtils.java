package utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Utility class cho xử lý tiền tệ
 */
public class CurrencyUtils {
    
    private static final Locale VIETNAM_LOCALE = new Locale("vi", "VN");
    private static final DecimalFormat CURRENCY_FORMATTER = new DecimalFormat("#,### VNĐ");
    private static final DecimalFormat NUMBER_FORMATTER = new DecimalFormat("#,###");
    
    /**
     * Format số tiền thành chuỗi VNĐ
     */
    public static String formatCurrency(double amount) {
        return CURRENCY_FORMATTER.format(amount);
    }
    
    /**
     * Format số tiền thành chuỗi VNĐ
     */
    public static String formatCurrency(BigDecimal amount) {
        return CURRENCY_FORMATTER.format(amount);
    }
    
    /**
     * Format số tiền thành chuỗi VNĐ với định dạng đầy đủ
     */
    public static String formatCurrencyFull(double amount) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(VIETNAM_LOCALE);
        return formatter.format(amount);
    }
    
    /**
     * Format số tiền thành chuỗi VNĐ với định dạng đầy đủ
     */
    public static String formatCurrencyFull(BigDecimal amount) {
        return formatCurrencyFull(amount.doubleValue());
    }
    
    /**
     * Format số thành chuỗi có dấu phẩy
     */
    public static String formatNumber(double number) {
        return NUMBER_FORMATTER.format(number);
    }
    
    /**
     * Format số thành chuỗi có dấu phẩy
     */
    public static String formatNumber(BigDecimal number) {
        return NUMBER_FORMATTER.format(number);
    }
    
    /**
     * Format số thành chuỗi có dấu phẩy với số thập phân
     */
    public static String formatNumber(double number, int decimalPlaces) {
        DecimalFormat formatter = new DecimalFormat("#,###." + "0".repeat(decimalPlaces));
        return formatter.format(number);
    }
    
    /**
     * Format số thành chuỗi có dấu phẩy với số thập phân
     */
    public static String formatNumber(BigDecimal number, int decimalPlaces) {
        return formatNumber(number.doubleValue(), decimalPlaces);
    }
    
    /**
     * Làm tròn số tiền
     */
    public static BigDecimal roundCurrency(BigDecimal amount) {
        return amount.setScale(0, RoundingMode.HALF_UP);
    }
    
    /**
     * Làm tròn số tiền với số chữ số thập phân
     */
    public static BigDecimal roundCurrency(BigDecimal amount, int decimalPlaces) {
        return amount.setScale(decimalPlaces, RoundingMode.HALF_UP);
    }
    
    /**
     * Tính phần trăm
     */
    public static BigDecimal calculatePercentage(BigDecimal amount, BigDecimal percentage) {
        return amount.multiply(percentage).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }
    
    /**
     * Tính phần trăm giảm giá
     */
    public static BigDecimal calculateDiscount(BigDecimal originalAmount, BigDecimal discountPercentage) {
        return calculatePercentage(originalAmount, discountPercentage);
    }
    
    /**
     * Tính số tiền sau giảm giá
     */
    public static BigDecimal calculateAmountAfterDiscount(BigDecimal originalAmount, BigDecimal discountPercentage) {
        BigDecimal discount = calculateDiscount(originalAmount, discountPercentage);
        return originalAmount.subtract(discount);
    }
    
    /**
     * Tính thuế VAT (10%)
     */
    public static BigDecimal calculateVAT(BigDecimal amount) {
        return calculatePercentage(amount, BigDecimal.valueOf(10));
    }
    
    /**
     * Tính số tiền bao gồm VAT
     */
    public static BigDecimal calculateAmountWithVAT(BigDecimal amount) {
        return amount.add(calculateVAT(amount));
    }
    
    /**
     * Tính số tiền không bao gồm VAT
     */
    public static BigDecimal calculateAmountWithoutVAT(BigDecimal amountWithVAT) {
        return amountWithVAT.divide(BigDecimal.valueOf(1.1), 2, RoundingMode.HALF_UP);
    }
    
    /**
     * Kiểm tra số tiền có hợp lệ không
     */
    public static boolean isValidAmount(BigDecimal amount) {
        return amount != null && amount.compareTo(BigDecimal.ZERO) >= 0;
    }
    
    /**
     * Kiểm tra số tiền có dương không
     */
    public static boolean isPositiveAmount(BigDecimal amount) {
        return amount != null && amount.compareTo(BigDecimal.ZERO) > 0;
    }
    
    /**
     * So sánh hai số tiền
     */
    public static int compareAmounts(BigDecimal amount1, BigDecimal amount2) {
        if (amount1 == null && amount2 == null) return 0;
        if (amount1 == null) return -1;
        if (amount2 == null) return 1;
        return amount1.compareTo(amount2);
    }
    
    /**
     * Tính tổng số tiền
     */
    public static BigDecimal sumAmounts(BigDecimal... amounts) {
        BigDecimal sum = BigDecimal.ZERO;
        for (BigDecimal amount : amounts) {
            if (amount != null) {
                sum = sum.add(amount);
            }
        }
        return sum;
    }
    
    /**
     * Tính trung bình số tiền
     */
    public static BigDecimal averageAmount(BigDecimal... amounts) {
        int count = 0;
        BigDecimal sum = BigDecimal.ZERO;
        
        for (BigDecimal amount : amounts) {
            if (amount != null) {
                sum = sum.add(amount);
                count++;
            }
        }
        
        if (count == 0) return BigDecimal.ZERO;
        return sum.divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP);
    }
    
    /**
     * Tìm số tiền lớn nhất
     */
    public static BigDecimal maxAmount(BigDecimal... amounts) {
        BigDecimal max = null;
        for (BigDecimal amount : amounts) {
            if (amount != null) {
                if (max == null || amount.compareTo(max) > 0) {
                    max = amount;
                }
            }
        }
        return max;
    }
    
    /**
     * Tìm số tiền nhỏ nhất
     */
    public static BigDecimal minAmount(BigDecimal... amounts) {
        BigDecimal min = null;
        for (BigDecimal amount : amounts) {
            if (amount != null) {
                if (min == null || amount.compareTo(min) < 0) {
                    min = amount;
                }
            }
        }
        return min;
    }
    
    /**
     * Chuyển đổi từ double sang BigDecimal
     */
    public static BigDecimal toBigDecimal(double amount) {
        return BigDecimal.valueOf(amount);
    }
    
    /**
     * Chuyển đổi từ String sang BigDecimal
     */
    public static BigDecimal toBigDecimal(String amount) {
        try {
            return new BigDecimal(amount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Số tiền không hợp lệ: " + amount);
        }
    }
    
    /**
     * Format số tiền với đơn vị
     */
    public static String formatAmountWithUnit(BigDecimal amount, String unit) {
        return formatCurrency(amount) + " " + unit;
    }
    
    /**
     * Format số tiền với đơn vị
     */
    public static String formatAmountWithUnit(double amount, String unit) {
        return formatCurrency(amount) + " " + unit;
    }
    
    /**
     * Tính phần trăm tăng trưởng
     */
    public static BigDecimal calculateGrowthRate(BigDecimal currentAmount, BigDecimal previousAmount) {
        if (previousAmount == null || previousAmount.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal difference = currentAmount.subtract(previousAmount);
        return difference.divide(previousAmount, 4, RoundingMode.HALF_UP)
                         .multiply(BigDecimal.valueOf(100));
    }
    
    /**
     * Format phần trăm
     */
    public static String formatPercentage(BigDecimal percentage) {
        return String.format("%.2f%%", percentage.doubleValue());
    }
    
    /**
     * Format phần trăm
     */
    public static String formatPercentage(double percentage) {
        return String.format("%.2f%%", percentage);
    }
}
