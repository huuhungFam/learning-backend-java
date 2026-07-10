package com.learning.order;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/**
 * [TẦNG MAPPER - HỘP ĐEN BIẾN HÌNH CỦA MAPSTRUCT]
 * 
 * Câu hỏi thường gặp: "Tại sao interface không có ruột mà vẫn xài được hàm toResponse()?"
 * Trả lời: Nhờ thư viện MapStruct! Khi bạn nhấn nút Build (Biên dịch) project, MapStruct sẽ đọc cái interface này 
 * và TỰ ĐỘNG SINH RA một class có tên là `OrderMapperImpl.java` nằm lẩn khuất trong thư mục `target/generated-sources`.
 * Spring Boot sẽ lấy cái class tự sinh đó để chạy. Bạn không cần phải code bằng tay từng dòng `dto.setId(entity.getId())` nữa.
 * 
 * Ý nghĩa của các thuộc tính:
 * - componentModel = "spring": Ra lệnh cho MapStruct biến class tự sinh thành một @Component của Spring, 
 *   nhờ đó ta mới có thể dùng `@RequiredArgsConstructor` để Inject nó vào Service.
 * - unmappedTargetPolicy = ReportingPolicy.IGNORE: Báo cho MapStruct lờ đi (không báo lỗi đỏ) 
 *   nếu như DTO có ít trường hơn hoặc nhiều trường hơn Entity.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface OrderMapper {

    /**
     * @Mapping: Dùng để giải quyết sự "Lệch pha".
     * Ví dụ: Trong Entity Order không có chữ `customerName`, nó chỉ chứa một Object `Customer`.
     * Ta phải chỉ cho MapStruct biết: "Ê, múc cái `fullName` nằm bên trong thằng `customer` đắp vào cái `customerName` của DTO nhé!".
     */
    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "customerName", source = "customer.fullName")
    @Mapping(target = "items", source = "orderDetails") // Ở Entity tên là orderDetails, qua DTO đổi tên thành items cho gọn
    OrderResponse toResponse(Order entity);

    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    OrderDetailResponse toDetailResponse(OrderDetail entity);
}
