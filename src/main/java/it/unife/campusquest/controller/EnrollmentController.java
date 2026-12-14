package it.unife.campusquest.controller;

import it.unife.campusquest.dto.EnrollmentRequest;
import it.unife.campusquest.dto.EnrollmentResponse;
import it.unife.campusquest.service.EnrollmentService;
import it.unife.campusquest.entity.Role;
import it.unife.campusquest.service.SessionAccess;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    private final SessionAccess sessions;

    public EnrollmentController(EnrollmentService enrollmentService, SessionAccess sessions) {
        this.enrollmentService = enrollmentService;
        this.sessions = sessions;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EnrollmentResponse enroll(@Valid @RequestBody EventSelection input, HttpServletRequest request) {
        EnrollmentRequest enrollment = new EnrollmentRequest();
        enrollment.setUserId(sessions.require(request, Role.STUDENT));
        enrollment.setEventId(input.eventId());
        return enrollmentService.enroll(enrollment);
    }

    @GetMapping
    public List<EnrollmentResponse> myEnrollments(HttpServletRequest request) {
        return enrollmentService.myEnrollments(sessions.require(request, Role.STUDENT));
    }

    @PatchMapping("/{id}/cancel")
    public EnrollmentResponse cancel(@PathVariable Long id, HttpServletRequest request) {
        return enrollmentService.cancel(id, sessions.require(request, Role.STUDENT));
    }

    public record EventSelection(@NotNull Long eventId) {}
}
