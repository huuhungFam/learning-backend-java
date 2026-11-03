// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis;

// Test: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.junit.jupiter.api.Test;
// DynamicPropertyRegistry: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.test.context.DynamicPropertyRegistry;
// DynamicPropertySource: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.test.context.DynamicPropertySource;
// PostgreSQLContainer: PostgreSQL tạm trong Docker để kiểm thử.
import org.testcontainers.containers.PostgreSQLContainer;
// Container: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.testcontainers.junit.jupiter.Container;
// Testcontainers: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.testcontainers.junit.jupiter.Testcontainers;
// List: Danh sách có thứ tự.
import java.util.List;
// Map: Tra giá trị theo khóa.
import java.util.Map;
// Callable: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.concurrent.Callable;
// CountDownLatch: Phối hợp cửa xuất phát của hai worker test.
import java.util.concurrent.CountDownLatch;
// Executors: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.concurrent.Executors;
// TimeUnit: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.concurrent.TimeUnit;
// Các hàm assert kiểm kết quả test.
import static org.junit.jupiter.api.Assertions.*;
// Các hàm get/post/put/patch/delete để dựng request test.
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@Testcontainers // Chỉ chạy khi bật Maven profile postgres-it; cần Docker thật, không bỏ qua âm thầm.
class PostgresSalesIT extends OrderIntegrationTest { // Chạy lại toàn bộ test Order trên PostgreSQL và thêm test đồng thời.
    @Container // JUnit khởi động/dọn container cho class test này.
    static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>("postgres:15-alpine"); // Version DB cùng major với local Compose.
    @DynamicPropertySource // Override profile H2 bằng thông tin cổng/credentials động của container.
    static void postgresProperties(DynamicPropertyRegistry registry) { // Ghi đè H2 bằng URL/credentials của PostgreSQL tạm.
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl); // Không chiếm cổng PostgreSQL local của người dùng.
        registry.add("spring.datasource.username", POSTGRES::getUsername); // Credentials do container test cấp.
        registry.add("spring.datasource.password", POSTGRES::getPassword); // Không dùng secret production.
        registry.add("spring.datasource.driver-class-name", POSTGRES::getDriverClassName); // Ghi đè driver H2 của application-test.yml.
    } // Kết thúc cấu hình datasource động.
    @Test // Cùng mua món cuối: chỉ một request thành công.
    void concurrentOrdersCannotOversell() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long product = product(category("Concurrent"), "Last item", "10.00", 1); // Tồn đúng một chiếc.
        String user = userToken("race-order@example.com"); // Cùng user cũng được gọi hai request đồng thời.
        String body = json.writeValueAsString(orderBody(null, List.of(item(product, 1)))); // Hai request có input giống nhau.
        var statuses = race( // Gọi helper chạy hai request đồng thời để nhận HTTP status thực tế.
            () -> mvc.perform(post("/api/v1/orders").header("Authorization", "Bearer " + user).contentType("application/json").content(body)).andReturn().getResponse().getStatus(), // Request thứ nhất.
            () -> mvc.perform(post("/api/v1/orders").header("Authorization", "Bearer " + user).contentType("application/json").content(body)).andReturn().getResponse().getStatus()); // Request thứ hai.
        assertEquals(List.of(201, 409), statuses); // Một đơn thành công, một đơn thiếu kho.
        assertEquals(0, stock(product)); // Không âm kho.
        assertEquals(1, db.queryForObject("SELECT COUNT(*) FROM orders", Integer.class)); // Không có đơn thứ hai dở dang.
    } // Kết thúc test oversell.
    @Test // Hai người xử lý cùng yêu cầu hủy không được cộng kho hai lần.
    void concurrentCancellationRestoresOnlyOnce() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long product = product(category("Concurrent"), "Item", "10.00", 5); // Tồn ban đầu.
        String user = userToken("race-cancel@example.com"); // Chủ đơn.
        long id = postJson("/api/v1/orders", orderBody(null, List.of(item(product, 2))), user, 201).path("id").asLong(); // Tồn còn 3.
        var statuses = race( // Gọi helper chạy hai request đồng thời để nhận HTTP status thực tế.
            () -> mvc.perform(patch("/api/v1/orders/" + id + "/status").param("status", "CANCELLED").header("Authorization", "Bearer " + admin)).andReturn().getResponse().getStatus(), // Nhân viên xử lý lần đầu.
            () -> mvc.perform(patch("/api/v1/orders/" + id + "/status").param("status", "CANCELLED").header("Authorization", "Bearer " + admin)).andReturn().getResponse().getStatus()); // Request lặp đến đồng thời.
        assertEquals(List.of(200, 200), statuses); // Lặp cùng trạng thái hợp lệ/idempotent.
        assertEquals(5, stock(product)); // Hoàn đúng 2, không hoàn thành 7.
    } // Kết thúc test hủy đồng thời.
    @Test // Một refresh token chỉ được rotation một lần dù client gọi đồng thời.
    void concurrentRefreshHasOneWinner() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        register("race-refresh@example.com"); // Fixture user.
        String raw = login("race-refresh@example.com").path("refreshToken").asText(); // Token dài hạn ban đầu.
        String body = json.writeValueAsString(Map.of("refreshToken", raw)); // Input gửi cho hai request.
        var statuses = race( // Gọi helper chạy hai request đồng thời để nhận HTTP status thực tế.
            () -> mvc.perform(post("/api/v1/auth/refresh").contentType("application/json").content(body)).andReturn().getResponse().getStatus(), // Request refresh thứ nhất.
            () -> mvc.perform(post("/api/v1/auth/refresh").contentType("application/json").content(body)).andReturn().getResponse().getStatus()); // Request refresh thứ hai.
        assertEquals(List.of(200, 401), statuses); // Request đợi khóa nhìn thấy revoked=true.
    } // Kết thúc test refresh đồng thời.
    private List<Integer> race(Callable<Integer> first, Callable<Integer> second) throws Exception { // Cho hai request cạnh tranh đồng thời và đợi status.
        var pool = Executors.newFixedThreadPool(2); // Java 17 chưa có ExecutorService AutoCloseable, phải shutdown trong finally.
        var ready = new CountDownLatch(2); // Chờ cả hai worker sẵn sàng.
        var start = new CountDownLatch(1); // Cửa xuất phát chung.
        try { // Bảo đảm dọn worker ngay cả khi assertion/future thất bại.
            var a = pool.submit(() -> { ready.countDown(); start.await(); return first.call(); }); // Worker 1 đợi tín hiệu.
            var b = pool.submit(() -> { ready.countDown(); start.await(); return second.call(); }); // Worker 2 đợi cùng tín hiệu.
            assertTrue(ready.await(10, TimeUnit.SECONDS)); // Fail rõ nếu không dựng đủ worker.
            start.countDown(); // Cho hai request bắt đầu cạnh tranh.
            return java.util.stream.Stream.of(a.get(20, TimeUnit.SECONDS), b.get(20, TimeUnit.SECONDS)).sorted().toList(); // Timeout tránh treo test, sort vì không đoán thứ tự thắng.
        } finally { start.countDown(); pool.shutdownNow(); } // Không để thread test chạy sau khi kết thúc.
    } // Kết thúc race helper.
} // Kết thúc PostgreSQL integration/concurrency test.

