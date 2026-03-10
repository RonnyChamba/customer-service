package com.serviciosrchamba.ec.customerservice.application.usecase.customer;

import com.serviciosrchamba.ec.customerservice.domain.repository.CustomerRepository;
import com.serviciosrchamba.ec.customerservice.infrastructure.mapper.ICustomerMapperService;
import com.serviciosrchamba.ec.customerservice.infrastructure.model.CustomerRequest;
import com.serviciosrchamba.ec.customerservice.infrastructure.model.CustomerResponse;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UpdateCustomerUseCase {

    private static final Logger LOGGER = LogManager.getLogger(UpdateCustomerUseCase.class);
    private final CustomerRepository repository;
    private final ICustomerMapperService mapper;

    public Mono<CustomerResponse> execute(Long id, Mono<CustomerRequest> request) {
        LOGGER.info("Iniciando actualización del cliente con ID: {}", id);
        return request
                .map(mapper::toDomain)
                .map(customerUpdates -> {
                    customerUpdates.setId(id);
                    return customerUpdates;
                })
                .flatMap(repository::update)
                .map(mapper::toResponse);
    }
}
