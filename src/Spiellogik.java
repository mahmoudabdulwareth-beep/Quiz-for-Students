/**
 * Die Klasse Spiellogik steuert den Ablauf des Quiz.
 * Sie ermöglicht die Fächerauswahl, filtert die Fragen,
 * überprüft die Antworten und zeigt das Endergebnis an.
 *
 * @author Praxede, Melina
 */
public class Spiellogik{

   /**
     * Startet ein neues Quiz.
     * Der Spieler wählt ein Fach aus und beantwortet die Fragen.
     * Am Ende wird das Ergebnis angezeigt und gespeichert.
     */
   public static void spieleQuiz() {
      // Fragen einlesen und die Liste in ein Array umwandeln
      String[] alleFragen = QuizSpiel.ladeFragen().toArray(new String[0]);
         
      // Prüfen, ob Fragen vorhanden sind
      if (alleFragen.length == 0) {
         System.out.println("Fehler: Keine Fragen gefunden.");
         return;
      }
        
      // Verfügbare Fächer festlegen
      String[] faecher = {"Englisch", "Deutsch", "Mathematik"};
        

      // User Story 1: Fach auswählen
      System.out.println("\n--- FACH AUSWÄHLEN ---");

      // Alle verfügbaren Fächer anzeigen
      for (int i = 0; i < faecher.length; i++) {
         System.out.println((i + 1) + ") " + faecher[i]);
      }

      // Auswahl des Spielers einlesen
      System.out.print("Wähle eine Nummer: ");
      String fachWahl = QuizSpiel.scanner.nextLine();


      String gewaehltesFach;

      // Gewähltes Fach anhand der Eingabe bestimmen
      if (fachWahl.equals("1")) {
         gewaehltesFach = faecher[0];
      } else if (fachWahl.equals("2")) {
         gewaehltesFach = faecher[1];
      } else if (fachWahl.equals("3")) {
         gewaehltesFach = faecher[2];
      } else {
         // Bei einer ungültigen Auswahl das Quiz abbrechen
         System.out.println("Ungültige Eingabe!");
         return;
      }

      System.out.println("Gewähltes Fach: " + gewaehltesFach);


      // Array für maximal zehn Fragen des gewählten Fachs erstellen
      String[] gefilterteFragen = new String[10];
      int anzahl = 0;

      // Alle eingelesenen Fragen durchlaufen
      for (int i = 0; i < alleFragen.length; i++) {

         String zeile = alleFragen[i];

         // Die Bestandteile der Frage voneinander trennen
         String[] teile = zeile.split(";");

         // Nur Fragen des gewählten Fachs übernehmen,
         // solange noch Platz im Array vorhanden ist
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

      // Namen des Spielers abfragen
      System.out.print("\nDein Name: ");
      String name = QuizSpiel.scanner.nextLine();

      // Standardnamen verwenden, wenn kein Name eingegeben wurde
      if (name.equals("")) {
         name = "Anonym";
      }
      // Punktzahl zu Beginn des Quiz auf 0 setzen
      int punkte = 0;

      System.out.println("\nViel Erfolg, " + name + "!");

      // Fragen stellen
      // User Story 2: Quizfragen beantworten
        for (int i = 0; i < anzahl; i++) {
            String zeile = gefilterteFragen[i];
            String[] teile = zeile.split(";");

            // Aufbau einer Frage in der Textdatei:
            // teile[0] = Fach
            // teile[1] = Frage
            // teile[2] bis teile[5] = Antwortmöglichkeiten
            // teile[6] = Nummer der richtigen Antwort
            String frage = teile[1];
            String antwort1 = teile[2];
            String antwort2 = teile[3];
            String antwort3 = teile[4];
            String antwort4 = teile[5];

            // Frage und Antwortmöglichkeiten anzeigen
            System.out.println("\nFrage " + (i + 1) + ": " + frage);
            System.out.println("1) " + antwort1);
            System.out.println("2) " + antwort2);
            System.out.println("3) " + antwort3);
            System.out.println("4) " + antwort4);
            System.out.print("Deine Antwort (1-4): ");

            // Antwort des Spielers einlesen
            String antwort = QuizSpiel.scanner.nextLine();

            // User Story 3: Antwort überprüfen
            if (checkAnswer(antwort, teile[6])) {
               // Bei einer richtigen Antwort einen Punkt vergeben
               System.out.println("Richtig!");
               punkte++;
            } else {
               // Bei einer falschen Antwort die richtige Antwortnummer anzeigen
               System.out.println("Falsch! Richtig wäre: " + teile[6]);
        
            }
        }

      // User Story 4: Endergebnis anzeigen
      showResult(name, gewaehltesFach, punkte, anzahl);

      // Zusatzfunktion: Highscore speichern
      Score myScore = new Score(name, punkte);
      HighScore.saveHighscore(myScore);
   }

   /**
    * Überprüft, ob die Antwort des Spielers richtig ist.
    *
    * @param userAnswer Antwort des Spielers
    * @param correctAnswer richtige Antwort
    * @return true, wenn die Antwort richtig ist, sonst false
    */
   private static boolean checkAnswer(String userAnswer, String correctAnswer) {
      return userAnswer.equals(correctAnswer);
   }
   
   /**
    * Zeigt das Endergebnis des Quiz an.
    *
    * @param username Name des Spielers
    * @param subject gewähltes Fach
    * @param points erreichte Punktzahl
    * @param totalQuestions Anzahl der gestellten Fragen
    */
   private static void showResult(String username, String subject, int points, int totalQuestions) {
      System.out.println("\n=== ERGEBNIS ===");
      System.out.println("Spieler: " + username);
      System.out.println("Fach: " + subject);
      System.out.println("Punkte: " + points + " von " + totalQuestions);
   }

}