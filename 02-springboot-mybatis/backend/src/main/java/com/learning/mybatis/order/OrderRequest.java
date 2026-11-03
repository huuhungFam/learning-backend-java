// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.order;

// List: Danh sách có thứ tự.
import java.util.List;

/** DTO đầu vào. Validation kiểm dữ liệu; controller/service tiếp tục kiểm quyền và quy tắc nghiệp vụ. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class OrderRequest { // Khai báo class OrderRequest; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // USER có thể bỏ trống; STAFF/ADMIN phải chỉ rõ khách được đặt hộ.
    @jakarta.validation.constraints.Positive // Số phải > 0; null vẫn qua nếu thiếu NotNull.
    private Long customerId; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Địa chỉ chốt trong đơn.
    @jakarta.validation.constraints.NotBlank // Không null và có ký tự không phải khoảng trắng.
    @jakarta.validation.constraints.Size(max = 500) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String shippingAddress; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Ghi chú tùy chọn.
    @jakarta.validation.constraints.Size(max = 1000) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String note; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Danh sách 1-50 mặt hàng; @Valid tiếp tục validate từng phần tử.
    @jakarta.validation.Valid // Kiểm ràng buộc trong object con/phần tử, không tự ngăn null.
    @jakarta.validation.constraints.NotEmpty // Không null và không rỗng; chưa kiểm nội dung từng phần tử.
    @jakarta.validation.constraints.Size(max = 50) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private List<OrderItemRequest> items; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public OrderRequest() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc customerId: USER có thể bỏ trống; STAFF/ADMIN phải chỉ rõ khách được đặt hộ.
    public Long getCustomerId() { return customerId; } // Trả field customerId; không nhận tham số và không query DB.
    // Gán customerId vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setCustomerId(Long customerId) { this.customerId = customerId; } // Gán field customerId; setter không tự validate hay ghi DB.
    // Đọc shippingAddress: Địa chỉ chốt trong đơn.
    public String getShippingAddress() { return shippingAddress; } // Trả field shippingAddress; không nhận tham số và không query DB.
    // Gán shippingAddress vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; } // Gán field shippingAddress; setter không tự validate hay ghi DB.
    // Đọc note: Ghi chú tùy chọn.
    public String getNote() { return note; } // Trả field note; không nhận tham số và không query DB.
    // Gán note vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setNote(String note) { this.note = note; } // Gán field note; setter không tự validate hay ghi DB.
    // Đọc items: Danh sách 1-50 mặt hàng; @Valid tiếp tục validate từng phần tử.
    public List<OrderItemRequest> getItems() { return items; } // Trả field items; không nhận tham số và không query DB.
    // Gán items vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setItems(List<OrderItemRequest> items) { this.items = items; } // Gán field items; setter không tự validate hay ghi DB.
} // Kết thúc model OrderRequest.

