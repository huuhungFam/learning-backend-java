package com.learning.category;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

/**
 * Interface dùng MapStruct để tự động chuyển đổi qua lại giữa Entity và DTO.
 * MapStruct sẽ tự động sinh code lúc compile giúp Dev khỏi phải viết các hàm GET/SET thủ công.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {
    Category toEntity(CategoryRequest request);
    CategoryResponse toResponse(Category entity);
    
    // Đổ đè dữ liệu từ Request vào Entity cũ (Dùng khi Update)
    void updateEntity(@MappingTarget Category entity, CategoryRequest request);
}
