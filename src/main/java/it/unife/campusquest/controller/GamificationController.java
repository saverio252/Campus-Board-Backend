package it.unife.campusquest.controller;

import it.unife.campusquest.dto.LeaderboardItem;
import it.unife.campusquest.dto.ProfileResponse;
import it.unife.campusquest.service.GamificationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import it.unife.campusquest.entity.Role;
import it.unife.campusquest.service.SessionAccess;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/gamification")
public class GamificationController {
    private final GamificationService gamificationService;

    private final SessionAccess sessions;

    public GamificationController(GamificationService gamificationService, SessionAccess sessions) {
        this.gamificationService = gamificationService;
        this.sessions = sessions;
    }

    @GetMapping("/profile")
    public ProfileResponse profile(HttpServletRequest request) {
        return gamificationService.profile(sessions.require(request, Role.STUDENT));
    }

    @GetMapping("/leaderboard")
    public List<LeaderboardItem> leaderboard(HttpServletRequest request) {
        sessions.require(request, Role.STUDENT);
        return gamificationService.leaderboard();
    }
}
