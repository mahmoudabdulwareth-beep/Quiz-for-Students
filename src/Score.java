/**
 * 
 * Score Klasse für die Highscore
 * Melina's Teil
 */
public class Score {
    private final String username;
    private final int points;

    public Score(String username, int points) {
        this.username = username;
        this.points = points;
    }

    public String getUsername() {
        return this.username;
    }

    public int getUserPoints() {
        return this.points;
    }
}
