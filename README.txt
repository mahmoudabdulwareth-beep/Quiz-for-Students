====================================================================
  Quiz for Students
  Ein Lernquiz zur Prüfungsvorbereitung für Grundschüler
====================================================================

PROJEKTNAME:    Quiz for Students
VERSION:        1.0
HOCHSCHULE:     Ostfalia Hochschule für angewandte Wissenschaften
MODUL:          Kompetenz für die Informatik
PROJEKTTEAM:    09
AUTOREN:        Amine, Mahmoud, Praxede und Melina
SPRACHE:        Deutsch
KODIERUNG:      UTF-8


KURZBESCHREIBUNG
----------------

Quiz for Students ist ein konsolenbasiertes Multiple-Choice-Lernquiz,
das in Java entwickelt wurde.

Das Ziel des Programms ist es, Grundschülern im Alter von 6 bis 10 Jahren
bei der Vorbereitung auf Prüfungen zu helfen.

Das Lernquiz enthält insgesamt 30 Fragen aus den drei Schulfächern
Deutsch, Mathematik und Erdkunde. Für jedes Fach stehen zehn Fragen
zur Verfügung, mit denen die Schüler ihre Grundkenntnisse überprüfen
und festigen können.

Die Spieler können ein Schulfach auswählen, Quizfragen beantworten
und am Ende ihre Ergebnisse sehen. Die erreichten Punktzahlen werden
in einer Textdatei gespeichert. Über das Hauptmenü können die fünf
besten Ergebnisse angezeigt werden.

Fiktiver Auftraggeber: Eine Grundschule.

Die Lehrkräfte können die vorhandenen Fragen bearbeiten und neue
Fragen in der Textdatei hinzufügen.


VORAUSSETZUNGEN
---------------

- Java Development Kit (JDK), empfohlen Version 17 oder höher
- Betriebssystem: Windows, Linux oder macOS
- Keine externen Bibliotheken erforderlich


PROJEKTSTRUKTUR
---------------

    Quiz-for-Students/
    ├── src/
    │   ├── Hauptmenue.java
    │   ├── HighScore.java
    │   ├── QuizSpiel.java
    │   ├── Score.java
    │   └── Spiellogik.java
    ├── data/
    │   ├── fragen.txt
    │   └── highscore.txt
    └── README.txt

Beschreibung der Klassen:

QuizSpiel.java:
Startet das Programm und liest die Quizfragen aus der Textdatei ein.

Hauptmenue.java:
Zeigt das Hauptmenü an und verarbeitet die Auswahl des Spielers.

Spiellogik.java:
Steuert den Ablauf des Quiz, ermöglicht die Fächerauswahl,
filtert die Fragen, überprüft die Antworten und zeigt das Ergebnis an.

Score.java:
Speichert den Namen und die erreichte Punktzahl eines Spielers
in einem Score-Objekt.

HighScore.java:
Liest und speichert die Highscores und zeigt die fünf besten
Ergebnisse an.

Der Quellcode wurde mit Javadoc-Kommentaren und zusätzlichen
Kommentaren dokumentiert, damit andere Personen den Code besser
verstehen und später weiterentwickeln können.


KOMPILIEREN UND STARTEN
----------------------

Schritt 1:
Terminal oder Eingabeaufforderung öffnen und in das
Projektverzeichnis wechseln.

    cd "Pfad/zu/Quiz-for-Students"

