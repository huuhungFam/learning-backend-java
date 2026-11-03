// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.order;

// Mapper: Đánh dấu interface được MyBatis tạo proxy SQL.
import org.apache.ibatis.annotations.Mapper;
// Param: Đặt tên đối số cho placeholder trong XML.
import org.apache.ibatis.annotations.Param;
// List: Danh sách có thứ tự.
import java.util.List;
// Optional: Kết quả có hoặc không có bản ghi.
import java.util.Optional;
// LocalDateTime: Ngày/giờ không mang múi giờ; project quy ước UTC.
import java.time.LocalDateTime;

// MyBatis tạo proxy cho interface này rồi ghép method với statement cùng ID trong XML.
@Mapper // Đăng ký mapper để Spring có thể inject bằng constructor.
public interface OrderMapper { // Khai báo interface OrderMapper; proxy MyBatis cung cấp implementation tại runtime.
    int insert(OrderRow order); // Lưu đơn cha và gán generated ID.
    int insertDetail(OrderDetail detail); // Lưu từng mặt hàng với giá/tên snapshot.
    Optional<OrderRow> findById(@Param("id") Long id); // Đọc đơn kèm tên khách.
    Optional<OrderRow> lockById(@Param("id") Long id); // Chặn hai request cùng hoàn kho một đơn.
    List<OrderDetail> details(@Param("orderId") Long orderId); // Một query lấy toàn bộ detail của đơn.
    int updateStatus(@Param("id") Long id, @Param("status") String status); // Chỉ ghi trạng thái, không ghi lại tổng tiền.
    List<OrderRow> search(@Param("customerId") Long customerId, @Param("status") String status, @Param("from") LocalDateTime from, @Param("to") LocalDateTime to, @Param("limit") int limit, @Param("offset") long offset); // Filter thời gian [from,to).
    long count(@Param("customerId") Long customerId, @Param("status") String status, @Param("from") LocalDateTime from, @Param("to") LocalDateTime to); // COUNT với cùng filter của search.
} // Kết thúc hợp đồng truy cập database.

