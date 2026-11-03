package com.learning.category;

import com.learning.common.dto.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * [TẦNG CONTROLLER - TIẾP TÂN CỦA HỆ THỐNG]
 * Chịu trách nhiệm nhận HTTP Request từ người dùng (Frontend/Postman), kiểm tra sơ bộ, 
 * giao cho Service làm việc nặng, và gói kết quả thành HTTP Response trả về.
 * 
 * @RestController: Đánh dấu class này là Controller chuyên trả về cục dữ liệu JSON (thay vì trả về giao diện HTML
                    như @Controller cũ).
 * @RequestMapping("/api/v1/categories"): Cấu hình đường dẫn gốc cho toàn bộ các hàm bên dưới.
 * @RequiredArgsConstructor: Tự động sinh Constructor (Lombok) để nhúng CategoryService vào.
 */
@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
@Validated
public class CategoryController {

    private final CategoryService categoryService;

    /**
     * @GetMapping: Đón bắt các Request có phương thức GET (Thường dùng để XEM dữ liệu).
     * Hàm này trả về 1 danh sách, nên dùng List<CategoryResponse>.
     */
    @GetMapping
    @PreAuthorize("hasAuthority('CATEGORY_READ')")
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getAll() {
        // ResponseEntity: Giúp ta chỉnh sửa được mã HTTP (ở đây là ok = 200)
        return ResponseEntity.ok(ApiResponse.<List<CategoryResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy danh sách danh mục thành công")
                .data(categoryService.getAll())
                .build());
    }

    /**
     * Lấy 1 bản ghi cụ thể theo ID. (Ví dụ URL: /api/v1/categories/5)
     * @PathVariable: Lôi con số "5" từ trên đường link URL xuống và nhét vào biến 'Long id'.
     * Vì là một phần cấu trúc của đường dẫn, nên người dùng gõ URL bắt buộc phải tuân theo đúng thứ tự.
     * VD:
     * @GetMapping("/customers/{customerId}/orders/{orderId}")
     * public ResponseEntity<?> getOrderDetail(
     *     @PathVariable Long customerId,
     *     @PathVariable Long orderId
     * ) { ... }
     *
     *
     *
     * @RequestParam bạn chỉ cần khai báo tên biến trong Java trùng với chữ trên URL là Spring tự móc nối được,
     * thứ tự người dùng gõ trên URL nhảy lộn xộn cỡ nào cũng được.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('CATEGORY_READ')")
    public ResponseEntity<ApiResponse<CategoryResponse>> getById(
            @PathVariable @Positive(message = "ID danh mục phải lớn hơn 0") Long id
    ) {
        return ResponseEntity.ok(ApiResponse.<CategoryResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy danh mục thành công")
                .data(categoryService.getById(id))
                .build());
    }

    /**
     * @PostMapping: Đón bắt các Request có phương thức POST (Thường dùng để THÊM MỚI dữ liệu).
     * @PreAuthorize: Chỉ principal có permission CATEGORY_WRITE mới gọi được.
     * ADMIN/STAFF hiện có permission này nhờ bảng roles_permissions.
     * @RequestBody: Hút toàn bộ cục JSON từ Body của Postman, chuyển nó thành Java Object (CategoryRequest).
     * @Valid: Ra lệnh kích hoạt các rule bắt lỗi (@NotBlank, @Size...) nằm bên trong CategoryRequest.
     */
    @PreAuthorize("hasAuthority('CATEGORY_WRITE')")
    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponse>> create(@Valid @RequestBody CategoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<CategoryResponse>builder()
                .status(HttpStatus.CREATED.value()) // HTTP 201: Chuẩn RESTful cho việc tạo mới thành công
                .message("Tạo danh mục thành công")
                .data(categoryService.create(request))
                .build());
    }

    /**
     * @PutMapping: Đón bắt các Request có phương thức PUT (Thường dùng để CẬP NHẬT TOÀN BỘ dữ liệu của 1 bản ghi).
     */
    @PreAuthorize("hasAuthority('CATEGORY_WRITE')")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> update(
            @PathVariable @Positive(message = "ID danh mục phải lớn hơn 0") Long id,
            @Valid @RequestBody CategoryRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.<CategoryResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Cập nhật danh mục thành công")
                .data(categoryService.update(id, request))
                .build());
    }

    /**
     * @DeleteMapping: Đón bắt các Request có phương thức DELETE (Dùng để XÓA).
     */
    @PreAuthorize("hasAuthority('CATEGORY_WRITE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable @Positive(message = "ID danh mục phải lớn hơn 0") Long id
    ) {
        categoryService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .status(HttpStatus.OK.value())
                .message("Xóa danh mục thành công")
                .build());
    }
}
