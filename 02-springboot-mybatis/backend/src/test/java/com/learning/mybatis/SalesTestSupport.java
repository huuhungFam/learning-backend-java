// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis;

// JsonNode: Đọc từng field JSON trong test.
import com.fasterxml.jackson.databind.JsonNode;
// ObjectMapper: Chuyển object Java ↔ JSON.
import com.fasterxml.jackson.databind.ObjectMapper;
// BeforeEach: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.junit.jupiter.api.BeforeEach;
// Autowired: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.beans.factory.annotation.Autowired;
// AutoConfigureMockMvc: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
// SpringBootTest: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.boot.test.context.SpringBootTest;
// JdbcTemplate: SQL độc lập dùng chuẩn bị/kiểm chứng DB trong test.
import org.springframework.jdbc.core.JdbcTemplate;
// ActiveProfiles: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.test.context.ActiveProfiles;
// MockMvc: Gửi HTTP request qua pipeline trong test.
import org.springframework.test.web.servlet.MockMvc;
// MockHttpServletRequestBuilder: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;
// LinkedHashMap: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.LinkedHashMap;
// List: Danh sách có thứ tự.
import java.util.List;
// Map: Tra giá trị theo khóa.
import java.util.Map;
// Các hàm get/post/put/patch/delete để dựng request test.
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
// status() kiểm HTTP status trong test.
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest // Dựng application thật, bao gồm Flyway, MyBatis, Security.
@AutoConfigureMockMvc // HTTP pipeline thật trong JVM, không cần mở cổng TCP.
@ActiveProfiles("test") // H2 mặc định; PostgreSQL IT sẽ override datasource.
public abstract class SalesTestSupport { // Khai báo class SalesTestSupport; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    @Autowired // Chỉ test dùng field injection để giảm phần dựng fixture.
    protected MockMvc mvc; // Công cụ gửi HTTP qua filter/controller.
    @Autowired // Jackson cùng cấu hình với ứng dụng.
    protected ObjectMapper json; // Đọc/ghi JSON, tránh nối chuỗi body thủ công.
    @Autowired // Dùng SQL độc lập kiểm chứng dữ liệu thật.
    protected JdbcTemplate db; // Không dùng để thay nghiệp vụ đang test.
    protected String admin; // Access token của tài khoản fixture quản trị.
    protected static final String PASSWORD = "Learner@12345"; // Mật khẩu chỉ cho dữ liệu test.
    @BeforeEach // Mỗi test bắt đầu từ dữ liệu nghiệp vụ sạch.
    void prepareDatabase() throws Exception { // Dọn fixture theo FK rồi tạo admin/token cho test.
        for (String table : List.of("order_details", "orders", "refresh_tokens", "user_roles", "customers", "products", "categories", "users")) { // Xóa theo chiều con trước cha để đúng FK.
            db.update("DELETE FROM " + table); // Tên bảng từ list cố định trong code test, không phải input người dùng.
        } // Role/permission do Flyway tạo được giữ nguyên.
        long id = register("admin.test@example.com").path("id").asLong(); // Đăng ký qua API để fixture dùng cùng password hashing/Customer creation.
        db.update("INSERT INTO user_roles(user_id,role_id) SELECT ?,id FROM roles WHERE name='ADMIN'", id); // Chỉ fixture dùng SQL để cấp ADMIN, không có public register-admin endpoint.
        admin = login("admin.test@example.com").path("accessToken").asText(); // Login thật để test đi qua JWT filter.
    } // Kết thúc chuẩn bị dữ liệu.
    protected JsonNode send(MockHttpServletRequestBuilder request, String token, int expected) throws Exception { // Gửi request, kiểm HTTP status và đọc body JSON.
        if (token != null) { request.header("Authorization", "Bearer " + token); } // Thực hành đúng header API dùng.
        String content = mvc.perform(request).andExpect(status().is(expected)).andReturn().getResponse().getContentAsString(); // Status sai làm test fail ngay tại request.
        return content.isBlank() ? json.createObjectNode() : json.readTree(content); // 204 không có JSON body.
    } // Kết thúc helper gửi request.
    protected JsonNode postJson(String path, Object body, String token, int expected) throws Exception { // Serialize object thành JSON rồi gửi POST qua MockMvc.
        return send(post(path).contentType("application/json").content(json.writeValueAsString(body)), token, expected); // ObjectMapper escape dữ liệu JSON đúng chuẩn.
    } // Kết thúc helper POST.
    protected JsonNode register(String email) throws Exception { // Tạo account và Customer cùng transaction.
        return postJson("/api/v1/auth/register", Map.of("email", email, "password", PASSWORD, "fullName", "Learning User"), null, 201); // Public registration luôn nhận USER.
    } // Kết thúc register fixture.
    protected JsonNode login(String email) throws Exception { // Kiểm password/active rồi cấp cặp token.
        return postJson("/api/v1/auth/login", Map.of("email", email, "password", PASSWORD), null, 200); // Đọc cặp token từ response.
    } // Kết thúc login fixture.
    protected long category(String name) throws Exception { // Tạo Category fixture qua API và trả ID mới.
        return postJson("/api/v1/categories", Map.of("name", name), admin, 201).path("id").asLong(); // Category mới có ID thật từ DB.
    } // Kết thúc category fixture.
    protected long product(long categoryId, String name, String price, int stock) throws Exception { // Tạo Product fixture qua API và trả ID mới.
        return postJson("/api/v1/products", productBody(categoryId, name, price, stock), admin, 201).path("id").asLong(); // Giá truyền BigDecimal, không double.
    } // Kết thúc product fixture.
    protected Map<String, Object> productBody(long categoryId, String name, String price, int stock) { // Dựng body ProductRequest, dùng BigDecimal cho giá.
        return Map.of("categoryId", categoryId, "name", name, "price", new BigDecimal(price), "stockQuantity", stock); // Cùng shape với ProductRequest.
    } // Kết thúc productBody.
    protected Map<String, Object> orderBody(Long customerId, List<Map<String, Object>> items) { // Dựng đơn nhiều mặt hàng, có thể bỏ customerId cho USER.
        Map<String, Object> body = new LinkedHashMap<>(); // Map.of không cho null, còn customerId ở đây là tùy chọn.
        if (customerId != null) { body.put("customerId", customerId); } // USER có thể không gửi.
        body.put("shippingAddress", "123 Learning Street"); // Snapshot địa chỉ giao.
        body.put("items", items); // Một list nhiều mặt hàng.
        return body; // Đưa cho ObjectMapper tạo JSON.
    } // Kết thúc orderBody.
    protected Map<String, Object> item(long productId, int quantity) { return Map.of("productId", productId, "quantity", quantity); } // Không có price trong input.
    protected int stock(long productId) { return db.queryForObject("SELECT stock_quantity FROM products WHERE id=?", Integer.class, productId); } // SQL độc lập kiểm tồn kho.
    protected String userToken(String email) throws Exception { register(email); return login(email).path("accessToken").asText(); } // Tạo USER và lấy token.
} // Kết thúc các helper dùng chung cho test.

