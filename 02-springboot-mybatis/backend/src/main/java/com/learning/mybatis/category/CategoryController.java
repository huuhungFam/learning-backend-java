// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.category;

// PageResponse: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.common.PageResponse;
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

@RestController // Spring serialize object trả về thành JSON.
@RequestMapping("/api/v1/categories") // Prefix chung.
@Validated // Bật validation tham số query/path.
public class CategoryController { // Khai báo class CategoryController; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final CategoryService categoryService; // Controller không tự gọi mapper.
    public CategoryController(CategoryService categoryService) { this.categoryService = categoryService; } // Constructor injection.
    @GetMapping // Catalog đọc công khai.
    public PageResponse<CategoryResponse> list( // Đọc trang và COUNT cùng bộ lọc.
        @RequestParam(defaultValue = "") @Size(max = 100) String keyword, // Không có keyword thì lấy mọi danh mục active.
        @RequestParam(defaultValue = "1") @Min(1) int page, // Trang nhỏ nhất là 1.
        @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { // Không cho tải vô hạn.
        return categoryService.list(keyword, page, size); // Response có content/totalElements/totalPages.
    } // Kết thúc list.
    @GetMapping("/{id}") // Xem một danh mục.
    public CategoryResponse getById(@PathVariable @Positive Long id) { return categoryService.getById(id); } // ID phải dương.
    @PostMapping // Tạo mới danh mục.
    @PreAuthorize("hasAuthority('CATALOG_WRITE')") // USER không có quyền này.
    public ResponseEntity<CategoryResponse> create(@Valid @RequestBody CategoryRequest request) { // Tạo tài nguyên theo nghiệp vụ.
        CategoryResponse response = categoryService.create(request); // @Valid kiểm body trước.
        return ResponseEntity.created(URI.create("/api/v1/categories/" + response.getId())).body(response); // 201 cùng Location.
    } // Kết thúc create.
    @PutMapping("/{id}") // Thay name/description.
    @PreAuthorize("hasAuthority('CATALOG_WRITE')") // STAFF/ADMIN mới được sửa.
    public CategoryResponse update(@PathVariable @Positive Long id, @Valid @RequestBody CategoryRequest request) { return categoryService.update(id, request); } // Trả DTO đã cập nhật.
    @DeleteMapping("/{id}") // Ẩn tài nguyên.
    @PreAuthorize("hasAuthority('CATALOG_WRITE')") // Cùng quyền quản lý catalog.
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { // Soft delete, giữ lịch sử/FK.
        categoryService.delete(id); // Soft delete ở service.
        return ResponseEntity.noContent().build(); // 204 không kèm body.
    } // Kết thúc delete.
} // Kết thúc CategoryController.

