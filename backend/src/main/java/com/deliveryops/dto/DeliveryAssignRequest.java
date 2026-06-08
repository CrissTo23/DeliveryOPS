package com.deliveryops.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeliveryAssignRequest {

    @NotNull(message = "Driver is required")
    private Long driverId;

    @NotNull(message = "Vehicle is required")
    private Long vehicleId;
}
