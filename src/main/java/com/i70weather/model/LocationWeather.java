package com.i70weather.model;

import java.util.List;


public class LocationWeather {
    private final Place place; 
    private final List<Forecast> forecasts;

    public LocationWeather(Place place, List<Forecast> forecasts) {
        this.forecasts = forecasts;
        this.place = place;
    }

    public Place getPlace() {
        return place;
    }

    public List<Forecast> getForecasts() {
        return forecasts;
    }
}
