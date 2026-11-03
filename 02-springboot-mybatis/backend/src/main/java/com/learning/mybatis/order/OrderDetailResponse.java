// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.order;

// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;

/** Mapping được service gọi bằng constructor, không cần MapStruct. */
public class OrderDetailResponse { // DTO chỉ xuất dữ liệu cho API, không mang SQL hay nghiệp vụ.
    private final Long productId; // ID sản phẩm đã mua.
    private final String productName; // Tên sản phẩm chốt lúc mua.
    private final Integer quantity; // Số lượng của mặt hàng.
    private final BigDecimal unitPrice; // Giá một đơn vị chốt lúc mua.
    private final BigDecimal lineTotal; // Thành tiền = unitPrice nhân quantity.
    // Constructor nhận đầy đủ dữ liệu; final ngăn thay field sau khi tạo response.
    public OrderDetailResponse(Long productId, String productName, Integer quantity, BigDecimal unitPrice, BigDecimal lineTotal) { // Nhận dữ liệu để tạo DTO trả client; đây không phải constructor inject bean.
        this.productId = productId; // Chốt giá trị productId vào response.
        this.productName = productName; // Chốt giá trị productName vào response.
        this.quantity = quantity; // Chốt giá trị quantity vào response.
        this.unitPrice = unitPrice; // Chốt giá trị unitPrice vào response.
        this.lineTotal = lineTotal; // Chốt giá trị lineTotal vào response.
    } // Kết thúc constructor.
    public Long getProductId() { return productId; } // ID sản phẩm đã mua.
    public String getProductName() { return productName; } // Tên sản phẩm chốt lúc mua.
    public Integer getQuantity() { return quantity; } // Số lượng của mặt hàng.
    public BigDecimal getUnitPrice() { return unitPrice; } // Giá một đơn vị chốt lúc mua.
    public BigDecimal getLineTotal() { return lineTotal; } // Thành tiền = unitPrice nhân quantity.
} // Kết thúc OrderDetailResponse.

