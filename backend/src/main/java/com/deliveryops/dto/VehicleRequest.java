package com.deliveryops.dto;

import com.deliveryops.enums.VehicleStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleRequest {

    @NotBlank(message = "Plate number is required")
    private String plateNumber;

    @NotBlank(message = "Model is required")
    private String model;

    @Positive(message = "Capacity must be positive")
    private Double capacityKg;

    private VehicleStatus status = VehicleStatus.AVAILABLE;
}
