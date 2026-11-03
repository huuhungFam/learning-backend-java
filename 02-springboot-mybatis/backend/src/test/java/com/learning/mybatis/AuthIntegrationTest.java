// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis;

// Test: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.junit.jupiter.api.Test;
// Map: Tra giá trị theo khóa.
import java.util.Map;
// Các hàm assert kiểm kết quả test.
import static org.junit.jupiter.api.Assertions.*;
// Các hàm get/post/put/patch/delete để dựng request test.
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

class AuthIntegrationTest extends SalesTestSupport { // Kiểm auth với token và hash thật.
    @Test // Đăng ký tạo User và Customer trong cùng transaction.
    void registerCreatesProfileAndNormalizesEmail() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        var account = register("NEW@EXAMPLE.COM"); // Client nhập email hoa.
        assertEquals("new@example.com", account.path("email").asText()); // Email được chuẩn hóa.
        String token = login("NEW@EXAMPLE.COM").path("accessToken").asText(); // Login cũng normalize.
        var customer = send(get("/api/v1/customers/me"), token, 200); // USER không cần biết customerId.
        assertEquals(account.path("id").asLong(), customer.path("userId").asLong()); // Hồ sơ liên kết đúng user.
        assertFalse(account.has("passwordHash")); // Không lộ hash trong response.
        postJson("/api/v1/auth/register", Map.of("email", "new@example.com", "password", PASSWORD, "fullName", "Again"), null, 409); // Tên email trùng bị chặn.
    } // Kết thúc test đăng ký.
    @Test // Guest tồn tại có cùng email không được chiếm hồ sơ qua register.
    void guestConflictRollsBackUserCreation() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        postJson("/api/v1/customers", Map.of("fullName", "Guest", "email", "guest@example.com"), admin, 201); // Staff tạo khách chưa có tài khoản.
        postJson("/api/v1/auth/register", Map.of("email", "guest@example.com", "password", PASSWORD, "fullName", "Guest"), null, 409); // Customer UNIQUE gây rollback transaction.
        assertEquals(0, db.queryForObject("SELECT COUNT(*) FROM users WHERE email='guest@example.com'", Integer.class)); // User được insert trước cũng phải mất.
    } // Kết thúc test rollback đăng ký.
    @Test // Không lộ hash và refresh token thô trong DB.
    void rotationRejectsOldTokenAndStoresOnlyHash() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        register("token@example.com"); // Tạo USER.
        var initial = login("token@example.com"); // Nhận cặp token đầu.
        String old = initial.path("refreshToken").asText(); // Raw token chỉ ở client.
        assertEquals(0, db.queryForObject("SELECT COUNT(*) FROM refresh_tokens WHERE token_hash=?", Integer.class, old)); // DB không chứa raw token.
        var rotated = postJson("/api/v1/auth/refresh", Map.of("refreshToken", old), null, 200); // Rotation thành công.
        assertNotEquals(old, rotated.path("refreshToken").asText()); // Token dài hạn cũng đổi.
        postJson("/api/v1/auth/refresh", Map.of("refreshToken", old), null, 401); // Token cũ dùng lại bị từ chối.
        send(get("/api/v1/auth/me"), rotated.path("accessToken").asText(), 200); // Access token mới dùng được.
    } // Kết thúc test rotation.
    @Test // Token hết hạn không được gia hạn dù chưa revoked.
    void expiredRefreshIsRejected() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long id = register("expired@example.com").path("id").asLong(); // Tạo user để kiểm soát token.
        String raw = login("expired@example.com").path("refreshToken").asText(); // Token thô ở client.
        db.update("UPDATE refresh_tokens SET expires_at=? WHERE user_id=?", java.time.LocalDateTime.now(java.time.ZoneOffset.UTC).minusDays(1), id); // Chỉ fixture rút ngắn hạn để không phải sleep nhiều ngày.
        postJson("/api/v1/auth/refresh", Map.of("refreshToken", raw), null, 401); // Hết hạn là lỗi xác thực.
    } // Kết thúc test expiration.
    @Test // Logout hủy refresh token, access token ngắn hạn còn hiệu lực theo thiết kế.
    void logoutRevokesRefresh() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        register("logout@example.com"); // Fixture USER.
        var tokens = login("logout@example.com"); // Token trước logout.
        send(post("/api/v1/auth/logout"), tokens.path("accessToken").asText(), 204); // Logout thật.
        postJson("/api/v1/auth/refresh", Map.of("refreshToken", tokens.path("refreshToken").asText()), null, 401); // Không còn gia hạn được.
        send(get("/api/v1/auth/me"), tokens.path("accessToken").asText(), 200); // Kiểm chứng giới hạn đã được tài liệu giải thích, không hứa logout vô hiệu JWT ngay.
    } // Kết thúc test logout.
    @Test // Role đổi có hiệu lực với request kế tiếp vì filter đọc DB.
    void roleChangeUpdatesAuthoritiesAndRevokesRefresh() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long id = register("staff@example.com").path("id").asLong(); // Ban đầu chỉ USER.
        var tokens = login("staff@example.com"); // JWT tạo trước khi được gán STAFF.
        send(put("/api/v1/users/" + id + "/roles").contentType("application/json").content("{\"roles\":[\"USER\",\"STAFF\"]}"), admin, 204); // Admin gán hai vai trò.
        postJson("/api/v1/categories", Map.of("name", "Staff writes"), tokens.path("accessToken").asText(), 201); // JWT cũ có quyền mới nhờ đọc DB.
        postJson("/api/v1/auth/refresh", Map.of("refreshToken", tokens.path("refreshToken").asText()), null, 401); // Refresh cũ bị thu hồi.
        send(patch("/api/v1/users/" + id + "/active").param("active", "false"), tokens.path("accessToken").asText(), 403); // STAFF không có USER_MANAGE.
    } // Kết thúc test role.
    @Test // Tài khoản bị khóa không tiếp tục dùng JWT còn hạn.
    void disabledUserIsBlockedImmediately() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long id = register("disabled@example.com").path("id").asLong(); // Tạo tài khoản active.
        String token = login("disabled@example.com").path("accessToken").asText(); // Lấy JWT chưa hết hạn.
        send(patch("/api/v1/users/" + id + "/active").param("active", "false"), admin, 204); // Admin khóa.
        send(get("/api/v1/auth/me"), token, 403); // Filter kiểm cờ active.
        postJson("/api/v1/auth/login", Map.of("email", "disabled@example.com", "password", PASSWORD), null, 403); // Login đúng mật khẩu vẫn bị khóa.
    } // Kết thúc test disabled.
    @Test // Sai password/token đều là lỗi xác thực, không lỗi 500.
    void invalidCredentialsAndJwtReturn401() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        postJson("/api/v1/auth/login", Map.of("email", "admin.test@example.com", "password", "WrongPassword"), null, 401); // Password không khớp BCrypt.
        send(get("/api/v1/auth/me"), "not.a.valid.jwt", 401); // JWT hỏng.
        send(get("/api/v1/auth/me"), null, 401); // Thiếu JWT.
    } // Kết thúc test 401.
    @Test // BCrypt giới hạn 72 bytes, Unicode có thể vượt dù số ký tự còn dưới max.
    void longUnicodePasswordReturns400() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        postJson("/api/v1/auth/register", Map.of("email", "unicode@example.com", "password", "漢".repeat(30), "fullName", "Unicode"), null, 400); // 30 ký tự UTF-8 này chiếm 90 bytes.
        postJson("/api/v1/auth/login", Map.of("email", "admin.test@example.com", "password", "漢".repeat(30)), null, 401); // Login cùng input quá dài vẫn trả lỗi xác thực, không văng 500 từ BCrypt.
    } // Kết thúc test giới hạn password.
} // Kết thúc AuthIntegrationTest.

