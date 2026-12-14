package it.unife.campusquest.dto;

public class BadgeResponse {
    private final String code;
    private final String name;
    private final String description;

    public BadgeResponse(String code, String name, String description) {
        this.code = code;
        this.name = name;
        this.description = description;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getDescription() { return description; }
}
