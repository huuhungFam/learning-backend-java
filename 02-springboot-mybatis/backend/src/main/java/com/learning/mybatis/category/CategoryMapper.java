// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.category;

// List: Danh sách có thứ tự.
import java.util.List;
// Optional: Kết quả có hoặc không có bản ghi.
import java.util.Optional;
// Mapper: Đánh dấu interface được MyBatis tạo proxy SQL.
import org.apache.ibatis.annotations.Mapper;
// Param: Đặt tên đối số cho placeholder trong XML.
import org.apache.ibatis.annotations.Param;

@Mapper // MyBatis tạo proxy ghép method với CategoryMapper.xml; không phải MapStruct mapper.
public interface CategoryMapper { // Khai báo interface CategoryMapper; proxy MyBatis cung cấp implementation tại runtime.
    Optional<Category> findById(@Param("id") Long id); // Optional biểu diễn có/không có bản ghi.
    List<Category> findActive(@Param("keyword") String keyword, @Param("limit") int limit, @Param("offset") long offset); // Danh sách active với phân trang.
    long count(@Param("keyword") String keyword); // Tổng số dòng dùng cùng điều kiện với findActive.
    int insert(Category category); // Generated key được gán vào category.id.
    int update(Category category); // Trả số dòng UPDATE thật.
    int deactivate(@Param("id") Long id); // Soft delete, không phá FK sản phẩm.
} // Kết thúc CategoryMapper.

