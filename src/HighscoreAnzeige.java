import java.io.*;
import java.util.*;

public class HighscoreAnzeige {

    public static void zeigeHighscores() {
        List<String> zeilen = new ArrayList<>();

        try {
            FileReader fr = new FileReader(Quizspiel.HIGHSCORE_DATEI);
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
