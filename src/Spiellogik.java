

/**
 * Verwaltet die Spiellogik und die Fachauswahl des Lernquiz.
 * Diese Klasse ermöglicht dem Benutzer, ein Fach auszuwählen,
 * Quizfragen zu beantworten und Punkte zu sammeln.
 */
public class Spiellogik {

    /**
     * Steuert den gesamten Ablauf des Quiz.
     * Lädt alle Fragen aus einer Textdatei und ermöglicht
     * dem Benutzer die Auswahl eines Fachs.
     * Die passenden Fragen werden gefiltert und angezeigt.
     * Anschließend werden die Antworten überprüft,
     * die Punkte berechnet und das Ergebnis gespeichert.
     */
    public static void spieleQuiz() {

        // Alle Fragen laden und in einem String-Array speichern
        String[] alleFragen = QuizSpiel.ladeFragen().toArray(new String[0]);

        // Prüfen, ob Fragen vorhanden sind
        if (alleFragen.length == 0) {
            System.out.println("Fehler: Keine Fragen gefunden.");
            return;
        }

        // Verfügbare Fächer festlegen
        String[] faecher = {"Allgemeinwissen", "Mathematik", "Informatik"};

        // User Story 1: Fachauswahl
        System.out.println("\n--- FACH AUSWÄHLEN ---");

        for (int i = 0; i < faecher.length; i++) {
            System.out.println((i + 1) + ") " + faecher[i]);
        }

        System.out.print("Wähle eine Nummer: ");
        String fachWahl = QuizSpiel.scanner.nextLine();

        String gewaehltesFach;

        // Fach entsprechend der Benutzereingabe auswählen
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

        // Array für maximal zehn passende Fragen erstellen
        String[] gefilterteFragen = new String[10];
        int anzahl = 0;

        // Fragen nach dem ausgewählten Fach filtern
        for (int i = 0; i < alleFragen.length; i++) {

            String zeile = alleFragen[i];
            String[] teile = zeile.split(";");

            // Fachzugehörigkeit und verfügbaren Speicherplatz prüfen
            if (teile[0].equals(gewaehltesFach) && anzahl < gefilterteFragen.length) {

                gefilterteFragen[anzahl] = zeile;
                anzahl++;
            }
        }

        // Prüfen, ob passende Fragen gefunden wurden
        if (anzahl == 0) {
            System.out.println("Keine Fragen für dieses Fach gefunden.");
            return;
        }

        // Namen des Benutzers abfragen
        System.out.print("\nDein Name: ");
        String name = QuizSpiel.scanner.nextLine();

        if (name.equals("")) {
            name = "Anonym";
        }

        // Punktzahl initialisieren
        int punkte = 0;

        System.out.println("\nViel Erfolg, " + name + "!");

        // User Story 2: Quizfragen beantworten
        for (int i = 0; i < anzahl; i++) {

            String zeile = gefilterteFragen[i];
            String[] teile = zeile.split(";");

            // teile[0]: Fach
            // teile[1]: Frage
            // teile[2] bis teile[5]: Antwortmöglichkeiten
            // teile[6]: Nummer der richtigen Antwort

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
            String antwort = QuizSpiel.scanner.nextLine();

            // User Story 3: Antwort überprüfen und Rückmeldung geben
            if (checkAnswer(antwort, teile[6])) {

                System.out.println("Richtig!");
                punkte++;

            } else {

                System.out.println("Falsch! Richtig wäre: " + teile[6]);
            }
        }

        // User Story 4: Endergebnis anzeigen
        showResult(name, gewaehltesFach, punkte, anzahl);

        // Score-Objekt erstellen und Highscore speichern
        Score myScore = new Score(name, punkte);
        HighScore.saveHighscore(myScore);
    }


    // Melina - User Story 3 und 4 Erweiterung

    /**
     * Überprüft, ob die Antwort des Benutzers
     * mit der richtigen Antwort übereinstimmt.
     *
     * @param userAnswer die eingegebene Antwort des Benutzers
     * @param correctAnswer die Nummer der richtigen Antwort
     * @return true, wenn die Antworten übereinstimmen,
     *         ansonsten false
     */
    private static boolean checkAnswer(String userAnswer, String correctAnswer) {

        return userAnswer.equals(correctAnswer);
    }


    /**
     * Zeigt das Endergebnis des Quiz an.
     *
     * @param username der Name des Spielers
     * @param subject das ausgewählte Fach
     * @param points die erreichte Punktzahl
     * @param totalQuestions die Anzahl der gestellten Fragen
     */
    private static void showResult(String username, String subject, int points, int totalQuestions) {

        System.out.println("\n=== ERGEBNIS ===");
        System.out.println("Spieler: " + username);
        System.out.println("Fach: " + subject);
        System.out.println("Punkte: " + points + " von " + totalQuestions);
    }
}
