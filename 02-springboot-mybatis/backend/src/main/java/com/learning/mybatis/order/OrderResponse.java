// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.order;

// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;
// LocalDateTime: Ngày/giờ không mang múi giờ; project quy ước UTC.
import java.time.LocalDateTime;
// List: Danh sách có thứ tự.
import java.util.List;

/** Mapping được service gọi bằng constructor, không cần MapStruct. */
public class OrderResponse { // DTO chỉ xuất dữ liệu cho API, không mang SQL hay nghiệp vụ.
    private final Long id; // Mã đơn hàng.
    private final Long customerId; // Khách sở hữu đơn.
    private final String customerName; // Tên khách đọc bằng JOIN.
    private final String shippingAddress; // Địa chỉ đã chốt.
    private final String note; // Ghi chú.
    private final String status; // Trạng thái hiện tại.
    private final BigDecimal totalAmount; // Tổng tiền đã chốt.
    private final LocalDateTime createdAt; // Thời điểm tạo UTC.
    private final List<OrderDetailResponse> items; // Các mặt hàng thuộc đơn.
    // Constructor nhận đầy đủ dữ liệu; final ngăn thay field sau khi tạo response.
    public OrderResponse(Long id, Long customerId, String customerName, String shippingAddress, String note, String status, BigDecimal totalAmount, LocalDateTime createdAt, List<OrderDetailResponse> items) { // Nhận dữ liệu để tạo DTO trả client; đây không phải constructor inject bean.
        this.id = id; // Chốt giá trị id vào response.
        this.customerId = customerId; // Chốt giá trị customerId vào response.
        this.customerName = customerName; // Chốt giá trị customerName vào response.
        this.shippingAddress = shippingAddress; // Chốt giá trị shippingAddress vào response.
        this.note = note; // Chốt giá trị note vào response.
        this.status = status; // Chốt giá trị status vào response.
        this.totalAmount = totalAmount; // Chốt giá trị totalAmount vào response.
        this.createdAt = createdAt; // Chốt giá trị createdAt vào response.
        this.items = items; // Chốt giá trị items vào response.
    } // Kết thúc constructor.
    public Long getId() { return id; } // Mã đơn hàng.
    public Long getCustomerId() { return customerId; } // Khách sở hữu đơn.
    public String getCustomerName() { return customerName; } // Tên khách đọc bằng JOIN.
    public String getShippingAddress() { return shippingAddress; } // Địa chỉ đã chốt.
    public String getNote() { return note; } // Ghi chú.
    public String getStatus() { return status; } // Trạng thái hiện tại.
    public BigDecimal getTotalAmount() { return totalAmount; } // Tổng tiền đã chốt.
    public LocalDateTime getCreatedAt() { return createdAt; } // Thời điểm tạo UTC.
    public List<OrderDetailResponse> getItems() { return items; } // Các mặt hàng thuộc đơn.
} // Kết thúc OrderResponse.

