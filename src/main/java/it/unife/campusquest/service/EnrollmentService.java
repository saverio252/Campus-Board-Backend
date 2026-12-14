package it.unife.campusquest.service;

import it.unife.campusquest.dto.EnrollmentRequest;
import it.unife.campusquest.dto.EnrollmentResponse;
import it.unife.campusquest.entity.*;
import it.unife.campusquest.repository.CampusEventRepository;
import it.unife.campusquest.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final CampusEventRepository eventRepository;
    private final UserService userService;
    private final GamificationService gamificationService;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, CampusEventRepository eventRepository,
                             UserService userService, GamificationService gamificationService) {
        this.enrollmentRepository = enrollmentRepository;
        this.eventRepository = eventRepository;
        this.userService = userService;
        this.gamificationService = gamificationService;
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public EnrollmentResponse enroll(EnrollmentRequest request) {
        AppUser user = userService.findUser(request.getUserId());
        if (user.getRole() != Role.STUDENT) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.FORBIDDEN,
                    "Solo uno studente può iscriversi a un evento.");
        }

        CampusEvent event = eventRepository.findByIdForUpdate(request.getEventId()).orElse(null);
        if (event == null) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND, "Evento non trovato.");
        }
        if (!event.isActive()) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.CONFLICT, "Evento non disponibile.");
        }
        Enrollment enrollment = enrollmentRepository.findByUserIdAndEventId(user.getId(), event.getId()).orElse(null);
        if (enrollment != null && enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.CONFLICT,
                    "Sei già iscritto a questo evento.");
        }
        // Il blocco serializza le iscrizioni e READ_COMMITTED vede quelle già confermate.
        if (enrollmentRepository.countByEventIdAndStatus(event.getId(), EnrollmentStatus.ACTIVE) >= event.getCapacity()) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.CONFLICT,
                    "Non ci sono più posti disponibili.");
        }
        if (enrollment == null) {
            enrollment = enrollmentRepository.save(new Enrollment(user, event));
            gamificationService.addPointsForEnrollment(user);
        } else {
            enrollment.reactivate();
        }
        return toResponse(enrollment);
    }

    @Transactional
    public EnrollmentResponse cancel(Long enrollmentId, Long userId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId).orElse(null);
        if (enrollment == null) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND, "Iscrizione non trovata.");
        }
        AppUser user = userService.findUser(userId);
        boolean isOwner = enrollment.getUser().getId().equals(userId);
        if (!isOwner && user.getRole() != Role.ADMIN) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.FORBIDDEN,
                    "Non puoi annullare l'iscrizione di un altro utente.");
        }
        if (enrollment.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.CONFLICT, "Iscrizione già annullata.");
        }
        enrollment.cancel();
        return toResponse(enrollment);
    }

    @Transactional(readOnly = true)
    public List<EnrollmentResponse> myEnrollments(Long userId) {
        userService.findUser(userId);
        List<EnrollmentResponse> result = new ArrayList<>();
        List<Enrollment> enrollments = enrollmentRepository.findByUserIdOrderByCreatedAtDesc(userId);
        for (Enrollment enrollment : enrollments) {
            result.add(toResponse(enrollment));
        }
        return result;
    }

    private EnrollmentResponse toResponse(Enrollment enrollment) {
        CampusEvent event = enrollment.getEvent();
        return new EnrollmentResponse(enrollment.getId(), event.getId(), event.getTitle(), event.getEventDate(), enrollment.getStatus().name());
    }
}
