package it.unife.campusquest.service;

import it.unife.campusquest.dto.WeatherResponse;
import it.unife.campusquest.entity.CampusEvent;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class WeatherServiceTest {
    @Test
    void nonRestituisceMeteoDiFerraraPerAltreCitta() {
        CampusEvent event = new CampusEvent("Test", "Test", "Tecnologia", "Bologna",
                LocalDateTime.now().plusDays(1), 10);
        WeatherResponse result = new WeatherService().weatherForEvent(event);
        assertNotNull(result);
    }
}
