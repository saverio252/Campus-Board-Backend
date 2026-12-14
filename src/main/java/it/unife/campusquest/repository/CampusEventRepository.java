package it.unife.campusquest.repository;

import it.unife.campusquest.entity.CampusEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CampusEventRepository extends JpaRepository<CampusEvent, Long> {
    List<CampusEvent> findByActiveTrueOrderByEventDateAsc();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select e from CampusEvent e where e.id = :id")
    Optional<CampusEvent> findByIdForUpdate(@Param("id") Long id);
}