Schritt 2:
Alle Java-Dateien kompilieren.

    javac -encoding UTF-8 -d out src/*.java

Die kompilierten Dateien werden im Verzeichnis out gespeichert.

Schritt 3:
Das Programm mit UTF-8-Kodierung starten.

    java "-Dfile.encoding=UTF-8" -cp out QuizSpiel

Hinweise:

Das Programm muss aus dem Projektverzeichnis gestartet werden,
damit die relativen Pfade zu data/fragen.txt und data/highscore.txt
korrekt aufgelöst werden.

Die UTF-8-Kodierung ermöglicht das korrekte Einlesen von
Umlauten (ä, ö, ü) und Sonderzeichen (z. B. ß).

Ohne diese Einstellung können insbesondere unter Windows
Darstellungsprobleme bei Sonderzeichen auftreten.

DATEIFORMATE
------------

[fragen.txt]

Jede Frage wird in einer eigenen Zeile gespeichert.
Die einzelnen Bestandteile werden durch Semikolons getrennt.

Format:

    Fach;Frage;Antwort1;Antwort2;Antwort3;Antwort4;RichtigeNummer

- Verfügbare Fächer: Deutsch, Mathematik und Erdkunde.
- Jede Frage enthält vier Antwortmöglichkeiten.
- RichtigeNummer ist eine Zahl von 1 bis 4.
- Zeilen, die mit "#" beginnen, werden als Kommentare behandelt
  und ignoriert.
- Leere Zeilen werden ignoriert.
- Die Datei muss das vorgegebene Format einhalten.
- Semikolons dürfen nicht innerhalb der Fragen oder Antworten stehen.
- Empfohlene Kodierung: UTF-8.

Beispiele aus der Fragendatei:

    # DEUTSCH
    Deutsch;Welcher Buchstabe ist ein Vokal?;B;M;A;T;3

    # MATHEMATIK
    Mathematik;Wie viel ist 5 + 3?;6;7;8;9;3

    # ERDKUNDE
    Erdkunde;Was ist die Hauptstadt von Deutschland?;Hamburg;München;Berlin;Köln;3

Die Lehrkräfte können vorhandene Fragen bearbeiten oder neue
Fragen im gleichen Format hinzufügen.

Pro Quiz werden maximal die ersten zehn Fragen des ausgewählten
Fachs verwendet.


[highscore.txt]

Jede Zeile enthält einen Eintrag im folgenden Format:

    Name;Punkte

- Neue Ergebnisse werden am Ende der Datei hinzugefügt.
- Die bisherigen Ergebnisse bleiben erhalten.
- Falls die Datei nicht existiert, wird sie beim Speichern
  automatisch erstellt, sofern das Verzeichnis data vorhanden ist.
- Leere Zeilen werden beim Einlesen ignoriert.
- Die Datei muss das vorgegebene Format einhalten.
- Benutzernamen dürfen keine Semikolons enthalten.
- Empfohlene Kodierung: UTF-8.

Beispiel:

    Max;3
    Anna;10
    Lisa;7


SPIELABLAUF
-----------

1. Das Hauptmenü erscheint.

       1) Neues Quiz starten
       2) Highscores anzeigen
       3) Beenden

2. Der Spieler startet ein neues Quiz und wählt ein Schulfach aus.

       1) Deutsch
       2) Mathematik
       3) Erdkunde

3. Das Programm filtert die Fragen nach dem ausgewählten Fach.
   Pro Quiz werden maximal zehn Fragen gestellt.

4. Der Spieler gibt seinen Namen ein.
   Bei einer leeren Eingabe wird der Name "Anonym" verwendet.

5. Jede Frage wird mit vier Antwortmöglichkeiten angezeigt.
   Der Spieler gibt eine Zahl von 1 bis 4 ein und bestätigt
   seine Antwort mit Enter.

   - Richtige Antwort: Der Spieler erhält einen Punkt.
   - Falsche Antwort: Die Nummer der richtigen Antwort wird angezeigt.

6. Am Ende des Quiz werden der Name, das gewählte Fach,
   die erreichte Punktzahl und die Anzahl der Fragen angezeigt.

7. Das Ergebnis wird automatisch in der Highscore-Datei gespeichert.

8. Der Spieler kehrt zum Hauptmenü zurück und kann ein neues Quiz
   starten, die Highscores anzeigen oder das Programm beenden.


USER STORIES
------------

User Story 1: Schulfach auswählen

Als Schüler möchte ich ein Schulfach auswählen können, um mich
gezielt auf eine Prüfung vorzubereiten.

Umsetzung:
Der Spieler kann zwischen Deutsch, Mathematik und Erdkunde auswählen.
Das Programm filtert die Fragen nach dem ausgewählten Fach.


User Story 2: Quizfragen beantworten

Als Schüler möchte ich Quizfragen mit verschiedenen
Antwortmöglichkeiten beantworten können, um mein Wissen
vor einer Prüfung zu testen.

Umsetzung:
Das Programm liest die Fragen aus einer Textdatei.
Jede Frage hat vier Antwortmöglichkeiten.
Der Spieler gibt eine Zahl zwischen 1 und 4 ein.


User Story 3: Antworten überprüfen

Als Schüler möchte ich nach jeder Antwort sehen, ob sie richtig
oder falsch ist, um aus meinen Fehlern zu lernen.

Umsetzung:
Die Methode checkAnswer() vergleicht die Antwort des Spielers
mit der richtigen Antwort. Bei einer richtigen Antwort bekommt
der Spieler einen Punkt. Bei einer falschen Antwort zeigt
das Programm die Nummer der richtigen Antwort an.


User Story 4: Ergebnis anzeigen

Als Schüler möchte ich am Ende des Quiz mein Ergebnis sehen,
um zu erkennen, wie gut ich auf die Prüfung vorbereitet bin.

Umsetzung:
Die Methode showResult() zeigt den Namen, das Fach,
die erreichte Punktzahl und die Anzahl der Fragen an.


Zusatzfunktion: Highscore-Verwaltung

Die Ergebnisse werden dauerhaft in einer Textdatei gespeichert.
Die fünf besten Ergebnisse können über das Hauptmenü angezeigt werden.


TESTFÄLLE
---------

Die folgenden Testfälle dienen zur Überprüfung des Programms.


Test 1: Quiz vollständig richtig beantworten

Aktion:
Quiz starten, Fach auswählen und alle zehn Fragen richtig beantworten.

Erwartetes Ergebnis:
10 von 10 Punkten und Speicherung des Ergebnisses.


Test 2: Falsche Antwort eingeben

Aktion:
Eine falsche Antwortnummer eingeben.

Erwartetes Ergebnis:
Die richtige Antwortnummer wird angezeigt.
Der Spieler erhält keinen Punkt.


Test 3: Ungültige Antwort eingeben

Aktion:
"9" oder "abc" als Antwort eingeben.

Erwartetes Ergebnis:
Die Antwort wird als falsch bewertet.
Das Quiz wird fortgesetzt.


Test 4: Ungültige Menüauswahl

Aktion:
Im Hauptmenü "9" oder "abc" eingeben.

Erwartetes Ergebnis:
Eine Fehlermeldung wird angezeigt.
Das Hauptmenü erscheint erneut.


Test 5: Ungültige Fächerauswahl

Aktion:
Bei der Fächerauswahl "4" oder "abc" eingeben.

Erwartetes Ergebnis:
Eine Fehlermeldung wird angezeigt.
Der Spieler kehrt zum Hauptmenü zurück.


Test 6: Highscores anzeigen

Aktion:
Im Hauptmenü Option 2 auswählen.

Erwartetes Ergebnis:
Bis zu fünf Ergebnisse werden nach Punktzahl absteigend angezeigt.


Test 7: Fehlende Fragendatei

Aktion:
Das Programm ohne fragen.txt starten und Option 1 auswählen.

Erwartetes Ergebnis:
Eine Fehlermeldung wird angezeigt.
Das Quiz wird nicht gestartet.


Test 8: Leeren Namen eingeben

Aktion:
Bei der Namenseingabe direkt Enter drücken.

Erwartetes Ergebnis:
Der Name "Anonym" wird verwendet.


Test 9: Fragen nach Fach filtern

Aktion:
Ein Quiz starten und Deutsch, Mathematik oder Erdkunde auswählen.

Erwartetes Ergebnis:
Es werden nur die Fragen des ausgewählten Fachs angezeigt.


Test 10: Programm beenden

Aktion:
Im Hauptmenü Option 3 auswählen.

Erwartetes Ergebnis:
"Auf Wiedersehen!" wird angezeigt und das Programm wird beendet.


BEKANNTE GRENZEN
----------------

- Das Programm läuft ausschließlich in der Konsole.
- Es werden maximal zehn Fragen pro Quiz gestellt.
- Die Fragen werden in der Reihenfolge der Textdatei gestellt.
- Neue Fragen müssen manuell in fragen.txt hinzugefügt werden.
- Fehlerhafte Dateiformate werden nicht vollständig überprüft.
- Ungültige Antworten werden als falsche Antworten bewertet.
- Es gibt keine getrennten Highscore-Listen für die einzelnen Fächer.
- Mehrere Ergebnisse desselben Spielers können gespeichert werden.
- Die Highscores werden anhand der erreichten Punktzahl verglichen,
  unabhängig vom Fach und von der Anzahl der gestellten Fragen.


ERWEITERUNGSIDEEN
----------------

1. Weitere Fragen und Schulfächer hinzufügen.
2. Schwierigkeitsgrade einführen.
3. Fragen in zufälliger Reihenfolge anzeigen.
4. Ungültige Benutzereingaben besser überprüfen.
5. Fehlerhafte Dateieinträge erkennen und behandeln.
6. Eine eigene Highscore-Liste für jedes Schulfach erstellen.
7. Einen Verwaltungsmodus für Lehrkräfte entwickeln, um Fragen
   direkt über die Konsole hinzuzufügen oder zu bearbeiten.


====================================================================
  Ende der Dokumentation
====================================================================