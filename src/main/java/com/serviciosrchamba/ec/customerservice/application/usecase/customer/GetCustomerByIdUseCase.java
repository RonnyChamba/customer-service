package com.serviciosrchamba.ec.customerservice.application.usecase.customer;

import com.serviciosrchamba.ec.customerservice.domain.exception.ResourceNotFoundException;
import com.serviciosrchamba.ec.customerservice.domain.repository.CustomerRepository;
import com.serviciosrchamba.ec.customerservice.infrastructure.mapper.ICustomerMapperService;
import com.serviciosrchamba.ec.customerservice.infrastructure.model.CustomerResponse;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class GetCustomerByIdUseCase {

    private static final Logger LOGGER = LogManager.getLogger(GetCustomerByIdUseCase.class);

    private final CustomerRepository repository;
    private final ICustomerMapperService mapper;

    public Mono<CustomerResponse> execute(Long id) {

        LOGGER.info("Ejecutando GetCustomerByIdUseCase con id: {}", id);
        return repository.findById(id)
                .map(mapper::toResponse)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Cliente no encontrado con id: " + id)));
    }
}
