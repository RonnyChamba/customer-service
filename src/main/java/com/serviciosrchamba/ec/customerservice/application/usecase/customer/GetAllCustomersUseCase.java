package com.serviciosrchamba.ec.customerservice.application.usecase.customer;

import com.serviciosrchamba.ec.customerservice.domain.repository.CustomerRepository;
import com.serviciosrchamba.ec.customerservice.infrastructure.mapper.ICustomerMapperService;
import com.serviciosrchamba.ec.customerservice.infrastructure.model.CustomerResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class GetAllCustomersUseCase {

    private final CustomerRepository repository;
    private final ICustomerMapperService mapper;

    public Flux<CustomerResponse> execute() {
        return repository.findAll()
                .map(mapper::toResponse);
    }
}
