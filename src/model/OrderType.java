package model;

/**
 * Enum đại diện cho loại hóa đơn
 */
public enum OrderType {
    NET("Hóa đơn nét"),
    SERVICE("Hóa đơn dịch vụ"),
    MIXED("Hóa đơn hỗn hợp");

    private final String displayName;

    OrderType(String displayName) {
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
