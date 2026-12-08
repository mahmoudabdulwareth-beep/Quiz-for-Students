public class Spiellogik {
    public static void spieleQuiz() {
        String[] alleFragen = (String[])Quizspiel.ladeFragen().toArray(new String[0]);
        if (alleFragen.length == 0) {
            System.out.println("Fehler: Keine Fragen gefunden.");
        } else {
            String[] faecher = new String[]{"Allgemeinwissen", "Mathematik", "Informatik"};
            System.out.println("\n--- FACH AUSWÄHLEN ---");

            for(int i = 0; i < faecher.length; ++i) {
                System.out.println(i + 1 + ") " + faecher[i]);
            }

            System.out.print("Wähle eine Nummer: ");
            String fachWahl = Quizspiel.scanner.nextLine();
            String gewaehltesFach;
            if (fachWahl.equals("1")) {
                gewaehltesFach = faecher[0];
            } else if (fachWahl.equals("2")) {
                gewaehltesFach = faecher[1];
            } else {
                if (!fachWahl.equals("3")) {
                    System.out.println("Ungültige Eingabe!");
                    return;
                }

                gewaehltesFach = faecher[2];
            }

            System.out.println("Gewähltes Fach: " + gewaehltesFach);
            String[] gefilterteFragen = new String[10];
            int anzahl = 0;

            for(int i = 0; i < alleFragen.length; ++i) {
                String zeile = alleFragen[i];
                String[] teile = zeile.split(";");
                if (teile[0].equals(gewaehltesFach) && anzahl < gefilterteFragen.length) {
                    gefilterteFragen[anzahl] = zeile;
                    ++anzahl;
                }
            }

            if (anzahl == 0) {
                System.out.println("Keine Fragen für dieses Fach gefunden.");
            } else {
                System.out.print("\nDein Name: ");
                String name = Quizspiel.scanner.nextLine();
                if (name.equals("")) {
                    name = "Anonym";
                }

                int punkte = 0;
                System.out.println("\nViel Erfolg, " + name + "!");

                for(int i = 0; i < anzahl; ++i) {
                    String zeile = gefilterteFragen[i];
                    String[] teile = zeile.split(";");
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
                    String antwort = Quizspiel.scanner.nextLine();
                    if (antwort.equals(teile[6])) {
                        System.out.println("Richtig!");
                        ++punkte;
                    } else {
                        System.out.println("Falsch! Richtig wäre: " + teile[6]);
                    }
                }

                System.out.println("\n=== ERGEBNIS ===");
                System.out.println("Spieler: " + name);
                System.out.println("Fach: " + gewaehltesFach);
                System.out.println("Punkte: " + punkte + " von " + anzahl);
                Score neuerScore = new Score(name, punkte);
                Quizspiel.speichereHighscore(neuerScore);
            }
        }
    }
}

