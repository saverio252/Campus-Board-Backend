package it.unife.campusquest.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "enrollments", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "event_id"}))
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private CampusEvent event;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EnrollmentStatus status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    protected Enrollment() {
    }

    public Enrollment(AppUser user, CampusEvent event) {
        this.user = user;
        this.event = event;
        this.status = EnrollmentStatus.ACTIVE;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public AppUser getUser() { return user; }
    public CampusEvent getEvent() { return event; }
    public EnrollmentStatus getStatus() { return status; }
    public void reactivate() { status = EnrollmentStatus.ACTIVE; }
    public void cancel() { status = EnrollmentStatus.CANCELLED; }
}
