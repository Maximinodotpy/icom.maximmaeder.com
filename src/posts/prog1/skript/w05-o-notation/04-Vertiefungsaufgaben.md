# [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w05-o-notation/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

## 1\. Laufzeitanalyse der binären Suche

In Woche 2 haben wir die sequenzielle und binäre Suche angeschaut. Erstere haben wir bereits im Lernprogramm analysiert und sind zum Schluss gekommen, dass diese im Worst- und Average-Case in der Komplexitätsklasse \\(O(n)\\) zu Hause ist.

Nun geht es darum, die binäre Suche zu untersuchen. Gegeben sind diese beiden Implementationen:

Binäre Suche Implementationsbeispiel 1

``` rouge highlight nowrap
int binSearch(int[] a, int val) {
    int l = -1, h = a.length;
    while (l + 1 != h) {
        int m = (l + h) / 2;
        if (a[m] < val)
            l = m;
        else
            h = m;
    }
    return h;
}
```

Binäre Suche Implementationsbeispiel 2

``` rouge highlight nowrap
int binSearch(int[] a, int val) {
    int l = -1, h = a.length;
    while (l + 1 != h) {
        int m = (l + h) / 2;
        if (a[m] < val)
            l = m;
        else if(a[m] > val)
            h = m;
        else
            return m;
    }
    return -1;
}
```

1.  Studiere die beiden Implementationen und finde zwei konkrete Arrays mit fünf Elementen. Für das erste sollen sich die beiden Implementation möglichst gleich verhalten und für das zweite möglichst unterschiedlich. Welche Werte von `val` setzt Du dabei jeweils voraus?

2.  Betrachte als Nächstes nur die erste Implementation. Wie könntest Du die Komplexitätsklasse dieses Algorithmus bestimmen? Im Gegensatz zu den Beispielen im Lernprogramm lässt sich die Anzahl Wiederholungen der `while`-Schleife nicht so leicht anhand einer Summenformel bestimmen. Versuche stattdessen, die Frage grafisch zu beantworten, indem Du den Algorithmus je einmal für ein Array mit Länge 5, 9 und 17 durchführst und am Anfang und nach jedem Schleifendurchlauf eine kleine Zeichnung mit dem Array und dem aktuellen Suchbereich anfertigst. Kannst Du anhand des entstehenden Musters (und mit etwas Mathematik) eine Formel ableiten?

3.  Untersuche mit Deinen Erkenntnissen aus a) und b) den Best-, Average- und Worst-Case der beiden oberen Implementationen. Gib dabei immer die Komplexitätsklasse an.

## 2\. Laufzeitanalyse InsertionSort

Ebenfalls in Woche 2 haben wir in der Vertiefungslektion simple Sortieralgorithmen angeschaut. Dabei sind wir auf den InsertionSort gestossen. In dieser Aufgabe gilt es nun sich tiefer mit diesem Sortieralgorithmus auseinander zu setzen.

Gegeben sei folgende Implementation:

InsertionSort

``` rouge highlight nowrap
void insertionSort(int[] a) {
    for (int i = 1; i < a.length; i++) {
        int j = i, t = a[j];
        while (j > 0 && a[j - 1] > t) {
            a[j] = a[j - 1];
            j--;
        }
        a[j] = t;
    }
}
```

1.  Studiert die Implementation und vergleicht diese mit Eurer eigenen aus Woche 02. Was stellst Du fest?

2.  Der InsertionSort reagiert auf verschiedene Inputdaten unterschiedlich. Überlege dir welche Datenkonstellationen zu welchen Ergebnissen führen. Schreibe dazu jeweils die Komplexitätsklasse auf.
    
    **Tipp**
    
    Je nach Datenlage kannst Du einen Worst / Best Case provozieren, welcher den Algorithmus beschleunigen kann.

3.  Die obere Implementation nutzt eine sequentielle Suche, um den Einfügeort im bereits sortierten Teil zu bestimmen. Da der "bereits sortierte Teil" sortiert ist (ba-dum-ts🥁), kann man auch die binäre Suche verwenden. Implementiere dies in das Sortierframework aus Woche 2.

4.  Untersuche Deine Implementation aus c. mit den aus b. gefundenen Erkenntnissen und führe wieder eine Komplexitätsanalyse durch.

5.  Ziehe ein Fazit - welche Implementation ist für welche Anwendung besser geeignet?

## 3\. The Wolf of While Street

Angenommen, man handelt mit Aktien und möchte rückblickend den grössten möglichen Kursgewinn berechnen, d.h. den optimalen Einstiegs- (Kauf) und Ausstiegszeitpunkt (Verkauf) bestimmen. Oft sieht man die Kurse in einem Graphen. Die folgende Abbildung illustriert die Aufgabe.

![aktien](../_original/w05-o-notation/resources/aktien.png)

Figure 1. Beispielkurs für eine Aktie A. Der Grüne Punkt und rote Punkt markieren den optimalen Kauf- respektive Verkauf Zeitpunkt.

Der Kursverlauf der Aktie ist als Array mit den Differenzen von Tag zu Tag gegeben:

{ 31, -41, 59, 26, -53, 58, 97, -93, -23 }

Wenn wir die ersten drei Tage beachten, steigt der Kurs am ersten Tag um 31 Punkte, sinkt am zweiten um 41 Punkte, und steigt am dritten wieder um 59 Punkte. Nach drei Tagen stieg die Aktie also gesamthaft um 49 Punkte.

Dein Programm soll den maximal erreichbaren Gewinn berechnen, wenn die Einstiegs- und Ausstiegstage frei gewählt werden können. Im Beispiel liegt der maximale erreichbare Gewinn zwischen Start-Index 2 und End-Index 6. Die Summe der Werte in diesem Bereich ist 59 + 26 ‑ 53 + 58 + 97 = 187.

Sinkt der Kurs über die ganze Periode, sind alle Werte im Array negativ. Dann ist es natürlich am besten, **gar nicht** erst zu kaufen und entsprechend auch nichts zu verkaufen. Der Gewinn ist dann 0.

Im Package `….maxsubsequence` in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation.

1.  Löse die Aufgabe, indem Du die Methode `public int maxSub(int[] data)` implementierst. Prüfe Deine Implementation auf Korrektheit über die mitgelieferten Tests.  
    
    <table>
    <colgroup>
    <col style="width: 50%" />
    <col style="width: 50%" />
    </colgroup>
    <tbody>
    <tr class="odd">
    <td><em></em></td>
    <td>Beachte, dass die Methode nur den maximalen Gewinn zurückgibt und nicht die Einkauf / Verkaufstage.<br />
    </td>
    </tr>
    </tbody>
    </table>

2.  Leite die Komplexitätsklasse aus Deiner Implementation ab.

3.  Lass den mitgelieferten Benchmark (in `…​.test\ …​.\MeasureMaxSubProblem.java`) über Deine Lösung laufen und betrachte die gemessenen Resultate. Vergleiche Deine Implementation mit Deinen Klassenkollegen, was stellst Du fest?
