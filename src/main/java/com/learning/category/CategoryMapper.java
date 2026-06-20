package com.learning.category;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

/**
 * Interface dùng MapStruct để tự động chuyển đổi qua lại giữa Entity và DTO.
 * MapStruct sẽ tự động sinh code lúc compile giúp Dev khỏi phải viết các hàm GET/SET thủ công.
 */

/**
 * LƯU Ý QUAN TRỌNG VỀ MAPSTRUCT MẶC ĐỊNH:
 * Mặc định, nếu một field trong Request có giá trị null (do người dùng không muốn cập nhật),
 * MapStruct vẫn sẽ gọi setter để ghi đè giá trị null đó vào Entity, làm mất dữ liệu cũ trong Database.
 * * GIẢI PHÁP XỬ LÝ:
 * Bắt buộc sử dụng cấu hình: nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
 * Tác dụng: Chỉ cập nhật những trường có mang dữ liệu mới. Các trường null trong Request
 * sẽ bị bỏ qua (ignore), giúp bảo toàn (giữ nguyên) data cũ của Entity đang có.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {
    Category toEntity(CategoryRequest request);
    CategoryResponse toResponse(Category entity);
    
    // Đổ đè dữ liệu từ Request vào Entity cũ (Dùng khi Update)
    void updateEntity(@MappingTarget Category entity, CategoryRequest request);
}
