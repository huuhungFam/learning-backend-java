package com.learning.product;

import com.learning.common.dto.ApiResponse;
import com.learning.common.dto.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

/**
 * [TẦNG CONTROLLER - SẢN PHẨM]
 */
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Validated
public class ProductController {

    private final ProductService productService;

    /**
     * LẤY DANH SÁCH CÓ PHÂN TRANG.
     * @RequestParam: Hút các tham số nằm ở cuối đường dẫn URL sau dấu chấm hỏi (Ví dụ: /api/v1/products?page=2&size=20)
     * defaultValue: Nếu Frontend không truyền, dùng mặc định page=1 và size=10.
     */
    @GetMapping
    @PreAuthorize("hasAuthority('PRODUCT_READ')")
    public ResponseEntity<ApiResponse<PageResponse<ProductResponse>>> getAll(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,
            @RequestParam(defaultValue = "id") String sortField,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        return ResponseEntity.ok(ApiResponse.<PageResponse<ProductResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy danh sách sản phẩm thành công")
                .data(productService.getAll(page, size, sortDir, sortField))
                .build());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('PRODUCT_READ')")
    public ResponseEntity<ApiResponse<ProductResponse>> getById(
            @PathVariable @Positive(message = "ID sản phẩm phải lớn hơn 0") Long id
    ) {
        return ResponseEntity.ok(ApiResponse.<ProductResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy sản phẩm thành công")
                .data(productService.getById(id))
                .build());
    }

    // Yêu cầu permission PRODUCT_WRITE; permission hiện được gán cho ADMIN và STAFF.
    @PreAuthorize("hasAuthority('PRODUCT_WRITE')")
    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> create(@Valid @RequestBody ProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<ProductResponse>builder()
                .status(HttpStatus.CREATED.value())
                .message("Tạo sản phẩm thành công")
                .data(productService.create(request))
                .build());
    }

    @PreAuthorize("hasAuthority('PRODUCT_WRITE')")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> update(
            @PathVariable @Positive(message = "ID sản phẩm phải lớn hơn 0") Long id,
            @Valid @RequestBody ProductRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.<ProductResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Cập nhật sản phẩm thành công")
                .data(productService.update(id, request))
                .build());
    }

    @PreAuthorize("hasAuthority('PRODUCT_WRITE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable @Positive(message = "ID sản phẩm phải lớn hơn 0") Long id
    ) {
        productService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .status(HttpStatus.OK.value())
                .message("Xóa sản phẩm thành công")
                .build());
    }
}
