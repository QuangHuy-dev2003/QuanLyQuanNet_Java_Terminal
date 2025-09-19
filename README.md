# 🏪 HỆ THỐNG QUẢN LÝ QUÁN NÉT

## 📋 Mô tả dự án

Hệ thống quản lý quán nét được phát triển bằng Java với giao diện dòng lệnh (CLI), giúp quản lý toàn diện hoạt động của quán nét bao gồm:

- 💻 **Quản lý máy tính**: Thêm, sửa, xóa, theo dõi trạng thái máy, lên lịch bảo trì
- ⏱️ **Quản lý phiên sử dụng**: Bắt đầu, kết thúc, tạm dừng phiên, tính toán thời gian và tiền
- 🧾 **Quản lý hóa đơn**: Tạo hóa đơn nét, dịch vụ, hỗn hợp, thanh toán và hoàn trả
- 👥 **Quản lý khách hàng**: Đăng ký, quản lý thành viên, hệ thống điểm thưởng, lịch sử
- 📊 **Báo cáo thống kê**: Doanh thu, sử dụng máy, khách hàng, dashboard tổng quan
- 💰 **Quản lý thu chi**: Ghi thu chi, báo cáo tài chính, quản lý dòng tiền
- 🔒 **Khóa sổ ngày**: Tổng kết và khóa sổ hàng ngày, báo cáo lãi/lỗ

## 🔄 Luồng hoạt động chính

### 1. Khởi động hệ thống
```
Main.java → DBConnection → DataInitializer → SimpleCLI
```
- Kiểm tra kết nối database
- Khởi tạo dữ liệu mẫu nếu cần
- Hiển thị menu chính

### 2. Quản lý máy tính
```
Computer → ComputerRepository → ComputerManagementService → CLI
```
- Thêm/sửa/xóa máy tính
- Thay đổi trạng thái (Available, Occupied, Maintenance, Offline)
- Lên lịch và hoàn thành bảo trì
- Thống kê sử dụng máy

### 3. Quản lý phiên sử dụng
```
ComputerSession → SessionRepository → SessionManagementService → CLI
```
- Bắt đầu phiên mới (gắn với máy và khách hàng)
- Kết thúc phiên (tính toán thời gian và tiền)
- Tạm dừng/tiếp tục phiên
- Theo dõi phiên đang hoạt động

### 4. Quản lý hóa đơn
```
Order → OrderRepository → OrderManagementService → CLI
```
- Tạo hóa đơn nét (từ phiên sử dụng)
- Tạo hóa đơn dịch vụ (ăn uống, in ấn)
- Tạo hóa đơn hỗn hợp
- Thanh toán và hoàn trả

### 5. Quản lý khách hàng
```
Customer → CustomerRepository → CustomerManagementService → CLI
```
- Đăng ký khách hàng mới
- Quản lý thẻ thành viên (Regular, VIP, Premium)
- Hệ thống điểm thưởng
- Lịch sử sử dụng dịch vụ

### 6. Báo cáo và thống kê
```
ReportService → Database Views → CLI
```
- Báo cáo doanh thu theo ngày/tuần/tháng
- Thống kê sử dụng máy tính
- Báo cáo khách hàng
- Dashboard tổng quan

## 🏗️ Kiến trúc hệ thống

