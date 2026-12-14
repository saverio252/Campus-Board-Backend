package it.unife.campusquest.service;

import it.unife.campusquest.dto.EventRequest;
import it.unife.campusquest.dto.EventResponse;
import it.unife.campusquest.entity.CampusEvent;
import it.unife.campusquest.entity.EnrollmentStatus;
import it.unife.campusquest.repository.CampusEventRepository;
import it.unife.campusquest.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class EventService {
    private final CampusEventRepository eventRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final UserService userService;

    public EventService(CampusEventRepository eventRepository, EnrollmentRepository enrollmentRepository, UserService userService) {
        this.eventRepository = eventRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.userService = userService;
    }

    @Transactional(readOnly = true)
    public List<EventResponse> listEvents(String category, String city) {
        List<EventResponse> result = new ArrayList<>();
        List<CampusEvent> events = eventRepository.findByActiveTrueOrderByEventDateAsc();

        for (CampusEvent event : events) {
            boolean categoryMatches = contains(event.getCategory(), category);
            boolean cityMatches = contains(event.getCity(), city);
            if (categoryMatches && cityMatches) {
                result.add(toResponse(event));
            }
        }
        return result;
    }

    @Transactional(readOnly = true)
    public EventResponse getEvent(Long id) {
        return toResponse(findEvent(id));
    }

    @Transactional
    public EventResponse create(Long adminId, EventRequest request) {
        userService.requireAdmin(adminId);
        CampusEvent event = new CampusEvent(
                request.getTitle().trim(), request.getDescription().trim(), request.getCategory().trim(),
                request.getCity().trim(), request.getEventDate(), request.getCapacity()
        );
        event.update(event.getTitle(), event.getDescription(), event.getCategory(), event.getCity(),
                event.getEventDate(), event.getCapacity(), request.isActive());
        return toResponse(eventRepository.save(event));
    }

    @Transactional
    public EventResponse update(Long id, Long adminId, EventRequest request) {
        userService.requireAdmin(adminId);
        CampusEvent event = findEvent(id);
        event.update(request.getTitle().trim(), request.getDescription().trim(), request.getCategory().trim(),
                request.getCity().trim(), request.getEventDate(), request.getCapacity(), request.isActive());
        return toResponse(event);
    }

    @Transactional
    public void delete(Long id, Long adminId) {
        userService.requireAdmin(adminId);
        eventRepository.delete(findEvent(id));
    }

    public CampusEvent findEvent(Long id) {
        CampusEvent event = eventRepository.findById(id).orElse(null);
        if (event == null) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND, "Evento non trovato.");
        }
        return event;
    }

    public EventResponse toResponse(CampusEvent event) {
        long enrolled = enrollmentRepository.countByEventIdAndStatus(event.getId(), EnrollmentStatus.ACTIVE);
        return new EventResponse(event.getId(), event.getTitle(), event.getDescription(), event.getCategory(),
                event.getCity(), event.getEventDate(), event.getCapacity(), enrolled,
                Math.max(0, event.getCapacity() - enrolled), event.isActive());
    }

    private boolean contains(String field, String filter) {
        return filter == null || filter.isBlank() || field.toLowerCase(Locale.ROOT).contains(filter.trim().toLowerCase(Locale.ROOT));
    }
}
