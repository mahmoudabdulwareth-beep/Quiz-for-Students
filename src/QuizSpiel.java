import java.io.*;
import java.util.*;

/**
 * Die Klasse QuizSpiel startet das Programm
 * und liest die Quizfragen aus einer Textdatei.
 */
public class QuizSpiel {

    /** Pfad zur Datei mit den Quizfragen. */
    static String FRAGEN_DATEI = "data/fragen.txt";

    /** Gemeinsamer Scanner für Benutzereingaben. */
    static Scanner scanner = new Scanner(System.in);

    /**
     * Startet das Programm und ruft das Hauptmenü auf.
     *
     * @param args args wird nicht verwendet
     */
    public static void main(String[] args) {
        Hauptmenue.starten();
    }

    /**
     * Liest die Quizfragen aus der Textdatei ein.
     * Leere Zeilen und Kommentarzeilen werden ignoriert.
     *
     * @return Liste mit allen eingelesenen Fragen
     */
    public static List<String> ladeFragen() {
        // Liste zum Speichern der eingelesenen Fragen
        List<String> fragen = new ArrayList<>();
        try {
            // Datei zum Lesen öffnen
            FileReader fr = new FileReader(FRAGEN_DATEI);
            BufferedReader br = new BufferedReader(fr);

            // Erste Zeile einlesen
            String zeile = br.readLine();

            // Datei bis zum Ende zeilenweise lesen
            while (zeile != null) {

                // Leere Zeilen und Kommentare ignorieren
                if (zeile.length() > 0 && !zeile.startsWith("#")) {
                    fragen.add(zeile);
                }

                // Nächste Zeile einlesen
                zeile = br.readLine();
            }

            // Datei schließen
            br.close();
        } catch (Exception e) {
            System.out.println("Fehler beim Lesen der Datei: " + e.getMessage());
        }
        return fragen;
    }
}