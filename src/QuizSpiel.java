
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Quizspiel {
    static String FRAGEN_DATEI = "data/fragen.txt";
    static String HIGHSCORE_DATEI = "data/highscore.txt";
    static Scanner scanner;

    public static void main(String[] args) {
        Hauptmenue.starten();
    }

    public static List<String> ladeFragen() {
        List<String> fragen = new ArrayList();

        try {
            FileReader fr = new FileReader(FRAGEN_DATEI);
            BufferedReader br = new BufferedReader(fr);

            for(String zeile = br.readLine(); zeile != null; zeile = br.readLine()) {
                if (zeile.length() > 0 && !zeile.startsWith("#")) {
                    fragen.add(zeile);
                }
            }

            br.close();
        } catch (Exception e) {
            System.out.println("Fehler beim Lesen der Datei: " + e.getMessage());
        }

        return fragen;
    }

    public static void speichereHighscore(Score score) {
        try {
            FileWriter fw = new FileWriter(HIGHSCORE_DATEI, true);
            BufferedWriter bw = new BufferedWriter(fw);
            String var10001 = score.getUsername();
            bw.write(var10001 + ";" + score.getUserPoints());
            bw.newLine();
            bw.close();
            System.out.println("Highscore gespeichert!");
        } catch (Exception e) {
            System.out.println("Fehler beim Speichern: " + e.getMessage());
        }

    }

    static {
        scanner = new Scanner(System.in);
    }
}
