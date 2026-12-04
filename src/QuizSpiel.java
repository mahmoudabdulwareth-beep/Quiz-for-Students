import java.io.*;
import java.util.*;

public class QuizSpiel {

    // GLOBALE VARIABLEN
    static String FRAGEN_DATEI = "data/fragen.txt";
    static String HIGHSCORE_DATEI = "data/highscore.txt";
    static Scanner scanner = new Scanner(System.in);

    // 1. AMINE: Hauptmenü ist jetzt in der Klasse Hauptmenue
    public static void main(String[] args) {
<<<<<<< HEAD
        System.out.println("=== LERNQUIZ ZUR PRUEFUNGSVORBEREITUNG ===");

        boolean laeuft = true;
        while (laeuft) {
            System.out.println("\n--- HAUPTMENÜ ---");
            System.out.println("1) Neues Quiz starten");
            System.out.println("2) Highscores anzeigen");
            System.out.println("3) Beenden");
            System.out.print("Deine Auswahl: ");

            int eingabe;
            if (scanner.hasNextInt()) {
                eingabe = scanner.nextInt();
            } else {
                eingabe = 0;
            }
            scanner.nextLine();

            if (eingabe == 1) {
                Spiellogik.spieleQuiz();
            } else if (eingabe == 2) {
                zeigeHighscores();
            } else if (eingabe == 3) {
                System.out.println("Auf Wiedersehen!");
                laeuft = false;
            } else {
                System.out.println("Falsche Eingabe! Bitte 1, 2 oder 3 wählen.");
            }
        }
=======
        Hauptmenue.starten();
>>>>>>> 70bb53b9b28aca66614d71b0dc969e6e036ecdfa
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

    // =========================================================
    // 4. MELINA: HIGHSCORES ANZEIGEN UND SORTIEREN
    // =========================================================
    public static void zeigeHighscores() {
        List<String> zeilen = new ArrayList<>();

        try {
            FileReader fr = new FileReader(HIGHSCORE_DATEI);
            BufferedReader br = new BufferedReader(fr);

            String zeile = br.readLine();
            while (zeile != null) {
                if (zeile.length() > 0) {
                    zeilen.add(zeile);
                }
                zeile = br.readLine();
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Noch keine Highscores vorhanden.");
            return;
        }

        // Ganz einfache Sortierung (Bubble Sort) - ohne komplizierte Technik!
        for (int i = 0; i < zeilen.size(); i++) {
            for (int j = 0; j < zeilen.size() - 1 - i; j++) {
                // Punkte auslesen
                int punkte1 = Integer.parseInt(zeilen.get(j).split(";")[1]);
                int punkte2 = Integer.parseInt(zeilen.get(j + 1).split(";")[1]);

                // Wenn der nächste mehr Punkte hat, tauschen wir
                if (punkte1 < punkte2) {
                    String temp = zeilen.get(j);
                    zeilen.set(j, zeilen.get(j + 1));
                    zeilen.set(j + 1, temp);
                }
            }
        }

        System.out.println("\n--- TOP 5 HIGHSCORES ---");
        for (int i = 0; i < zeilen.size(); i++) {
            if (i == 5) break; // Nur die besten 5 zeigen

            String[] teile = zeilen.get(i).split(";");
            System.out.println((i + 1) + ". " + teile[0] + " - " + teile[1] + " Punkte");
        }
    }
}