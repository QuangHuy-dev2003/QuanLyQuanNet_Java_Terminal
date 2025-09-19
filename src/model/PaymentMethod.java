package model;

/**
 * Enum đại diện cho phương thức thanh toán
 */
public enum PaymentMethod {
    CASH("Tiền mặt"),
    CARD("Thẻ"),
    MOMO("Ví MoMo"),
    BANKING("Chuyển khoản");

    private final String displayName;

    PaymentMethod(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
