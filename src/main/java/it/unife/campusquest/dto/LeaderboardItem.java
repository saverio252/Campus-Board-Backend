package it.unife.campusquest.dto;

public class LeaderboardItem {
    private final int position;
    private final String name;
    private final int points;
    private final String level;

    public LeaderboardItem(int position, String name, int points, String level) {
        this.position = position;
        this.name = name;
        this.points = points;
        this.level = level;
    }

    public int getPosition() { return position; }
    public String getName() { return name; }
    public int getPoints() { return points; }
    public String getLevel() { return level; }
}
