package com.serviciosrchamba.ec.customerservice.domain.exception;

public class ResourceConflictException extends RuntimeException {

    public ResourceConflictException(String message) {
        super(message);
    }
}
