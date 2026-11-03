// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.auth;

// LocalDateTime: Ngày/giờ không mang múi giờ; project quy ước UTC.
import java.time.LocalDateTime;

/** Model thuần Java cho RefreshTokenRow. MyBatis đọc/ghi bằng SQL tường minh, không có JPA dirty checking. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class RefreshTokenRow { // Khai báo class RefreshTokenRow; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // ID dòng refresh token.
    private Long id; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Chủ sở hữu token, dùng để khóa user trước khi rotation.
    private Long userId; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // SHA-256 của token; database không lưu token thô.
    private String tokenHash; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Thời điểm hết hạn theo UTC.
    private LocalDateTime expiresAt; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Token đã dùng/thu hồi không được gia hạn lại.
    private boolean revoked; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public RefreshTokenRow() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc id: ID dòng refresh token.
    public Long getId() { return id; } // Trả field id; không nhận tham số và không query DB.
    // Gán id vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setId(Long id) { this.id = id; } // Gán field id; setter không tự validate hay ghi DB.
    // Đọc userId: Chủ sở hữu token, dùng để khóa user trước khi rotation.
    public Long getUserId() { return userId; } // Trả field userId; không nhận tham số và không query DB.
    // Gán userId vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setUserId(Long userId) { this.userId = userId; } // Gán field userId; setter không tự validate hay ghi DB.
    // Đọc tokenHash: SHA-256 của token; database không lưu token thô.
    public String getTokenHash() { return tokenHash; } // Trả field tokenHash; không nhận tham số và không query DB.
    // Gán tokenHash vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setTokenHash(String tokenHash) { this.tokenHash = tokenHash; } // Gán field tokenHash; setter không tự validate hay ghi DB.
    // Đọc expiresAt: Thời điểm hết hạn theo UTC.
    public LocalDateTime getExpiresAt() { return expiresAt; } // Trả field expiresAt; không nhận tham số và không query DB.
    // Gán expiresAt vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; } // Gán field expiresAt; setter không tự validate hay ghi DB.
    // Đọc revoked: Token đã dùng/thu hồi không được gia hạn lại.
    public boolean isRevoked() { return revoked; } // Trả field revoked; không nhận tham số và không query DB.
    // Gán revoked vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setRevoked(boolean revoked) { this.revoked = revoked; } // Gán field revoked; setter không tự validate hay ghi DB.
} // Kết thúc model RefreshTokenRow.

