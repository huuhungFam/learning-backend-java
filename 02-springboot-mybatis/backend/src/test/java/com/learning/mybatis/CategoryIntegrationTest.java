// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis;

// Test: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.junit.jupiter.api.Test;
// Các hàm assert kiểm kết quả test.
import static org.junit.jupiter.api.Assertions.*;
// Các hàm get/post/put/patch/delete để dựng request test.
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
// Map: Tra giá trị theo khóa.
import java.util.Map;

class CategoryIntegrationTest extends SalesTestSupport { // Test cả HTTP/Security/XML/DB, không mock mapper.
    @Test // Kiểm create -> update -> đọc mới.
    void createAndUpdatePersist() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long id = category("  Books  "); // Service phải trim tên.
        assertEquals("Books", send(get("/api/v1/categories/" + id), null, 200).path("name").asText()); // GET public kiểm dữ liệu đã lưu.
        send(put("/api/v1/categories/" + id).contentType("application/json").content(json.writeValueAsString(Map.of("name", "New Books", "description", "Reading"))), admin, 200); // UPDATE qua API có quyền.
        assertEquals("New Books", send(get("/api/v1/categories/" + id), null, 200).path("name").asText()); // Request đọc mới chứng minh SQL UPDATE đã chạy.
    } // Kết thúc test update.
    @Test // Soft delete không xóa dòng DB.
    void softDeleteHidesButKeepsRow() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        long id = category("Books"); // Tạo fixture.
        send(delete("/api/v1/categories/" + id), admin, 204); // Xóa mềm.
        send(get("/api/v1/categories/" + id), null, 404); // Không thấy trong catalog.
        assertEquals(false, db.queryForObject("SELECT active FROM categories WHERE id=?", Boolean.class, id)); // Dòng vẫn tồn tại.
        assertEquals(0, send(get("/api/v1/categories"), null, 200).path("totalElements").asInt()); // COUNT cũng bỏ inactive.
    } // Kết thúc test delete.
    @Test // Filter và COUNT phải khớp.
    void filterAndPaginationAreConsistent() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        category("Books"); category("Pens"); category("Notebooks"); // Ba bản ghi theo thứ tự ID tăng.
        var result = send(get("/api/v1/categories").param("keyword", "BOOK").param("size", "1").param("page", "2"), null, 200); // Hai tên khớp, trang 2 có một dòng.
        assertEquals(2, result.path("totalElements").asInt()); // COUNT phải là 2.
        assertEquals(2, result.path("totalPages").asInt()); // Size=1 nên hai trang.
        assertEquals("Notebooks", result.path("content").get(0).path("name").asText()); // Thứ tự ID ổn định.
    } // Kết thúc test page.
    @Test // UNIQUE tại DB bảo vệ tên.
    void duplicateNameReturns409() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        category("Books"); // Tên đã tồn tại.
        postJson("/api/v1/categories", Map.of("name", "Books"), admin, 409); // Tạo trùng bị từ chối.
        assertEquals(1, db.queryForObject("SELECT COUNT(*) FROM categories", Integer.class)); // Không có dòng dư sau lỗi.
    } // Kết thúc test unique.
    @Test // Body/query sai không được biến thành lỗi server.
    void invalidInputReturns400() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        postJson("/api/v1/categories", Map.of("name", " "), admin, 400); // @NotBlank.
        send(get("/api/v1/categories").param("page", "0"), null, 400); // @Min.
        send(get("/api/v1/categories").param("size", "101"), null, 400); // @Max.
    } // Kết thúc test validation.
    @Test // Catalog public nhưng thao tác ghi có quyền.
    void catalogWriteRequiresPermission() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        postJson("/api/v1/categories", Map.of("name", "Books"), null, 401); // Chưa có token.
        String user = userToken("reader@example.com"); // USER không có CATALOG_WRITE.
        postJson("/api/v1/categories", Map.of("name", "Books"), user, 403); // Có danh tính nhưng thiếu quyền.
        send(get("/api/v1/categories/999999"), null, 404); // ID không có trả 404.
    } // Kết thúc test quyền.
    @Test // Dữ liệu được bind riêng với SQL.
    void keywordDoesNotBecomeSql() throws Exception { // Method test trả void; JUnit gọi nhờ @Test phía trên, exception làm test fail thay vì bị bỏ qua.
        category("Books"); // Bảng có dữ liệu để phát hiện query bị thay nghĩa.
        var result = send(get("/api/v1/categories").param("keyword", "' OR '1'='1"), null, 200); // Chuỗi cố chèn SQL.
        assertEquals(0, result.path("totalElements").asInt()); // Chỉ được tìm như dữ liệu văn bản.
    } // Kết thúc test bind tham số.
} // Kết thúc CategoryIntegrationTest.

