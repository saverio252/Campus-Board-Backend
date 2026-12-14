package it.unife.campusquest.service;

import it.unife.campusquest.dto.WeatherResponse;
import it.unife.campusquest.entity.CampusEvent;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class WeatherService {
    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherResponse weatherForEvent(CampusEvent event) {
        if (!"Cento".equalsIgnoreCase(event.getCity().trim())
                && !"Ferrara".equalsIgnoreCase(event.getCity().trim())) {
            return unavailable(event.getCity());
        }
        double latitude = latitudeFor(event.getCity());
        double longitude = longitudeFor(event.getCity());

        try {
            Map<?, ?> forecast = restTemplate.getForObject(
                    "https://api.open-meteo.com/v1/forecast?latitude={latitude}&longitude={longitude}&current=temperature_2m,weather_code",
                    Map.class, latitude, longitude
            );
            if (forecast == null) {
                return unavailable(event.getCity());
            }

            Object currentObject = forecast.get("current");
            if (!(currentObject instanceof Map)) {
                return unavailable(event.getCity());
            }

            Map<?, ?> current = (Map<?, ?>) currentObject;
            Number temperature = (Number) current.get("temperature_2m");
            Number code = (Number) current.get("weather_code");
            return new WeatherResponse(event.getCity(), weatherDescription(code == null ? -1 : code.intValue()),
                    temperature == null ? null : temperature.doubleValue());
        } catch (RestClientException | ClassCastException exception) {
            return unavailable(event.getCity());
        }
    }

    private double latitudeFor(String city) {
        if ("Cento".equalsIgnoreCase(city)) {
            return 44.7319;
        }
        return 44.8353;
    }

    private double longitudeFor(String city) {
        if ("Cento".equalsIgnoreCase(city)) {
            return 11.2861;
        }
        return 11.6198;
    }

    private WeatherResponse unavailable(String city) {
        return new WeatherResponse(city, "Meteo non disponibile al momento.", null);
    }

    private String weatherDescription(int code) {
        if (code == 0) {
            return "Sereno";
        }
        if (code >= 1 && code <= 3) {
            return "Parzialmente nuvoloso";
        }
        if (code == 45 || code == 48) {
            return "Nebbia";
        }
        if ((code >= 51 && code <= 55) || (code >= 61 && code <= 65) || (code >= 80 && code <= 82)) {
            return "Pioggia";
        }
        if ((code >= 71 && code <= 75) || (code >= 85 && code <= 86)) {
            return "Neve";
        }
        if (code >= 95 && code <= 99) {
            return "Temporale";
        }
        return "Variabile";
    }
}
