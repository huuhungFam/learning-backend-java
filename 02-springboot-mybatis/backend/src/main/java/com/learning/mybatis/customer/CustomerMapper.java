// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.customer;

// Mapper: Đánh dấu interface được MyBatis tạo proxy SQL.
import org.apache.ibatis.annotations.Mapper;
// Param: Đặt tên đối số cho placeholder trong XML.
import org.apache.ibatis.annotations.Param;
// List: Danh sách có thứ tự.
import java.util.List;
// Optional: Kết quả có hoặc không có bản ghi.
import java.util.Optional;

// MyBatis tạo proxy cho interface này rồi ghép method với statement cùng ID trong XML.
@Mapper // Đăng ký mapper để Spring có thể inject bằng constructor.
public interface CustomerMapper { // Khai báo interface CustomerMapper; proxy MyBatis cung cấp implementation tại runtime.
    Optional<Customer> findById(@Param("id") Long id); // Tìm hồ sơ bất kể active để service quyết định.
    Optional<Customer> findByUserId(@Param("userId") Long userId); // Giải quyết ownership từ tài khoản hiện tại.
    List<Customer> search(@Param("keyword") String keyword, @Param("limit") int limit, @Param("offset") long offset); // Danh sách khách active dành cho nhân viên.
    long count(@Param("keyword") String keyword); // Tổng số hồ sơ phù hợp filter.
    int insert(Customer customer); // Dùng cho đăng ký tài khoản hoặc tạo khách vãng lai.
    int update(Customer customer); // Cập nhật liên hệ, không cho đổi user_id qua API.
    int deactivate(@Param("id") Long id); // Ẩn hồ sơ, giữ lịch sử order.
} // Kết thúc hợp đồng truy cập database.

