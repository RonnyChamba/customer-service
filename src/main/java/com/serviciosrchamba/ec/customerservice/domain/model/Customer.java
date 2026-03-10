package com.serviciosrchamba.ec.customerservice.domain.model;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
@Builder
public class Customer {

    @Id
    private Long id;
    private String name;
    private String gender;
    private String identification;
    private String address;
    private String phone;
    private String password;
    private Boolean status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
