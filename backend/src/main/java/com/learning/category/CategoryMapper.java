package com.learning.category;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.Mapping;

/**
 * [TẦNG MAPPER - BIẾN HÌNH CATEGORY]
 * Sử dụng MapStruct để tự động hóa việc copy dữ liệu qua lại giữa Entity và DTO.
 *
 *
 * request mà frontend send lên dựa vào requestDTO. Thì nó sẽ gửi đủ các trường thì cập nhật theo phương thức PUT.
 * Nên chúng ra không cần dùng NullValuePropertyMappingStrategy.IGNORE
 *
 * Nhưng nếu request gửi lên mà chỉ có 1 2 trường, cập nhật theo kiểu PATCH thì phải thêm dùng
 * NullValuePropertyMappingStrategy.IGNORE và khi này phải tạo thêm 1 requestPatchDTO cho PATCH riêng nữa.
 * Vì DTO sẽ có Validation @NotBlank thì sẽ bị báo lỗi. Nên tạo 1 lớp y chang mà không có Validation nên có thể truyền
 * bất kỳ trường nào muốn thôi.
 *
 * Mặc định (nullValuePropertyMappingStrategy = SET_TO_NULL)
 * Nếu request: Ghi đè bằng null    Dữ liệu cũ bị mất
 *
 * Nếu dùng NullValuePropertyMappingStrategy.IGNORE
 * thì:
        field có giá trị → cập nhật
        field null → bỏ qua
 */


//unmappedTargetPolicy = ReportingPolicy.IGNORE là mình map từ Entity sang DTO thì sẽ có 1 số trường ẩn đi thì
// khi chuyển sẽ có warning nên tắt nó bằng lệnh trên
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    // 1. Chuyển từ DTO (Yêu cầu) sang Entity để chuẩn bị save() vào DB
    @Mapping(target = "active", constant = "true")
    Category toEntity(CategoryRequest request);

    // 2. Chuyển từ Entity (Lấy từ DB) sang DTO để trả về cho Frontend
    CategoryResponse toResponse(Category entity);

    /**
     * Hàm dùng riêng cho việc UPDATE.
     * @MappingTarget: Báo cho MapStruct biết "Đừng có tạo ra Entity mới, hãy đắp đè dữ liệu từ `request` vào cái `entity`
                        cũ có sẵn này".
     */
    @Mapping(target = "active", ignore = true)
    void updateEntity(@MappingTarget Category entity, CategoryRequest request);
}
