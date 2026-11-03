package com.learning.customer;

import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
import com.learning.user.User;
import com.learning.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * CUSTOMER SERVICE - LƯU TRỮ HỒ SƠ KHÁCH HÀNG
 * Khác biệt giữa User và Customer:
 * - User: Dùng để ĐĂNG NHẬP (Chứa Email, Password, Phân quyền).
 * - Customer: Chứa THÔNG TIN GIAO HÀNG (Địa chỉ, SĐT). 
 * Khách vãng lai có thể có bản ghi Customer với userId null; trong project hiện
 * tại, ADMIN/STAFF dùng ORDER_CREATE để tạo đơn hộ khách đó.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private final CustomerMapper customerMapper;

    @Transactional(readOnly = true)
    public List<CustomerResponse> getAll() {
        return customerRepository.findAllByActiveTrueOrderByFullNameAsc().stream()
                .map(customerMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CustomerResponse getById(Long id) {
        Customer customer = customerRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new AppException(ErrorCode.CUSTOMER_NOT_FOUND));
        return customerMapper.toResponse(customer);
    }

    /**
     * TẠO HỒ SƠ KHÁCH HÀNG
     */
    @Transactional
    public CustomerResponse create(CustomerRequest request) {
        log.info("Khởi tạo hồ sơ khách hàng mới: {}", request.getFullName());
        Customer customer = customerMapper.toEntity(request);

        // LƯU Ý KHI LIÊN KẾT:
        // Khách hàng có quyền "Không liên kết với User" nếu họ mua hàng ẩn danh (Không đăng nhập).
        // Nhưng nếu họ ĐÃ có tài khoản (truyền lên userId), ta phải bắt buộc check xem tài khoản đó có thực trong DB không.
        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND, "Không tìm thấy user với id: " + request.getUserId()));
            customer.setUser(user); // Móc nối Customer vào User (Làm cơ sở để sau này khách hàng đăng nhập xem lại lịch sử mua hàng)
        }

        customer = customerRepository.save(customer);
        return customerMapper.toResponse(customer);
    }

    /**
     * CẬP NHẬT HỒ SƠ KHÁCH HÀNG
     */
    @Transactional
    public CustomerResponse update(Long id, CustomerRequest request) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CUSTOMER_NOT_FOUND));

        customerMapper.updateEntity(customer, request);
        
        // Quá trình cập nhật cũng phải cân nhắc rủi ro Link/Unlink với User
        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND, "Không tìm thấy user với id: " + request.getUserId()));
            customer.setUser(user);
        } else {
            // Nếu người ta gỡ userId ra, ta gỡ liên kết đi
            customer.setUser(null);
        }

        customer = customerRepository.save(customer);
        return customerMapper.toResponse(customer);
    }

    /**
     * VÔ HIỆU HÓA HỒ SƠ KHÁCH HÀNG (SOFT DELETE)
     * Order cũ vẫn cần Customer để đọc lịch sử, nên không xóa vật lý bản ghi.
     */
    @Transactional
    public void delete(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CUSTOMER_NOT_FOUND));
        customer.setActive(false);
        customerRepository.save(customer);
    }
}
