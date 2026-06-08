package com.deliveryops.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WeatherResponse {
    private Double latitude;
    private Double longitude;
    private Double temperature;
    private Double windSpeed;
    private String weatherCode;
    private String description;
}
