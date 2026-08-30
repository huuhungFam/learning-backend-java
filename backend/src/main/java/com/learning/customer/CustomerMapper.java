package com.learning.customer;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CustomerMapper {

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "active", constant = "true")
    Customer toEntity(CustomerRequest request);

    @Mapping(target = "userId", source = "user.id")
    CustomerResponse toResponse(Customer entity);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "active", ignore = true)
    void updateEntity(@MappingTarget Customer entity, CustomerRequest request);
}
