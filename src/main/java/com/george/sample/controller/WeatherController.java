package com.george.sample.controller;

import com.george.sample.service.WeatherFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/weather")
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherFacade weatherFacade;

    @GetMapping("/{city}")
    public Map<String, Object> weather(@PathVariable String city) {
        return weatherFacade.getWeather(city);
    }
}
