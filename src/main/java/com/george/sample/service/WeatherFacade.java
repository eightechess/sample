package com.george.sample.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class WeatherFacade {

    private final GeoService geoService;
    private final WeatherService weatherService;

    public Map<String, Object> getWeather(String city) {
        var location = geoService.lookup(city);
        return weatherService.fetch(location.lat(), location.lon());
    }
}

