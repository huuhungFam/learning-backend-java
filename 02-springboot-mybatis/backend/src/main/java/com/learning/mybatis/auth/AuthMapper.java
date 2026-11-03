// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.auth;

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
public interface AuthMapper { // Khai báo interface AuthMapper; proxy MyBatis cung cấp implementation tại runtime.
    Optional<UserAccount> findByEmail(@Param("email") String email); // Đọc hash phục vụ login.
    Optional<UserAccount> findById(@Param("id") Long id); // JWT filter đọc trạng thái hiện tại từ DB.
    Optional<UserAccount> lockUser(@Param("id") Long id); // Khóa dòng DB tới commit/rollback, không đổi active và không khóa tài khoản đăng nhập.
    int insertUser(UserAccount user); // Lưu tài khoản và lấy generated ID.
    List<String> roles(@Param("userId") Long userId); // Lấy tên các role.
    List<String> permissions(@Param("userId") Long userId); // Hợp các permission từ nhiều role.
    boolean roleExists(@Param("role") String role); // Kiểm tra role trước khi gán.
    int assignRole(@Param("userId") Long userId, @Param("role") String role); // Ghi bảng nối user_roles.
    int clearRoles(@Param("userId") Long userId); // Thay role chạy trong cùng transaction.
    int updateActive(@Param("id") Long id, @Param("active") boolean active); // Khóa/mở tài khoản.
    int insertRefresh(RefreshTokenRow token); // Chỉ lưu token hash và hạn UTC.
    Optional<RefreshTokenRow> findRefresh(@Param("hash") String hash); // Đọc userId của token trước khi giữ khóa dòng User.
    Optional<RefreshTokenRow> lockRefresh(@Param("hash") String hash); // Khóa token sau user để thống nhất thứ tự.
    int revokeAll(@Param("userId") Long userId); // Login mới/logout thu hồi mọi refresh token của user.
    int revokeOne(@Param("id") Long id); // Rotation thu hồi đúng token vừa dùng.
} // Kết thúc hợp đồng truy cập database.

