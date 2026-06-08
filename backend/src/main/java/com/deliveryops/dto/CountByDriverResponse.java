package com.deliveryops.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CountByDriverResponse {
    private Long driverId;
    private String driverName;
    private long count;
}
