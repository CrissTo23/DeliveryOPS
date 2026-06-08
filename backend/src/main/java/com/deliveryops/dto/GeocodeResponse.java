package com.deliveryops.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GeocodeResponse {
    private String address;
    private Double latitude;
    private Double longitude;
    private String displayName;
}
