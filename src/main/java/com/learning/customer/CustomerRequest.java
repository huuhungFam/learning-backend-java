package com.learning.customer;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerRequest {
    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;

    private String phone;
    private String address;
    private Long userId; // Có thể null nếu khách hàng không có tài khoản trên hệ thống
}
