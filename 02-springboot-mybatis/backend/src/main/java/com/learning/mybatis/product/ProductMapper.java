// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.product;

// Mapper: Đánh dấu interface được MyBatis tạo proxy SQL.
import org.apache.ibatis.annotations.Mapper;
// Param: Đặt tên đối số cho placeholder trong XML.
import org.apache.ibatis.annotations.Param;
// List: Danh sách có thứ tự.
import java.util.List;
// Optional: Kết quả có hoặc không có bản ghi.
import java.util.Optional;
// Collection: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.Collection;
// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;

// MyBatis tạo proxy cho interface này rồi ghép method với statement cùng ID trong XML.
@Mapper // Đăng ký mapper để Spring có thể inject bằng constructor.
public interface ProductMapper { // Khai báo interface ProductMapper; proxy MyBatis cung cấp implementation tại runtime.
    Optional<Product> findById(@Param("id") Long id); // Đọc kèm tên danh mục bằng JOIN.
    Optional<Product> lockById(@Param("id") Long id); // SELECT FOR UPDATE khóa dòng trước khi sửa tồn kho.
    List<Product> lockAll(@Param("ids") Collection<Long> ids); // Khóa nhiều sản phẩm theo ID tăng dần.
    List<Product> search(@Param("keyword") String keyword, @Param("categoryId") Long categoryId, @Param("minPrice") BigDecimal minPrice, @Param("maxPrice") BigDecimal maxPrice, @Param("sort") String sort, @Param("desc") boolean desc, @Param("limit") int limit, @Param("offset") long offset); // Query có bộ lọc, sort allowlist và phân trang.
    long count(@Param("keyword") String keyword, @Param("categoryId") Long categoryId, @Param("minPrice") BigDecimal minPrice, @Param("maxPrice") BigDecimal maxPrice); // COUNT dùng cùng SQL filter.
    int insert(Product product); // Insert và gán ID generated vào object.
    int update(Product product); // Ghi rõ từng cột, không có dirty checking.
    int updateStock(@Param("id") Long id, @Param("stock") int stock); // Chỉ sửa kho sau khi service đã lock.
    int deactivate(@Param("id") Long id); // Soft delete sản phẩm.
} // Kết thúc hợp đồng truy cập database.

