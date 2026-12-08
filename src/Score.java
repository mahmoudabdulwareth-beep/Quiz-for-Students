public class Score {
    private final String username;
    private final int userpoints;

    public Score(String username, int points) {
        this.username = username;
        this.userpoints = points;
    }

    public String getUsername() {
        return this.username;
    }

    public int getUserPoints() {
        return this.userpoints;
    }
}