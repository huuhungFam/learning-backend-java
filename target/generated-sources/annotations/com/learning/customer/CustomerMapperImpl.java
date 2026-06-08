package com.learning.customer;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-08T19:24:46+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (Oracle Corporation)"
)
@Component
public class CustomerMapperImpl implements CustomerMapper {

    @Override
    public CustomerDto toDto(Customer entity) {
        if ( entity == null ) {
            return null;
        }

        CustomerDto customerDto = new CustomerDto();

        customerDto.setId( entity.getId() );
        customerDto.setFullName( entity.getFullName() );
        customerDto.setEmail( entity.getEmail() );
        customerDto.setPhoneNumber( entity.getPhoneNumber() );
        customerDto.setAddress( entity.getAddress() );

        return customerDto;
    }

    @Override
    public Customer toEntity(CustomerDto dto) {
        if ( dto == null ) {
            return null;
        }

        Customer customer = new Customer();

        customer.setId( dto.getId() );
        customer.setFullName( dto.getFullName() );
        customer.setEmail( dto.getEmail() );
        customer.setPhoneNumber( dto.getPhoneNumber() );
        customer.setAddress( dto.getAddress() );

        return customer;
    }

    @Override
    public void updateEntityFromDto(CustomerDto dto, Customer entity) {
        if ( dto == null ) {
            return;
        }

        entity.setId( dto.getId() );
        entity.setFullName( dto.getFullName() );
        entity.setEmail( dto.getEmail() );
        entity.setPhoneNumber( dto.getPhoneNumber() );
        entity.setAddress( dto.getAddress() );
    }
}
