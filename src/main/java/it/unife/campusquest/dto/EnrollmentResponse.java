package it.unife.campusquest.dto;

import java.time.LocalDateTime;

public class EnrollmentResponse {
    private final Long id;
    private final Long eventId;
    private final String eventTitle;
    private final LocalDateTime eventDate;
    private final String status;

    public EnrollmentResponse(Long id, Long eventId, String eventTitle, LocalDateTime eventDate, String status) {
        this.id = id;
        this.eventId = eventId;
        this.eventTitle = eventTitle;
        this.eventDate = eventDate;
        this.status = status;
    }

    public Long getId() { return id; }
    public Long getEventId() { return eventId; }
    public String getEventTitle() { return eventTitle; }
    public LocalDateTime getEventDate() { return eventDate; }
    public String getStatus() { return status; }
}
