package it.unife.campusquest.dto;

import java.time.LocalDateTime;

public class EventResponse {
    private final Long id;
    private final String title;
    private final String description;
    private final String category;
    private final String city;
    private final LocalDateTime eventDate;
    private final int capacity;
    private final long enrolled;
    private final long remainingPlaces;
    private final boolean active;

    public EventResponse(Long id, String title, String description, String category, String city,
                         LocalDateTime eventDate, int capacity, long enrolled,
                         long remainingPlaces, boolean active) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.city = city;
        this.eventDate = eventDate;
        this.capacity = capacity;
        this.enrolled = enrolled;
        this.remainingPlaces = remainingPlaces;
        this.active = active;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getCity() { return city; }
    public LocalDateTime getEventDate() { return eventDate; }
    public int getCapacity() { return capacity; }
    public long getEnrolled() { return enrolled; }
    public long getRemainingPlaces() { return remainingPlaces; }
    public boolean isActive() { return active; }
}
