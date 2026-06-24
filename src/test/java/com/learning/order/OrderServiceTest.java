package com.learning.order;

import com.learning.customer.Customer;
import com.learning.customer.CustomerRepository;
import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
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
import static org.mockito.Mockito.when;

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
        Product mockProduct = new Product();
        mockProduct.setId(1L);
        mockProduct.setActive(true);
        mockProduct.setStockQuantity(10); // Kho còn 10 cái
        mockProduct.setPrice(new BigDecimal("100"));

        Order mockOrder = new Order();
        mockOrder.setId(100L);

        OrderResponse mockResponse = new OrderResponse();
        mockResponse.setId(100L);

        // Kịch bản khi diễn viên bị gọi:
        // "Này CustomerRepo, lát nữa Service gọi findById(1), mày hãy nhả cái thằng mockCustomer ra nhé!"
        when(customerRepository.findById(1L)).thenReturn(Optional.of(mockCustomer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(mockProduct));
        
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
        Product mockProduct = new Product();
        mockProduct.setId(1L);
        mockProduct.setActive(true);
        mockProduct.setStockQuantity(2); // Trong kho chỉ còn 2 cái (Không đủ bán)

        when(customerRepository.findById(1L)).thenReturn(Optional.of(mockCustomer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(mockProduct));

        // Hành động & Đo lường
        // Bắt lỗi: Xem thử khi gọi hàm create() thì nó có văng ra AppException như mình cài đặt hay không?
        AppException exception = assertThrows(AppException.class, () -> orderService.create(request));
        
        // Kiểm tra xem lỗi văng ra có ĐÚNG là lỗi Hết Hàng không? Lỡ nó văng nhầm lỗi "Không tìm thấy user" thì sao?
        assertEquals(ErrorCode.OUT_OF_STOCK, exception.getErrorCode());
    }
}
