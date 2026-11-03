// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.report;

// LocalDateTime: Ngày/giờ không mang múi giờ; project quy ước UTC.
import java.time.LocalDateTime;
// List: Danh sách có thứ tự.
import java.util.List;
// Mapper: Đánh dấu interface được MyBatis tạo proxy SQL.
import org.apache.ibatis.annotations.Mapper;
// Param: Đặt tên đối số cho placeholder trong XML.
import org.apache.ibatis.annotations.Param;

@Mapper // MyBatis tạo bean proxy dựa vào ReportMapper.xml.
public interface ReportMapper { // Khai báo interface ReportMapper; proxy MyBatis cung cấp implementation tại runtime.
    SalesSummary summary(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to); // COUNT và SUM trong một query.
    List<DailySales> daily(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to); // GROUP BY ngày tạo đơn.
} // Kết thúc mapper thống kê.

