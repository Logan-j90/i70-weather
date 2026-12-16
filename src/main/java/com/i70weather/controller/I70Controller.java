package com.i70weather.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.i70weather.model.Places;
import com.i70weather.service.I70ForecastService;

@RestController
@RequestMapping("/api/i70")
public class I70Controller {
    private final I70ForecastService forecastService;

    public I70Controller(I70ForecastService forecastService) {
        this.forecastService = forecastService;
    }

    @GetMapping("/forecast")
    public Places getForecast(
            @RequestParam(defaultValue = "72") int hours) {
        return forecastService.getForecast(hours);
    }
}