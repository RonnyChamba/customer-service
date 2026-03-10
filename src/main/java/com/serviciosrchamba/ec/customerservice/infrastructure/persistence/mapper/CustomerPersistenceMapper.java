package com.serviciosrchamba.ec.customerservice.infrastructure.persistence.mapper;

import com.serviciosrchamba.ec.customerservice.domain.model.Customer;
import com.serviciosrchamba.ec.customerservice.infrastructure.persistence.entity.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CustomerPersistenceMapper {

    CustomerPersistenceMapper INSTANCE = Mappers.getMapper(CustomerPersistenceMapper.class);

    Customer toDomain(CustomerEntity entity);
    CustomerEntity toEntity(Customer domain);
}
