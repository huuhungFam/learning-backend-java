package com.learning.order;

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
 * [TẦNG CONTROLLER - ĐƠN HÀNG]
 */
@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
@Validated
public class OrderController {

    private final OrderService orderService;

    // Yêu cầu quyền STAFF hoặc ADMIN để lấy toàn bộ đơn hàng của Cửa hàng
    @PreAuthorize("hasAuthority('ORDER_VIEW_ALL')")
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<OrderResponse>>> getAll(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,
            @RequestParam(defaultValue = "createdAt") String sortField,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        return ResponseEntity.ok(ApiResponse.<PageResponse<OrderResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy danh sách đơn hàng thành công")
                .data(orderService.getAll(page, size, sortDir, sortField))
                .build());
    }

    @PreAuthorize("hasAnyAuthority('ORDER_VIEW_ALL', 'ORDER_VIEW_OWN')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponse>> getById(
            @PathVariable @Positive(message = "ID đơn hàng phải lớn hơn 0") Long id
    ) {
        return ResponseEntity.ok(ApiResponse.<OrderResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy đơn hàng thành công")
                .data(orderService.getById(id))
                .build());
    }

    @PreAuthorize("hasAuthority('ORDER_VIEW_ALL')")
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponse<PageResponse<OrderResponse>>> getByCustomer(
            @PathVariable @Positive(message = "ID khách hàng phải lớn hơn 0") Long customerId,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size
    ) {
        return ResponseEntity.ok(ApiResponse.<PageResponse<OrderResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy danh sách đơn hàng của khách hàng thành công")
                .data(orderService.getByCustomer(customerId, page, size))
                .build());
    }

    @PreAuthorize("hasAuthority('ORDER_VIEW_OWN')")
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<PageResponse<OrderResponse>>> getMyOrders(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size
    ) {
        return ResponseEntity.ok(ApiResponse.<PageResponse<OrderResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy đơn hàng của tôi thành công")
                .data(orderService.getMyOrders(page, size))
                .build());
    }

    /**
     * User bình thường có thể tạo đơn hàng. (Sẽ check quyền xem họ có đang mua giùm người khác không ở tầng Service)
     */
    @PreAuthorize("hasAuthority('ORDER_CREATE')")
    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> create(@Valid @RequestBody OrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<OrderResponse>builder()
                .status(HttpStatus.CREATED.value())
                .message("Tạo đơn hàng thành công")
                .data(orderService.create(request))
                .build());
    }

    /**
     * @PatchMapping: Khác với PUT (Cập nhật toàn bộ), PATCH thường dùng để cập nhật CHỈ 1 PHẦN dữ liệu.
     * Ở đây ta chỉ cập nhật mỗi cái Trạng thái (status) chứ không sửa địa chỉ hay thay đổi tiền.
     * API này dành cho nhân viên vận hành cập nhật tiến trình xử lý và giao hàng.
     */
    @PreAuthorize("hasAuthority('ORDER_STATUS_UPDATE')")
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<OrderResponse>> updateStatus(
            @PathVariable @Positive(message = "ID đơn hàng phải lớn hơn 0") Long id,
            @RequestParam OrderStatus status
    ) {
        return ResponseEntity.ok(ApiResponse.<OrderResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Cập nhật trạng thái đơn hàng thành công")
                .data(orderService.updateStatus(id, status))
                .build());
    }
}
