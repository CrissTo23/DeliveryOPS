package com.deliveryops.dto;

import com.deliveryops.enums.VehicleStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleResponse {
    private Long id;
    private String plateNumber;
    private String model;
    private Double capacityKg;
    private VehicleStatus status;
}
