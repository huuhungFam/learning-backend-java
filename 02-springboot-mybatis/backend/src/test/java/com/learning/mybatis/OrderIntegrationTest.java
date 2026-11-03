// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis;

// Test: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.junit.jupiter.api.Test;
// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;
// LocalDate: Ngày không có giờ.
import java.time.LocalDate;
// ZoneOffset: Cung cấp mốc giờ UTC.
import java.time.ZoneOffset;
// List: Danh sách có thứ tự.
import java.util.List;
// Map: Tra giá trị theo khóa.
import java.util.Map;
// Các hàm assert kiểm kết quả test.
import static org.junit.jupiter.api.Assertions.*;
// Các hàm get/post/put/patch/delete để dựng request test.
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

class OrderIntegrationTest extends SalesTestSupport { // Các test nghiệp vụ liên quan nhiều bảng.
    @Test // Một đơn có nhiều sản phẩm với số lượng khác nhau.
    void multiItemOrderCalculatesTotalAndSnapshots() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long category = category("Catalog"); // Danh mục chung.
        long first = product(category, "First", "10.00", 10); // Tồn ban đầu 10.
        long second = product(category, "Second", "2.50", 10); // Giá lẻ chính xác bằng BigDecimal.
        String user = userToken("buyer@example.com"); // USER tự đặt, không truyền customerId.
        var order = postJson("/api/v1/orders", orderBody(null, List.of(item(first, 2), item(second, 3))), user, 201); // Tổng 20 + 7.50.
        long id = order.path("id").asLong(); // ID đơn thật.
        assertEquals(new BigDecimal("27.50"), db.queryForObject("SELECT total_amount FROM orders WHERE id=?", BigDecimal.class, id)); // So sánh số tiền đã lưu.
        assertEquals(2, order.path("items").size()); // Có hai dòng detail, không phải hai order.
        assertEquals(8, stock(first)); assertEquals(7, stock(second)); // Tồn giảm theo từng mặt hàng.
        send(put("/api/v1/products/" + first).contentType("application/json").content(json.writeValueAsString(productBody(category, "Renamed", "99.00", 8))), admin, 200); // Catalog đổi tên/giá sau khi đặt.
        var old = send(get("/api/v1/orders/" + id), user, 200); // Đọc lại đơn cũ.
        assertEquals("First", old.path("items").get(0).path("productName").asText()); // Tên snapshot không đổi.
        assertEquals(0, old.path("items").get(0).path("unitPrice").decimalValue().compareTo(new BigDecimal("10.00"))); // Giá snapshot không tăng theo catalog.
    } // Kết thúc test nhiều mặt hàng.
    @Test // Lỗi ở sản phẩm thứ hai phải hoàn tác cả SQL trừ kho sản phẩm thứ nhất.
    void laterOutOfStockRollsBackEarlierStockWrite() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long category = category("Catalog"); // Fixture danh mục.
        long first = product(category, "Available", "10.00", 5); // Dòng đầu đủ hàng.
        long second = product(category, "Empty", "10.00", 0); // Dòng sau thiếu hàng.
        String user = userToken("rollback@example.com"); // Chủ đơn.
        postJson("/api/v1/orders", orderBody(null, List.of(item(first, 1), item(second, 1))), user, 409); // Dòng đầu UPDATE đã chạy trước khi lỗi.
        assertEquals(5, stock(first)); // Transaction phải phục hồi tồn ban đầu.
        assertEquals(0, db.queryForObject("SELECT COUNT(*) FROM orders", Integer.class)); // Không có order dở dang.
        assertEquals(0, db.queryForObject("SELECT COUNT(*) FROM order_details", Integer.class)); // Không có detail mồ côi.
    } // Kết thúc test rollback.
    @Test // Đăng nhập không đồng nghĩa được dùng customerId của người khác.
    void userCannotCreateOrReadAnotherCustomersOrder() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long product = product(category("Catalog"), "Product", "5.00", 10); // Sản phẩm có thể mua.
        String alice = userToken("alice@example.com"); // Chủ đơn thứ nhất.
        String bob = userToken("bob@example.com"); // Người dùng khác.
        long aliceCustomer = send(get("/api/v1/customers/me"), alice, 200).path("id").asLong(); // ID hồ sơ thật.
        postJson("/api/v1/orders", orderBody(aliceCustomer, List.of(item(product, 1))), bob, 403); // Bob không được giả chủ đơn.
        long id = postJson("/api/v1/orders", orderBody(null, List.of(item(product, 1))), alice, 201).path("id").asLong(); // Alice tự đặt.
        send(get("/api/v1/orders/" + id), bob, 403); // Bob biết orderId vẫn không được xem.
        send(get("/api/v1/orders"), bob, 403); // Danh sách toàn hệ thống dành cho staff.
        assertEquals(1, send(get("/api/v1/orders/me"), alice, 200).path("totalElements").asInt()); // Alice xem đúng đơn mình.
    } // Kết thúc test ownership.
    @Test // Hủy lặp không được hoàn kho hai lần; khôi phục phải trừ lại.
    void cancelIsIdempotentAndRestoreReservesAgain() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long product = product(category("Catalog"), "Product", "5.00", 5); // Tồn ban đầu.
        String user = userToken("cancel@example.com"); // Chủ đơn.
        long id = postJson("/api/v1/orders", orderBody(null, List.of(item(product, 2))), user, 201).path("id").asLong(); // Trừ còn 3.
        send(patch("/api/v1/orders/" + id + "/status").param("status", "CANCELLED"), admin, 200); // Hoàn về 5.
        send(patch("/api/v1/orders/" + id + "/status").param("status", "CANCELLED"), admin, 200); // Lặp cùng request.
        assertEquals(5, stock(product)); // Không cộng thành 7.
        send(patch("/api/v1/orders/" + id + "/status").param("status", "PENDING"), admin, 200); // Mở lại đơn.
        assertEquals(3, stock(product)); // Giữ hàng lại cho đơn.
        send(patch("/api/v1/orders/" + id + "/status").param("status", "DELIVERED"), admin, 409); // Không nhảy cóc PENDING -> DELIVERED.
        send(patch("/api/v1/orders/" + id + "/status").param("status", "CANCELLED"), user, 403); // USER không tự đổi trạng thái vận hành.
    } // Kết thúc test state machine.
    @Test // Validation và duplicate cùng bảo vệ giỏ hàng.
    void duplicateAndInvalidItemsAreRejected() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long product = product(category("Catalog"), "Product", "5.00", 5); // Fixture.
        String user = userToken("validation@example.com"); // USER.
        postJson("/api/v1/orders", orderBody(null, List.of(item(product, 1), item(product, 1))), user, 400); // Duplicate không được chia nhỏ để bypass kiểm kho.
        postJson("/api/v1/orders", orderBody(null, List.of(item(product, 0))), user, 400); // @Min trên quantity.
        postJson("/api/v1/orders", orderBody(null, List.of()), user, 400); // @NotEmpty trên items.
        assertEquals(5, stock(product)); // Không có thay đổi kho sau input sai.
    } // Kết thúc test items.
    @Test // Staff đặt hộ cần chỉ rõ khách, còn USER có thể bỏ trống.
    void adminMustChooseCustomerAndInactiveCatalogCannotBeOrdered() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long category = category("Catalog"); // Danh mục sẽ bị ẩn.
        long product = product(category, "Product", "5.00", 5); // Sản phẩm vẫn active.
        postJson("/api/v1/orders", orderBody(null, List.of(item(product, 1))), admin, 400); // Admin không được đoán khách hộ.
        String user = userToken("inactive@example.com"); // Khách mua.
        send(delete("/api/v1/categories/" + category), admin, 204); // Danh mục ngừng dùng.
        postJson("/api/v1/orders", orderBody(null, List.of(item(product, 1))), user, 409); // Không bán sản phẩm thuộc danh mục inactive.
        send(get("/api/v1/products/" + product), null, 404); // Chi tiết cũng ẩn như danh sách khi danh mục inactive.
        assertEquals(5, stock(product)); // Không trừ kho.
    } // Kết thúc test active.
    @Test // Report dùng COUNT/SUM/GROUP BY trên đơn đã giao.
    void deliveredOrdersAppearInSalesReport() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long product = product(category("Catalog"), "Product", "12.50", 5); // Giá cố định.
        String user = userToken("report@example.com"); // Chủ đơn.
        long id = postJson("/api/v1/orders", orderBody(null, List.of(item(product, 2))), user, 201).path("id").asLong(); // Tổng 25.
        for (String state : List.of("PROCESSING", "SHIPPED", "DELIVERED")) { send(patch("/api/v1/orders/" + id + "/status").param("status", state), admin, 200); } // Đi đúng state machine.
        String day = LocalDate.now(ZoneOffset.UTC).toString(); // Report theo ngày tạo đơn UTC.
        var summary = send(get("/api/v1/reports/sales").param("from", day).param("to", day), admin, 200); // Một ngày inclusive.
        assertEquals(1, summary.path("orderCount").asInt()); // Chỉ đơn DELIVERED.
        assertEquals(0, summary.path("revenue").decimalValue().compareTo(new BigDecimal("25.00"))); // Tổng tiền đã chốt.
        assertEquals(1, send(get("/api/v1/reports/sales/daily").param("from", day).param("to", day), admin, 200).size()); // GROUP BY có một ngày.
        send(get("/api/v1/reports/sales").param("from", day).param("to", day), user, 403); // USER không xem doanh thu hệ thống.
    } // Kết thúc test report.
    @Test // Khôi phục nhiều mặt hàng cũng phải rollback toàn bộ nếu một mặt hàng thiếu.
    void failedRestoreKeepsCancelledStatusAndRollsBackStock() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long category = category("Restore"); // Danh mục chung cho hai mặt hàng.
        long first = product(category, "First", "5.00", 5); // Sản phẩm đầu đủ hàng.
        long second = product(category, "Second", "5.00", 5); // Sản phẩm sau sẽ hết hàng trước lúc restore.
        String user = userToken("restore@example.com"); // Chủ đơn.
        long id = postJson("/api/v1/orders", orderBody(null, List.of(item(first, 1), item(second, 1))), user, 201).path("id").asLong(); // Mỗi dòng giữ một chiếc.
        send(patch("/api/v1/orders/" + id + "/status").param("status", "CANCELLED"), admin, 200); // Hoàn cả hai về 5.
        send(put("/api/v1/products/" + second).contentType("application/json").content(json.writeValueAsString(productBody(category, "Second", "5.00", 0))), admin, 200); // Mô phỏng tồn khả dụng đã hết.
        send(patch("/api/v1/orders/" + id + "/status").param("status", "PENDING"), admin, 409); // Không thể giữ lại mặt hàng thứ hai.
        assertEquals(5, stock(first)); // UPDATE trừ dòng đầu phải rollback.
        assertEquals("CANCELLED", send(get("/api/v1/orders/" + id), user, 200).path("status").asText()); // Đơn vẫn hủy, không ở trạng thái nửa vời.
    } // Kết thúc test rollback khôi phục.
    @Test // Filter sản phẩm và COUNT cùng điều kiện.
    void productFiltersAndSortAreControlled() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long category = category("Catalog"); // Fixture danh mục.
        product(category, "Low", "5.00", 1); product(category, "High", "20.00", 1); // Hai mức giá.
        var result = send(get("/api/v1/products").param("minPrice", "10").param("sort", "price").param("direction", "desc"), null, 200); // Lọc giá và sắp xếp allowlist.
        assertEquals(1, result.path("totalElements").asInt()); // COUNT cùng filter.
        assertEquals("High", result.path("content").get(0).path("name").asText()); // Dòng đúng giá.
        send(get("/api/v1/products").param("sort", "price;DROP TABLE products"), null, 400); // Không cho input biến thành SQL.
        send(get("/api/v1/products").param("minPrice", "30").param("maxPrice", "10"), null, 400); // Cận giá sai thứ tự.
    } // Kết thúc test filter.
    @Test // Lỗi routing/media/param có HTTP contract rõ ràng.
    void commonHttpErrorsHaveExpectedStatus() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        send(get("/api/v1/unknown"), admin, 404); // Endpoint không tồn tại.
        send(get("/api/v1/auth/login"), admin, 405); // Login chỉ có POST.
        send(post("/api/v1/categories").contentType("text/plain").content("bad"), admin, 415); // Sai Content-Type.
        send(patch("/api/v1/orders/999/status"), admin, 400); // Thiếu query status.
    } // Kết thúc test HTTP.
} // Kết thúc OrderIntegrationTest.

