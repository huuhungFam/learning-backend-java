// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis;

// Test: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.junit.jupiter.api.Test;
// List: Danh sách có thứ tự.
import java.util.List;
// Map: Tra giá trị theo khóa.
import java.util.Map;
// Các hàm assert kiểm kết quả test.
import static org.junit.jupiter.api.Assertions.*;
// Các hàm get/post/put/patch/delete để dựng request test.
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

class CustomerIntegrationTest extends SalesTestSupport { // Test hồ sơ, quyền riêng tư và guest customer.
    @Test // USER chỉ sửa contact của hồ sơ do token xác định.
    void userCanUpdateOwnContactButNotAdminCustomerApi() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        String user = userToken("profile@example.com"); // USER được tạo kèm Customer.
        var me = send(get("/api/v1/customers/me"), user, 200); // Hồ sơ hiện tại.
        String body = json.writeValueAsString(Map.of("fullName", "Updated Name", "email", "contact@example.com", "phone", "+84901234567", "address", "New address")); // Contact email có thể khác login email.
        send(put("/api/v1/customers/me").contentType("application/json").content(body), user, 200); // Update đúng hồ sơ.
        assertEquals("Updated Name", send(get("/api/v1/customers/me"), user, 200).path("fullName").asText()); // GET mới kiểm SQL đã ghi.
        assertEquals("profile@example.com", send(get("/api/v1/auth/me"), user, 200).path("email").asText()); // Contact đổi không tự đổi danh tính login.
        send(put("/api/v1/customers/" + me.path("id").asLong()).contentType("application/json").content(body), user, 403); // Route admin vẫn có quyền riêng.
    } // Kết thúc test profile.
    @Test // STAFF/ADMIN có thể tạo, đọc, sửa và soft delete guest.
    void adminManagesGuestCustomers() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long id = postJson("/api/v1/customers", Map.of("fullName", "Guest", "email", "guest@example.com"), admin, 201).path("id").asLong(); // Không có userId.
        assertTrue(send(get("/api/v1/customers/" + id), admin, 200).path("userId").isNull()); // Guest không cần tài khoản.
        send(put("/api/v1/customers/" + id).contentType("application/json").content("{\"fullName\":\"Guest Updated\",\"email\":\"guest@example.com\"}"), admin, 200); // Sửa contact.
        assertEquals(1, send(get("/api/v1/customers").param("keyword", "Guest"), admin, 200).path("totalElements").asInt()); // Filter/count khớp.
        send(delete("/api/v1/customers/" + id), admin, 204); // Ẩn hồ sơ.
        send(get("/api/v1/customers/" + id), admin, 404); // Không thấy ở API active.
    } // Kết thúc test guest.
    @Test // Hồ sơ inactive vẫn giữ lịch sử nhưng không được nhận đơn mới.
    void inactiveCustomerCannotPlaceNewOrder() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        String user = userToken("inactive-profile@example.com"); // User vẫn active.
        long customerId = send(get("/api/v1/customers/me"), user, 200).path("id").asLong(); // ID hồ sơ nghiệp vụ.
        long product = product(category("Catalog"), "Product", "1.00", 2); // Có hàng để tránh lỗi khác che mất điều kiện.
        send(delete("/api/v1/customers/" + customerId), admin, 204); // Chỉ ẩn Customer, không khóa User.
        postJson("/api/v1/orders", orderBody(null, List.of(item(product, 1))), user, 409); // Từ chối đơn mới.
        send(get("/api/v1/auth/me"), user, 200); // Tài khoản vẫn đăng nhập được.
        assertEquals(2, stock(product)); // Không đụng kho khi khách inactive.
    } // Kết thúc test trạng thái hồ sơ.
    @Test // Tránh quản trị viên vô tình tự khóa hoặc tự tước quyền đang dùng.
    void adminCannotChangeOwnActiveOrRoles() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long id = send(get("/api/v1/auth/me"), admin, 200).path("id").asLong(); // ID từ token hiện tại.
        send(patch("/api/v1/users/" + id + "/active").param("active", "false"), admin, 409); // Không tự khóa.
        send(put("/api/v1/users/" + id + "/roles").contentType("application/json").content("{\"roles\":[\"USER\"]}"), admin, 409); // Không tự tước ADMIN.
    } // Kết thúc test bảo vệ thao tác quản trị.
} // Kết thúc CustomerIntegrationTest.

