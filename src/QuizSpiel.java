import java.io.*;
import java.util.*;

public class Quizspiel {

    // GLOBALE VARIABLEN
    static String FRAGEN_DATEI = "data/fragen.txt";
    static String HIGHSCORE_DATEI = "data/highscore.txt";
    static Scanner scanner = new Scanner(System.in);

    // 1. AMINE: Hauptmenü ist jetzt in der Klasse Hauptmenue
    public static void main(String[] args) {
        Hauptmenue.starten();
    }

    // =========================================================
    // 3. MAHMOUD: DATEIEN LESEN UND SCHREIBEN
    // =========================================================
    public static List<String> ladeFragen() {
        List<String> fragen = new ArrayList<>();
        try {
            FileReader fr = new FileReader(FRAGEN_DATEI);
            BufferedReader br = new BufferedReader(fr);

            String zeile = br.readLine();
            while (zeile != null) {
                if (zeile.length() > 0 && !zeile.startsWith("#")) {
                    fragen.add(zeile);
                }
                zeile = br.readLine();
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Fehler beim Lesen der Datei: " + e.getMessage());
        }
        return fragen;
    }

    public static void speichereHighscore(String name, int punkte) {
        try {
            // "true" bedeutet: Daten hinten anhängen, nicht überschreiben
            FileWriter fw = new FileWriter(HIGHSCORE_DATEI, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(name + ";" + punkte);
            bw.newLine();
            bw.close();

            System.out.println("Highscore gespeichert!");
        } catch (Exception e) {
            System.out.println("Fehler beim Speichern: " + e.getMessage());
        }
    }
}