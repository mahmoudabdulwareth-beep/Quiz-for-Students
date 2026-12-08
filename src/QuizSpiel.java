import java.io.*;
import java.util.*;

public class QuizSpiel {

    // GLOBALE VARIABLEN
    static String FRAGEN_DATEI = "data/fragen.txt";
    static Scanner scanner = new Scanner(System.in);

    // 1. AMINE: Hauptmenü ist jetzt in der Klasse Hauptmenue
    public static void main(String[] args) {
        Hauptmenue.starten();
    }

    // =========================================================
    // 3. MAHMOUD: DATEIEN LESEN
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