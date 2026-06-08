package com.learning.order;

import com.learning.common.dto.PageResponse;
import com.learning.customer.Customer;
import com.learning.customer.CustomerRepository;
import com.learning.exception.BadRequestException;
import com.learning.exception.BusinessException;
import com.learning.exception.ResourceNotFoundException;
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

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    @Transactional(readOnly = true)
    public PageResponse<OrderResponse> getOrders(int page, int size, String sort, String direction) {
        Sort.Direction dir = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by(dir, sort));
        
        Page<Order> orderPage = orderRepository.findAllWithCustomer(pageable);
        return PageResponse.of(orderPage.map(orderMapper::toResponse));
    }

    @Transactional(readOnly = true)
    public OrderResponse getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy Order với id: " + id));
        return orderMapper.toResponse(order);
    }

    // Giao dịch (Transaction) rất quan trọng khi tạo Order, để nếu có lỗi xảy ra thì mọi thay đổi đều bị rollback.
    @Transactional
    public OrderResponse create(OrderRequest request) {
        log.info("Creating order for customer id: {}", request.getCustomerId());
        
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy Customer với id: " + request.getCustomerId()));

        Order order = new Order();
        order.setCustomer(customer);
        order.setNotes(request.getNotes());
        order.setStatus(OrderStatus.PENDING);

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (OrderItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy Product với id: " + itemRequest.getProductId()));

            if (!product.isActive()) {
                throw new BusinessException("Sản phẩm " + product.getName() + " hiện không được bán");
            }

            if (product.getStockQuantity() < itemRequest.getQuantity()) {
                throw new BusinessException("Sản phẩm " + product.getName() + " không đủ số lượng tồn kho (Còn: " + product.getStockQuantity() + ")");
            }

            // Trừ số lượng tồn kho
            product.setStockQuantity(product.getStockQuantity() - itemRequest.getQuantity());
            productRepository.save(product);

            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setPrice(product.getPrice()); // Lưu giá hiện tại
            
            order.addItem(orderItem);

            // Tính tổng tiền = giá * số lượng
            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            totalAmount = totalAmount.add(itemTotal);
        }

        order.setTotalAmount(totalAmount);
        Order savedOrder = orderRepository.save(order);
        
        log.info("Order created successfully with id: {}", savedOrder.getId());
        return orderMapper.toResponse(savedOrder);
    }

    @Transactional
    public OrderResponse changeStatus(Long id, OrderStatus newStatus) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy Order với id: " + id));

        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new BadRequestException("Không thể thay đổi trạng thái của đơn hàng đã hủy");
        }

        if (newStatus == OrderStatus.CANCELLED) {
            // Khi hủy đơn, hoàn lại tồn kho cho các sản phẩm
            for (OrderItem item : order.getItems()) {
                Product product = item.getProduct();
                product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
                productRepository.save(product);
            }
            log.info("Order {} cancelled, stock restored.", id);
        }

        order.setStatus(newStatus);
        return orderMapper.toResponse(orderRepository.save(order));
    }
}
