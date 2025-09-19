package service.impl;

import model.Customer;
import model.MembershipType;
import model.dto.CustomerStatistics;
import repository.CustomerRepository;
import repository.impl.CustomerRepositoryImpl;
import service.CustomerManagementInterface;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Implementation của CustomerManagementInterface
 */
public class CustomerManagementServiceImpl implements CustomerManagementInterface {
    
    private CustomerRepository customerRepository;
    
    public CustomerManagementServiceImpl() {
        this.customerRepository = new CustomerRepositoryImpl();
    }
    
    @Override
    public boolean addCustomer(String customerCode, String fullName, String phone, String email, 
                             LocalDate dateOfBirth, String address, MembershipType membershipType) {
        try {
            Customer customer = new Customer(customerCode, fullName, phone, membershipType);
            customer.setEmail(email);
            customer.setDateOfBirth(dateOfBirth);
            customer.setAddress(address);
            
            return customerRepository.addCustomer(customer);
        } catch (Exception e) {
            System.err.println("Lỗi khi thêm khách hàng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean updateCustomer(Customer customer) {
        try {
            return customerRepository.updateCustomer(customer);
        } catch (Exception e) {
            System.err.println("Lỗi khi cập nhật khách hàng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean deleteCustomer(long customerId) {
        try {
            return customerRepository.deleteCustomer(customerId);
        } catch (Exception e) {
            System.err.println("Lỗi khi xóa khách hàng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public Customer findCustomerById(long customerId) {
        try {
            return customerRepository.findById(customerId);
        } catch (Exception e) {
            System.err.println("Lỗi khi tìm khách hàng: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public Customer findCustomerByCode(String customerCode) {
        try {
            return customerRepository.findByCustomerCode(customerCode);
        } catch (Exception e) {
            System.err.println("Lỗi khi tìm khách hàng theo mã: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public Customer findCustomerByPhone(String phone) {
        try {
            return customerRepository.findByPhone(phone);
        } catch (Exception e) {
            System.err.println("Lỗi khi tìm khách hàng theo số điện thoại: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public Customer findCustomerByEmail(String email) {
        try {
            return customerRepository.findByEmail(email);
        } catch (Exception e) {
            System.err.println("Lỗi khi tìm khách hàng theo email: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Customer> getAllCustomers() {
        try {
            return customerRepository.findAll();
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy danh sách khách hàng: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Customer> getActiveCustomers() {
        try {
            return customerRepository.findActiveCustomers();
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khách hàng đang hoạt động: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Customer> getInactiveCustomers() {
        try {
            return customerRepository.findInactiveCustomers();
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khách hàng không hoạt động: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Customer> searchCustomersByName(String name) {
        try {
            return customerRepository.searchByName(name);
        } catch (Exception e) {
            System.err.println("Lỗi khi tìm kiếm khách hàng theo tên: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Customer> searchCustomersByPhone(String phone) {
        try {
            return customerRepository.searchByPhone(phone);
        } catch (Exception e) {
            System.err.println("Lỗi khi tìm kiếm khách hàng theo số điện thoại: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Customer> getCustomersByMembershipType(MembershipType membershipType) {
        try {
            return customerRepository.findByMembershipType(membershipType);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khách hàng theo loại thành viên: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Customer> getVipCustomers() {
        try {
            return customerRepository.findVipCustomers();
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khách hàng VIP: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Customer> getTopCustomersByPoints(int limit) {
        try {
            return customerRepository.findTopCustomersByPoints(limit);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khách hàng có điểm cao: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Customer> getTopCustomersBySpending(int limit) {
        try {
            return customerRepository.findTopCustomersBySpending(limit);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khách hàng chi tiêu cao: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Customer> getNewCustomers(LocalDateTime startDate, LocalDateTime endDate) {
        try {
            return customerRepository.findNewCustomers(startDate, endDate);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khách hàng mới: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Customer> getCustomersWithBirthdayThisMonth() {
        try {
            return customerRepository.findCustomersWithBirthdayThisMonth();
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khách hàng có sinh nhật trong tháng: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public List<Customer> getCustomersByAgeRange(int minAge, int maxAge) {
        try {
            return customerRepository.findCustomersByAgeRange(minAge, maxAge);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khách hàng theo độ tuổi: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public boolean updateCustomerPoints(long customerId, int points) {
        try {
            return customerRepository.updatePoints(customerId, points);
        } catch (Exception e) {
            System.err.println("Lỗi khi cập nhật điểm thưởng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean addCustomerPoints(long customerId, int points) {
        try {
            Customer customer = customerRepository.findById(customerId);
            if (customer != null) {
                int newPoints = customer.getPoints() + points;
                return customerRepository.updatePoints(customerId, newPoints);
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi thêm điểm thưởng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean useCustomerPoints(long customerId, int points) {
        try {
            Customer customer = customerRepository.findById(customerId);
            if (customer != null && customer.getPoints() >= points) {
                int newPoints = customer.getPoints() - points;
                return customerRepository.updatePoints(customerId, newPoints);
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi sử dụng điểm thưởng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean updateCustomerSpending(long customerId, BigDecimal amount) {
        try {
            return customerRepository.updateTotalSpent(customerId, amount);
        } catch (Exception e) {
            System.err.println("Lỗi khi cập nhật tổng chi tiêu: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean addCustomerSpending(long customerId, BigDecimal amount) {
        try {
            Customer customer = customerRepository.findById(customerId);
            if (customer != null) {
                BigDecimal newSpending = customer.getTotalSpent().add(amount);
                boolean updated = customerRepository.updateTotalSpent(customerId, newSpending);
                
                if (updated) {
                    // Tự động cập nhật loại thành viên
                    updateMembershipTypeAutomatically(customerId);
                }
                
                return updated;
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi thêm chi tiêu: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean updateMembershipType(long customerId, MembershipType membershipType) {
        try {
            return customerRepository.updateMembershipType(customerId, membershipType);
        } catch (Exception e) {
            System.err.println("Lỗi khi cập nhật loại thành viên: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean activateCustomer(long customerId) {
        try {
            return customerRepository.setActiveStatus(customerId, true);
        } catch (Exception e) {
            System.err.println("Lỗi khi kích hoạt khách hàng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean deactivateCustomer(long customerId) {
        try {
            return customerRepository.setActiveStatus(customerId, false);
        } catch (Exception e) {
            System.err.println("Lỗi khi vô hiệu hóa khách hàng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean isCustomerCodeExists(String customerCode) {
        try {
            return customerRepository.isCustomerCodeExists(customerCode);
        } catch (Exception e) {
            System.err.println("Lỗi khi kiểm tra mã khách hàng: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean isPhoneExists(String phone) {
        try {
            return customerRepository.isPhoneExists(phone);
        } catch (Exception e) {
            System.err.println("Lỗi khi kiểm tra số điện thoại: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public boolean isEmailExists(String email) {
        try {
            return customerRepository.isEmailExists(email);
        } catch (Exception e) {
            System.err.println("Lỗi khi kiểm tra email: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public String generateCustomerCode() {
        String prefix = "CUS";
        long timestamp = System.currentTimeMillis();
        String timestampStr = String.valueOf(timestamp).substring(8); // Lấy 3 số cuối
        
        String customerCode = prefix + timestampStr;
        
        // Kiểm tra mã có trùng không
        int attempts = 0;
        while (isCustomerCodeExists(customerCode) && attempts < 10) {
            timestamp = System.currentTimeMillis();
            timestampStr = String.valueOf(timestamp).substring(8);
            customerCode = prefix + timestampStr;
            attempts++;
        }
        
        return customerCode;
    }
    
    @Override
    public CustomerStatistics getCustomerStatistics() {
        try {
            CustomerStatistics stats = new CustomerStatistics();
            
            List<Customer> allCustomers = customerRepository.findAll();
            stats.setTotalCustomers(allCustomers.size());
            stats.setActiveCustomers((int) customerRepository.countActiveCustomers());
            stats.setInactiveCustomers(stats.getTotalCustomers() - stats.getActiveCustomers());
            
            stats.setRegularMembers((int) customerRepository.countByMembershipType(MembershipType.REGULAR));
            stats.setVipMembers((int) customerRepository.countByMembershipType(MembershipType.VIP));
            stats.setPremiumMembers((int) customerRepository.countByMembershipType(MembershipType.PREMIUM));
            
            stats.setNewCustomersThisMonth((int) customerRepository.countNewCustomersThisMonth());
            
            // Tính tổng doanh thu và điểm thưởng
            BigDecimal totalRevenue = BigDecimal.ZERO;
            int totalPoints = 0;
            
            for (Customer customer : allCustomers) {
                totalRevenue = totalRevenue.add(customer.getTotalSpent());
                totalPoints += customer.getPoints();
            }
            
            stats.setTotalRevenue(totalRevenue);
            stats.setTotalPoints(totalPoints);
            
            // Tính trung bình
            if (stats.getTotalCustomers() > 0) {
                BigDecimal averageSpending = totalRevenue.divide(BigDecimal.valueOf(stats.getTotalCustomers()), 2, BigDecimal.ROUND_HALF_UP);
                stats.setAverageSpending(averageSpending);
                stats.setAveragePoints(totalPoints / stats.getTotalCustomers());
            } else {
                stats.setAverageSpending(BigDecimal.ZERO);
                stats.setAveragePoints(0);
            }
            
            return stats;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy thống kê khách hàng: " + e.getMessage());
            return new CustomerStatistics();
        }
    }
    
    @Override
    public MembershipType calculateMembershipType(BigDecimal totalSpent) {
        if (totalSpent.compareTo(BigDecimal.valueOf(10000000)) >= 0) { // >= 10 triệu
            return MembershipType.PREMIUM;
        } else if (totalSpent.compareTo(BigDecimal.valueOf(5000000)) >= 0) { // >= 5 triệu
            return MembershipType.VIP;
        } else {
            return MembershipType.REGULAR;
        }
    }
    
    @Override
    public boolean updateMembershipTypeAutomatically(long customerId) {
        try {
            Customer customer = customerRepository.findById(customerId);
            if (customer != null) {
                MembershipType newType = calculateMembershipType(customer.getTotalSpent());
                if (!customer.getMembershipType().equals(newType)) {
                    return customerRepository.updateMembershipType(customerId, newType);
                }
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi cập nhật loại thành viên tự động: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public List<Customer> getCustomersNeedingMembershipUpdate() {
        try {
            List<Customer> customers = customerRepository.findAll();
            return customers.stream()
                    .filter(customer -> {
                        MembershipType currentType = customer.getMembershipType();
                        MembershipType calculatedType = calculateMembershipType(customer.getTotalSpent());
                        return !currentType.equals(calculatedType);
                    })
                    .collect(java.util.stream.Collectors.toList());
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy khách hàng cần cập nhật loại thành viên: " + e.getMessage());
        }
        return List.of();
    }
    
    @Override
    public boolean updateAllCustomersMembership() {
        try {
            List<Customer> customers = getCustomersNeedingMembershipUpdate();
            boolean allUpdated = true;
            
            for (Customer customer : customers) {
                MembershipType newType = calculateMembershipType(customer.getTotalSpent());
                if (!customerRepository.updateMembershipType(customer.getId(), newType)) {
                    allUpdated = false;
                }
            }
            
            return allUpdated;
        } catch (Exception e) {
            System.err.println("Lỗi khi cập nhật loại thành viên cho tất cả khách hàng: " + e.getMessage());
        }
        return false;
    }
}
