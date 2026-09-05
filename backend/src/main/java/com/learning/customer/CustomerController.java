package com.learning.customer;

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

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
@Validated
public class CustomerController {

    private final CustomerService customerService;

    @PreAuthorize("hasAuthority('CUSTOMER_MANAGE')")
    @GetMapping
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.<List<CustomerResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy danh sách khách hàng thành công")
                .data(customerService.getAll())
                .build());
    }

    @PreAuthorize("hasAuthority('CUSTOMER_MANAGE')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> getById(
            @PathVariable @Positive(message = "ID khách hàng phải lớn hơn 0") Long id
    ) {
        return ResponseEntity.ok(ApiResponse.<CustomerResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy thông tin khách hàng thành công")
                .data(customerService.getById(id))
                .build());
    }

    @PreAuthorize("hasAuthority('CUSTOMER_MANAGE')")
    @PostMapping
    public ResponseEntity<ApiResponse<CustomerResponse>> create(@Valid @RequestBody CustomerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<CustomerResponse>builder()
                .status(HttpStatus.CREATED.value())
                .message("Tạo khách hàng thành công")
                .data(customerService.create(request))
                .build());
    }

    @PreAuthorize("hasAuthority('CUSTOMER_MANAGE')")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> update(
            @PathVariable @Positive(message = "ID khách hàng phải lớn hơn 0") Long id,
            @Valid @RequestBody CustomerRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.<CustomerResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Cập nhật thông tin khách hàng thành công")
                .data(customerService.update(id, request))
                .build());
    }

    @PreAuthorize("hasAuthority('CUSTOMER_MANAGE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable @Positive(message = "ID khách hàng phải lớn hơn 0") Long id
    ) {
        customerService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .status(HttpStatus.OK.value())
                .message("Xóa khách hàng thành công")
                .build());
    }
}
