package com.learning.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    @Positive(message = "ID khách hàng phải lớn hơn 0")
    // USER có thể bỏ trống: backend tự lấy Customer liên kết với tài khoản.
    // ADMIN/STAFF tạo đơn hộ khách hàng thì bắt buộc truyền customerId.
    private Long customerId;

    @NotBlank(message = "Địa chỉ giao hàng không được để trống")
    @Size(max = 500, message = "Địa chỉ giao hàng không được vượt quá 500 ký tự")
    private String shippingAddress;

    @Size(max = 500, message = "Ghi chú không được vượt quá 500 ký tự")
    private String note;

    // Mảng chứa các mặt hàng cần mua
    @NotEmpty(message = "Danh sách sản phẩm không được rỗng")
    @Size(max = 100, message = "Một đơn hàng không được vượt quá 100 dòng sản phẩm")
    @Valid // Yêu cầu Validate luôn cả các item bên trong list
    private List<@NotNull(message = "Dòng sản phẩm không được null") OrderDetailRequest> items;
}
