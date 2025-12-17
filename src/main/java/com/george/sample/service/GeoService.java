package com.george.sample.service;

import org.springframework.stereotype.Service;

@Service
public class GeoService {

    public Location lookup(String city) {
        // fake mapping just for demo depth
        return switch (city.toLowerCase()) {
            case "london" -> new Location(51.5072, -0.1276);
            case "newyork" -> new Location(40.7128, -74.0060);
            default -> new Location(37.7749, -122.4194); // SF
        };
    }

    public record Location(double lat, double lon) {}
}

