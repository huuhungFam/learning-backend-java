package com.learning.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    @NotNull(message = "ID khách hàng không được để trống")
    private Long customerId;

    @NotBlank(message = "Địa chỉ giao hàng không được để trống")
    private String shippingAddress;

    private String note;

    // Mảng chứa các mặt hàng cần mua
    @NotEmpty(message = "Danh sách sản phẩm không được rỗng")
    @Valid // Yêu cầu Validate luôn cả các item bên trong list
    private List<OrderDetailRequest> items;
}
