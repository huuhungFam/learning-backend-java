package com.learning.order;

import com.learning.common.dto.ApiResponse;
import com.learning.common.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN', 'STAFF')") // Quyền quản lý đơn hàng
@Tag(name = "Order API", description = "Quản lý đơn hàng (tạo đơn, trừ tồn kho, cập nhật trạng thái)")
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    @Operation(summary = "Lấy danh sách đơn hàng (có phân trang)")
    public ResponseEntity<ApiResponse<PageResponse<OrderResponse>>> getOrders(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sort,
            @RequestParam(defaultValue = "desc") String direction
    ) {
        return ResponseEntity.ok(ApiResponse.success(orderService.getOrders(page, size, sort, direction)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Lấy chi tiết đơn hàng theo ID")
    public ResponseEntity<ApiResponse<OrderResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(orderService.getById(id)));
    }

    @PostMapping
    @Operation(summary = "Tạo mới đơn hàng (sẽ trừ số lượng tồn kho)")
    public ResponseEntity<ApiResponse<OrderResponse>> create(@Valid @RequestBody OrderRequest request) {
        return ResponseEntity.ok(ApiResponse.created(orderService.create(request)));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Thay đổi trạng thái đơn hàng (PENDING, PAID, CANCELLED)")
    public ResponseEntity<ApiResponse<OrderResponse>> changeStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {
        return ResponseEntity.ok(ApiResponse.success(orderService.changeStatus(id, status)));
    }
}
