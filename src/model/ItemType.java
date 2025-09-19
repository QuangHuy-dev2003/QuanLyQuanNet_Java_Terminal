package model;

/**
 * Enum đại diện cho loại item trong hóa đơn
 */
public enum ItemType {
    SERVICE("Dịch vụ"),
    COMBO("Combo");

    private final String displayName;

    ItemType(String displayName) {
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
