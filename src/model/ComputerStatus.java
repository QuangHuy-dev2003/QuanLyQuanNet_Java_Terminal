package model;

/**
 * Enum đại diện cho trạng thái của máy tính
 */
public enum ComputerStatus {
    AVAILABLE("Sẵn sàng"),
    OCCUPIED("Đang sử dụng"),
    MAINTENANCE("Bảo trì"),
    OFFLINE("Tắt máy");

    private final String displayName;

    ComputerStatus(String displayName) {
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
