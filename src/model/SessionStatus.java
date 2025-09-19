package model;

/**
 * Enum đại diện cho trạng thái phiên sử dụng máy
 */
public enum SessionStatus {
    ACTIVE("Đang hoạt động"),
    COMPLETED("Đã hoàn thành"),
    CANCELLED("Đã hủy");

    private final String displayName;

    SessionStatus(String displayName) {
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
