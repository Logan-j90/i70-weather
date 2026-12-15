package com.i70weather.model;

import java.util.List;

public class Places {
    private List<LocationWeather> locations;

    public Places(List<LocationWeather> locations) {
        this.locations = locations;
    }

    public List<LocationWeather> getLocations() {
        return locations; 
    }
}
