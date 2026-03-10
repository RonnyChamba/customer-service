package com.serviciosrchamba.ec.customerservice.application.usecase.customer;

import com.serviciosrchamba.ec.customerservice.domain.exception.ResourceConflictException;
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
public class CreateCustomerUseCase {

    private static final Logger LOGGER = LogManager.getLogger(CreateCustomerUseCase.class);

    private final CustomerRepository repository;
    private final ICustomerMapperService mapper;

    public Mono<CustomerResponse> execute(Mono<CustomerRequest> request) {

        LOGGER.info("Executing CreateCustomerUseCase with request: {}", request);
        return request
                .map(mapper::toDomain)
                .flatMap(customer -> repository.existsByIdentification(customer.getIdentification())
                        .flatMap(exists -> exists
                                ? Mono.error(new ResourceConflictException("Identification exists"))
                                : repository.save(customer)))
                .map(mapper::toResponse);
    }
}