```
📁 QuanLyQuanNet/
├── 📁 src/
│   ├── 📁 app/                    # Entry point (Main.java)
│   ├── 📁 cli/                    # Command Line Interface
│   │   ├── SimpleCLI.java         # CLI chính với giao diện đầy đủ
│   │   └── QuanNetCLI.java        # CLI đơn giản (backup)
│   ├── 📁 dao/                    # Data Access Layer
│   │   └── DBConnection.java      # Quản lý kết nối MySQL
│   ├── 📁 model/                  # Entity classes
│   │   ├── Computer.java          # Model máy tính
│   │   ├── Customer.java          # Model khách hàng
│   │   ├── Order.java             # Model hóa đơn
│   │   ├── ComputerSession.java   # Model phiên sử dụng
│   │   ├── Service.java           # Model dịch vụ
│   │   ├── CashEntry.java         # Model thu chi
│   │   ├── DailyClosing.java      # Model khóa sổ ngày
│   │   └── 📁 dto/                # Data Transfer Objects
│   │       ├── ComputerStatistics.java
│   │       ├── RevenueReport.java
│   │       ├── CustomerReport.java
│   │       └── SystemReport.java
│   ├── 📁 repository/             # Repository interfaces
│   │   ├── ComputerRepository.java
│   │   ├── CustomerRepository.java
│   │   ├── OrderRepository.java
│   │   ├── SessionRepository.java
│   │   └── 📁 impl/               # Repository implementations
│   ├── 📁 service/               # Business Logic Layer
│   │   ├── ComputerManagementInterface.java
│   │   ├── CustomerManagementInterface.java
│   │   ├── OrderManagementInterface.java
│   │   ├── SessionManagementInterface.java
│   │   ├── ReportManagementInterface.java
│   │   └── 📁 impl/               # Service implementations
│   └── 📁 utils/                  # Utilities
│       ├── DataInitializer.java  # Khởi tạo dữ liệu mẫu
│       ├── CurrencyUtils.java    # Xử lý tiền tệ
│       ├── DateUtils.java        # Xử lý ngày tháng
│       └── ValidationUtils.java  # Validation dữ liệu
├── 📁 lib/                        # Dependencies
│   └── mysql-connector-j-9.4.0.jar
├── 📁 build/                      # Compiled classes
├── 📁 demo_*.txt                  # Demo giao diện
└── 📁 README.md                   # Documentation
```

## 📁 Mô tả chi tiết các thư mục và file

### 🎯 **src/app/**
- **Main.java**: Entry point của ứng dụng, khởi động hệ thống và CLI

### 🖥️ **src/cli/**
- **SimpleCLI.java**: Giao diện dòng lệnh chính với đầy đủ chức năng
- **QuanNetCLI.java**: Giao diện dòng lệnh đơn giản (backup)

### 🗄️ **src/dao/**
- **DBConnection.java**: Quản lý kết nối database MySQL, connection pooling

### 📊 **src/model/**
- **Computer.java**: Entity máy tính (mã máy, tên, vị trí, cấu hình, giá/giờ, trạng thái)
- **Customer.java**: Entity khách hàng (mã KH, tên, SĐT, email, loại thành viên, điểm thưởng)
- **Order.java**: Entity hóa đơn (mã HD, khách hàng, phiên, loại HD, tổng tiền, trạng thái thanh toán)
- **ComputerSession.java**: Entity phiên sử dụng (máy tính, khách hàng, thời gian bắt đầu/kết thúc)
- **Service.java**: Entity dịch vụ (tên, giá, loại dịch vụ)
- **CashEntry.java**: Entity thu chi (loại, số tiền, mô tả, ngày)
- **DailyClosing.java**: Entity khóa sổ ngày (tổng thu, tổng chi, lãi/lỗ)

### 📁 **src/model/dto/**
- **ComputerStatistics.java**: Thống kê máy tính
- **RevenueReport.java**: Báo cáo doanh thu
- **CustomerReport.java**: Báo cáo khách hàng
- **SystemReport.java**: Báo cáo tổng quan hệ thống

