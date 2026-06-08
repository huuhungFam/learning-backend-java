package com.learning.product;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    
    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    ProductResponse toResponse(Product entity);

    @Mapping(target = "category", ignore = true)
    Product toEntity(ProductRequest dto);

    @Mapping(target = "category", ignore = true)
    void updateEntityFromRequest(ProductRequest dto, @MappingTarget Product entity);
}
