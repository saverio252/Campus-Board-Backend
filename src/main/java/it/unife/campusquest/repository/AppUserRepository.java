package it.unife.campusquest.repository;

import it.unife.campusquest.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import it.unife.campusquest.entity.Role;
import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByMatricola(String matricola);
    Optional<AppUser> findFirstByRoleOrderByIdAsc(Role role);
}
