/**
 * Die Klasse Score speichert den Benutzernamen
 * und die erreichte Punktzahl eines Spielers.
 *
 * @author Melina
 */
public class Score {
    /** Name des Spielers. */
    private final String username;

    /** Erreichte Punktzahl des Spielers. */
    private final int points;

    /**
     * Erstellt ein neues Score-Objekt mit Benutzername und Punktzahl.
     *
     * @param username Name des Spielers
     * @param points erreichte Punktzahl
     */
    public Score(String username, int points) {
        this.username = username;
        this.points = points;
    }

    /**
     * Gibt den Benutzernamen zurück.
     *
     * @return Name des Spielers
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Gibt die erreichte Punktzahl zurück.
     *
     * @return Punktzahl des Spielers
     */
    public int getUserPoints() {
        return this.points;
    }
}
