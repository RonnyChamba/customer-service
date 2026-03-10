package com.serviciosrchamba.ec.customerservice.domain.repository;

import com.serviciosrchamba.ec.customerservice.domain.model.Customer;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CustomerRepository {

    Mono<Customer> save(Customer customer);

    Mono<Customer> update(Customer customerUpdates);

    Mono<Customer> findById(Long id);

    Flux<Customer> findAll();

    Mono<Boolean> existsByIdentification(String identification);
}
