package repository;

import model.Customer;
import model.MembershipType;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Interface quản lý dữ liệu khách hàng
 */
public interface CustomerRepository {
    
    /**
     * Thêm khách hàng mới
     */
    boolean addCustomer(Customer customer);
    
    /**
     * Cập nhật thông tin khách hàng
     */
    boolean updateCustomer(Customer customer);
    
    /**
     * Xóa khách hàng theo ID
     */
    boolean deleteCustomer(long customerId);
    
    /**
     * Tìm khách hàng theo ID
     */
    Customer findById(long customerId);
    
    /**
     * Tìm khách hàng theo mã khách hàng
     */
    Customer findByCustomerCode(String customerCode);
    
    /**
     * Tìm khách hàng theo số điện thoại
     */
    Customer findByPhone(String phone);
    
    /**
     * Tìm khách hàng theo email
     */
    Customer findByEmail(String email);
    
    /**
     * Lấy tất cả khách hàng
     */
    List<Customer> findAll();
    
    /**
     * Lấy khách hàng theo loại thành viên
     */
    List<Customer> findByMembershipType(MembershipType membershipType);
    
    /**
     * Lấy khách hàng đang hoạt động
     */
    List<Customer> findActiveCustomers();
    
    /**
     * Lấy khách hàng không hoạt động
     */
    List<Customer> findInactiveCustomers();
    
    /**
     * Tìm kiếm khách hàng theo tên
     */
    List<Customer> searchByName(String name);
    
    /**
     * Tìm kiếm khách hàng theo số điện thoại
     */
    List<Customer> searchByPhone(String phone);
    
    /**
     * Lấy khách hàng VIP
     */
    List<Customer> findVipCustomers();
    
    /**
     * Lấy khách hàng có điểm thưởng cao
     */
    List<Customer> findTopCustomersByPoints(int limit);
    
    /**
     * Lấy khách hàng có tổng chi tiêu cao
     */
    List<Customer> findTopCustomersBySpending(int limit);
    
    /**
     * Lấy khách hàng mới trong khoảng thời gian
     */
    List<Customer> findNewCustomers(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Đếm số khách hàng theo loại thành viên
     */
    long countByMembershipType(MembershipType membershipType);
    
    /**
     * Đếm số khách hàng đang hoạt động
     */
    long countActiveCustomers();
    
    /**
     * Đếm số khách hàng mới trong tháng
     */
    long countNewCustomersThisMonth();
    
    /**
     * Kiểm tra mã khách hàng có tồn tại không
     */
    boolean isCustomerCodeExists(String customerCode);
    
    /**
     * Kiểm tra số điện thoại có tồn tại không
     */
    boolean isPhoneExists(String phone);
    
    /**
     * Kiểm tra email có tồn tại không
     */
    boolean isEmailExists(String email);
    
    /**
     * Cập nhật điểm thưởng
     */
    boolean updatePoints(long customerId, int points);
    
    /**
     * Cập nhật tổng chi tiêu
     */
    boolean updateTotalSpent(long customerId, java.math.BigDecimal amount);
    
    /**
     * Cập nhật loại thành viên
     */
    boolean updateMembershipType(long customerId, MembershipType membershipType);
    
    /**
     * Kích hoạt/vô hiệu hóa khách hàng
     */
    boolean setActiveStatus(long customerId, boolean isActive);
    
    /**
     * Lấy khách hàng có ngày sinh trong tháng
     */
    List<Customer> findCustomersWithBirthdayThisMonth();
    
    /**
     * Lấy khách hàng theo khoảng tuổi
     */
    List<Customer> findCustomersByAgeRange(int minAge, int maxAge);
}
