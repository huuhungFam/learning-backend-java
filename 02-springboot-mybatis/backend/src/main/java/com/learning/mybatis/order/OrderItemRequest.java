// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.order;



/** DTO đầu vào. Validation kiểm dữ liệu; controller/service tiếp tục kiểm quyền và quy tắc nghiệp vụ. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class OrderItemRequest { // Khai báo class OrderItemRequest; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // ID sản phẩm; giá không nhận từ client.
    @jakarta.validation.constraints.NotNull // Không được null; số 0/chuỗi rỗng cần ràng buộc riêng.
    @jakarta.validation.constraints.Positive // Số phải > 0; null vẫn qua nếu thiếu NotNull.
    private Long productId; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Số lượng mua một sản phẩm từ 1 đến 10000.
    @jakarta.validation.constraints.NotNull // Không được null; số 0/chuỗi rỗng cần ràng buộc riêng.
    @jakarta.validation.constraints.Min(1) // Số ít nhất bằng cận khai báo.
    @jakarta.validation.constraints.Max(10000) // Số tối đa bằng cận khai báo.
    private Integer quantity; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public OrderItemRequest() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc productId: ID sản phẩm; giá không nhận từ client.
    public Long getProductId() { return productId; } // Trả field productId; không nhận tham số và không query DB.
    // Gán productId vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setProductId(Long productId) { this.productId = productId; } // Gán field productId; setter không tự validate hay ghi DB.
    // Đọc quantity: Số lượng mua một sản phẩm từ 1 đến 10000.
    public Integer getQuantity() { return quantity; } // Trả field quantity; không nhận tham số và không query DB.
    // Gán quantity vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setQuantity(Integer quantity) { this.quantity = quantity; } // Gán field quantity; setter không tự validate hay ghi DB.
} // Kết thúc model OrderItemRequest.

