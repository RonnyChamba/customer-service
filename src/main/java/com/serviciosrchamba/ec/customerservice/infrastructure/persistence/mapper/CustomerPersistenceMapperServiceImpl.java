package com.serviciosrchamba.ec.customerservice.infrastructure.persistence.mapper;

import com.serviciosrchamba.ec.customerservice.domain.model.Customer;
import com.serviciosrchamba.ec.customerservice.infrastructure.persistence.entity.CustomerEntity;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class CustomerPersistenceMapperServiceImpl implements ICustomerPersistenceMapperService {

    private static final Logger LOGGER = LogManager.getLogger(CustomerPersistenceMapperServiceImpl.class);

    @Override
    public Customer toDomain(CustomerEntity entity) {

        LOGGER.info("Mapping CustomerEntity to Customer domain model: {}", entity.getId());
        return CustomerPersistenceMapper.INSTANCE.toDomain(entity);
    }

    @Override
    public CustomerEntity toEntity(Customer domain) {
        return CustomerPersistenceMapper.INSTANCE.toEntity(domain);
    }
}
