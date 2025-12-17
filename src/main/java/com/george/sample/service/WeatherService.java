package com.george.sample.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class WeatherService {

    private final RestTemplate restTemplate;

    public Map<String, Object> fetch(double lat, double lon) {
        String url =
                "https://api.open-meteo.com/v1/forecast" +
                        "?latitude={lat}&longitude={lon}" +
                        "&current_weather=true";

        return restTemplate.getForObject(url, Map.class, lat, lon);
    }
}

