/**
 * Die Klasse Hauptmenue zeigt das Hauptmenü an
 * und verarbeitet die Auswahl des Spielers.
 *
 * @author Amine
 */
public class Hauptmenue {

    /**
     * Zeigt das Hauptmenü an und steuert den Programmablauf.
     * Das Menü wird wiederholt, bis der Spieler das Programm beendet.
     */
    public static void starten() {
        System.out.println("=== LERNQUIZ ZUR PRUEFUNGSVORBEREITUNG ===");

        // Variable zur Steuerung der Hauptmenüschleife
        boolean laeuft = true;

        // Hauptmenü anzeigen, solange das Programm läuft
        while (laeuft) {
            System.out.println("\n--- HAUPTMENÜ ---");
            System.out.println("1) Neues Quiz starten");
            System.out.println("2) Highscores anzeigen");
            System.out.println("3) Beenden");
            System.out.print("Deine Auswahl: ");

            // Prüfen, ob die Eingabe eine ganze Zahl ist
            int eingabe;
            if (QuizSpiel.scanner.hasNextInt()) {
                eingabe = QuizSpiel.scanner.nextInt();
            } else {
                // Bei einer ungültigen Eingabe wird 0 gesetzt
                eingabe = 0;
            }

            // Rest der Eingabezeile einlesen und entfernen
            QuizSpiel.scanner.nextLine();

            // Aktion abhängig von der Auswahl ausführen
            if (eingabe == 1) {
                // Neues Quiz starten
                Spiellogik.spieleQuiz();
            } else if (eingabe == 2) {
                // Die besten Highscores anzeigen
                HighScore.showHighscores();
            } else if (eingabe == 3) {
                // Hauptmenüschleife und Programm beenden
                System.out.println("Auf Wiedersehen!");
                laeuft = false;
            } else {
                // Fehlermeldung bei einer ungültigen Auswahl
                System.out.println("Falsche Eingabe! Bitte 1, 2 oder 3 wählen.");
            }
        }
    }
}



