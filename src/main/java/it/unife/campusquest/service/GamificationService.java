package it.unife.campusquest.service;

import it.unife.campusquest.dto.BadgeResponse;
import it.unife.campusquest.dto.LeaderboardItem;
import it.unife.campusquest.dto.ProfileResponse;
import it.unife.campusquest.entity.AppUser;
import it.unife.campusquest.entity.Badge;
import it.unife.campusquest.entity.UserBadge;
import it.unife.campusquest.repository.BadgeRepository;
import it.unife.campusquest.repository.UserBadgeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class GamificationService {
    private final BadgeRepository badgeRepository;
    private final UserBadgeRepository userBadgeRepository;
    private final UserService userService;

    public GamificationService(BadgeRepository badgeRepository, UserBadgeRepository userBadgeRepository, UserService userService) {
        this.badgeRepository = badgeRepository;
        this.userBadgeRepository = userBadgeRepository;
        this.userService = userService;
    }

    @Transactional
    public void addPointsForEnrollment(AppUser user) {
        user.addPoints(10);
        for (Badge badge : badgeRepository.findAll()) {
            boolean hasEnoughPoints = user.getPoints() >= badge.getRequiredPoints();
            boolean alreadyAssigned = userBadgeRepository.existsByUserIdAndBadgeId(user.getId(), badge.getId());
            if (hasEnoughPoints && !alreadyAssigned) {
                userBadgeRepository.save(new UserBadge(user, badge));
            }
        }
    }

    @Transactional(readOnly = true)
    public ProfileResponse profile(Long userId) {
        AppUser user = userService.findUser(userId);
        List<BadgeResponse> badges = new ArrayList<>();
        List<UserBadge> userBadges = userBadgeRepository.findByUserId(userId);

        for (UserBadge userBadge : userBadges) {
            Badge badge = userBadge.getBadge();
            badges.add(new BadgeResponse(badge.getCode(), badge.getName(), badge.getDescription()));
        }
        return new ProfileResponse(userService.toResponse(user), GamificationRules.levelFor(user.getPoints()), badges);
    }

    @Transactional(readOnly = true)
    public List<LeaderboardItem> leaderboard() {
        List<AppUser> users = userService.rankingUsers();
        List<LeaderboardItem> result = new ArrayList<>();
        int position = 1;

        for (AppUser user : users) {
            String level = GamificationRules.levelFor(user.getPoints());
            result.add(new LeaderboardItem(position, user.getName(), user.getPoints(), level));
            position++;
        }
        return result;
    }
}
