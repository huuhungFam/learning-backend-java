package com.learning.order;

import com.learning.customer.Customer;
import com.learning.product.Product;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-12T02:23:46+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (Oracle Corporation)"
)
@Component
public class OrderMapperImpl implements OrderMapper {

    @Override
    public OrderResponse toResponse(Order entity) {
        if ( entity == null ) {
            return null;
        }

        OrderResponse orderResponse = new OrderResponse();

        orderResponse.setCustomerId( entityCustomerId( entity ) );
        orderResponse.setCustomerName( entityCustomerFullName( entity ) );
        orderResponse.setItems( orderDetailListToOrderDetailResponseList( entity.getOrderDetails() ) );
        orderResponse.setId( entity.getId() );
        orderResponse.setStatus( entity.getStatus() );
        orderResponse.setTotalAmount( entity.getTotalAmount() );
        orderResponse.setShippingAddress( entity.getShippingAddress() );
        orderResponse.setNote( entity.getNote() );
        orderResponse.setCreatedAt( entity.getCreatedAt() );
        orderResponse.setUpdatedAt( entity.getUpdatedAt() );

        return orderResponse;
    }

    @Override
    public OrderDetailResponse toDetailResponse(OrderDetail entity) {
        if ( entity == null ) {
            return null;
        }

        OrderDetailResponse orderDetailResponse = new OrderDetailResponse();

        orderDetailResponse.setProductId( entityProductId( entity ) );
        orderDetailResponse.setProductName( entityProductName( entity ) );
        orderDetailResponse.setId( entity.getId() );
        orderDetailResponse.setQuantity( entity.getQuantity() );
        orderDetailResponse.setUnitPrice( entity.getUnitPrice() );

        return orderDetailResponse;
    }

    private Long entityCustomerId(Order order) {
        if ( order == null ) {
            return null;
        }
        Customer customer = order.getCustomer();
        if ( customer == null ) {
            return null;
        }
        Long id = customer.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityCustomerFullName(Order order) {
        if ( order == null ) {
            return null;
        }
        Customer customer = order.getCustomer();
        if ( customer == null ) {
            return null;
        }
        String fullName = customer.getFullName();
        if ( fullName == null ) {
            return null;
        }
        return fullName;
    }

    protected List<OrderDetailResponse> orderDetailListToOrderDetailResponseList(List<OrderDetail> list) {
        if ( list == null ) {
            return null;
        }

        List<OrderDetailResponse> list1 = new ArrayList<OrderDetailResponse>( list.size() );
        for ( OrderDetail orderDetail : list ) {
            list1.add( toDetailResponse( orderDetail ) );
        }

        return list1;
    }

    private Long entityProductId(OrderDetail orderDetail) {
        if ( orderDetail == null ) {
            return null;
        }
        Product product = orderDetail.getProduct();
        if ( product == null ) {
            return null;
        }
        Long id = product.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityProductName(OrderDetail orderDetail) {
        if ( orderDetail == null ) {
            return null;
        }
        Product product = orderDetail.getProduct();
        if ( product == null ) {
            return null;
        }
        String name = product.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }
}
