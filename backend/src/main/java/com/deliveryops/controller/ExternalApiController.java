package com.deliveryops.controller;

import com.deliveryops.dto.GeocodeResponse;
import com.deliveryops.dto.WeatherResponse;
import com.deliveryops.service.ExternalApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/external")
@RequiredArgsConstructor
public class ExternalApiController {

    private final ExternalApiService externalApiService;

    @GetMapping("/geocode")
    public GeocodeResponse geocode(@RequestParam String address) {
        return externalApiService.geocode(address);
    }

    @GetMapping("/weather")
    public WeatherResponse weather(@RequestParam double latitude, @RequestParam double longitude) {
        return externalApiService.getWeather(latitude, longitude);
    }
}
