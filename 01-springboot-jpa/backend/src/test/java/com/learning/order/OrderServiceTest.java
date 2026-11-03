package com.learning.order;

import com.learning.category.Category;
import com.learning.customer.Customer;
import com.learning.customer.CustomerRepository;
import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
import com.learning.product.Product;
import com.learning.product.ProductRepository;
import com.learning.security.CustomUserDetails;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * [TẦNG KIỂM THỬ - UNIT TEST]
 * Giả lập mọi tình huống để test logic của hàm create() trong OrderService mà KHÔNG cần cắm Database.
 * 
 * @ExtendWith(MockitoExtension.class): Bật tính năng của thư viện Mockito (Đoàn làm phim đóng thế).
 */
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    // @Mock: Đóng giả các cái Repository. 
    // Mấy thằng Mock này là diễn viên rỗng tuếch, nó không biết chọc xuống DB thật.
    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private OrderMapper orderMapper;

    // @InjectMocks: Nhét toàn bộ mấy anh diễn viên @Mock ở trên vào bên trong cái OrderService thật.
    // Kết quả: Ta có một thằng OrderService có logic xử lý thật, nhưng tứ chi của nó (Repository) là giả.
    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    void authenticateAsStaff() {
        setCurrentUser(10L, "ORDER_VIEW_ALL", "ORDER_CREATE", "ORDER_STATUS_UPDATE");
    }

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    /**
     * TEST CASE 1: Đặt hàng thành công trót lọt.
     */
    @Test
    void create_ShouldReturnOrderResponse_WhenValidRequest() {
        // 1. CHUẨN BỊ KỊCH BẢN GIẢ LẬP (ARRANGE)
        OrderRequest request = new OrderRequest();
        request.setCustomerId(1L);
        OrderDetailRequest itemReq = new OrderDetailRequest();
        itemReq.setProductId(1L);
        itemReq.setQuantity(2);
        request.setItems(List.of(itemReq));

        Customer mockCustomer = new Customer();
        mockCustomer.setActive(true);
        Product mockProduct = new Product();
        mockProduct.setId(1L);
        mockProduct.setActive(true);
        mockProduct.setStockQuantity(10); // Kho còn 10 cái
        mockProduct.setPrice(new BigDecimal("100"));
        mockProduct.setCategory(activeCategory());

        Order mockOrder = new Order();
        mockOrder.setId(100L);

        OrderResponse mockResponse = new OrderResponse();
        mockResponse.setId(100L);

        // Kịch bản khi diễn viên bị gọi:
        // "Này CustomerRepo, lát nữa Service gọi findById(1), mày hãy nhả cái thằng mockCustomer ra nhé!"
        when(customerRepository.findById(1L)).thenReturn(Optional.of(mockCustomer));
        when(productRepository.findAllByIdForUpdate(Set.of(1L))).thenReturn(List.of(mockProduct));
        
        // Bất kỳ đơn hàng nào được lưu vào (any()) thì nhả cái đơn hàng có ID 100 ra.
        when(orderRepository.save(any(Order.class))).thenReturn(mockOrder);
        when(orderMapper.toResponse(any(Order.class))).thenReturn(mockResponse);

        // 2. HÀNH ĐỘNG THỰC THI (ACT)
        // Kích hoạt hàm thật của OrderService
        OrderResponse result = orderService.create(request);

        // 3. ĐO LƯỜNG KẾT QUẢ (ASSERT)
        assertNotNull(result); // Đảm bảo kết quả không bị rỗng
        assertEquals(100L, result.getId()); // Đảm bảo lấy đúng hóa đơn có ID 100
        assertEquals(8, mockProduct.getStockQuantity()); // VÔ CÙNG QUAN TRỌNG: Kiểm tra xem não bộ của Service có thực sự trừ kho 2 cái (10-2=8) không.
    }

    /**
     * TEST CASE 2: Đặt hàng nhưng hết sạch kho.
     * Mong đợi: Hàm create() sẽ bị văng mã lỗi OUT_OF_STOCK ra ngoài.
     */
    @Test
    void create_ShouldThrowAppException_WhenProductOutOfStock() {
        // Chuẩn bị kịch bản
        OrderRequest request = new OrderRequest();
        request.setCustomerId(1L);
        OrderDetailRequest itemReq = new OrderDetailRequest();
        itemReq.setProductId(1L);
        itemReq.setQuantity(5); // Khách đỏi mua 5 cái
        request.setItems(List.of(itemReq));

        Customer mockCustomer = new Customer();
        mockCustomer.setActive(true);
        Product mockProduct = new Product();
        mockProduct.setId(1L);
        mockProduct.setActive(true);
        mockProduct.setStockQuantity(2); // Trong kho chỉ còn 2 cái (Không đủ bán)
        mockProduct.setCategory(activeCategory());

        when(customerRepository.findById(1L)).thenReturn(Optional.of(mockCustomer));
        when(productRepository.findAllByIdForUpdate(Set.of(1L))).thenReturn(List.of(mockProduct));

        // Hành động & Đo lường
        // Bắt lỗi: Xem thử khi gọi hàm create() thì nó có văng ra AppException như mình cài đặt hay không?
        AppException exception = assertThrows(AppException.class, () -> orderService.create(request));
        
        // Kiểm tra xem lỗi văng ra có ĐÚNG là lỗi Hết Hàng không? Lỡ nó văng nhầm lỗi "Không tìm thấy user" thì sao?
        assertEquals(ErrorCode.OUT_OF_STOCK, exception.getErrorCode());
    }

    @Test
    void create_ShouldRejectCustomerOwnedByAnotherUser() {
        setCurrentUser(10L, "ORDER_CREATE", "ORDER_VIEW_OWN");

        Customer customer = new Customer();
        customer.setId(2L);
        customer.setActive(true);

        OrderRequest request = validRequest(1L, 1L, 1);
        when(customerRepository.findByUserId(10L)).thenReturn(Optional.of(customer));

        AppException exception = assertThrows(AppException.class, () -> orderService.create(request));
        assertEquals(ErrorCode.ORDER_ACCESS_DENIED, exception.getErrorCode());
    }

    @Test
    void create_ShouldRejectDuplicateProductLines() {
        OrderRequest request = validRequest(1L, 1L, 1);
        OrderDetailRequest duplicate = new OrderDetailRequest();
        duplicate.setProductId(1L);
        duplicate.setQuantity(2);
        request.setItems(List.of(request.getItems().getFirst(), duplicate));

        Customer customer = new Customer();
        customer.setActive(true);
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));

        AppException exception = assertThrows(AppException.class, () -> orderService.create(request));
        assertEquals(ErrorCode.DUPLICATE_ORDER_ITEM, exception.getErrorCode());
    }

    @Test
    void updateStatus_ShouldRejectInvalidTransition() {
        Order order = new Order();
        order.setStatus(OrderStatus.PENDING);
        when(orderRepository.findByIdForUpdate(1L)).thenReturn(Optional.of(order));

        AppException exception = assertThrows(
                AppException.class,
                () -> orderService.updateStatus(1L, OrderStatus.DELIVERED)
        );

        assertEquals(ErrorCode.INVALID_ORDER_STATUS_TRANSITION, exception.getErrorCode());
    }

    @Test
    void create_TotalAtDatabaseLimit_IsAccepted() {
        Product product = pricedProduct(1L, "9999999999999.99", 1);
        stubCustomerAndProducts(product);
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        orderService.create(validRequest(1L, 1L, 1));

        var saved = org.mockito.ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).save(saved.capture());
        assertEquals(0, new BigDecimal("9999999999999.99").compareTo(saved.getValue().getTotalAmount()));
        assertEquals(0, product.getStockQuantity());
    }

    @Test
    void create_TotalExceedsLimit_DoesNotChangeStockOrSaveOrder() {
        Product product = pricedProduct(1L, "9999999999999.99", 2);
        stubCustomerAndProducts(product);

        AppException error = assertThrows(AppException.class,
                () -> orderService.create(validRequest(1L, 1L, 2)));

        assertEquals(ErrorCode.ORDER_TOTAL_EXCEEDED, error.getErrorCode());
        assertEquals(2, product.getStockQuantity());
        verify(productRepository, never()).save(any());
        verify(orderRepository, never()).save(any());
    }

    @Test
    void create_CombinedLinesExceedLimit_LeavesEveryProductUnchanged() {
        Product first = pricedProduct(1L, "5000000000000.00", 1);
        Product second = pricedProduct(2L, "5000000000000.00", 1);
        stubCustomerAndProducts(first, second);
        OrderRequest request = validRequest(1L, 1L, 1);
        request.setItems(List.of(request.getItems().getFirst(), validRequest(1L, 2L, 1).getItems().getFirst()));

        AppException error = assertThrows(AppException.class, () -> orderService.create(request));

        assertEquals(ErrorCode.ORDER_TOTAL_EXCEEDED, error.getErrorCode());
        assertEquals(1, first.getStockQuantity());
        assertEquals(1, second.getStockQuantity());
        verify(productRepository, never()).save(any());
        verify(orderRepository, never()).save(any());
    }

    @Test
    void cancel_OneProductExceedsCapacity_LeavesAllStockAndStatusUnchanged() {
        Product first = pricedProduct(1L, "1", 10);
        Product second = pricedProduct(2L, "1", Integer.MAX_VALUE);
        Order order = pendingOrder(first, second);
        when(orderRepository.findByIdForUpdate(1L)).thenReturn(Optional.of(order));
        when(productRepository.findAllByIdForUpdate(List.of(1L, 2L))).thenReturn(List.of(first, second));

        AppException error = assertThrows(AppException.class,
                () -> orderService.updateStatus(1L, OrderStatus.CANCELLED));

        assertEquals(ErrorCode.STOCK_CAPACITY_EXCEEDED, error.getErrorCode());
        assertEquals(10, first.getStockQuantity());
        assertEquals(Integer.MAX_VALUE, second.getStockQuantity());
        assertEquals(OrderStatus.PENDING, order.getStatus());
        verify(productRepository, never()).save(any());
        verify(orderRepository, never()).save(any());
    }

    @Test
    void cancel_StockReachesIntegerMaxValue_IsAccepted() {
        Product product = pricedProduct(1L, "1", Integer.MAX_VALUE - 1);
        Order order = pendingOrder(product);
        when(orderRepository.findByIdForUpdate(1L)).thenReturn(Optional.of(order));
        when(productRepository.findAllByIdForUpdate(List.of(1L))).thenReturn(List.of(product));
        when(orderRepository.save(order)).thenReturn(order);

        orderService.updateStatus(1L, OrderStatus.CANCELLED);

        assertEquals(Integer.MAX_VALUE, product.getStockQuantity());
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
        verify(productRepository).save(product);
    }

    private Product pricedProduct(long id, String price, int stock) {
        Product product = new Product();
        product.setId(id);
        product.setActive(true);
        product.setCategory(activeCategory());
        product.setPrice(new BigDecimal(price));
        product.setStockQuantity(stock);
        return product;
    }

    private void stubCustomerAndProducts(Product... products) {
        Customer customer = new Customer();
        customer.setActive(true);
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        Set<Long> ids = java.util.Arrays.stream(products).map(Product::getId).collect(java.util.stream.Collectors.toSet());
        when(productRepository.findAllByIdForUpdate(ids)).thenReturn(List.of(products));
    }

    private Order pendingOrder(Product... products) {
        Order order = new Order();
        order.setStatus(OrderStatus.PENDING);
        for (Product product : products) {
            OrderDetail detail = new OrderDetail();
            detail.setProduct(product);
            detail.setQuantity(1);
            order.addOrderDetail(detail);
        }
        return order;
    }

    private OrderRequest validRequest(Long customerId, Long productId, int quantity) {
        OrderDetailRequest item = new OrderDetailRequest();
        item.setProductId(productId);
        item.setQuantity(quantity);
        OrderRequest request = new OrderRequest();
        request.setCustomerId(customerId);
        request.setShippingAddress("123 Test Street");
        request.setItems(List.of(item));
        return request;
    }

    private Category activeCategory() {
        Category category = new Category();
        category.setId(1L);
        category.setActive(true);
        return category;
    }

    private void setCurrentUser(Long userId, String... authorities) {
        CustomUserDetails userDetails = new CustomUserDetails(
                userId,
                "user@example.com",
                "password",
                true,
                Set.of(authorities).stream().map(SimpleGrantedAuthority::new).toList()
        );
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities())
        );
    }
}
