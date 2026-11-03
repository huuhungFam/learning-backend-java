// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.auth;

// Set: Tập hợp loại phần tử trùng.
import java.util.Set;

/** DTO đầu vào. Validation kiểm dữ liệu; controller/service tiếp tục kiểm quyền và quy tắc nghiệp vụ. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class RolesRequest { // Khai báo class RolesRequest; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // Tập tên role cần thay thế toàn bộ: USER, STAFF hoặc ADMIN.
    @jakarta.validation.constraints.NotEmpty // Không null và không rỗng; chưa kiểm nội dung từng phần tử.
    @jakarta.validation.constraints.Size(max = 3) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private Set<String> roles; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public RolesRequest() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc roles: Tập tên role cần thay thế toàn bộ: USER, STAFF hoặc ADMIN.
    public Set<String> getRoles() { return roles; } // Trả field roles; không nhận tham số và không query DB.
    // Gán roles vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setRoles(Set<String> roles) { this.roles = roles; } // Gán field roles; setter không tự validate hay ghi DB.
} // Kết thúc model RolesRequest.

