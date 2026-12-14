package it.unife.campusquest.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "campus_events")
public class CampusEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String title;

    @Column(nullable = false, length = 1500)
    private String description;

    @Column(nullable = false, length = 60)
    private String category;

    @Column(nullable = false, length = 80)
    private String city;

    @Column(name = "event_date", nullable = false)
    private LocalDateTime eventDate;

    @Column(nullable = false)
    private int capacity;

    @Column(nullable = false)
    private boolean active;

    protected CampusEvent() {
    }

    public CampusEvent(String title, String description, String category, String city, LocalDateTime eventDate, int capacity) {
        update(title, description, category, city, eventDate, capacity, true);
    }

    public void update(String title, String description, String category, String city, LocalDateTime eventDate, int capacity, boolean active) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.city = city;
        this.eventDate = eventDate;
        this.capacity = capacity;
        this.active = active;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getCity() { return city; }
    public LocalDateTime getEventDate() { return eventDate; }
    public int getCapacity() { return capacity; }
    public boolean isActive() { return active; }
}
