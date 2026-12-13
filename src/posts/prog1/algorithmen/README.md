# PROG1 Algorithmen für den Computerteil

Alle Algorithmen, die im Skript (Lernprogramm, Basis- und Vertiefungsaufgaben W01–W11) vorkommen, als lauffähige Java-Dateien mit `main`-Test. Jede Datei kompiliert ohne Bibliotheken (Trick17-`Gui` und Labyrinth-`Figure` sind als kleine Interfaces nachgebaut).

```
javac -d out *.java
java -cp out W09_Rekursion
```

| Datei | Inhalt |
|---|---|
| `W01_W02_Suchen.java` | sequenzielle Suche (exists, indexOf, zählen, max, hasSequence), binäre Suche (erstes >=, letztes <=, exakt, boolean, geschlossenes Intervall), Summe/2er-Potenz mit Invariante, extractNumber, schnelle Potenz |
| `W02_W09_Sortieren.java` | Selection-, Insertion- (Shift + Swap), Bubble-Sort, Dutch National Flag, merge (Arrays, Teilbereiche), Mergesort Top-Down + Bottom-Up, **merge von LinkedLists mit Iteratoren (MSP 1)**, generisches Sortieren mit Comparable/Comparator |
| `W05_W06_W08_Collections.java` | Primzahltest (naiv, bis √x), Sieb des Eratosthenes, Zahlenpaar mit Summe x (O(n²), HashSet O(n), zwei Zeiger), **Artikel-Statistik HashSet/HashMap (MSP 2)**, Iterator-remove, Minimum mit Iterator, Josephus (ArrayList/LinkedList), WordCounter, Lotto-Ziehung |
| `W09_Rekursion.java` | sumArr, findMax, reverse, Palindrom, Fakultät, Fibonacci, ggT, binäre Suche rekursiv, Dateien zählen, Teilmengen, Permutationen, Hanoi, Rucksack (Branch & Bound, funktional, n Exemplare), Sudoku (lösen + Lösungen zählen), **rekursive Dreiecke (MSP 4)**, Koch-Kurve, Boxes |
| `W10_W11_Labyrinth_FloodFill.java` | NaviAlgorithm: Stupid, TryStraightFirst, Backtracking; Backtracking mit Gedächtnis (HashSet<Position>), kürzester Weg (BFS), Flood Fill: Farbersetzung, rekursiv, iterativ mit Worklist |
| `W03_W04_W10_W11_Klassen_Schnittstellen.java` | unveränderliche Klasse mit Preconditions, **equals/hashCode/compareTo/toString (MSP 5)**, Defensive Copying, Interface + Polymorphie, instanceof-Pattern, TreeSet/TreeMap, Callback |

Das ganze Skript liegt unter `../skript/` (pro Woche Übersicht, Lernprogramm, Basis- und Vertiefungsaufgaben als `.md` und `.txt`; Originale inkl. Bilder und PDFs in `_original/`).
