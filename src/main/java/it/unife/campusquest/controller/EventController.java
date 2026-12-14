package it.unife.campusquest.controller;

import it.unife.campusquest.dto.EventRequest;
import it.unife.campusquest.dto.EventResponse;
import it.unife.campusquest.service.EventService;
import it.unife.campusquest.entity.Role;
import it.unife.campusquest.service.SessionAccess;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final EventService eventService;
    private final SessionAccess sessions;

    public EventController(EventService eventService, SessionAccess sessions) {
        this.eventService = eventService;
        this.sessions = sessions;
    }

    @GetMapping
    public List<EventResponse> listEvents(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String city) {
        return eventService.listEvents(category, city);
    }

    @GetMapping("/{id}")
    public EventResponse getEvent(@PathVariable Long id) {
        return eventService.getEvent(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventResponse createEvent(HttpServletRequest session, @Valid @RequestBody EventRequest request) {
        Long adminId = sessions.require(session, Role.ADMIN);
        return eventService.create(adminId, request);
    }

    @PutMapping("/{id}")
    public EventResponse updateEvent(@PathVariable Long id, HttpServletRequest session, @Valid @RequestBody EventRequest request) {
        Long adminId = sessions.require(session, Role.ADMIN);
        return eventService.update(id, adminId, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEvent(@PathVariable Long id, HttpServletRequest session) {
        Long adminId = sessions.require(session, Role.ADMIN);
        eventService.delete(id, adminId);
    }
}
