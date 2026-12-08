import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * Highscores einlesen und die besten Spieler anzeigen
 * Melina's Teil
 */
public class HighScore {
    private static final String HIGHSCORE_DATEI = "data/highscore.txt";
    private static final int MAX_HIGHSCORES = 5;

    // Highscores aus der Datei lesen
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
                //  Ist die Zeile nicht leer?
                if (!myLine.isEmpty()) {
                    // Benutzername und Punkte voneinander trennen
                    String[] parts = myLine.split(";");
                    String username = parts[0];

                    int points = Integer.parseInt(parts[1]);
                    Score myScore = new Score(username, points);
                    
                    highscores.add(myScore);
                }
                // Nächste Zeile lesen
                myLine = myBufferReaderFile.readLine();
            }
            myBufferReaderFile.close();
        } catch (IOException e) {
            // Fehlermeldung anzeigen, wenn die Datei nicht gelesen werden kann
            System.out.println("Fehler beim Lesen der Datei.");
        }

        return highscores;
    }

    // Spieler mit der höchsten Punktzahl finden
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
            // Hat der aktuelle Spieler mehr Punkte?
            if(currentScore.getUserPoints() > maxScore.getUserPoints()) {
                maxScore = currentScore;
            }
            i++;
        }
        return maxScore;
    }

    // Die fünf besten Spieler anzeigen
    public static void showHighscores() {
        List<Score> highscores = readHighscores();
        System.out.println("\n--- TOP 5 HIGHSCORES ---");

        int i = 0;
        // Solange weniger als fünf Spieler angezeigt wurden und die Liste nicht leer ist
        while (i < MAX_HIGHSCORES && !highscores.isEmpty()) {
            Score maxScore = findMaxScore(highscores);

            System.out.println((i + 1) + ". " + maxScore.getUsername() + " - " + maxScore.getUserPoints() + " Punkte");
            // Besten Spieler aus der Liste entfernen, damit er nicht erneut angezeigt wird
            highscores.remove(maxScore);
            i++;
        }
    }

    public static void saveHighscore(Score score) {
        try {
            // Datei öffnen, ohne den bisherigen Inhalt zu überschreiben
            FileWriter myFile = new FileWriter(HIGHSCORE_DATEI, true);
            BufferedWriter myBufferWriterFile = new BufferedWriter(myFile);

            // Benutzername und Punkte in die Datei schreiben
            myBufferWriterFile.write(score.getUsername() + ";" + score.getUserPoints());
            myBufferWriterFile.newLine();
            myBufferWriterFile.close();

            System.out.println("Highscore gespeichert!");

        } catch (IOException e) {
            System.out.println("Fehler beim Speichern der Datei.");
        }
    }
}
