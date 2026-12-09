import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Die Klasse HighScore verwaltet die Highscores.
 * Sie liest und speichert die Ergebnisse in einer Textdatei
 * und zeigt die fünf besten Ergebnisse an.
 *
 * @author Melina, Mahmoud
 */
public class HighScore {
    /** Pfad zur Datei mit den Highscores. */
    private static final String HIGHSCORE_DATEI = "data/highscore.txt";
    
    /** Maximale Anzahl der angezeigten Highscores. */
    private static final int MAX_HIGHSCORES = 5;

    /**
     * Liest die gespeicherten Highscores aus der Textdatei ein.
     * Leere Zeilen werden ignoriert.
     *
     * @return Liste mit allen eingelesenen Score-Objekten
     */
    private static List<Score> readHighscores() {
        // Leere Liste für die Score-Objekte erstellen
        List<Score> highscores = new ArrayList<>();

        try {
            // Datei öffnen - Lese mein Datei & lese Zeile für Zeile
            FileReader myFile = new FileReader(HIGHSCORE_DATEI);
            BufferedReader myBufferReaderFile = new BufferedReader(myFile);

            // Erste Zeile lesen
            String myLine = myBufferReaderFile.readLine();

            // Solange es noch eine Zeile gibt
            while (myLine != null) {
                // Leere Zeilen ignorieren
                if (!myLine.isEmpty()) {
                    // Benutzername und Punkte voneinander trennen
                    String[] parts = myLine.split(";");
                    String username = parts[0];

                    // Punktzahl von String in int umwandeln
                    int points = Integer.parseInt(parts[1]);

                    // Neues Score-Objekt erstellen
                    Score myScore = new Score(username, points);
                    
                    // Score-Objekt zur Liste hinzufügen
                    highscores.add(myScore);
                }
                // Nächste Zeile lesen
                myLine = myBufferReaderFile.readLine();
            }
            // Datei schließen
            myBufferReaderFile.close();
        } catch (IOException e) {
            // Fehlermeldung anzeigen, wenn die Datei nicht gelesen werden kann
            System.out.println("Fehler beim Lesen der Datei.");
        }

        return highscores;
    }

    /**
     * Sucht das Score-Objekt mit der höchsten Punktzahl.
     *
     * @param highscores Liste mit den Score-Objekten
     * @return Score-Objekt mit der höchsten Punktzahl
     *         oder null, wenn die Liste leer ist
     */
    private static Score findMaxScore(List<Score> highscores) {
        // Wenn die Liste leer ist, gibt es keinen besten Spieler
        if (highscores.isEmpty()) {
            return null;
        }

        // Das erste Objekt als bisherigen Maximalwert speichern
        Score maxScore = highscores.get(0);

        // Beim zweiten Objekt anfangen, damit das erste Objekt nicht mit sich selbst verglichen wird
        int i = 1;

        // Die restlichen Objekte der Liste durchlaufen
        while(i < highscores.size()) {
            // Referenz auf das aktuelle Objekt holen
            Score currentScore = highscores.get(i);

            // Prüfen, ob der aktuelle Spieler mehr Punkte hat
            if(currentScore.getUserPoints() > maxScore.getUserPoints()) {
                maxScore = currentScore;
            }
            i++;
        }
        return maxScore;
    }

    /**
     * Zeigt bis zu fünf der besten Highscores an.
     * Die Ergebnisse werden nach Punktzahl absteigend angezeigt.
     */
    public static void showHighscores() {
        // Gespeicherte Highscores einlesen
        List<Score> highscores = readHighscores();
        System.out.println("\n--- TOP 5 HIGHSCORES ---");

        int i = 0;

        // Solange weniger als fünf Ergebnisse angezeigt wurden
        // und die Liste nicht leer ist
        while (i < MAX_HIGHSCORES && !highscores.isEmpty()) {
            // Score-Objekt mit der höchsten Punktzahl finden
            Score maxScore = findMaxScore(highscores);

            // Platzierung, Benutzername und Punktzahl anzeigen
            System.out.println((i + 1) + ". " + maxScore.getUsername() + " - " + maxScore.getUserPoints() + " Punkte");
            
            // Besten Spieler aus der Liste entfernen, damit er nicht erneut angezeigt wird
            // Die Textdatei wird dabei nicht verändert
            highscores.remove(maxScore);
            i++;
        }
    }

    /**
     * Speichert einen neuen Highscore in der Textdatei.
     * Die bisherigen Ergebnisse bleiben erhalten.
     *
     * @param score Score-Objekt mit Benutzername und Punktzahl
     */
    public static void saveHighscore(Score score) {
        try {
            // Datei öffnen, ohne den bisherigen Inhalt zu überschreiben
            FileWriter myFile = new FileWriter(HIGHSCORE_DATEI, true);
            BufferedWriter myBufferWriterFile = new BufferedWriter(myFile);

            // Benutzername und Punkte in die Datei schreiben
            myBufferWriterFile.write(score.getUsername() + ";" + score.getUserPoints());
            
            // Zeilenumbruch für den nächsten Eintrag
            myBufferWriterFile.newLine();

            // Datei schließen
            myBufferWriterFile.close();

            System.out.println("Highscore gespeichert!");

        } catch (IOException e) {
            // Fehlermeldung anzeigen, wenn das Speichern fehlschlägt
            System.out.println("Fehler beim Speichern der Datei.");
        }
    }
}
