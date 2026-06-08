package com.learning.customer;

import com.learning.common.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN', 'STAFF')") // Các API customer yêu cầu quyền STAFF/ADMIN
@Tag(name = "Customer API", description = "Quản lý khách hàng")
public class CustomerController {
    
    private final CustomerService customerService;

    @GetMapping
    @Operation(summary = "Lấy danh sách tất cả Customer")
    public ResponseEntity<ApiResponse<List<CustomerDto>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(customerService.findAll()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Lấy Customer theo ID")
    public ResponseEntity<ApiResponse<CustomerDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(customerService.findById(id)));
    }

    @PostMapping
    @Operation(summary = "Tạo mới Customer")
    public ResponseEntity<ApiResponse<CustomerDto>> create(@Valid @RequestBody CustomerDto dto) {
        return ResponseEntity.ok(ApiResponse.created(customerService.create(dto)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Cập nhật Customer")
    public ResponseEntity<ApiResponse<CustomerDto>> update(@PathVariable Long id, @Valid @RequestBody CustomerDto dto) {
        return ResponseEntity.ok(ApiResponse.success(customerService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Xóa Customer (Yêu cầu ADMIN)")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        customerService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