### 🔧 **src/repository/**
- **ComputerRepository.java**: Interface quản lý máy tính
- **CustomerRepository.java**: Interface quản lý khách hàng
- **OrderRepository.java**: Interface quản lý hóa đơn
- **SessionRepository.java**: Interface quản lý phiên sử dụng
- **impl/**: Implementations của các repository

### 🏢 **src/service/**
- **ComputerManagementInterface.java**: Interface quản lý máy tính
- **CustomerManagementInterface.java**: Interface quản lý khách hàng
- **OrderManagementInterface.java**: Interface quản lý hóa đơn
- **SessionManagementInterface.java**: Interface quản lý phiên sử dụng
- **ReportManagementInterface.java**: Interface báo cáo thống kê
- **impl/**: Implementations của các service

### 🛠️ **src/utils/**
- **DataInitializer.java**: Khởi tạo dữ liệu mẫu (máy tính, khách hàng, dịch vụ)
- **CurrencyUtils.java**: Xử lý format tiền tệ
- **DateUtils.java**: Xử lý ngày tháng
- **ValidationUtils.java**: Validation dữ liệu đầu vào

## 🗄️ Database Schema

### Các bảng chính:
- **users**: Quản lý người dùng (admin, nhân viên)
- **customers**: Quản lý khách hàng và thành viên
- **computers**: Quản lý máy tính và cấu hình
- **services**: Quản lý dịch vụ (nét, ăn uống)
- **computer_sessions**: Quản lý phiên sử dụng máy
- **orders**: Quản lý hóa đơn
- **order_items**: Chi tiết hóa đơn
- **cash_entries**: Quản lý thu chi
- **daily_closings**: Khóa sổ ngày

### Views và Procedures:
- **daily_revenue_summary**: Tổng hợp doanh thu theo ngày
- **computer_usage_stats**: Thống kê sử dụng máy
- **top_customers**: Top khách hàng
- **GenerateOrderCode()**: Tạo mã hóa đơn tự động
- **GenerateSessionCode()**: Tạo mã phiên tự động

## 🚀 Hướng dẫn cài đặt

### 1. Yêu cầu hệ thống
- Java 8 trở lên
- MySQL 5.7 trở lên
- MySQL Connector/J

### 2. Cài đặt database
```sql
-- Chạy script database_setup.sql để tạo database và bảng
mysql -u root -p < database_setup.sql
```

### 3. Cấu hình kết nối
Chỉnh sửa thông tin kết nối trong `src/dao/DBConnection.java`:
```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/quanlyquannet";
private static final String DB_USERNAME = "root";
private static final String DB_PASSWORD = "123456";
```

### 4. Chạy ứng dụng
```bash
# Compile
javac -cp "lib/mysql-connector-j-9.4.0.jar" -d out src/app/Main.java src/cli/*.java src/dao/*.java

# Run
java -cp "out:lib/mysql-connector-j-9.4.0.jar" app.Main
```

## 🎯 Tính năng chính

### 1. Quản lý Máy tính
- ✅ Thêm/sửa/xóa máy tính
- ✅ Quản lý trạng thái (Available, Occupied, Maintenance, Offline)
- ✅ Lên lịch bảo trì
- ✅ Thống kê sử dụng máy

### 2. Quản lý Phiên Sử dụng
- ✅ Bắt đầu phiên mới
- ✅ Kết thúc phiên
- ✅ Tạm dừng/tiếp tục phiên
- ✅ Tính toán thời gian và tiền

### 3. Quản lý Hóa đơn
- ✅ Tạo hóa đơn nét (từ phiên sử dụng)
- ✅ Tạo hóa đơn dịch vụ (ăn uống)
- ✅ Tạo hóa đơn hỗn hợp
- ✅ Thanh toán và hoàn trả

### 4. Quản lý Khách hàng
- ✅ Đăng ký khách hàng mới
- ✅ Quản lý thẻ thành viên (Regular, VIP, Premium)
- ✅ Hệ thống điểm thưởng
- ✅ Lịch sử sử dụng dịch vụ

### 5. Báo cáo và Thống kê
- ✅ Báo cáo doanh thu theo ngày/tuần/tháng
- ✅ Thống kê sử dụng máy tính
- ✅ Báo cáo khách hàng
- ✅ Dashboard tổng quan

### 6. Quản lý Tài chính
- ✅ Ghi thu chi hàng ngày
- ✅ Báo cáo lãi/lỗ
- ✅ Khóa sổ ngày
- ✅ Quản lý dòng tiền

## 🔧 Cấu hình

### Database Configuration
```java
// src/dao/DBConnection.java
private static final String DB_URL = "jdbc:mysql://localhost:3306/quanlyquannet";
private static final String DB_USERNAME = "root";
private static final String DB_PASSWORD = "123456";
```

### Dữ liệu mẫu
Hệ thống đã được tạo sẵn với dữ liệu mẫu:
- 3 người dùng (admin, staff, cashier)
- 6 máy tính với cấu hình khác nhau
- 14 dịch vụ (nét, ăn uống)
- 4 combo dịch vụ
- 3 khách hàng mẫu

## 📊 Interface chính

### 1. ComputerManagementInterface
```java
public interface ComputerManagementInterface {
    boolean addComputer(Computer computer);
    boolean updateComputer(Computer computer);
    List<Computer> getAllComputers();
    boolean changeComputerStatus(long computerId, ComputerStatus status);
    ComputerStatistics getComputerStatistics();
}
```

### 2. SessionManagementInterface
```java
public interface SessionManagementInterface {
    ComputerSession startSession(long computerId, Long customerId, long userId);
    boolean endSession(long sessionId);
    List<ComputerSession> getActiveSessions();
    BigDecimal calculateSessionAmount(long sessionId);
}
```

### 3. OrderManagementInterface
```java
public interface OrderManagementInterface {
    Order createNetOrder(long sessionId, long userId);
    Order createServiceOrder(List<OrderItemRequest> items, Long customerId, long userId);
    boolean processPayment(long orderId, PaymentMethod method);
    OrderReport getOrderReport(LocalDate from, LocalDate to);
}
```

### 4. CustomerManagementInterface
```java
public interface CustomerManagementInterface {
    Customer registerCustomer(Customer customer);
    boolean upgradeMembership(long customerId, MembershipType newType);
    List<Order> getCustomerOrderHistory(long customerId);
    CustomerStatistics getCustomerStatistics(long customerId);
}
```

### 5. ReportingInterface
```java
public interface ReportingInterface {
    RevenueReport getDailyRevenue(LocalDate date);
    ComputerUsageReport getComputerUsageReport(LocalDate from, LocalDate to);
    CustomerAnalytics getCustomerAnalytics(LocalDate from, LocalDate to);
    DashboardReport getDashboardReport();
}
```

## 🎨 Giao diện CLI

### Menu chính
```
📋 MENU CHÍNH - QUẢN LÝ QUÁN NÉT
1️⃣  Quản lý máy tính
2️⃣  Quản lý phiên sử dụng  
3️⃣  Quản lý hóa đơn
4️⃣  Quản lý khách hàng
5️⃣  Báo cáo thống kê
6️⃣  Quản lý thu chi
7️⃣  Khóa sổ ngày
0️⃣  Thoát hệ thống
```

### 🖥️ **Quản lý máy tính**
```
┌────────────────────────────────────────────────┐
│                QUAN LY MAY TINH                │
├────────────────────────────────────────────────┤
│  1. Them may moi                               │
│  2. Cap nhat thong tin may                     │
│  3. Thay doi trang thai may                    │
│  4. Xem danh sach may                          │
│  5. Len lich bao tri                           │
│  6. Hoan thanh bao tri                         │
│  7. Thong ke may tinh                          │
│  0. Quay lai                                   │
└────────────────────────────────────────────────┘
```

### 👥 **Quản lý khách hàng**
```
┌────────────────────────────────────────────────┐
│                QUAN LY KHACH HANG              │
├────────────────────────────────────────────────┤
│  1. Them khach hang moi                        │
│  2. Cap nhat thong tin khach hang               │
│  3. Tim kiem khach hang                        │
│  4. Xem danh sach khach hang                   │
│  5. Xem khach hang VIP                         │
│  6. Xem khach hang co sinh nhat                │
│  7. Cap nhat diem thuong                       │
│  8. Thong ke khach hang                        │
│  0. Quay lai                                   │
└────────────────────────────────────────────────┘
```

### 🧾 **Quản lý hóa đơn**
```
┌────────────────────────────────────────────────┐
│                QUAN LY HOA DON                 │
├────────────────────────────────────────────────┤
│  1. Tao hoa don moi                           │
│  2. Thanh toan hoa don                        │
│  3. Hoan tien hoa don                         │
│  4. Xem danh sach hoa don                     │
│  5. Xem hoa don cho thanh toan                │
│  6. Xem hoa don da thanh toan                 │
│  7. Thong ke hoa don                          │
│  0. Quay lai                                  │
└────────────────────────────────────────────────┘
```

### 📊 **Báo cáo thống kê**
```
┌────────────────────────────────────────────────┐
│                BAO CAO THONG KE                │
├────────────────────────────────────────────────┤
│  1. Bao cao doanh thu                         │
│  2. Bao cao phien su dung                      │
│  3. Bao cao khach hang                         │
│  4. Bao cao tong quan                          │
│  5. Bao cao hang ngay                          │
│  6. Bao cao hang thang                         │
│  7. Xuat bao cao ra file                       │
│  8. So sanh doanh thu                         │
│  0. Quay lai                                   │
└────────────────────────────────────────────────┘
```

### 💰 **Quản lý thu chi**
```
┌────────────────────────────────────────────────┐
│                QUAN LY THU CHI                 │
├────────────────────────────────────────────────┤
│  1. Ghi thu                                   │
│  2. Ghi chi                                   │
│  3. Xem so thu chi                            │
│  4. Bao cao thu chi                           │
│  0. Quay lai                                  │
└────────────────────────────────────────────────┘
```

## 🎯 Mô tả giao diện hoạt động

### 📋 **Danh sách máy tính**
```
┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────┐
│                                    DANH SACH MAY TINH                                                         │
├────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ ID  │ Ma may      │ Ten may        │ Vi tri        │ Gia/gio      │ Trang thai   │
├────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ 1   │ PC001       │ May Gaming 1   │ Tang 1 - Khu A │ 15,000 VND  │ San sang      │
│ 2   │ PC002       │ May VIP 1      │ Tang 2 - VIP  │ 25,000 VND  │ Dang su dung │
│ 3   │ PC003       │ May Thoai 1    │ Tang 3 - Thoai │ 10,000 VND  │ Bao tri      │
└────────────────────────────────────────────────────────────────────────────────────────────────────────────────┘
```

### 👥 **Danh sách khách hàng**
```
┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────┐
│                                    DANH SACH KHACH HANG                                                         │
├────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ ID  │ Ma KH    │ Ho ten        │ SDT        │ Loai TV     │ Diem  │ Chi tieu   │ Trang thai   │
├────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ 1   │ CUS001   │ Nguyen Van A  │ 0123456789 │ Thuong      │ 1500  │ 2,500,000 VND │ Hoat dong   │
│ 2   │ CUS002   │ Tran Thi B    │ 0987654321 │ VIP         │ 5000  │ 5,500,000 VND │ Hoat dong   │
└────────────────────────────────────────────────────────────────────────────────────────────────────────────────┘
```

### 🧾 **Danh sách hóa đơn**
```
┌──────────────────────────────────────────────────────────────────────────────┐
│                              DANH SACH HOA DON                               │
├──────────────────────────────────────────────────────────────────────────────┤
│ ID  │ Ma hoa don   │ Khach hang  │ Loai         │ Tong tien   │ Trang thai   │
├──────────────────────────────────────────────────────────────────────────────┤
│ 1   │ ORD001       │ CUS001      │ Hoa don net   │ 75,000 VND  │ Da thanh toan │
│ 2   │ ORD002       │ Khach le    │ Hoa don dich vu │ 50,000 VND  │ Cho thanh toan │
└──────────────────────────────────────────────────────────────────────────────┘
```

### 📊 **Báo cáo doanh thu**
```
┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────┐
│                                    BAO CAO DOANH THU                                                          │
├────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│  Ngay bao cao: 2024-01-15                                                                                     │
│  Thoi gian tao: 2024-01-15 14:30                                                                             │
├────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│  TONG QUAN:                                                                                                   │
│  Tong doanh thu: 2,500,000 VND                                                                                │
│  Doanh thu thuc: 2,200,000 VND                                                                                │
│  Tong so hoa don: 45                                                                                          │
│  Hoa don da thanh toan: 40                                                                                     │
│  Hoa don cho thanh toan: 3                                                                                     │
│  Hoa don da hoan: 2                                                                                            │
└────────────────────────────────────────────────────────────────────────────────────────────────────────────────┘
```

## 🔒 Bảo mật

- ✅ Xác thực người dùng
- ✅ Phân quyền theo vai trò (Admin, Staff, Cashier)
- ✅ Log hoạt động hệ thống
- ✅ Mã hóa mật khẩu

## 📈 Performance

- ✅ Index database tối ưu
- ✅ Connection pooling
- ✅ Query optimization
- ✅ Caching dữ liệu

## 🚀 Roadmap

### Phase 1: Core Features ✅
- [x] Database schema
- [x] Basic CLI
- [x] Connection management
- [x] Basic structure
- [x] Entity classes
- [x] Repository layer
- [x] Service layer
- [x] Business logic implementation

### Phase 2: Advanced Features (Đang phát triển)
- [x] Quản lý máy tính hoàn chỉnh
- [x] Quản lý khách hàng với hệ thống điểm thưởng
- [x] Quản lý hóa đơn đa dạng
- [x] Báo cáo thống kê chi tiết
- [x] Quản lý thu chi
- [x] Khóa sổ ngày
- [ ] Tối ưu hóa performance
- [ ] Cải thiện giao diện CLI

### Phase 3: Future Features
- [ ] Web interface (Spring Boot)
- [ ] Real-time monitoring
- [ ] Mobile app
- [ ] API integration
- [ ] Multi-language support
- [ ] Advanced analytics

## 👥 Đóng góp

1. Fork dự án
2. Tạo feature branch
3. Commit changes
4. Push to branch
5. Tạo Pull Request

## 📄 License

MIT License - Xem file LICENSE để biết thêm chi tiết.

## 📞 Liên hệ

- **Developer**: Quang Huy
- **Email**: quanghuydao17@gmail.com
- **SỐ Điện Thoại**: 0362600321

---


