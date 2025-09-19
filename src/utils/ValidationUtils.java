package utils;

import java.util.regex.Pattern;

/**
 * Utility class cho validation dữ liệu
 */
public class ValidationUtils {
    
    // Regex patterns
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^(\\+84|84|0)[0-9]{9,10}$");
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9_]{3,20}$");
    private static final Pattern COMPUTER_CODE_PATTERN = Pattern.compile("^[A-Z0-9]{3,20}$");
    private static final Pattern CUSTOMER_CODE_PATTERN = Pattern.compile("^KH[0-9]{3,6}$");
    private static final Pattern ORDER_CODE_PATTERN = Pattern.compile("^HD[0-9]{8,12}$");
    private static final Pattern SESSION_CODE_PATTERN = Pattern.compile("^SS[0-9]{8,12}$");
    
    /**
     * Kiểm tra email có hợp lệ không
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }
    
    /**
     * Kiểm tra số điện thoại có hợp lệ không
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone.trim()).matches();
    }
    
    /**
     * Kiểm tra username có hợp lệ không
     */
    public static boolean isValidUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        return USERNAME_PATTERN.matcher(username.trim()).matches();
    }
    
    /**
     * Kiểm tra mã máy tính có hợp lệ không
     */
    public static boolean isValidComputerCode(String computerCode) {
        if (computerCode == null || computerCode.trim().isEmpty()) {
            return false;
        }
        return COMPUTER_CODE_PATTERN.matcher(computerCode.trim().toUpperCase()).matches();
    }
    
    /**
     * Kiểm tra mã khách hàng có hợp lệ không
     */
    public static boolean isValidCustomerCode(String customerCode) {
        if (customerCode == null || customerCode.trim().isEmpty()) {
            return false;
        }
        return CUSTOMER_CODE_PATTERN.matcher(customerCode.trim().toUpperCase()).matches();
    }
    
    /**
     * Kiểm tra mã hóa đơn có hợp lệ không
     */
    public static boolean isValidOrderCode(String orderCode) {
        if (orderCode == null || orderCode.trim().isEmpty()) {
            return false;
        }
        return ORDER_CODE_PATTERN.matcher(orderCode.trim().toUpperCase()).matches();
    }
    
    /**
     * Kiểm tra mã phiên có hợp lệ không
     */
    public static boolean isValidSessionCode(String sessionCode) {
        if (sessionCode == null || sessionCode.trim().isEmpty()) {
            return false;
        }
        return SESSION_CODE_PATTERN.matcher(sessionCode.trim().toUpperCase()).matches();
    }
    
    /**
     * Kiểm tra chuỗi có rỗng hoặc null không
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
    
    /**
     * Kiểm tra chuỗi có rỗng hoặc null không
     */
    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }
    
    /**
     * Kiểm tra số có dương không
     */
    public static boolean isPositive(double number) {
        return number > 0;
    }
    
    /**
     * Kiểm tra số có dương không
     */
    public static boolean isPositive(int number) {
        return number > 0;
    }
    
    /**
     * Kiểm tra số có dương không
     */
    public static boolean isPositive(long number) {
        return number > 0;
    }
    
    /**
     * Kiểm tra số có không âm không
     */
    public static boolean isNonNegative(double number) {
        return number >= 0;
    }
    
    /**
     * Kiểm tra số có không âm không
     */
    public static boolean isNonNegative(int number) {
        return number >= 0;
    }
    
    /**
     * Kiểm tra số có không âm không
     */
    public static boolean isNonNegative(long number) {
        return number >= 0;
    }
    
    /**
     * Kiểm tra số có trong khoảng không
     */
    public static boolean isInRange(double number, double min, double max) {
        return number >= min && number <= max;
    }
    
    /**
     * Kiểm tra số có trong khoảng không
     */
    public static boolean isInRange(int number, int min, int max) {
        return number >= min && number <= max;
    }
    
    /**
     * Kiểm tra số có trong khoảng không
     */
    public static boolean isInRange(long number, long min, long max) {
        return number >= min && number <= max;
    }
    
    /**
     * Kiểm tra độ dài chuỗi có hợp lệ không
     */
    public static boolean isValidLength(String str, int minLength, int maxLength) {
        if (str == null) return false;
        int length = str.trim().length();
        return length >= minLength && length <= maxLength;
    }
    
    /**
     * Kiểm tra độ dài chuỗi có hợp lệ không
     */
    public static boolean isValidLength(String str, int exactLength) {
        if (str == null) return false;
        return str.trim().length() == exactLength;
    }
    
    /**
     * Kiểm tra chuỗi có chứa ký tự đặc biệt không
     */
    public static boolean containsSpecialCharacters(String str) {
        if (str == null) return false;
        return !str.matches("^[a-zA-Z0-9\\s]*$");
    }
    
    /**
     * Kiểm tra chuỗi có chứa số không
     */
    public static boolean containsNumbers(String str) {
        if (str == null) return false;
        return str.matches(".*\\d.*");
    }
    
    /**
     * Kiểm tra chuỗi có chứa chữ cái không
     */
    public static boolean containsLetters(String str) {
        if (str == null) return false;
        return str.matches(".*[a-zA-Z].*");
    }
    
    /**
     * Kiểm tra chuỗi có phải số không
     */
    public static boolean isNumeric(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        try {
            Double.parseDouble(str.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Kiểm tra chuỗi có phải số nguyên không
     */
    public static boolean isInteger(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        try {
            Integer.parseInt(str.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Kiểm tra chuỗi có phải số nguyên dài không
     */
    public static boolean isLong(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        try {
            Long.parseLong(str.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Kiểm tra chuỗi có phải boolean không
     */
    public static boolean isBoolean(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        String trimmed = str.trim().toLowerCase();
        return trimmed.equals("true") || trimmed.equals("false") || 
               trimmed.equals("1") || trimmed.equals("0") ||
               trimmed.equals("yes") || trimmed.equals("no");
    }
    
    /**
     * Kiểm tra chuỗi có phải ngày không
     */
    public static boolean isDate(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        try {
            java.time.LocalDate.parse(str.trim());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Kiểm tra chuỗi có phải thời gian không
     */
    public static boolean isDateTime(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        try {
            java.time.LocalDateTime.parse(str.trim());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Kiểm tra chuỗi có phải URL không
     */
    public static boolean isUrl(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        return str.trim().matches("^https?://.*");
    }
    
    /**
     * Kiểm tra chuỗi có phải IP không
     */
    public static boolean isIpAddress(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        return str.trim().matches("^([0-9]{1,3}\\.){3}[0-9]{1,3}$");
    }
    
    /**
     * Kiểm tra chuỗi có phải mã màu hex không
     */
    public static boolean isHexColor(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        return str.trim().matches("^#[0-9A-Fa-f]{6}$");
    }
    
    /**
     * Kiểm tra chuỗi có phải mã màu RGB không
     */
    public static boolean isRgbColor(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        return str.trim().matches("^rgb\\(\\s*\\d+\\s*,\\s*\\d+\\s*,\\s*\\d+\\s*\\)$");
    }
    
    /**
     * Kiểm tra chuỗi có phải mã màu RGBA không
     */
    public static boolean isRgbaColor(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        return str.trim().matches("^rgba\\(\\s*\\d+\\s*,\\s*\\d+\\s*,\\s*\\d+\\s*,\\s*[0-9.]+\\s*\\)$");
    }
    
    /**
     * Kiểm tra chuỗi có phải mã màu HSL không
     */
    public static boolean isHslColor(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        return str.trim().matches("^hsl\\(\\s*\\d+\\s*,\\s*\\d+%\\s*,\\s*\\d+%\\s*\\)$");
    }
    
    /**
     * Kiểm tra chuỗi có phải mã màu HSLA không
     */
    public static boolean isHslaColor(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        return str.trim().matches("^hsla\\(\\s*\\d+\\s*,\\s*\\d+%\\s*,\\s*\\d+%\\s*,\\s*[0-9.]+\\s*\\)$");
    }
    
    /**
     * Kiểm tra chuỗi có phải mã màu không
     */
    public static boolean isColor(String str) {
        return isHexColor(str) || isRgbColor(str) || isRgbaColor(str) || 
               isHslColor(str) || isHslaColor(str);
    }
}
