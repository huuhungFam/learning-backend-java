package com.learning.product;

import com.learning.category.Category;
import com.learning.category.CategoryRepository;
import com.learning.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock private ProductRepository productRepository;
    @Mock private CategoryRepository categoryRepository;
    @Mock private ProductMapper productMapper;

    @InjectMocks
    private ProductService productService;

    @Test
    void create_Success() {
        // Arrange
        ProductRequest request = new ProductRequest();
        request.setCategoryId(1L);
        request.setName("Test Product");
        request.setPrice(BigDecimal.TEN);
        request.setStockQuantity(100);

        Category category = new Category(1L, "Test Category", "Desc");
        Product product = new Product(1L, category, "Test Product", null, BigDecimal.TEN, 100, true);
        ProductResponse response = new ProductResponse();
        response.setName("Test Product");

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(productMapper.toEntity(any(ProductRequest.class))).thenReturn(product);
        when(productRepository.save(any(Product.class))).thenReturn(product);
        when(productMapper.toResponse(any(Product.class))).thenReturn(response);

        // Act
        ProductResponse result = productService.create(request);

        // Assert
        assertNotNull(result);
        assertEquals("Test Product", result.getName());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    void create_CategoryNotFound_ThrowsResourceNotFoundException() {
        // Arrange
        ProductRequest request = new ProductRequest();
        request.setCategoryId(99L);

        when(categoryRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> productService.create(request));
    }
}
