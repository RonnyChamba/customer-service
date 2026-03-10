package com.serviciosrchamba.ec.customerservice.infrastructure.persistence.mapper;

import com.serviciosrchamba.ec.customerservice.domain.model.Customer;
import com.serviciosrchamba.ec.customerservice.infrastructure.persistence.entity.CustomerEntity;

public interface ICustomerPersistenceMapperService {

    Customer toDomain(CustomerEntity entity);

    CustomerEntity toEntity(Customer domain);
}
