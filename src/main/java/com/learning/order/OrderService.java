package com.learning.order;

import com.learning.common.dto.PageResponse;
import com.learning.customer.Customer;
import com.learning.customer.CustomerRepository;
import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
import com.learning.product.Product;
import com.learning.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * Service phức tạp nhất hệ thống.
 * Quản lý toàn bộ logic Đặt hàng và Trừ tồn kho.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    public PageResponse<OrderResponse> getAll(int page, int size, String sortDir, String sortField) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        Page<Order> orderPage = orderRepository.findAll(pageable);
        return PageResponse.of(orderPage.map(orderMapper::toResponse));
    }

    public OrderResponse getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_FOUND));
        return orderMapper.toResponse(order);
    }

    public PageResponse<OrderResponse> getByCustomer(Long customerId, int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("createdAt").descending());
        Page<Order> orderPage = orderRepository.findByCustomerId(customerId, pageable);
        return PageResponse.of(orderPage.map(orderMapper::toResponse));
    }

    /**
     * TẠO ĐƠN HÀNG (Cực kỳ quan trọng)
     * Bắt buộc phải có @Transactional. 
     * Vì trong hàm này, ta vừa Cập nhật số lượng sản phẩm (Trừ kho), vừa Lưu Order, vừa Lưu OrderDetail.
     * Nếu 1 bước bị lỗi (ví dụ Lỗi mạng DB), Spring sẽ quay ngược (Rollback) lại toàn bộ để kho không bị trừ oan.
     */
    @Transactional
    public OrderResponse create(OrderRequest request) {
        log.info("Bắt đầu tạo đơn hàng cho khách hàng id: {}", request.getCustomerId());

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new AppException(ErrorCode.CUSTOMER_NOT_FOUND, "Không tìm thấy khách hàng với id: " + request.getCustomerId()));

        Order order = new Order();
        order.setCustomer(customer);
        order.setShippingAddress(request.getShippingAddress());
        order.setNote(request.getNote());
        order.setStatus(OrderStatus.PENDING);

        BigDecimal totalAmount = BigDecimal.ZERO;

        // Lặp qua từng món hàng khách muốn mua
        for (OrderDetailRequest itemReq : request.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND, "Không tìm thấy sản phẩm với id: " + itemReq.getProductId()));

            // 1. Kiểm tra sản phẩm còn bán không?
            if (!product.isActive()) {
                throw new AppException(ErrorCode.PRODUCT_INACTIVE, "Sản phẩm " + product.getName() + " đã ngừng kinh doanh");
            }

            // 2. Kiểm tra kho còn đủ hàng không?
            if (product.getStockQuantity() < itemReq.getQuantity()) {
                throw new AppException(ErrorCode.OUT_OF_STOCK, "Sản phẩm " + product.getName() + " chỉ còn " + product.getStockQuantity() + " sản phẩm trong kho");
            }

            // 3. Trừ tồn kho và lưu lại
            product.setStockQuantity(product.getStockQuantity() - itemReq.getQuantity());
            productRepository.save(product);

            // 4. Tạo chi tiết đơn hàng
            OrderDetail detail = new OrderDetail();
            detail.setProduct(product);
            detail.setQuantity(itemReq.getQuantity());
            // CHÚ Ý: Phải chốt giá ngay tại thời điểm mua
            detail.setUnitPrice(product.getPrice()); 
            
            // Tính tiền cho món này
            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            totalAmount = totalAmount.add(itemTotal); // Cộng dồn vào tổng tiền đơn hàng

            order.addOrderDetail(detail); // addOrderDetail đã được viết trong class Order để tự động map 2 chiều
        }

        order.setTotalAmount(totalAmount);
        
        // Nhờ cascade = CascadeType.ALL, khi save(order) nó sẽ save luôn toàn bộ list orderDetails bên trong
        order = orderRepository.save(order);
        
        log.info("Tạo đơn hàng thành công với id: {}", order.getId());
        return orderMapper.toResponse(order);
    }

    /**
     * CẬP NHẬT TRẠNG THÁI ĐƠN HÀNG
     */
    @Transactional
    public OrderResponse updateStatus(Long id, OrderStatus newStatus) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_FOUND));

        // Nếu Hủy đơn hàng -> Phải hoàn trả lại số lượng vào kho (Rollback Kho)
        if (newStatus == OrderStatus.CANCELLED && order.getStatus() != OrderStatus.CANCELLED) {
            log.info("Khách hủy đơn hàng id {}. Đang tiến hành hoàn trả hàng vào kho...", id);
            for (OrderDetail detail : order.getOrderDetails()) {
                Product product = detail.getProduct();
                // Cộng lại số lượng hàng đã đặt vào kho
                product.setStockQuantity(product.getStockQuantity() + detail.getQuantity());
                productRepository.save(product);
            }
        }
        // Nếu Đơn hàng từng bị hủy, nay lại muốn KHÔI PHỤC (Đổi từ Cancel -> Pending)
        else if (order.getStatus() == OrderStatus.CANCELLED && newStatus != OrderStatus.CANCELLED) {
            log.info("Khôi phục đơn hàng id {}. Đang kiểm tra lại kho...", id);
            for (OrderDetail detail : order.getOrderDetails()) {
                Product product = detail.getProduct();
                if (product.getStockQuantity() < detail.getQuantity()) {
                    throw new AppException(ErrorCode.CANNOT_RESTORE_ORDER, "Không thể khôi phục đơn hàng vì sản phẩm " + product.getName() + " không đủ số lượng trong kho");
                }
                // Trừ lại kho
                product.setStockQuantity(product.getStockQuantity() - detail.getQuantity());
                productRepository.save(product);
            }
        }

        order.setStatus(newStatus);
        order = orderRepository.save(order);
        
        log.info("Cập nhật trạng thái đơn hàng {} thành {}", id, newStatus);
        return orderMapper.toResponse(order);
    }
}
