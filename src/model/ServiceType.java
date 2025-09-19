package model;

/**
 * Enum đại diện cho loại dịch vụ
 */
public enum ServiceType {
    NET("Dịch vụ nét"),
    FOOD("Đồ ăn"),
    DRINK("Đồ uống"),
    COMBO("Combo");

    private final String displayName;

    ServiceType(String displayName) {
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
