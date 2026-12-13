# [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w02-dekomposition_und_invarianten/basisaufgaben.html)

[**](basisaufgaben.pdf)

In folgenden Aufgaben kannst Du die Inhalte aus dem [Lernprogramm](lernprogramm.html) einüben und prüfen, ob Du alles verstanden hast. Schritte zur Lösung der ersten Aufgabe hast Du ja mit dem Lernprogramm schon gemacht.

Du findest hier kleine Aufgaben, die Du am besten mit Stift und Papier löst, da es nicht viel zu schreiben, sondern vor allem zu denken gilt.

## 1\. Eine Zahl aus einem String lesen

*Das Resultat dieser Aufgabe ist idealerweise ein kompaktes elegantes Programm, das Du (nachher) kennen und verstehen solltest.*

Programmiere eine Java-Methode `int extractNumber(String s)`, die im String `s`, eine (genauer: die *erste*) Dezimalzahl als `int` extrahiert.

Alle weiteren Zahlen, die möglicherweise in `s` enthalten sind, sollen ignoriert werden.

Enthält `s` gar keine Zahl, soll das Ergebnis `0` sein.

Es kommen nur positive ganze Zahlen vor, deren Wert in den Wertebereich von `int` passt. Dein Programm braucht keine Fehlerbehandlung zu machen, falls das nicht so sein sollte.

Beispiele:

``` rouge highlight nowrap
extractNumber("Gewicht 750g") -> 750
extractNumber("Hier gibt es keine Zahl.") -> 0
extractNumber("42 ist die Antwort.") -> 42
extractNumber("Dieser String enthält 2 1-stellige Zahlen.") -> 2
extractNumber("Dieser String endet mit 1234") -> 1234
```

Verwende eine bereits vorhandene Methode `boolean isDigit(char ch)` (s. u.) sowie die beiden `String`-Methoden `char s.charAt(int i)` und `int s.length()`. Darüber hinaus darf Dein Programm *keine Methoden* aufrufen.

``` rouge highlight nowrap
boolean isDigit(char ch) {
    return ch >= '0' && ch <= '9';
}
```

**Lösung**

``` rouge highlight nowrap
int extractNumber(String s) {
    int i = 0;
    while (i < s.length() && !isDigit(s.charAt(i))) {
        i++;
    }
    int res = 0;
    while (i < s.length() && isDigit(s.charAt(i))) {
        res = res * 10 + s.charAt(i) - '0';
        i++;
    }
    return res;
}
```

## 2\. Binäre Suche

*Mit dieser Aufgabe kannst Du noch einmal Dein Verständnis der binären Suche als vielfältig nutzbares Werkzeug überprüfen.*

Du startest mit einem Array von Wahrheitswerten `boolean[] data`. Darin befinden sich am Anfang lauter `false`, gefolgt von lauter `true`. Es besteht also eine (einfache) Ordnung in diesem Array:  
`{false, false, false, …​, false, true, true, true, …​, true}`

Du sollst mittels binärer Suche ermitteln, wie viele `false` in `data` enthalten sind.

1.  Wie sieht das Programm aus, wenn Du von folgender Invarianten ausgehst (genau lesen\!):
    
    *Alle Werte in `data` mit Index kleiner oder gleich `i` sind `false`  
    und alle Werte in `data` mit Index grösser als `j` sind `true`*.
    
    Skizziere die relevanten Situationen rasch mit Stift auf Papier und leite daraus die Elemente des Programs ab.

2.  In Java wird das Resultat einer ganzzahligen Division auf den ganzzahligen Anteil beschränkt, allfällige Nachkommastellen werden "abgeschnitten". `7 / 2` ergibt 3, `-7 / 2` ergibt -3.
    
    Warum funktioniert die Version aus a) nicht mit `int m = (i + j) / 2;` aber mit `int m = (i + j + 1) / 2;`?
    
    Spiele beide Varianten einmal für den Fall durch, dass gilt `i + 1 == j` und `data[i]` den Wert `false` enthält.

