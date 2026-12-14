package it.unife.campusquest.controller;

import it.unife.campusquest.dto.UserResponse;
import it.unife.campusquest.entity.AppUser;
import it.unife.campusquest.entity.Role;
import it.unife.campusquest.repository.AppUserRepository;
import it.unife.campusquest.service.AdminAccessService;
import it.unife.campusquest.service.SessionAccess;
import it.unife.campusquest.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@RestController
@RequestMapping("/api/session")
public class UserController {
    private final AppUserRepository users;
    private final UserService userService;
    private final AdminAccessService adminAccess;
    private final SessionAccess sessions;

    public UserController(AppUserRepository users, UserService userService,
                          AdminAccessService adminAccess, SessionAccess sessions) {
        this.users = users;
        this.userService = userService;
        this.adminAccess = adminAccess;
        this.sessions = sessions;
    }

    @GetMapping
    public ResponseEntity<UserResponse> current(HttpServletRequest request) {
        AppUser user = sessions.current(request);
        return user == null ? ResponseEntity.noContent().build() : ResponseEntity.ok(userService.toResponse(user));
    }

    @PostMapping("/students")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody StudentAccess input, HttpServletRequest request) {
        AppUser user;
        try {
            user = users.saveAndFlush(new AppUser(input.fullName(), UUID.randomUUID() + "@campusquest.invalid",
                    input.matricola().trim()));
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Questa matricola è già registrata.");
        }
        return start(request, user);
    }

    @PostMapping("/students/login")
    public UserResponse login(@Valid @RequestBody StudentAccess input, HttpServletRequest request) {
        AppUser user = users.findByMatricola(input.matricola().trim()).orElse(null);
        if (user == null || user.getRole() != Role.STUDENT || !user.getName().equalsIgnoreCase(input.fullName())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nome, cognome o matricola non corrispondono.");
        }
        return start(request, user);
    }

    @PostMapping("/admin")
    public UserResponse loginAdmin(@Valid @RequestBody AdminKey input, HttpServletRequest request) {
        adminAccess.requireKey(input.key());
        AppUser admin = users.findFirstByRoleOrderByIdAsc(Role.ADMIN)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Amministratore non configurato."));
        return start(request, admin);
    }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout(HttpServletRequest request) {
        sessions.end(request);
    }

    private UserResponse start(HttpServletRequest request, AppUser user) {
        sessions.start(request, user);
        return userService.toResponse(user);
    }

    public record StudentAccess(
            @NotBlank @Size(max = 39) String nome,
            @NotBlank @Size(max = 40) String cognome,
            @NotBlank @Pattern(regexp = "\\s*[0-9]{1,20}\\s*") String matricola) {
        private String fullName() {
            return nome.trim() + " " + cognome.trim();
        }
    }

    public record AdminKey(@NotBlank @Size(max = 256) String key) {}
}
