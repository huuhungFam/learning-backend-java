// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.customer;

// PageResponse: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.common.PageResponse;
// CurrentUser: Helper lấy ID và quyền của người gọi.
import com.learning.mybatis.security.CurrentUser;
// Locale: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.Locale;
// HttpStatus: Các mã HTTP như 400, 401, 404.
import org.springframework.http.HttpStatus;
// Service: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.stereotype.Service;
// Transactional: Mở/ghép transaction qua proxy Spring.
import org.springframework.transaction.annotation.Transactional;
// ResponseStatusException: Lỗi nghiệp vụ mang HTTP status.
import org.springframework.web.server.ResponseStatusException;

@Service // Điều phối hồ sơ khách và mapping DTO.
public class CustomerService { // Khai báo class CustomerService; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final CustomerMapper mapper; // Truy cập bảng customers.
    private final CurrentUser current; // Lấy user từ SecurityContext, không nhận userId tự khai từ client.
    public CustomerService(CustomerMapper mapper, CurrentUser current) { // Spring inject hai bean.
        this.mapper = mapper; // Lưu mapper proxy.
        this.current = current; // Lưu helper xác định người gọi.
    } // Kết thúc constructor.
    @Transactional(readOnly = true) // Query khách hàng cho staff/admin.
    public PageResponse<CustomerResponse> list(String keyword, int page, int size) { // Đọc trang và COUNT cùng bộ lọc.
        String text = keyword.trim(); // Chuẩn hóa input trước cả query và COUNT.
        var rows = mapper.search(text, size, (long) (page - 1) * size); // Không tải toàn bộ bảng.
        return new PageResponse<>(rows.stream().map(this::toResponse).toList(), page, size, mapper.count(text)); // Mapping Java thủ công.
    } // Kết thúc list.
    @Transactional(readOnly = true) // Lấy một hồ sơ theo ID cho API quản trị.
    public CustomerResponse get(Long id) { return toResponse(active(id)); } // Quyền staff/admin được controller kiểm tra.
    @Transactional(readOnly = true) // API /me dành cho chính người đăng nhập.
    public CustomerResponse me() { return toResponse(own()); } // Không cần biết customerId.
    @Transactional // Tạo khách vãng lai do staff/admin thực hiện.
    public CustomerResponse create(CustomerRequest request) { // Tạo tài nguyên theo nghiệp vụ.
        Customer row = new Customer(); // userId giữ null vì API này không liên kết tùy tiện tài khoản.
        apply(row, request); // Chép thông tin liên hệ.
        row.setActive(true); // Hồ sơ mới mặc định hoạt động.
        mapper.insert(row); // Ghi database và nhận ID.
        return toResponse(row); // DTO không chứa thông tin đăng nhập.
    } // Kết thúc create.
    @Transactional // Cập nhật theo ID dành cho người có CUSTOMER_WRITE.
    public CustomerResponse update(Long id, CustomerRequest request) { // Cập nhật bằng SQL tường minh.
        Customer row = active(id); // Chỉ cho sửa hồ sơ active.
        apply(row, request); // Không đổi liên kết userId.
        if (mapper.update(row) != 1) { throw notFound(); } // Phòng hồ sơ bị ẩn sau lần đọc trước.
        return toResponse(row); // Trả thông tin đã ghi.
    } // Kết thúc update.
    @Transactional // Tự cập nhật luôn ép hồ sơ từ token.
    public CustomerResponse updateMe(CustomerRequest request) { return update(own().getId(), request); } // Không dùng customerId trong body.
    @Transactional // Soft delete giữ quan hệ với đơn cũ.
    public void delete(Long id) { // Soft delete, giữ lịch sử/FK.
        if (mapper.deactivate(id) != 1) { throw notFound(); } // Dòng thiếu hoặc đã ẩn trả 404.
    } // Kết thúc delete.
    private Customer own() { // Tìm hồ sơ active liên kết với user đang đăng nhập.
        Customer row = mapper.findByUserId(current.id()).orElseThrow(this::notFound); // USER chỉ có một hồ sơ liên kết.
        if (!row.isActive()) { throw notFound(); } // Hồ sơ inactive không dùng để đặt mới.
        return row; // Đưa model cho các method trong service.
    } // Kết thúc own.
    private Customer active(Long id) { return mapper.findById(id).filter(Customer::isActive).orElseThrow(this::notFound); } // Optional diễn đạt có/không có dữ liệu.
    private void apply(Customer row, CustomerRequest request) { // Chuẩn hóa contact và giữ nguyên liên kết userId.
        row.setFullName(request.getFullName().trim()); // Chuẩn hóa tên.
        row.setEmail(request.getEmail().trim().toLowerCase(Locale.ROOT)); // Locale.ROOT tránh phụ thuộc ngôn ngữ máy.
        row.setPhone(request.getPhone()); // Điện thoại có thể null.
        row.setAddress(request.getAddress()); // Địa chỉ mặc định không sửa địa chỉ đơn đã chốt.
    } // Kết thúc apply.
    private CustomerResponse toResponse(Customer row) { // Mapping model thành DTO bằng constructor.
        return new CustomerResponse(row.getId(), row.getUserId(), row.getFullName(), row.getEmail(), row.getPhone(), row.getAddress()); // Mapping field công khai.
    } // Kết thúc toResponse.
    private ResponseStatusException notFound() { return new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy hồ sơ khách hàng đang hoạt động"); } // Lỗi nghiệp vụ có HTTP status rõ ràng.
} // Kết thúc CustomerService.

