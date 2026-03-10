package com.serviciosrchamba.ec.customerservice.infrastructure.api;

import com.serviciosrchamba.ec.customerservice.application.usecase.customer.*;
import com.serviciosrchamba.ec.customerservice.infrastructure.model.CustomerRequest;
import com.serviciosrchamba.ec.customerservice.infrastructure.model.CustomerResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class CustomerController implements CustomerApi {

    private final CreateCustomerUseCase createCustomerUseCase;
    private final GetAllCustomersUseCase getAllUseCase;
    private final GetCustomerByIdUseCase getCustomerByIdUseCase;
    private final UpdateCustomerUseCase updateCustomerUseCase;
    private final DeleteCustomerUseCase deleteCustomerUseCase;

    @Override
    public Mono<ResponseEntity<CustomerResponse>> createCustomer(Mono<CustomerRequest> customerRequest, ServerWebExchange exchange) {
        return createCustomerUseCase.execute(customerRequest)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
    }

    @Override
    public Mono<ResponseEntity<Flux<CustomerResponse>>> getAllCustomers(ServerWebExchange exchange) {
        return Mono.just(ResponseEntity.ok(getAllUseCase.execute()));
    }

    @Override
    public Mono<ResponseEntity<Void>> deleteCustomerById(Long id, ServerWebExchange exchange) {
        return deleteCustomerUseCase.execute(id)
                .thenReturn(ResponseEntity.noContent().build());
    }


    @Override
    public Mono<ResponseEntity<CustomerResponse>> getCustomerById(Long id, ServerWebExchange exchange) {
        return getCustomerByIdUseCase.execute(id)
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<CustomerResponse>> updateCustomerById(Long id, Mono<CustomerRequest> customerRequest, ServerWebExchange exchange) {
        return updateCustomerUseCase.execute(id, customerRequest)
                .map(ResponseEntity::ok);
    }


}
