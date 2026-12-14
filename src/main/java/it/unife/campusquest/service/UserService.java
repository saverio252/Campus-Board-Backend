package it.unife.campusquest.service;

import it.unife.campusquest.dto.UserResponse;
import it.unife.campusquest.entity.AppUser;
import it.unife.campusquest.entity.Role;
import it.unife.campusquest.repository.AppUserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class UserService {
    private final AppUserRepository userRepository;

    public UserService(AppUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public AppUser findUser(Long id) {
        AppUser user = userRepository.findById(id).orElse(null);
        if (user == null) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND, "Utente non trovato.");
        }
        return user;
    }

    public void requireAdmin(Long id) {
        AppUser user = findUser(id);
        if (user.getRole() != Role.ADMIN) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.FORBIDDEN,
                    "Operazione consentita soltanto agli amministratori.");
        }
    }

    public List<AppUser> rankingUsers() {
        List<AppUser> students = new ArrayList<>();
        for (AppUser user : userRepository.findAll()) {
            if (user.getRole() == Role.STUDENT) {
                students.add(user);
            }
        }
        students.sort(Comparator.comparingInt(AppUser::getPoints).reversed());
        return students;
    }

    public UserResponse toResponse(AppUser user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole().name(), user.getPoints());
    }
}
