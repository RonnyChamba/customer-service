package com.serviciosrchamba.ec.customerservice.infrastructure.mapper;

import com.serviciosrchamba.ec.customerservice.domain.model.Customer;
import com.serviciosrchamba.ec.customerservice.infrastructure.model.CustomerRequest;
import com.serviciosrchamba.ec.customerservice.infrastructure.model.CustomerResponse;
import com.serviciosrchamba.ec.customerservice.infrastructure.persistence.entity.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CustomerMapper {

    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);

    Customer toDomain(CustomerRequest request);

    CustomerEntity toEntity(Customer request);

    CustomerResponse toResponse(Customer customer);
}
