package com.learning.customer;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDto toDto(Customer entity);
    Customer toEntity(CustomerDto dto);
    void updateEntityFromDto(CustomerDto dto, @MappingTarget Customer entity);
}
