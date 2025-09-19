package model;

/**
 * Enum đại diện cho loại thành viên của khách hàng
 */
public enum MembershipType {
    REGULAR("Thành viên thường"),
    VIP("Thành viên VIP"),
    PREMIUM("Thành viên Premium");

    private final String displayName;

    MembershipType(String displayName) {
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
