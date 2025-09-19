package service;

import model.Customer;
import model.MembershipType;
import model.dto.CustomerStatistics;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Interface quản lý khách hàng
 */
public interface CustomerManagementInterface {
    
    /**
     * Thêm khách hàng mới
     */
    boolean addCustomer(String customerCode, String fullName, String phone, String email, 
                       LocalDate dateOfBirth, String address, MembershipType membershipType);
    
    /**
     * Cập nhật thông tin khách hàng
     */
    boolean updateCustomer(Customer customer);
    
    /**
     * Xóa khách hàng
     */
    boolean deleteCustomer(long customerId);
    
    /**
     * Tìm khách hàng theo ID
     */
    Customer findCustomerById(long customerId);
    
    /**
     * Tìm khách hàng theo mã khách hàng
     */
    Customer findCustomerByCode(String customerCode);
    
    /**
     * Tìm khách hàng theo số điện thoại
     */
    Customer findCustomerByPhone(String phone);
    
    /**
     * Tìm khách hàng theo email
     */
    Customer findCustomerByEmail(String email);
    
    /**
     * Lấy tất cả khách hàng
     */
    List<Customer> getAllCustomers();
    
    /**
     * Lấy khách hàng đang hoạt động
     */
    List<Customer> getActiveCustomers();
    
    /**
     * Lấy khách hàng không hoạt động
     */
    List<Customer> getInactiveCustomers();
    
    /**
     * Tìm kiếm khách hàng theo tên
     */
    List<Customer> searchCustomersByName(String name);
    
    /**
     * Tìm kiếm khách hàng theo số điện thoại
     */
    List<Customer> searchCustomersByPhone(String phone);
    
    /**
     * Lấy khách hàng theo loại thành viên
     */
    List<Customer> getCustomersByMembershipType(MembershipType membershipType);
    
    /**
     * Lấy khách hàng VIP
     */
    List<Customer> getVipCustomers();
    
    /**
     * Lấy khách hàng có điểm thưởng cao
     */
    List<Customer> getTopCustomersByPoints(int limit);
    
    /**
     * Lấy khách hàng có tổng chi tiêu cao
     */
    List<Customer> getTopCustomersBySpending(int limit);
    
    /**
     * Lấy khách hàng mới trong khoảng thời gian
     */
    List<Customer> getNewCustomers(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Lấy khách hàng có sinh nhật trong tháng
     */
    List<Customer> getCustomersWithBirthdayThisMonth();
    
    /**
     * Lấy khách hàng theo độ tuổi
     */
    List<Customer> getCustomersByAgeRange(int minAge, int maxAge);
    
    /**
     * Cập nhật điểm thưởng
     */
    boolean updateCustomerPoints(long customerId, int points);
    
    /**
     * Thêm điểm thưởng
     */
    boolean addCustomerPoints(long customerId, int points);
    
    /**
     * Sử dụng điểm thưởng
     */
    boolean useCustomerPoints(long customerId, int points);
    
    /**
     * Cập nhật tổng chi tiêu
     */
    boolean updateCustomerSpending(long customerId, java.math.BigDecimal amount);
    
    /**
     * Thêm chi tiêu
     */
    boolean addCustomerSpending(long customerId, java.math.BigDecimal amount);
    
    /**
     * Cập nhật loại thành viên
     */
    boolean updateMembershipType(long customerId, MembershipType membershipType);
    
    /**
     * Kích hoạt khách hàng
     */
    boolean activateCustomer(long customerId);
    
    /**
     * Vô hiệu hóa khách hàng
     */
    boolean deactivateCustomer(long customerId);
    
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
     * Tạo mã khách hàng mới
     */
    String generateCustomerCode();
    
    /**
     * Lấy thống kê khách hàng
     */
    CustomerStatistics getCustomerStatistics();
    
    /**
     * Tính toán loại thành viên dựa trên chi tiêu
     */
    MembershipType calculateMembershipType(java.math.BigDecimal totalSpent);
    
    /**
     * Cập nhật loại thành viên tự động
     */
    boolean updateMembershipTypeAutomatically(long customerId);
    
    /**
     * Lấy khách hàng cần cập nhật loại thành viên
     */
    List<Customer> getCustomersNeedingMembershipUpdate();
    
    /**
     * Cập nhật loại thành viên cho tất cả khách hàng
     */
    boolean updateAllCustomersMembership();
}
