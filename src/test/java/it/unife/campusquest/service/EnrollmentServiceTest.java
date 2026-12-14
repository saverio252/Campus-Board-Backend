package it.unife.campusquest.service;

import it.unife.campusquest.dto.EnrollmentRequest;
import it.unife.campusquest.entity.*;
import it.unife.campusquest.repository.CampusEventRepository;
import it.unife.campusquest.repository.EnrollmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EnrollmentServiceTest {
    private EnrollmentRepository enrollments;
    private CampusEventRepository events;
    private UserService users;
    private GamificationService points;
    private EnrollmentService service;
    private AppUser student;
    private CampusEvent event;

    @BeforeEach
    void setup() throws Exception {
        enrollments = mock(EnrollmentRepository.class);
        events = mock(CampusEventRepository.class);
        users = mock(UserService.class);
        points = mock(GamificationService.class);
        service = new EnrollmentService(enrollments, events, users, points);
        student = new AppUser("Anna", "anna@example.org", Role.STUDENT);
        event = new CampusEvent("Lezione", "Descrizione", "Tecnologia", "Ferrara",
                LocalDateTime.now().plusDays(1), 2);
        setId(student, 1L);
        setId(event, 2L);
        when(users.findUser(1L)).thenReturn(student);
        when(events.findByIdForUpdate(2L)).thenReturn(Optional.of(event));
    }

    @Test
    void primaIscrizioneAssegnaPunti() {
        when(enrollments.findByUserIdAndEventId(1L, 2L)).thenReturn(Optional.empty());
        when(enrollments.save(any(Enrollment.class))).thenAnswer(invocation -> {
            Enrollment enrollment = invocation.getArgument(0);
            try { setId(enrollment, 3L); } catch (Exception e) { throw new RuntimeException(e); }
            return enrollment;
        });
        service.enroll(request());
        verify(points).addPointsForEnrollment(student);
        verify(events).findByIdForUpdate(2L);
    }

    @Test
    void riattivazioneNonAssegnaNuoviPunti() throws Exception {
        Enrollment previous = new Enrollment(student, event);
        setId(previous, 3L);
        previous.cancel();
        when(enrollments.findByUserIdAndEventId(1L, 2L)).thenReturn(Optional.of(previous));
        service.enroll(request());
        assertEquals(EnrollmentStatus.ACTIVE, previous.getStatus());
        verify(points, never()).addPointsForEnrollment(any());
    }

    @Test
    void eventoPienoRifiutaIscrizione() {
        when(enrollments.findByUserIdAndEventId(1L, 2L)).thenReturn(Optional.empty());
        when(enrollments.countByEventIdAndStatus(2L, EnrollmentStatus.ACTIVE)).thenReturn(2L);
        assertThrows(ResponseStatusException.class, () -> service.enroll(request()));
        verify(points, never()).addPointsForEnrollment(any());
    }

    private EnrollmentRequest request() {
        EnrollmentRequest request = new EnrollmentRequest();
        request.setUserId(1L);
        request.setEventId(2L);
        return request;
    }

    private void setId(Object obj, Long id) throws Exception {
        Field field = obj.getClass().getDeclaredField("id");
        field.setAccessible(true);
        field.set(obj, id);
    }
}
