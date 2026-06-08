package com.deliveryops.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class DeliveryRequest {

    @NotNull(message = "Customer is required")
    private Long customerId;

    @NotNull(message = "Store is required")
    private Long storeId;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "City is required")
    private String city;

    private LocalDate scheduledDate;
}
