package com.learning.customer;

import com.learning.user.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-12T02:23:46+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (Oracle Corporation)"
)
@Component
public class CustomerMapperImpl implements CustomerMapper {

    @Override
    public Customer toEntity(CustomerRequest request) {
        if ( request == null ) {
            return null;
        }

        Customer customer = new Customer();

        customer.setUser( customerRequestToUser( request ) );
        customer.setFullName( request.getFullName() );
        customer.setPhone( request.getPhone() );
        customer.setAddress( request.getAddress() );

        return customer;
    }

    @Override
    public CustomerResponse toResponse(Customer entity) {
        if ( entity == null ) {
            return null;
        }

        CustomerResponse customerResponse = new CustomerResponse();

        customerResponse.setUserId( entityUserId( entity ) );
        customerResponse.setId( entity.getId() );
        customerResponse.setFullName( entity.getFullName() );
        customerResponse.setPhone( entity.getPhone() );
        customerResponse.setAddress( entity.getAddress() );
        customerResponse.setCreatedAt( entity.getCreatedAt() );
        customerResponse.setUpdatedAt( entity.getUpdatedAt() );

        return customerResponse;
    }

    @Override
    public void updateEntity(Customer entity, CustomerRequest request) {
        if ( request == null ) {
            return;
        }

        if ( entity.getUser() == null ) {
            entity.setUser( new User() );
        }
        customerRequestToUser1( request, entity.getUser() );
        entity.setFullName( request.getFullName() );
        entity.setPhone( request.getPhone() );
        entity.setAddress( request.getAddress() );
    }

    protected User customerRequestToUser(CustomerRequest customerRequest) {
        if ( customerRequest == null ) {
            return null;
        }

        User user = new User();

        user.setId( customerRequest.getUserId() );

        return user;
    }

    private Long entityUserId(Customer customer) {
        if ( customer == null ) {
            return null;
        }
        User user = customer.getUser();
        if ( user == null ) {
            return null;
        }
        Long id = user.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected void customerRequestToUser1(CustomerRequest customerRequest, User mappingTarget) {
        if ( customerRequest == null ) {
            return;
        }

        mappingTarget.setId( customerRequest.getUserId() );
    }
}
