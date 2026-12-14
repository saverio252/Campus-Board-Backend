package it.unife.campusquest.dto;

public class WeatherResponse {
    private final String city;
    private final String description;
    private final Double temperature;

    public WeatherResponse(String city, String description, Double temperature) {
        this.city = city;
        this.description = description;
        this.temperature = temperature;
    }

    public String getCity() { return city; }
    public String getDescription() { return description; }
    public Double getTemperature() { return temperature; }
}
