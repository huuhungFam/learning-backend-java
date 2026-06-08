package com.learning.order;

import com.learning.customer.Customer;
import com.learning.product.Product;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-08T19:24:46+0700",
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
        orderResponse.setId( entity.getId() );
        orderResponse.setTotalAmount( entity.getTotalAmount() );
        orderResponse.setStatus( entity.getStatus() );
        orderResponse.setNotes( entity.getNotes() );
        orderResponse.setCreatedAt( entity.getCreatedAt() );
        orderResponse.setItems( orderItemListToOrderItemResponseList( entity.getItems() ) );

        return orderResponse;
    }

    @Override
    public OrderItemResponse toItemResponse(OrderItem entity) {
        if ( entity == null ) {
            return null;
        }

        OrderItemResponse orderItemResponse = new OrderItemResponse();

        orderItemResponse.setProductId( entityProductId( entity ) );
        orderItemResponse.setProductName( entityProductName( entity ) );
        orderItemResponse.setQuantity( entity.getQuantity() );
        orderItemResponse.setPrice( entity.getPrice() );

        return orderItemResponse;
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

    protected List<OrderItemResponse> orderItemListToOrderItemResponseList(List<OrderItem> list) {
        if ( list == null ) {
            return null;
        }

        List<OrderItemResponse> list1 = new ArrayList<OrderItemResponse>( list.size() );
        for ( OrderItem orderItem : list ) {
            list1.add( toItemResponse( orderItem ) );
        }

        return list1;
    }

    private Long entityProductId(OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }
        Product product = orderItem.getProduct();
        if ( product == null ) {
            return null;
        }
        Long id = product.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityProductName(OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }
        Product product = orderItem.getProduct();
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
