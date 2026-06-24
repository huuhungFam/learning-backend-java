package com.learning.category;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

/**
 * [TẦNG MAPPER - BIẾN HÌNH CATEGORY]
 * Sử dụng MapStruct để tự động hóa việc copy dữ liệu qua lại giữa Entity và DTO.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    // 1. Chuyển từ DTO (Yêu cầu) sang Entity để chuẩn bị save() vào DB
    Category toEntity(CategoryRequest request);

    // 2. Chuyển từ Entity (Lấy từ DB) sang DTO để trả về cho Frontend
    CategoryResponse toResponse(Category entity);

    /**
     * Hàm dùng riêng cho việc UPDATE.
     * @MappingTarget: Báo cho MapStruct biết "Đừng có tạo ra Entity mới, hãy đắp đè dữ liệu từ 
equest vào cái entity cũ có sẵn này".
     */
    void updateEntityFromRequest(CategoryRequest request, @MappingTarget Category entity);
}
