package com.learning.category;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-12T02:23:46+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (Oracle Corporation)"
)
@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public Category toEntity(CategoryRequest request) {
        if ( request == null ) {
            return null;
        }

        Category category = new Category();

        category.setName( request.getName() );
        category.setDescription( request.getDescription() );

        return category;
    }

    @Override
    public CategoryResponse toResponse(Category entity) {
        if ( entity == null ) {
            return null;
        }

        CategoryResponse categoryResponse = new CategoryResponse();

        categoryResponse.setId( entity.getId() );
        categoryResponse.setName( entity.getName() );
        categoryResponse.setDescription( entity.getDescription() );
        categoryResponse.setActive( entity.isActive() );
        categoryResponse.setCreatedAt( entity.getCreatedAt() );
        categoryResponse.setUpdatedAt( entity.getUpdatedAt() );

        return categoryResponse;
    }

    @Override
    public void updateEntity(Category entity, CategoryRequest request) {
        if ( request == null ) {
            return;
        }

        entity.setName( request.getName() );
        entity.setDescription( request.getDescription() );
    }
}
