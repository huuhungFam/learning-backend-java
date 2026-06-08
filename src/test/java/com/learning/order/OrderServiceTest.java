package com.learning.order;

import com.learning.customer.Customer;
import com.learning.customer.CustomerRepository;
import com.learning.exception.BusinessException;
import com.learning.product.Product;
import com.learning.product.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock private OrderRepository orderRepository;
    @Mock private CustomerRepository customerRepository;
    @Mock private ProductRepository productRepository;
    @Mock private OrderMapper orderMapper;

    @InjectMocks
    private OrderService orderService;

    @Test
    void create_Success() {
        // Arrange
        OrderItemRequest itemRequest = new OrderItemRequest();
        itemRequest.setProductId(1L);
        itemRequest.setQuantity(2);

        OrderRequest request = new OrderRequest();
        request.setCustomerId(1L);
        request.setItems(List.of(itemRequest));

        Customer customer = new Customer(1L, "John Doe", "john@test.com", "0123", "Address");
        Product product = new Product(1L, null, "Product 1", "Desc", BigDecimal.valueOf(100), 10, true);

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        OrderResponse expectedResponse = new OrderResponse();
        when(orderMapper.toResponse(any(Order.class))).thenReturn(expectedResponse);

        // Act
        OrderResponse result = orderService.create(request);

        // Assert
        assertNotNull(result);
        assertEquals(8, product.getStockQuantity()); // Trừ tồn kho 10 - 2 = 8
        verify(productRepository, times(1)).save(product);
        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    void create_NotEnoughStock_ThrowsBusinessException() {
        // Arrange
        OrderItemRequest itemRequest = new OrderItemRequest();
        itemRequest.setProductId(1L);
        itemRequest.setQuantity(20); // Mua 20 nhưng tồn kho chỉ 10

        OrderRequest request = new OrderRequest();
        request.setCustomerId(1L);
        request.setItems(List.of(itemRequest));

        Customer customer = new Customer(1L, "John Doe", "john@test.com", "0123", "Address");
        Product product = new Product(1L, null, "Product 1", "Desc", BigDecimal.valueOf(100), 10, true);

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        // Act & Assert
        Exception exception = assertThrows(BusinessException.class, () -> orderService.create(request));
        assertTrue(exception.getMessage().contains("không đủ số lượng tồn kho"));
        
        verify(orderRepository, never()).save(any(Order.class)); // Không tạo đơn
    }
}