3.  Beantworte sowohl für die Programm-Version im Lernprogramm als auch für die aus a), welche Resultate die Programme für die folgenden Fälle liefern. Entsprechen diese Resultate den dann zu erwartenden Ergebnissen oder braucht es Fallunterscheidungen mit Spezialbehandlungen?
    
      - `data.length == 0`
    
      - `data` enthält nur `false` (bzw. für alle `x` gilt `E(x)`)
    
      - `data` enthält nur `true` (bzw. für alle `x` gilt `¬E(x)`)

**Lösung**

1.  Die Skizze zeigt Index-Werte für die Grenzen-Markierung:
    
    ![base task binsearch invariant a](../_original/w02-dekomposition_und_invarianten/resources/base_task_binsearch_invariant_a.png)
    
    Daraus ergibt sich dieses Programm:
    
    ``` rouge highlight nowrap
    int binsearch(boolean[] data) {
        int i = -1;
        int j = data.length - 1;
        while (i != j) {
            int m = (i + j + 1) / 2;
            if (!data[m]) {
                i = m;
            } else {
                j = m - 1;
            }
        }
        return i + 1;
    }
    ```

2.  Für \\(i+1=j\\) ergibt `m = (i + j) / 2` für `m` \\((2 \\cdot i+1)/2\\), was in Java-Ganzzahlarithmetik gerade wieder den Wert von `i` ergibt.
    
    Gilt nun noch `!data[m]`, besteht die einzige Operation in der Schleife darin, diesen Wert wieder an `i` zuzuweisen. Das heisst, es ändert sich nichts am Zustand der Variablen. Das Programm macht keinen Fortschritt mehr, sondern befindet sich in einer Endlosschleife.
    
    `m = (i + j + 1) / 2` hingegen berechnet für `m` \\((2 \\cdot i+2)/2=i+1\\). Damit wird im Fall `!data[m]` der Wert von `i` vergrössert.
    
    Zwar gilt jetzt \\(m = j\\), aber für den Fall `data[m]` wird `j = m - 1` ausgeführt und dabei der Wert von `j` unbedingt verändert.

3.  Edge Cases:
    
    Alle korrekt implementierten Varianten der Binären Suche funktionieren in den genannten Spezialfällen korrekt.

## 3\. Effiziente Potenzberechnung

Wie viele Schleifenläufe braucht man mindestens um \\(5^{25}\\) zu berechnen? Das Resultat ist immerhin eine recht grosse Zahl (298'023'223'876'953'125). Java kann solche Zahlen nicht mehr im Typ `int` darstellen, aber der Datentyp `long` reicht aus.

Eine offensichtliche Lösung wäre, in einer Schleifenanweisung in 24 Durchläufen immer wieder mit 5 zu multiplizieren.

Tatsächlich lässt sich die Aufgabe aber auch mit deutlich weniger Schleifendurchläufen lösen.

Dazu muss Du folgenden mathematischen Zusammenhang zwischen ganzzahligen Variablen `long x`, `long b` und `int e` verwenden:

Falls \\(e\\) ungerade: \\(x \\cdot b^e = (x \\cdot b) \\cdot b^{e-1}\\)  
und falls \\(e\\) gerade: \\(x \\cdot b^e = x \\cdot (b \\cdot b)^{e / 2}\\)

Kannst Du daraus ein Programm (zum Gebrauch in einer Schleife) ableiten, dass den Wert von `e` verkleinert, den Wert von \\(x \\cdot b^e\\) aber unverändert lässt?

Jetzt musst Du nur noch wissen, dass \\(b^0 = 1\\), um daraus ein Programm mit einer Schleife zu machen, das in der Variablen `x` den Wert von \\(b^e\\) berechnet.

**Lösung**

``` rouge highlight nowrap
long power(long b, int e) {
    long x = 1;
    while (e != 0) {
        if (e % 2 != 0) {
            x = x * b;
            e = e - 1;
        } else {
            b = b * b;
            e = e / 2;
        }
    }
    return x;
}
```
