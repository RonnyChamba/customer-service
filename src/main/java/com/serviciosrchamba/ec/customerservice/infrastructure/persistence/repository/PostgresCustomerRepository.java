package com.serviciosrchamba.ec.customerservice.infrastructure.persistence.repository;

import com.serviciosrchamba.ec.customerservice.infrastructure.persistence.entity.CustomerEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PostgresCustomerRepository extends ReactiveCrudRepository<CustomerEntity, Long> {

    Mono<CustomerEntity> findByIdentification(String identification);

    Mono<CustomerEntity> findByIdAndStatusIsTrue(Long id);

    Flux<CustomerEntity> findAllByStatusIsTrue();

    Mono<Boolean> existsByIdentification(String identification);
}
