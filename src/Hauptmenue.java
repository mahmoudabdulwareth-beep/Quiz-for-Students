public class Hauptmenue {

    public static void starten() {
        System.out.println("=== LERNQUIZ ZUR PRUEFUNGSVORBEREITUNG ===");

        boolean laeuft = true;
        while (laeuft) {
            System.out.println("\n--- HAUPTMENÜ ---");
            System.out.println("1) Neues Quiz starten");
            System.out.println("2) Highscores anzeigen");
            System.out.println("3) Beenden");
            System.out.print("Deine Auswahl: ");

            int eingabe;
            if (Quizspiel.scanner.hasNextInt()) {
                eingabe = Quizspiel.scanner.nextInt();
            } else {
                eingabe = 0;
            }
            Quizspiel.scanner.nextLine();

            if (eingabe == 1) {
                Spiellogik.spieleQuiz();
            } else if (eingabe == 2) {
                HighscoreAnzeige.zeigeHighscores();
            } else if (eingabe == 3) {
                System.out.println("Auf Wiedersehen!");
                laeuft = false;
            } else {
                System.out.println("Falsche Eingabe! Bitte 1, 2 oder 3 wählen.");
            }
        }
    }
}