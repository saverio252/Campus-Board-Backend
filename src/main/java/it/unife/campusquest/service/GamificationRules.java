package it.unife.campusquest.service;

public final class GamificationRules {
    private GamificationRules() {
    }

    public static String levelFor(int points) {
        if (points >= 60) {
            return "Campus Hero";
        }
        if (points >= 30) {
            return "Explorer";
        }
        return "Starter";
    }
}
