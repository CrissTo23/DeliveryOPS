package com.deliveryops.service;

import com.deliveryops.dto.GeocodeResponse;
import com.deliveryops.dto.WeatherResponse;
import com.deliveryops.exception.BadRequestException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
@RequiredArgsConstructor
public class ExternalApiService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    // Nominatim - free geocoding from OpenStreetMap
    public GeocodeResponse geocode(String address) {
        if (address == null || address.isBlank()) {
            throw new BadRequestException("Address is required");
        }

        String url = UriComponentsBuilder
                .fromHttpUrl("https://nominatim.openstreetmap.org/search")
                .queryParam("q", address)
                .queryParam("format", "json")
                .queryParam("limit", 1)
                .build()
                .toUriString();

        String response = restTemplate.getForObject(url, String.class);

        try {
            JsonNode nodes = objectMapper.readTree(response);
            if (nodes.isEmpty()) {
                throw new BadRequestException("Address not found");
            }
            JsonNode first = nodes.get(0);

            GeocodeResponse result = new GeocodeResponse();
            result.setAddress(address);
            result.setLatitude(first.get("lat").asDouble());
            result.setLongitude(first.get("lon").asDouble());
            result.setDisplayName(first.get("display_name").asText());
            return result;
        } catch (BadRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new BadRequestException("Geocoding failed: " + ex.getMessage());
        }
    }

    // Open-Meteo - free weather API, no key needed
    public WeatherResponse getWeather(double latitude, double longitude) {
        String url = UriComponentsBuilder
                .fromHttpUrl("https://api.open-meteo.com/v1/forecast")
                .queryParam("latitude", latitude)
                .queryParam("longitude", longitude)
                .queryParam("current", "temperature_2m,weather_code,wind_speed_10m")
                .build()
                .toUriString();

        String response = restTemplate.getForObject(url, String.class);

        try {
            JsonNode root = objectMapper.readTree(response);
            JsonNode current = root.get("current");

            WeatherResponse result = new WeatherResponse();
            result.setLatitude(latitude);
            result.setLongitude(longitude);
            result.setTemperature(current.get("temperature_2m").asDouble());
            result.setWindSpeed(current.get("wind_speed_10m").asDouble());
            int code = current.get("weather_code").asInt();
            result.setWeatherCode(String.valueOf(code));
            result.setDescription(weatherDescription(code));
            return result;
        } catch (Exception ex) {
            throw new BadRequestException("Weather request failed: " + ex.getMessage());
        }
    }

    private String weatherDescription(int code) {
        if (code == 0) return "Clear sky";
        if (code <= 3) return "Partly cloudy";
        if (code <= 48) return "Fog";
        if (code <= 67) return "Rain";
        if (code <= 77) return "Snow";
        return "Other";
    }
}
