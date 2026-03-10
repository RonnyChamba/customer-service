package com.serviciosrchamba.ec.customerservice.application.usecase.customer;

import com.serviciosrchamba.ec.customerservice.domain.exception.ResourceNotFoundException;
import com.serviciosrchamba.ec.customerservice.domain.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class DeleteCustomerUseCase {
    private final CustomerRepository repository;

    public Mono<Void> execute(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Cliente no encontrado")))
                .flatMap(customer -> {
                    customer.setStatus(false);
                    return repository.save(customer);
                })
                .then();
    }
}
