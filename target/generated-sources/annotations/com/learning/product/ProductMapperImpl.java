package com.learning.product;

import com.learning.category.Category;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-10T03:38:33+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (Oracle Corporation)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public Product toEntity(ProductRequest request) {
        if ( request == null ) {
            return null;
        }

        Product product = new Product();

        product.setCategory( productRequestToCategory( request ) );
        product.setName( request.getName() );
        product.setDescription( request.getDescription() );
        product.setPrice( request.getPrice() );
        product.setStockQuantity( request.getStockQuantity() );

        return product;
    }

    @Override
    public ProductResponse toResponse(Product entity) {
        if ( entity == null ) {
            return null;
        }

        ProductResponse productResponse = new ProductResponse();

        productResponse.setCategoryId( entityCategoryId( entity ) );
        productResponse.setCategoryName( entityCategoryName( entity ) );
        productResponse.setId( entity.getId() );
        productResponse.setName( entity.getName() );
        productResponse.setDescription( entity.getDescription() );
        productResponse.setPrice( entity.getPrice() );
        productResponse.setStockQuantity( entity.getStockQuantity() );
        productResponse.setActive( entity.isActive() );
        productResponse.setCreatedAt( entity.getCreatedAt() );
        productResponse.setUpdatedAt( entity.getUpdatedAt() );

        return productResponse;
    }

    @Override
    public void updateEntity(Product entity, ProductRequest request) {
        if ( request == null ) {
            return;
        }

        if ( entity.getCategory() == null ) {
            entity.setCategory( new Category() );
        }
        productRequestToCategory1( request, entity.getCategory() );
        entity.setName( request.getName() );
        entity.setDescription( request.getDescription() );
        entity.setPrice( request.getPrice() );
        entity.setStockQuantity( request.getStockQuantity() );
    }

    protected Category productRequestToCategory(ProductRequest productRequest) {
        if ( productRequest == null ) {
            return null;
        }

        Category category = new Category();

        category.setId( productRequest.getCategoryId() );

        return category;
    }

    private Long entityCategoryId(Product product) {
        if ( product == null ) {
            return null;
        }
        Category category = product.getCategory();
        if ( category == null ) {
            return null;
        }
        Long id = category.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityCategoryName(Product product) {
        if ( product == null ) {
            return null;
        }
        Category category = product.getCategory();
        if ( category == null ) {
            return null;
        }
        String name = category.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    protected void productRequestToCategory1(ProductRequest productRequest, Category mappingTarget) {
        if ( productRequest == null ) {
            return;
        }

        mappingTarget.setId( productRequest.getCategoryId() );
    }
}
