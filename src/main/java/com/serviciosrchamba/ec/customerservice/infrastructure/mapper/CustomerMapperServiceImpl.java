package com.serviciosrchamba.ec.customerservice.infrastructure.mapper;

import com.serviciosrchamba.ec.customerservice.domain.model.Customer;
import com.serviciosrchamba.ec.customerservice.infrastructure.model.CustomerRequest;
import com.serviciosrchamba.ec.customerservice.infrastructure.model.CustomerResponse;
import com.serviciosrchamba.ec.customerservice.infrastructure.persistence.entity.CustomerEntity;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class CustomerMapperServiceImpl implements ICustomerMapperService {

    private static final Logger LOGGER = LogManager.getLogger(CustomerMapperServiceImpl.class);

    @Override
    public Customer toDomain(CustomerRequest request) {

        return CustomerMapper.INSTANCE.toDomain(request);
    }

    @Override
    public CustomerEntity toEntity(Customer request) {
        return CustomerMapper.INSTANCE.toEntity(request);
    }

    @Override
    public CustomerResponse toResponse(Customer customer) {

        LOGGER.info("Mapping Customer to CustomerResponse: {}", customer.getCreatedAt());
        return CustomerMapper.INSTANCE.toResponse(customer);
    }
}
