package it.unife.campusquest.controller;

import it.unife.campusquest.dto.WeatherResponse;
import it.unife.campusquest.service.EventService;
import it.unife.campusquest.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/events")
public class WeatherController {
    private final EventService eventService;
    private final WeatherService weatherService;

    public WeatherController(EventService eventService, WeatherService weatherService) {
        this.eventService = eventService;
        this.weatherService = weatherService;
    }

    @GetMapping("/{id}/weather")
    public WeatherResponse weather(@PathVariable Long id) {
        return weatherService.weatherForEvent(eventService.findEvent(id));
    }
}
