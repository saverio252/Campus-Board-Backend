package it.unife.campusquest.repository;

import it.unife.campusquest.entity.Enrollment;
import it.unife.campusquest.entity.EnrollmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    long countByEventIdAndStatus(Long eventId, EnrollmentStatus status);
    Optional<Enrollment> findByUserIdAndEventId(Long userId, Long eventId);
    List<Enrollment> findByUserIdOrderByCreatedAtDesc(Long userId);
}
