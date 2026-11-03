// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.order;

// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;
// LocalDateTime: Ngày/giờ không mang múi giờ; project quy ước UTC.
import java.time.LocalDateTime;

/** Danh sách dùng summary để tránh N+1 query details. Muốn xem mặt hàng, gọi endpoint chi tiết. */
public class OrderSummaryResponse { // DTO chỉ xuất dữ liệu cho API, không mang SQL hay nghiệp vụ.
    private final Long id; // Mã đơn.
    private final Long customerId; // ID khách.
    private final String customerName; // Tên khách.
    private final String status; // Trạng thái.
    private final BigDecimal totalAmount; // Tổng tiền chốt.
    private final LocalDateTime createdAt; // Thời điểm tạo UTC.
    // Constructor nhận đầy đủ dữ liệu; final ngăn thay field sau khi tạo response.
    public OrderSummaryResponse(Long id, Long customerId, String customerName, String status, BigDecimal totalAmount, LocalDateTime createdAt) { // Nhận dữ liệu để tạo DTO trả client; đây không phải constructor inject bean.
        this.id = id; // Chốt giá trị id vào response.
        this.customerId = customerId; // Chốt giá trị customerId vào response.
        this.customerName = customerName; // Chốt giá trị customerName vào response.
        this.status = status; // Chốt giá trị status vào response.
        this.totalAmount = totalAmount; // Chốt giá trị totalAmount vào response.
        this.createdAt = createdAt; // Chốt giá trị createdAt vào response.
    } // Kết thúc constructor.
    public Long getId() { return id; } // Mã đơn.
    public Long getCustomerId() { return customerId; } // ID khách.
    public String getCustomerName() { return customerName; } // Tên khách.
    public String getStatus() { return status; } // Trạng thái.
    public BigDecimal getTotalAmount() { return totalAmount; } // Tổng tiền chốt.
    public LocalDateTime getCreatedAt() { return createdAt; } // Thời điểm tạo UTC.
} // Kết thúc OrderSummaryResponse.

