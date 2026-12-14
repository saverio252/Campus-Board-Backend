package it.unife.campusquest.service;

import it.unife.campusquest.entity.AppUser;
import it.unife.campusquest.entity.Role;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SessionAccess {
    private static final String USER_ID = "userId";
    private final UserService users;

    public SessionAccess(UserService users) {
        this.users = users;
    }

    public void start(HttpServletRequest request, AppUser user) {
        end(request);
        request.getSession().setAttribute(USER_ID, user.getId());
    }

    public void end(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
    }

    public AppUser current(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session != null && session.getAttribute(USER_ID) instanceof Long id
                ? users.findUser(id) : null;
    }

    public Long require(HttpServletRequest request, Role role) {
        AppUser user = current(request);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Accedi per continuare.");
        }
        if (user.getRole() != role) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Operazione non consentita per questo utente.");
        }
        return user.getId();
    }
}
