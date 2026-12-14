package it.unife.campusquest.dto;

import java.util.List;

public class ProfileResponse {
    private final UserResponse user;
    private final String level;
    private final List<BadgeResponse> badges;

    public ProfileResponse(UserResponse user, String level, List<BadgeResponse> badges) {
        this.user = user;
        this.level = level;
        this.badges = badges;
    }

    public UserResponse getUser() { return user; }
    public String getLevel() { return level; }
    public List<BadgeResponse> getBadges() { return badges; }
}
