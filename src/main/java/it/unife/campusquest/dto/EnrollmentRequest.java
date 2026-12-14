package it.unife.campusquest.dto;

import jakarta.validation.constraints.NotNull;

public class EnrollmentRequest {
    @NotNull
    private Long userId;

    @NotNull
    private Long eventId;

    public EnrollmentRequest() {
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }
}
