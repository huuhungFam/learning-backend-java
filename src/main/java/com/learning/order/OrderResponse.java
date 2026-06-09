package com.learning.order;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {
    private Long id;
    private OrderStatus status;
    private BigDecimal totalAmount;
    private String shippingAddress;
    private String note;
    private Long customerId;
    private String customerName;
    private List<OrderDetailResponse> items;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
