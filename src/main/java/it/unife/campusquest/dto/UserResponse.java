package it.unife.campusquest.dto;

public class UserResponse {
    private final Long id;
    private final String name;
    private final String email;
    private final String role;
    private final int points;

    public UserResponse(Long id, String name, String email, String role, int points) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.points = points;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public int getPoints() { return points; }
}
