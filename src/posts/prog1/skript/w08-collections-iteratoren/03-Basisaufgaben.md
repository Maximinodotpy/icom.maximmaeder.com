# [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w08-collections-iteratoren/basisaufgaben.html)

[**](basisaufgaben.pdf)

## 1\. Iteratoren benutzen – aber richtig

Was ist an folgenden Programmen falsch? Wie würdest Du sie korrigieren?

a.

``` rouge highlight nowrap
int sumOfAll (HashSet<Integer> set) {
    int sum = 0;
    while (set.iterator().hasNext()) {
        sum = sum + set.iterator().next();
    }
    return sum;
}
```

b.

``` rouge highlight nowrap
int sumOfPositive (HashSet<Integer> set) {
    int sum = 0;
    var it = set.iterator();
    while (it.hasNext()) {
        if (it.next() > 0) {
            sum = sum + it.next();
        }
    }
    return sum;
}
```

**Lösungen**

1.  Statt einen einzigen Iterator zu verwenden, der Schritt für Schritt die Elemente zurückgibt, wird jedes Mal ein neuer Iterator erzeugt, der dann immer wieder am Anfang der Menge steht. Bei einer nicht-leeren Menge entsteht so eine Endlosschleife.  
    Anstelle von `set.iterator()` sollte also jeweils eine am Anfang einmal initialisierte Variable stehen.

2.  Im Test, ob ein Wert positiv ist, wird ein neues Element aus dem Iterator gelesen und bei der Berechnung der Summe bereits das Nächste. Für Vergleich und Addition werden so zwei verschiedene Elemente verwendet. Ausserdem kann der zweite `next()`-Aufruf eine `NoSuchElementException` auslösen, wenn der erste bereits das letzte Element geliefert hat.  
    Innerhalb der Schleife sollte `it.next()` nur einmal aufgerufen werden. Verwende eine lokale Variable, um das Resultat des `next()`-Aufrufs mehrmals (Test und Addition zur Summe) verwenden zu können.

## 2\. Liste mit Strings analysieren

Nimm an, ein altes Messsystem sendet alle paar Stunden eine einfache Textliste. Diese Liste hat folgenden Aufbau:

``` rouge highlight nowrap
Messreihe 17
Sensor A
Sensor B
Sensor C

15
18
42
17
55
13
16
77

Alle Geräte ok
Status: 84
```

Die Struktur der Liste ist:

1.  Zuerst steht ein Kopfabschnitt mit Metadaten (Namen von Sensoren etc.).

2.  Danach eine leere Zeile zur Abtrennung des nächsten Abschnitts.

3.  Anschliessend folgen die Messwerte (Strings, die ganze Zahlen enthalten).

4.  Danach eine leere Zeile zur Abtrennung des nächsten Abschnitts.

5.  Schliesslich eine oder mehrere Zeilen mit Status-Meldungen.

Programmiere eine Methode, die eine solche Liste verarbeitet und dazu:

1.  Die Kopfzeilen mit den Metadaten ignoriert (überliest).

2.  Die ganzzahligen Messwerte aufsummiert und die erhaltene Summe auf die Konsole schreibt.

3.  Alle Status-Meldungen im letzten Teil der Liste auf die Konsole schreibt.

Verwende zum Lesen der Liste *keine* Index-Zugriffe, sondern einen *Iterator*.

Gehe davon aus, dass die Liste und die Strings immer die korrekte Form haben.

Um eine `int`-Zahl aus einem `String` zu lesen, kannst Du die Methode `int Integer.parseInt(String s)` der Wrapper-Klasse für `int` verwenden.

Teste Deine Lösung mit dieser Klasse:

``` rouge highlight nowrap
import java.util.ArrayList;

class MeasurementData {

    void main() {
        ArrayList<String> list = new ArrayList<>();
        list.add("Messreihe 17");
        list.add("Sensor A");
        list.add("Sensor B");
        list.add("Sensor C");
        list.add("");
        list.add("15");
        list.add("18");
        list.add("42");
        list.add("17");
        list.add("55");
        list.add("13");
        list.add("16");
        list.add("77");
        list.add("");
        list.add("Alle Geräte ok");
        list.add("Status: 84");
        processList(list);
    }

    void processList(ArrayList<String> list) {
        // TODO: Your solution
    }
}
```

Erwartete Ausgabe mit den Testdaten:

``` rouge highlight nowrap
Sum = 253
Alle Geräte ok
Status: 84
```

**Lösung**

``` rouge highlight nowrap
void processList(ArrayList<String> list) {
    var it = list.iterator();
    String current = it.next();
    while (!current.isEmpty()) {
        current = it.next();
    }
    current = it.next();
    int sum = 0;
    while (!current.isEmpty()) {
        sum += Integer.parseInt(current);
        current = it.next();
    }
    IO.println("Sum = " + sum);
    while (it.hasNext()) {
        IO.println(it.next());
    }
}
```
