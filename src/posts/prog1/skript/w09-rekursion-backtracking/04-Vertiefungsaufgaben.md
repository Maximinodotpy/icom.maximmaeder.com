# [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w09-rekursion-backtracking/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

## 1\. Türme von Hanoi

*Türme von Hanoi* ist eine klassische Aufgabe, um einen rekursiven Lösungsansatz zu studieren.

Es gibt drei Stapel (im Bild Stäbe): *A*, *B* und *C*. Auf dem Stapel *A* liegen `n` Scheiben, die von unten nach oben immer kleiner werden. Ziel ist es, alle Scheiben von *A* nach *C* zu bewegen — unter Verwendung von *B* als Hilfsstapelplatz.

Dabei gelten diese Regeln:

  - Es darf immer nur eine Scheibe gleichzeitig bewegt werden.

  - Es darf nur die oberste Scheibe eines Stapels bewegt werden.

  - Es darf nie eine grössere Scheibe auf einer kleineren liegen.

![toh](../_original/w09-rekursion-backtracking/resources/toh.png)

Überlege Dir zunächst einen *rekursiven Lösungsansatz* bevor Du anfängst zu programmieren. Vielleicht helfen Dir dabei diese Anregungen:

1.  Die Aufgabe ist einfach lösbar, wenn `n`=1, also der zu verschiebende "Stapel" nur aus einer Scheibe besteht. Wie würdest Du die auszuführenden Tätigkeiten dann beschreiben?

2.  Betrachte nun die Situation für eine beliebige Anzahl von Scheiben. Irgendwann muss einmal die grösste und unterste Scheibe bewegt werden. Vergleiche das mit Deinen Überlegungen für den Fall `n`=1. Unter welcher Vorbedingung lassen sich diese beiden Situationen direkt vergleichen?

3.  Dein Ziel ist es, eine Methode zu haben, die `n` Scheiben von einem *Start-Stapel* auf einen *Ziel-Stapel* unter Verwendung eines *Hilfs-Stapels* umplatziert. Wie könnte das funktionieren? (Denke an das Konzept *Rekursion*\!)

Wenn Du einen kurzen Lösungsansatz gefunden hast, der Dich überzeugt, kannst Du Deine Lösung mit diesen beiden Klassen programmieren.

Klasse `Tower`: Objekte repräsentieren je einen Stapel und sichern die Regeln

``` rouge highlight nowrap
import java.util.Stack;

class Tower {
    private Stack<Integer> stack;
    public String name;

    public Tower(String name) {
        stack = new Stack<>();
        this.name = name;
    }

    public void push(int i) {
        if (!stack.empty() && (stack.peek() <= i)) {
            throw new IllegalStateException("rule broken!");    // rule check
        }
        stack.push(i);
    }

    public int pop() {
        return stack.pop();
    }

    @Override
    public String toString() {
        return name + ": " + stack;
    }
}
```

Klasse `TowersOfHanoi`: Aufrufbare Klasse. Programmiere Deine Lösung in der Methode `hanoi`.

``` rouge highlight nowrap
public class TowersOfHanoi {
    Tower[] towers = new Tower[3];

    void main() {
        towers[0] = new Tower("A");
        towers[1] = new Tower("B");
        towers[2] = new Tower("C");

        int n = 5; // Anzahl der Scheiben
        for (int i = 0; i < n; ++i) {
            towers[0].push(n - i);
        }

        IO.println("Before the algorithm");
        printState();

        // size, A, C, B
        hanoi(n, towers[0], towers[2], towers[1]);

        IO.println("After the algorithm");
        printState();
    }

    public void hanoi(int n, Tower from, Tower to, Tower helper) {
        // TODO: implement
    }

    public void printState() {           // use this function to see the current state
        IO.println(towers[0]);
        IO.println(towers[1]);
        IO.println(towers[2]);
        IO.println("-------------------");
    }
}
```

## 2\. Mergesort Top-Down

Programmiere ein rekursives *Top-Down*-Verfahren von Mergesort, das so abläuft, wie im Abschnitt [Motivation](lernprogramm.html#_motivation) im Lernprogramm beschrieben. Ergänze dazu zur Rekapitulation dieses Bild:

![mergesort](../_original/w09-rekursion-backtracking/resources/mergesort.png)

In Woche 2 hast Du bereits eine `merge`-Methode programmiert, die Du für diese Aufgabe unverändert verwenden kannst, und eventuell auch Bottom-Up-Mergesort. Da das Verhalten der beiden Varianten von *Mergesort* von aussen betrachtet identisch ist, kannst Du das Programmierprojekt aus Woche 2 und auch die Tests darin wiederverwenden. Du findest den Link darauf auf der [Index-Seite von Woche 2](../w02-dekomposition_und_invarianten/index.html).

1.  Analysiere die Speicher- und Laufzeitkomplexität von Mergesort.

2.  Mini-Challenge: Kommst Du auf ein smartes Verfahren, um den aufgewendeten Zusatzspeicher auf die Hälfte zu verkleinern?

## 3\. Rekursive Figuren zeichnen

In dieser Aufgabe geht es darum, rekursiv Figuren zu zeichnen. Es gibt diese sogenannten [Fraktale](https://de.wikipedia.org/wiki/Fraktal) in allen möglichen Formen.

Ziel ist es, folgende Formen zu zeichnen:

![fractal](../_original/w09-rekursion-backtracking/resources/fractal.gif)

Im Package ….fractal in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation.

1.  Schaue Dir zunächst die Klasse `Fractal` an und mache Dich vertraut mit dem Code in der `main`-Methode.

2.  Implementiere die beiden `draw`-Methoden in den Klassen `Boxes` und `Triangles`. Die Fassade für beide Implementationen ist bereits mit Werten, welche auf eine Fenstergrösse von 800 × 800 Pixel passen, vorgegeben. Falls Du die Fenstergrösse verändern möchtest, denke daran, diese Werte auch anzupassen.

## 4\. Knapsack: n gleiche Gegenstände zur Auswahl

Im Lernmaterial hast Du das Rucksack-Problem gesehen und programmiert. Diese Aufgabe ist eine erweiternde Variante davon: Jeder Gegenstand ist nicht nur einmal, sondern in `n` Exemplaren vorhanden, kann also auch bis zu `n`-mal eingepackt werden.

Im Package ….knapsack in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation.

In welche Komplexitätsklasse fällt diese Variante des Knapsack-Problems?

## 5\. Sudoku

In der letzten Vertiefungsaufgabe geht es darum, ein Sudoku mit einem Backtracking-Algorithmus zu lösen.

Im Package ….sudoku in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation.

![sudoku](../_original/w09-rekursion-backtracking/resources/sudoku.gif)

1.  Falls Du Sudoku nicht kennst, mach Dich vertraut mit den [Regeln](https://sudoku.com/de/wie-man-spielt/sudoku-regeln-fur-komplette-anfanger/)

2.  Implementiere die Methode `solved` in ….sudoku/solver/SudokuSolverImpl.java

3.  Überlege Dir, wie Du statt das Sudoku "nur" zu lösen, die Anzahl Lösungen zählen kannst.

4.  Implementiere Deine Überlegungen in der Methode `nofSolutions`.
