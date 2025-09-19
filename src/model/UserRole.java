package model;

/**
 * Enum đại diện cho vai trò của người dùng trong hệ thống
 */
public enum UserRole {
    ADMIN("Quản trị viên"),
    STAFF("Nhân viên"),
    CASHIER("Thu ngân");

    private final String displayName;

    UserRole(String displayName) {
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
