package com.serviciosrchamba.ec.customerservice.infrastructure.persistence.adapter;

import com.serviciosrchamba.ec.customerservice.domain.model.Customer;
import com.serviciosrchamba.ec.customerservice.domain.repository.CustomerRepository;
import com.serviciosrchamba.ec.customerservice.infrastructure.persistence.mapper.ICustomerPersistenceMapperService;
import com.serviciosrchamba.ec.customerservice.infrastructure.persistence.repository.PostgresCustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class CustomerRepositoryAdapter implements CustomerRepository {

    private final PostgresCustomerRepository repository;
    private final ICustomerPersistenceMapperService mapper;

    @Override
    @Transactional
    public Mono<Customer> save(Customer customer) {
        return Mono.just(customer)
                .map(mapper::toEntity)
                .flatMap(repository::save)
                .map(mapper::toDomain);
    }

    @Override
    @Transactional
    public Mono<Customer> update(Customer customerUpdates) {
        return repository.findByIdAndStatusIsTrue(customerUpdates.getId())
                .switchIfEmpty(Mono.error(new RuntimeException("Entity not found")))
                .flatMap(existingEntity -> {

                    existingEntity.setName(customerUpdates.getName());
                    existingEntity.setGender(customerUpdates.getGender());
                    existingEntity.setIdentification(customerUpdates.getIdentification());
                    existingEntity.setAddress(customerUpdates.getAddress());
                    existingEntity.setPhone(customerUpdates.getPhone());
                    existingEntity.setPassword(customerUpdates.getPassword());
                    existingEntity.setStatus(customerUpdates.getStatus());
                    return repository.save(existingEntity);
                })
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<Customer> findById(Long id) {
        return repository.findByIdAndStatusIsTrue(id)
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<Customer> findAll() {
        return repository.findAllByStatusIsTrue()
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<Boolean> existsByIdentification(String identification) {
        return repository.existsByIdentification(identification);
    }
}
