import java.io.*;
import java.util.*;

public class QuizSpiel {

    // GLOBALE VARIABLEN
    public static String FRAGEN_DATEI = "data/fragen.txt";
    public static Scanner scanner = new Scanner(System.in);

    // 1. AMINE: HAUPTMENÜ & STEUERUNG
    public static void main(String[] args) {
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
                spieleQuiz();
            } else if (eingabe == 2) {
                HighScore.showHighscores();
            } else if (eingabe == 3) {
                System.out.println("Auf Wiedersehen!");
                laeuft = false;
            } else {
                System.out.println("Falsche Eingabe! Bitte 1, 2 oder 3 wählen.");
            }
        }
    }



    // 2. PRAXEDE: SPIELLOGIK & FACHAUSWAHL

    public static void spieleQuiz() {
        // Mahmouds Methode aufrufen
        String[] alleFragen = ladeFragen().toArray(new String[0]);
         // pruefen ob Fragen vorhanden sind
        if (alleFragen.length == 0) {
            System.out.println("Fehler: Keine Fragen gefunden.");
            return;
        }
        
        // Fächer festlegen
        String[] faecher = {"Allgemeinwissen", "Mathematik", "Informatik"};
        

        // User Story 1: Fach auswaelen
        System.out.println("\n--- FACH AUSWÄHLEN ---");
        for (int i = 0; i < faecher.length; i++) {
            System.out.println((i + 1) + ") " + faecher[i]);
        }

        System.out.print("Wähle eine Nummer: ");
        String fachWahl = scanner.nextLine();


        String gewaehltesFach;

        if (fachWahl.equals("1")) {
           gewaehltesFach = faecher[0];
        } else if (fachWahl.equals("2")) {
           gewaehltesFach = faecher[1];
        } else if (fachWahl.equals("3")) {
           gewaehltesFach = faecher[2];
        } else {
           System.out.println("Ungültige Eingabe!");
          return;
        }

        System.out.println("Gewähltes Fach: " + gewaehltesFach);


        // Fragen für das gewählte Fach filtern
        String[] gefilterteFragen = new String[10];
        int anzahl = 0;

        for (int i = 0; i < alleFragen.length; i++) {

           String zeile = alleFragen[i];
           String[] teile = zeile.split(";");

           if (teile[0].equals(gewaehltesFach) && anzahl < gefilterteFragen.length) {
              gefilterteFragen[anzahl] = zeile;
              anzahl++;
            }
        }
        // Prüfen, ob Fragen zum gewählten Fach vorhanden sind
        if (anzahl == 0) {
           System.out.println("Keine Fragen für dieses Fach gefunden.");
           return;
        }

        // Namen abfragen
        System.out.print("\nDein Name: ");
        String name = scanner.nextLine();
        if (name.equals("")) {
            name = "Anonym";
        }

        int punkte = 0;

        System.out.println("\nViel Erfolg, " + name + "!");

        // Fragen stellen
        
        for (int i = 0; i < anzahl; i++) {
          String zeile = gefilterteFragen[i];
          String[] teile = zeile.split(";");

            // teile[0] = Fach, teile[1] = Frage, teile[2-5] = Antworten, teile[6] = Richtige
            String frage = teile[1];
            String antwort1 = teile[2];
            String antwort2 = teile[3];
            String antwort3 = teile[4];
            String antwort4 = teile[5];

            System.out.println("\nFrage " + (i + 1) + ": " + frage);
            System.out.println("1) " + antwort1);
            System.out.println("2) " + antwort2);
            System.out.println("3) " + antwort3);
            System.out.println("4) " + antwort4);
            System.out.print("Deine Antwort (1-4): ");

            String antwort = scanner.nextLine();

            if (checkAnswer(antwort, teile[6])) {
               System.out.println("Richtig!");
               punkte++;
            } else {
              System.out.println("Falsch! Richtig wäre: " + teile[6]);
        
            }
        }
        // Endergebnis anzeigen
        showResult(name, gewaehltesFach, punkte, anzahl);

        // Highscore speichern
        // Mahmouds Methode aufrufens
        Score myScore = new Score(name, punkte);
        HighScore.saveHighscore(myScore);
    }

    // Melina - User Story 3, 4 Erweiterung
    private static boolean checkAnswer(String userAnswer, String correctAnswer) {
        return userAnswer.equals(correctAnswer);
    }

    private static void showResult(String username, String subject, int points, int totalQuestions) {
        System.out.println("\n=== ERGEBNIS ===");
        System.out.println("Spieler: " + username);
        System.out.println("Fach: " + subject);
        System.out.println("Punkte: " + points + " von " + totalQuestions);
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
}