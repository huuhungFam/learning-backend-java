// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.product;

// PageResponse: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.common.PageResponse;
// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;
// Valid: Kiểm các ràng buộc trên object input.
import jakarta.validation.Valid;
// Các annotation ràng buộc input như NotBlank, Min, Max và Size.
import jakarta.validation.constraints.*;
// URI: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.net.URI;
// ResponseEntity: Chọn status/header/body của response.
import org.springframework.http.ResponseEntity;
// PreAuthorize: Kiểm quyền trước khi thực thi method qua proxy.
import org.springframework.security.access.prepost.PreAuthorize;
// Validated: Bật kiểm ràng buộc tham số method theo cấu hình.
import org.springframework.validation.annotation.Validated;
// Các annotation nối URL, HTTP method và dữ liệu request với controller.
import org.springframework.web.bind.annotation.*;

@RestController // Method trả object được Jackson serialize thành JSON.
@RequestMapping("/api/v1/products") // Prefix chung của tài nguyên sản phẩm.
@Validated // Bật validation @Min/@Size cho query/path parameter.
public class ProductController { // Khai báo class ProductController; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final ProductService service; // Controller chỉ điều phối HTTP, không viết SQL.
    public ProductController(ProductService service) { this.service = service; } // Constructor injection.
    @GetMapping // GET danh sách catalog công khai.
    public PageResponse<ProductResponse> list( // Đọc trang và COUNT cùng bộ lọc.
        @RequestParam(defaultValue = "") @Size(max = 100) String keyword, // Keyword mặc định rỗng.
        @RequestParam(required = false) @Positive Long categoryId, // null là mọi danh mục.
        @RequestParam(required = false) BigDecimal minPrice, // Giá nhỏ nhất; service kiểm tra không âm.
        @RequestParam(required = false) BigDecimal maxPrice, // Giá lớn nhất.
        @RequestParam(defaultValue = "id") String sort, // Service chỉ nhận id/name/price.
        @RequestParam(defaultValue = "asc") String direction, // asc hoặc desc, không chèn raw vào SQL.
        @RequestParam(defaultValue = "1") @Min(1) int page, // Số trang 1-based.
        @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { // Giới hạn chống tải quá nhiều dòng.
        return service.list(keyword, categoryId, minPrice, maxPrice, sort, direction, page, size); // Giao nghiệp vụ cho service.
    } // Kết thúc list.
    @GetMapping("/{id}") // Đọc chi tiết sản phẩm active.
    public ProductResponse get(@PathVariable @Positive Long id) { return service.get(id); } // ID âm bị validation từ chối.
    @PostMapping // Tạo mới.
    @PreAuthorize("hasAuthority('CATALOG_WRITE')") // STAFF/ADMIN có quyền từ bảng role_permissions.
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) { // Tạo tài nguyên theo nghiệp vụ.
        ProductResponse result = service.create(request); // @Valid kiểm input trước khi gọi service.
        return ResponseEntity.created(URI.create("/api/v1/products/" + result.getId())).body(result); // 201 và Location tài nguyên mới.
    } // Kết thúc create.
    @PutMapping("/{id}") // Thay các field được phép của sản phẩm.
    @PreAuthorize("hasAuthority('CATALOG_WRITE')") // USER không được tự sửa giá/tồn kho.
    public ProductResponse update(@PathVariable @Positive Long id, @Valid @RequestBody ProductRequest request) { return service.update(id, request); } // Service khóa dòng rồi update.
    @DeleteMapping("/{id}") // Ẩn sản phẩm.
    @PreAuthorize("hasAuthority('CATALOG_WRITE')") // Cùng quyền quản trị catalog.
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { // Soft delete, giữ lịch sử/FK.
        service.delete(id); // Soft delete, không xóa lịch sử detail.
        return ResponseEntity.noContent().build(); // 204 không có body.
    } // Kết thúc delete.
} // Kết thúc ProductController.

