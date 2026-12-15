package com.i70weather.model;
import java.time.OffsetDateTime;

public class Forecast {
    private final OffsetDateTime startTime;
    private final OffsetDateTime endTime;
    private final double temperature;
    private final String temperatureUnit;
    private final String shortForecast;
    private final double windSpeed;
    private final String windDirection;

    public Forecast(OffsetDateTime startTime, OffsetDateTime endTime, double temperature, String temperatureUnit, String shortForecast, double windSpeed, String windDirection) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.temperature = temperature;
        this.temperatureUnit = temperatureUnit;
        this.shortForecast = shortForecast;
        this.windSpeed = windSpeed;
        this.windDirection = windDirection;
    }

    public OffsetDateTime getStartTime() {
        return startTime;
    }

    public OffsetDateTime getEndTime() {
        return endTime;
    }

    public double getTemp() {
        return temperature;
    }

    public String getTempUnit() {
        return temperatureUnit;
    }

    public String getShortForecast() {
        return shortForecast;
    }

    public Double getWindSpeed() {
        return windSpeed;
    }

    public String getWindDirection () {
        return windDirection; 
    }




    
}
