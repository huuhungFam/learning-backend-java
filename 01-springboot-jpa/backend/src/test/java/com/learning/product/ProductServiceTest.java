package com.learning.product;

import com.learning.category.Category;
import com.learning.category.CategoryRepository;
import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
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

    @Test
    void getById_WhenMissing_ThrowsProductNotFound() {
        when(productRepository.findByIdAndActiveTrueAndCategoryActiveTrue(99L)).thenReturn(Optional.empty());

        AppException error = assertThrows(AppException.class, () -> productService.getById(99L));

        assertEquals(ErrorCode.PRODUCT_NOT_FOUND, error.getErrorCode());
        verify(productRepository).findByIdAndActiveTrueAndCategoryActiveTrue(99L);
        verifyNoInteractions(productMapper);
    }

    @Test
    void delete_LocksProductAndPreservesCurrentStock() {
        Product product = new Product();
        product.setId(7L);
        product.setStockQuantity(3);
        when(productRepository.findByIdForUpdate(7L)).thenReturn(Optional.of(product));

        productService.delete(7L);

        assertFalse(product.isActive());
        assertEquals(3, product.getStockQuantity());
        var lockThenWrite = inOrder(productRepository);
        lockThenWrite.verify(productRepository).findByIdForUpdate(7L);
        lockThenWrite.verify(productRepository).save(product);
        verify(productRepository, never()).findById(any());
    }

    @Test
    void update_LocksProductBeforeApplyingRequestedStock() {
        Category category = new Category();
        category.setId(1L);
        Product product = new Product();
        product.setId(7L);
        product.setCategory(category);
        product.setStockQuantity(3);
        ProductRequest request = new ProductRequest();
        request.setCategoryId(1L);
        request.setStockQuantity(10);
        when(productRepository.findByIdForUpdate(7L)).thenReturn(Optional.of(product));
        doAnswer(invocation -> {
            product.setStockQuantity(request.getStockQuantity());
            return null;
        }).when(productMapper).updateEntity(product, request);
        when(productRepository.save(product)).thenReturn(product);

        productService.update(7L, request);

        assertEquals(10, product.getStockQuantity());
        var lockThenMap = inOrder(productRepository, productMapper);
        lockThenMap.verify(productRepository).findByIdForUpdate(7L);
        lockThenMap.verify(productMapper).updateEntity(product, request);
        lockThenMap.verify(productRepository).save(product);
    }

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

        Category category = new Category();
        category.setId(1L);
        category.setName("Test Category");
        
        Product product = new Product();
        product.setId(1L);
        product.setCategory(category);
        product.setName("Test Product");
        product.setPrice(BigDecimal.TEN);
        product.setStockQuantity(100);
        product.setActive(true);
        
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
    void create_CategoryNotFound_ThrowsAppException() {
        // Arrange
        ProductRequest request = new ProductRequest();
        request.setCategoryId(99L);

        when(categoryRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        AppException exception = assertThrows(AppException.class, () -> productService.create(request));
        assertEquals(ErrorCode.CATEGORY_NOT_FOUND, exception.getErrorCode());
    }
}
