package com.learning.product;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductMapper {

    // Ánh xạ từ ID của Category trong Request sang đối tượng Category trong Entity
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "active", constant = "true")
    Product toEntity(ProductRequest request);

    // Lấy ID và Tên của Category trong Entity nhét vào Response
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "categoryName", source = "category.name")
    ProductResponse toResponse(Product entity);

    @Mapping(target = "category", ignore = true)
    @Mapping(target = "active", ignore = true)
    void updateEntity(@MappingTarget Product entity, ProductRequest request);
}
