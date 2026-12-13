# W09-Rekursion-Backtracking – Uebersicht

## [Woche 9: Rekursion](https://prog1.pages.fhnw.ch/2026hs/docs/w09-rekursion-backtracking/)

[**](index.pdf)

Rekursion ist ein grundlegendes Konzept der Informatik und Mathematik, bei dem ein Problem gelöst wird, indem es in kleinere, einfachere Teilprobleme derselben Art zerlegt wird. Ein rekursiver Vorgang zeichnet sich dadurch aus, dass eine Funktion sich selbst aufruft, um eine Teilaufgabe zu bearbeiten.

Was Rekursionen sind, wie man diese anwendet und welche Algorithmen sich damit elegant lösen lassen, schauen wir diese Woche an.

### Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ verstehen, dass Methoden "sich selbst aufrufen" können und was dabei mit lokalen Variablen passiert.

  - …​ wissen, dass eine Rekursion nicht nur bei fehlendem Basisfall mit einem *Stack Overflow* abbricht, sondern auch bei sehr grosser Rekursionstiefe, und für konkrete Programme einschätzen können, ob das realistischerweise droht.

  - …​ das Zusammenspiel der wesentlichen Aspekte eines rekursiven Programms (Basisfall mit Ende-Kriterium, Fortschritt durch Verkleinerung der zu lösenden Aufgabe, Startwerte mit Fassadenmethode) verstehen und darauf achten, dass jeweils alle davon programmiert sind.

  - …​ wichtige Anwendungsgebiete rekursiver Programmierung kennen, wie *Divide and Conquer*, *Backtracking-Algorithmen* sowie *Branch-and-Bound* und diese Lösungsstrategien in bestehenden Programmen erkennen sowie selbst situationsgerecht einsetzen.

  - …​ das *Rucksack-Problem* und den Lösungsansatz mit *Pruning* erläutern können.

### Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Gemeinsame Diskussion von Lösungsansätzen zur [Vertiefungsaufgabe "Türme von Hanoi"](vertiefungsaufgaben.html#_türme_von_hanoi)

3.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

4.  Kick-Off zur [Vertiefungsaufgabe "Sudoku"](vertiefungsaufgaben.html#_sudoku)

### Zusätzliches Material

[Java-Projekt *Recursion* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/36345c19-2d93-469b-9bfa-8d1bee44d6f2/accept)

---

# W09-Rekursion-Backtracking – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w09-rekursion-backtracking/lernprogramm.html)

[**](lernprogramm.pdf)

### 1\. Motivation

#### 1.1. Karten sortieren

Du bekommst einen Stapel von Zahlenkarten und den Auftrag, die Karten gemäss den Zahlen aufsteigend zu ordnen. Das erscheint Dir als zu viel Arbeit. Deswegen suchst Du Dir zwei andere Personen, die je eine Hälfte der Karten für Dich ordnen sollen. Das ist ja weniger Arbeit und Du nimmst an, dass die Beiden diese kleineren Aufträge erledigen können.

Vielleicht machen sie es aber genauso, wie Du …​

Die sortierten Kartenstapel, die Du zurückbekommst, fügst Du zu einem gesamthaft geordneten Stapel zusammen. Dazu musst Du jede Karte nur einmal in die Hand nehmen und immer nur zwei Karten miteinander vergleichen. So etwas hast Du als `merge`-Methode für eine [Vertiefungsaufgabe in der Woche 2](../w02-dekomposition_und_invarianten/vertiefungsaufgaben.html#merge-methode) schon einmal programmiert.

#### 1.2. Dateien in einem hierarchischen Dateiverzeichnis auflisten

Dein Computer speichert alle Dateien in einem *hierarchischen Filesystem*. [Abbildung 1](#fig:folders) zeigt schematisch eine solche Verzeichnis- oder Ordnerstruktur.

Wie gehst Du vor, wenn Du eine Liste aller Dateien haben möchtest, die irgendwo in diesem Verzeichnisbaum enthalten sind?



Abbildung 1. Baumstruktur eines Filesystems mit Ordnern und Dateien. Jeder Ordner kann weitere Ordner und Dateien enthalten. (Aus Michael Freeman, Joel Ross and Ott Toomet: Technical Foundations of Informatics)

**Lösung**

Iteriere über alle Einträge im "Wurzel-Verzeichnis". Für die Einträge, die eine Datei direkt bezeichnen, füge den Namen dieser Datei der Liste hinzu. Für die Einträge, die ein weiteres Verzeichnis darstellen, lasse jemand anderen denselben Prozess ausführen, mit diesem Verzeichnis als "Wurzel-Verzeichnis".

### 2\. Rekursive Lösungen

Die in den beiden Motivations-Beispielen skizzierten Lösungsansätze folgen einer gemeinsamen Grundstruktur: Die zu lösende Aufgabe wird auf kleinere Aufgaben gleicher Art zurückgeführt, die dann wieder genauso gelöst werden, wie die ursprüngliche Aufgabe.

Statt eine Aufgabe in einem Schritt — mit einem Methodenaufruf — vollständig zu lösen, wird nur deren Grösse reduziert bzw. die Aufgabe auf kleinere Teilaufgaben aufgeteilt. Die reduzierte(n) Aufgabe(n) zu lösen ist dann ein separater Schritt.

  - Statt viele Karten zu sortieren, genügt es einen Kartenstapel zu halbieren und, nachdem jemand die Hälften sortiert hat, diese geordnet zusammenzufügen. Das ist viel einfacher, als die ursprünglich völlig ungeordneten Karten zu sortieren.

  - Es ist vergleichsweise einfach, alle Dateien eines Verzeichnisses aufzulisten, und die Unterverzeichnisse separat bearbeiten zu lassen.

Wenn Aufgaben immer kleiner werden, ist zu hoffen, dass sie irgendwann so klein sind, dass sie eine einfache offensichtliche Lösung haben.

  - Beim Sortieren ist das der Fall, wenn ein Kartenstapel leer ist oder nur noch aus einer Karte besteht. Da braucht nichts mehr geordnet zu werden.

  - Der Inhalt eines Dateiverzeichnisses lässt sich komplett auflisten, wenn keine Unterverzeichnisse darin enthalten sind.

Dieses "Zurückführen" einer Lösung auf die Lösung kleinerer Aufgaben der genau gleichen Art wird als "Rekursion" bezeichnet. Einen rekursiven Lösungsansatz für eine Aufgabe findest Du, indem Du überlegst:

1.  Wie kann die Aufgabe so verkleinert oder aufgeteilt werden, dass es genügt eine oder mehrere genau gleichartige aber kleinere Aufgaben zu lösen?

2.  Für wie kleine Aufgaben ist eine direkte Lösung einfach möglich, sodass es keine weitere Aufteilung mehr braucht?

**Aufgabe**

Wie würdest Du die Anzahl aller Dateien (Unterverzeichnisse selbst zählen hierbei nicht mit, deren Inhalt natürlich schon) in einem Dateiverzeichnisbaum wie in [Abbildung 1](#fig:folders) berechnen?

**Lösung**

Die Anzahl aller Dateien in einem Verzeichnisbaum ist die Summe der Anzahlen der Dateien jedes Unterverzeichnisses plus die Anzahl der Dateien im Wurzel-Verzeichnis selbst.

**Rekursion in Mathematik und Programmierung**

In der Mathematik wird das Konzept von Rekursion ebenfalls verwendet. Vielleicht hast Du es im Modul [Mathematische Grundlagen der Informatik (*mgli*)](https://www.fhnw.ch/de/studium/module/9813296) schon angetroffen oder wirst es demnächst dort sehen. Eine Anwendung dort ist, die Elemente einer Folge anhand vorangegangener Elemente zu *beschreiben*.

Bei der Programmierung geht es darum, ein Resultat zu *berechnen*. Dann interpretierst Du die rekursiv beschriebene Struktur als Rechenschritte: Um das \\(n\\)-te Element einer Folge zu berechnen, musst Du zunächst das \\(n-1\\)-te Element, dafür erst das \\(n-2\\)-te Element berechnen, usw.

Eine solche rekursive Beschreibung einer Folge ist eine Funktion, deren Definition ein Resultat derselben Funktion enthält. Rechnet man solche Funktionswerte aus, folgt man einem rekursiven Programm.

Die Frage nach der Anzahl von Dateien in einem Verzeichnisbaum lässt sich gut mit einer rekursiven Funktion beantworten:

Sei

  - \\(d\\) ein Datei-Verzeichnis (Directory),

  - \\(f(d)\\) die Anzahl der unmittelbar im Verzeichnis \\(d\\) enthaltenen Files und

  - \\(s(d)\\) die Menge aller unmittelbar in \\(d\\) enthaltenen Unterverzeichnisse.

Dann berechnet die Funktion \\(F(d)\\):

\\\[F(d)=f(d)+\\sum\_{v \\in s(d)}{F(v)}\\\]

die Anzahl aller Dateien im Verzeichnis \\(d\\).

Lässt sich das so in Java notieren?

``` rouge highlight nowrap
int F(File d) { // assume here `d.isDirectory()`
    int sum = 0;
    for (File e : d.listFiles()) {
        if (e.isFile()) {
            sum = sum + 1;       // to compute f(d)
        } else if (e.isDirectory()) {  // e in s(d)
            sum = sum + F(e);
        }
    }
    return sum;
}
```

### 3\. Rekursive Programmierung

#### 3.1. Selbstaufrufe von Methoden

**Frage**

Was denkst Du: Ist es erlaubt, in einer Methode einen Aufruf ebendieser Methode zu programmieren?

``` rouge highlight nowrap
int example(int x) {
    ...
    y = example(z);
    ...
    return ...;
}
```

Wenn Du das noch nie gemacht hast, fühlt es sich vermutlich seltsam an. Während Du eine Methode programmierst, ist die noch nicht fertig und kann gar nicht ausgeführt werden. Dann bereits einen Aufruf, als Teil der Lösung hinzuschreiben, ist doch seltsam …​

Allerdings: Bevor die Methode das erste Mal ausgeführt wird, wirst Du sie ja fertig programmiert haben. Sie steht dann bereit, ihre Aufgabe zu erledigen. Und in dem dann auszuführenden Programm kannst Du das durchaus verwenden, um eine Teilaufgabe erledigen zu lassen.



Abbildung 2. Methoden-Signatur als Schnittstelle zwischen Aussen- und Innensicht

[Abbildung 2](#fig:signature_as_interface) stellt die Aussensicht auf eine Methode und die Innensicht dar. Die Methodensignatur funktioniert als Schnittstelle:

  - Wenn Du eine Methode benutzt, also einen Aufruf programmierst, verwendest Du einen fertigen Baustein zur Lösung einer Aufgabe.

  - Wenn Du eine Methode programmierst, beschreibst Du den Lösungsweg für eine Aufgabe.

Gewöhnlich konzentrierst Du Dich auf eine der beiden Seiten der Schnittstelle. Ein Selbstaufruf verbindet jedoch auf zunächst ungewohnte Weise die Innensicht mit der Aussensicht. Er verwendet einen als fertig betrachteten Baustein, um eine Aufgabe zu lösen, deren Lösungsweg Du gerade erst beschreibst. Letztlich funktioniert das aber gut und es ist nur Gewöhnung, bis Dir das ganz normal erscheint.

#### 3.2. Lokale Variablen in rekursiven Methoden

**Aufgabe**

Was ist die Ausgabe bei einem Aufruf `meth1(1, 1, false)`?

``` rouge highlight nowrap
void meth1(int i, int j, boolean innerCall) {
    int k = 2 * j;
    if (innerCall) {
        i++;
        IO.println("inner: " + i + ", " + j + ", " + k);
    } else {
        i++;
        IO.println("pre: " + i + ", " + j + ", " + k);
        meth1(i, j + 1, true);
        IO.println("post: " + i + ", " + j + ", " + k);
    }
}
```

``` nowrap
pre: ___, ___, ___

inner: ___, ___, ___

post: ___, ___, ___
```

**Lösung**

``` nowrap
pre: 2, 1, 2
inner: 3, 2, 4
post: 2, 1, 2
```

Aus dem Beispiel kannst Du erkennen, dass die Variablendeklarationen zwar nur einmal im Code stehen, die Werte aber für jeden Aufruf unterschiedlich sein können. Bei der Ausführung (zur Laufzeit) wird für jede *Aufruf-Instanz* der Methode ein separater Speicherbereich verwendet.

Das gilt auch für Parameter. In der Innensicht sind das ebenfalls lokale Variablen, die beim Aufruf den Wert einer dann ausgewerteten Expression erhalten.

#### 3.3. Aufruf-Stack: Die Technik im Hintergrund

Offensichtlich wird bei jedem Methoden-Aufruf separater Speicher für die lokalen Variablen der Methode bereitgestellt. Das ist gut so, denn dadurch funktioniert die in [Abbildung 2](#fig:signature_as_interface) gezeigte Abstraktion der Methoden-Schnittstelle. Beim Aufruf einer Methode brauchst Du die lokalen Variablen innerhalb der aufgerufenen Methode nicht zu kennen, und beim Programmieren der eigentlichen Lösung brauchst Du nicht zu wissen, wo sonst noch der Name einer lokalen Variablen Deiner Methode vorkommt.

Organisiert wird der Speicher in einem *Stapel* (englisch *Stack*) von *Blöcken* (sog. *Frames*). [Abbildung 3](#fig:stack_1) zeigt den obersten Teil dieses Stacks nach dem Aufruf von `meth1(1, 1, false)`. Über den lokalen Variablen der aufrufenden Methode (rot) werden die zum Aufruf selbst gehörenden Werte gespeichert (weiss). Das sind von unten nach oben:

  - die Argumente des Aufrufs,

  - die Adresse im Programm-Speicher, an der nach Ausführung der ganzen Methode das aufrufende Programm fortgesetzt werden muss, und

  - die Speicheradresse der Basis des Stack Frames der aufrufenden Methode.

Darüber (blau) befindet sich dann Speicher für die lokalen Variablen der aufgerufenen Methode.



Abbildung 3. **Programm-Stack nach Aufruf von `meth1(1, 1, false)`**

Für *jeden* Methodenaufruf wird so ein Stack Frame angelegt. Auf diese Art gibt es für die Parameter und lokalen Variablen der Methode pro Aufruf immer einen eigenen Speicherplatz.

Das gilt natürlich auch bei einem Selbstaufruf einer Methode. [Abbildung 4](#fig:stack_2) zeigt den obersten Teil desselben Stacks nachdem `meth1` von sich selbst aufgerufen wurde.



Abbildung 4. **Programm-Stack nach rekursivem Selbst-Aufruf von `meth1`**

Unten siehst Du noch ein paar der Speicherplätze aus dem ersten Aufruf von `meth1` und die Variable `k`. Darüber liegt der Aufrufblock des rekursiven Selbstaufrufs mit den Argumenten und der Rückkehrinformation. Darüber siehst Du den Platz für die neue Instanz der Variablen `k`.

**Aufgabe**

Was ist die Ausgabe bei einem Aufruf `meth2(1, 1, false)`?

``` rouge highlight nowrap
void meth2(int i, int j, boolean innerCall) {
    if (innerCall) {
        IO.println("inner: " + i + ", " + j);
    } else {
        i++;
        IO.println("pre: " + i + ", " + j);
        meth2(i++, ++j, true);
        IO.println("post: " + i + ", " + j);
    }
}
```

``` nowrap
pre: ___, ___

inner: ___, ___

post: ___, ___
```

Was ist die Ausgabe bei einem Aufruf `meth3(new int[]{1}, false)`?

``` rouge highlight nowrap
void meth3(int[] arr, boolean innerCall) {
    if (innerCall) {
        arr[0]++;
        IO.println("inner: " + arr[0]);
    } else {
        IO.println("pre: " + arr[0]);
        meth3(arr, true);
        IO.println("post: " + arr[0]);
    }
}
```

``` nowrap
pre: ___

inner: ___

post: ___
```

Was ist die Ausgabe bei einem Aufruf `meth4(new int[]{1}, false)`?

``` rouge highlight nowrap
void meth4(int[] arr, boolean innerCall) {
    if (innerCall) {
        arr = new int[1];
        arr[0] = 42;
        IO.println("inner: " + arr[0]);
    } else {
        IO.println("pre: " + arr[0]);
        meth4(arr, true);
        IO.println("post: " + arr[0]);
    }
}
```

``` nowrap
pre: ___

inner: ___

post: ___
```

**Lösungen**

``` nowrap
pre: 2, 1
inner: 2, 2
post: 3, 2

pre: 1
inner: 2
post: 2

pre: 1
inner: 42
post: 1
```

### 4\. Bestandteile einer rekursiven Lösung

Rekursive Programmierung ist eine *Technik*, Programme zu formulieren. Du kannst diese Technik als Alternative zu Formulierungen mit Schleifen anwenden.

**Beispiel Summe von Zahlen im Array**

Statt die Summe der Elemente in einem Array mit einer Schleife zu berechnen, kannst Du das auch rekursiv programmieren. Anstelle von

``` rouge highlight nowrap
public int sumArr(int[] a) {
    int sum = 0;
    for (int i = 0; i < a.length; i++) {
        sum = sum + a[i];                       // Task
    }
    return sum;
}
```

schreibst Du dann

``` rouge highlight nowrap
public int sumArr(int[] a) {                    // Wrapper / Fassaden-Methode
    return sumArrRec(a, 0);
}

private int sumArrRec(int[] a, int i) {        // Recursive Function / Rekursive Funktion
    if (i == a.length) {                       // Base Case / Basisfall
        return 0;
    } else {
        return a[i] + sumArrRec(a, i + 1);     // Task and recursive computation of subtask
    }
}
```

**Binäre Suche**

Auch die binäre Suche lässt sich rekursiv formulieren statt mit einer Schleife. Anstelle von

``` rouge highlight nowrap
public int binarySearch(double[] a, double x) {
    int left = -1, right = a.length;            // initial values describing full task
    while (left + 1 < right) {                 // condition under which to compute further
        int m = left + (right - left) / 2;
        if (a[m] < x) {                        // task reduction
            left = m;
        } else {
            right = m;
        }
    }
    return right;
}
```

schreibst Du dann

``` rouge highlight nowrap
public int binarySearch(double[] a, double x) {  // Wrapper / Fassaden-Methode
    return binarySearchRec(a, x, -1, a.length);  // initial values describing full task
}

private int binarySearchRec(double[] a, double x, int left, int right) { // Recursive Function / Rekursive Funktion
    if (left + 1 >= right) {                      // Base Case / Basisfall
        return right;
    } else {
        int m = left + (right - left) / 2;
        if (a[m] < x) {                          // task reduction
            return binarySearchRec(a, x, m, right);     // Task and recursive call to compute subtask
        } else {
            return binarySearchRec(a, x, left, m);
        }
    }
}
```

Für diese und ähnliche Programme gibt es eigentlich keinen Grund, warum man sie mit Rekursion anstelle einer Schleife formulieren sollte. Die Beispiele eignen sich aber für einen Vergleich der beiden Formulierungsarten.

Du erkennst Ähnlichkeiten und korrespondierende Elemente in den Versionen mit Schleife bzw. mit Rekursion. (Die Code-Beispiele in Klammern sind dem vorangegangenen `binarySearch`-Beispiel entnommen.)

1.  Es braucht ein **Ende-Kriterium**, ob ein weiterer Schleifendurchlauf bzw. ein weiterer Rekursionsschritt nötig ist. Das ist das Schleifenkriterium (z. B. `while (left + 1 < right)`) bzw. der Basisfall (z. B. `if (left + 1 >= right)`). Die Lösung für den Basisfall lässt sich direkt programmieren (`return right;`) ohne weitere Rekursion. Ohne Basisfall würde eine Rekursion genauso unendlich lange laufen, wie eine Schleife ohne Ende-Kriterium.
    
    *Na ja:* Das stimmt natürlich nicht wirklich\! Weil jeder Methodenaufruf etwas Speicherplatz beansprucht und Speicher nicht unendlich gross ist, wird das rekursive Programm nach kurzer Zeit mit einem `StackOverflowError` abgebrochen. So oder so liefert es dann aber keine brauchbaren Resultate.
    
    Auch mit korrektem Basisfall kann ein `StackOverflowError` auftreten, wenn die Rekursion sehr tief wird. Bei `sumArrRec` gibt es für jedes Array-Element einen Aufruf, die Rekursionstiefe wächst also linear mit der Länge des Arrays. Für Arrays mit Millionen von Elementen reicht der Stack dann nicht mehr aus. Bei `binarySearchRec` halbiert jeder Aufruf die Aufgabe, die Tiefe wächst also nur logarithmisch: Selbst bei einer Milliarde Elementen sind es nur etwa 30 Aufrufe.

2.  Die Berechnung muss **Fortschritte** machen. Jeder Schleifendurchlauf muss die noch zu lösende Aufgabe verkleinern, im Allgemeinen durch Zuweisung neuer Werte an Variablen (z. B. `left = m;`), was den Zustand im Speicher näher an das Ziel des Programms heranbringt. Genauso muss jeder rekursive Aufruf eine kleinere noch zu lösende Aufgabe beschreiben (z. B. `binarySearchRec(a, x, m, right);`).
    
    Welche Rechenschritte es braucht, um die Lösung einer Aufgabe auf die Lösung einer kleineren Aufgabe zurückzuführen, hängt von der konkreten Aufgabe ab.

3.  Die Lösung der verkleinerten Aufgabe(n) muss ausgelöst werden. Bei Schleifen passiert das bereits automatisch durch die **Wiederholungsanweisung** selbst. In einem rekursiven Programm musst Du den oder die rekursiven Aufrufe explizit aufschreiben.
    
    Während in Schleifen einfach die veränderten Werte der Variablen für den nächsten Lauf weiterverwendet werden, muss bei Rekursion das Resultat explizit per Zuweisung gespeichert oder an den Aufrufer weitergegeben werden (`return binarySearchRec(…​);`).

4.  Die Variablen müssen zu Beginn mit den richtigen **Startwerten** initialisiert werden. Bei einer Schleife kannst Du das einfach im Programmtext *davor* hinschreiben (z. B. `int left = -1, right = a.length;`), denn dieser Programmteil ist klar ausserhalb des wiederholt ausgeführten Blocks.
    
    Bei einem rekursiven Programm fehlt dieser natürliche Ort und muss extra geschaffen werden, immer wenn es Werte braucht, die nicht vom Klienten bereits im Aufruf angegeben werden. Das ist meist nötig, da der rekursive Ablauf Parameter in der rekursiven Methode braucht, die bei jedem Rekursionsschritt fortgeschrieben werden.
    
    Wenn Du nicht möchtest, dass Benutzer Deiner Programme die Startwerte für diese Parameter korrekt setzen müssen, programmierst Du eine "Fassaden-Methode" oder "Wrapper-Methode", die mit weniger Parametern aufgerufen werden kann und dann die rekursive Methode mit den richtigen Startwerten aktiviert:
    
    ``` rouge highlight nowrap
    public int binarySearch(double[] a, double x) {
        return binarySearchRec(a, x, -1, a.length);
    }
    ```
    
    Das ist ein häufig anzutreffendes Muster bei rekursiven Programmen.

### 5\. Aufgaben rekursiv lösen

#### 5.1. Programme auf rekursiven Strukturen

Das am Anfang diskutierte Beispiel von Operationen auf einem hierarchischen Dateisystem ist typisch für Programme, die man rekursiv programmiert, weil die zu bearbeitenden Daten eine rekursive Struktur haben. Die Analyse der geschachtelten Datei-Verzeichnisse übersetzt sich fast von selbst auf eine entsprechende Programmstruktur.

Eine andere Art von Beispiel sind Grafiken, deren Struktur rekursiv ist. Probiere das an einer Aufgabe selbst aus.

**Aufgabe**

Das folgende Programm kannst Du in einem Projekt ausführen, das auf `trick17` Zugriff hat. Du kannst das Programmierprojekt zu dieser Woche (Link auf der Index-Seite) nehmen oder Du verwendest dafür eines der früheren Projekte mit `trick17`.

``` rouge highlight nowrap
import ch.trick17.gui.Gui;

double SQRT3 = Math.sqrt(3);

void main() {
    Gui gui = Gui.create("Simple Fractal", 800, 300);
    gui.open();
    drawLines(gui, 50, 250, 750, 250);
    gui.refresh();
    gui.waitUntilClosed();
}

void drawLines(Gui gui, double x1, double y1, double x2, double y2) {
    double dx = (x2 - x1) / 3;
    double dy = (y2 - y1) / 3;
    double x3 = x1 + dx * 1.5 + dy * SQRT3 / 2;
    double y3 = y1 + dy * 1.5 - dx * SQRT3 / 2;
    gui.drawLine(x1, y1, x1 + dx, y1 + dy);
    gui.drawLine(x1 + dx, y1 + dy, x3, y3);
    gui.drawLine(x3, y3, x2 - dx, y2 - dy);
    gui.drawLine(x2 - dx, y2 - dy, x2, y2);
}
```

Wenn Du das Programm ausführst, zeichnet die Methode `drawLines` ein Bild mit 4 gleich langen Linien ([Abbildung 5](#fig:fractal0)). Die Figur verbindet die beiden als Parameter angegebenen Punkte \\((x1, y1)\\) und \\((x2, y2)\\). Probiere es aus\!



Abbildung 5. **Grundfigur (Level 1)**

Zeichnet man anstelle jeder Linie eine auf ein Drittel verkleinerte Figur genau derselben Art, entsteht das in [Abbildung 6](#fig:fractal1) gezeigte Bild.



Abbildung 6. **Jede Linie der Grundfigur ersetzt durch vier (kürzere) Linien der gleichen Form (Level 2)**

Ersetzt man auch darin jede Linie durch eine gleichartige Figur und dann wieder und wieder, entsteht irgendwann die Figur in [Abbildung 7](#fig:fractal2).

Ändere die Methode `drawLines` so ab, dass sie das Bild aus [Abbildung 7](#fig:fractal2) zeichnet. Orientiere Dich bei Deinen Überlegungen an den aus den beiden Beispielen oben zusammengetragenen Aspekten von rekursiven Programmen. Wie kannst Du die Tiefe der Rekursion (d. h. die Anzahl rekursiver Aufrufe oder umgekehrt das Ende der Rekursion) beeinflussen?



Abbildung 7. **Fraktale Kurve (Level 6)**

**Lösung**

Die Tiefe der Rekursion lässt sich mit einem zusätzlichen Parameter `level` steuern. Dieser Parameter wird in der internen Methode `drawLinesRec` definiert. Die ursprüngliche Methode `drawLines` dient als Fassade und startet die Rekursion mit einem festen Startwert:

``` rouge highlight nowrap
void drawLines(Gui gui, double x1, double y1, double x2, double y2) { // Fassade
    drawLinesRec(gui, x1, y1, x2, y2, 6);
}

void drawLinesRec(Gui gui, double x1, double y1, double x2, double y2, int level) {
    if (level == 0) {                                        // base case
        gui.drawLine(x1, y1, x2, y2);
    } else {
        double dx = (x2 - x1) / 3;
        double dy = (y2 - y1) / 3;
        double x3 = x1 + dx * 1.5 + dy * SQRT3 / 2;
        double y3 = y1 + dy * 1.5 - dx * SQRT3 / 2;
        drawLinesRec(gui, x1, y1, x1 + dx, y1 + dy, level - 1);
        drawLinesRec(gui, x1 + dx, y1 + dy, x3, y3, level - 1);
        drawLinesRec(gui, x3, y3, x2 - dx, y2 - dy, level - 1);
        drawLinesRec(gui, x2 - dx, y2 - dy, x2, y2, level - 1);
    }
}
```

Jeder der vier `gui.drawLine`-Aufrufe im vorgegebenen Programm wird durch einen rekursiven Aufruf mit denselben Endpunkten ersetzt. Nur im Basisfall (`level == 0`) werden die Linien tatsächlich gezeichnet. Die Tiefe der Rekursion lässt sich durch den Startwert im Fassaden-Aufruf (hier `6`) einstellen.

#### 5.2. Divide and Conquer

Als [Motivations-Beispiel](#mergesort) am Anfang dieses Lernprogramms hast Du eine rekursiv auszuführende Form von *Mergesort* gesehen. Die Grundidee ist, die zu sortierenden Elemente in zwei gleich grosse Gruppen zu teilen, was die zu lösende Aufgabe schnell verkleinert, vor allem, wenn man das ein paar mal wiederholt.

Statt dass Du überlegen musst, wie Du viele Elemente sortieren kannst, brauchst Du nur ein Programm, das zwei bereits geordnete Sequenzen zusammenführt. Das ist nicht nur einfacher zu programmieren, es ist als \\(O(n)\\)-Prozess auch effizient.

**🤓 Kurzer Exkurs in die asymptotische Komplexität …​**

Der Laufzeitaufwand für *Insertionsort* und *Selectionsort* liegt im Mittel sowie im schlimmsten Fall in \\(O(n^2)\\).

Wird nur eine Hälfte von \\(n\\) Elementen geordnet, reduziert sich die Laufzeit auf ein Viertel, denn \\((\\frac{n}{2})^2 = \\frac{n^2}{4}\\). Um beide Hälften zu ordnen, braucht es \\(\\frac{2}{4} = \\frac{1}{2}\\) des Aufwands für \\(n\\) Elemente. Allerdings müssen diese beiden sortierten Hälften noch mit Aufwand \\(n\\) wieder zusammengefügt werden. Es gilt aber: \\(\\frac{n^2}{2} + n \< n^2\\), falls \\(n \> 2\\) (also in jedem Fall für "grosse Werte" von \\(n\\)). Bereits ein einziger solcher Halbierungs- und Merge-Schritt reduziert also den Aufwand gegenüber einer quadratischen Lösung.

Setzt man das Teilen und Lösen der kleineren Probleme fort, konsolidiert sich auch die Zeitersparnis. Tatsächlich ist der asymptotische Aufwand für *Mergesort* \\(O(n \\cdot \\log(n))\\), im Mittel wie im Worst Case.

Eine solche Strategie wird als "Teilen und Beherrschen", lateinisch "Divide et Impera" oder englisch "Divide and Conquer" bezeichnet.

Um eine Aufgabe mit "Divide and Conquer" zu lösen, brauchst Du

1.  die Möglichkeit, die Aufgabe in kleinere Aufgaben genau derselben Art aufzuteilen,

2.  ein Verfahren, um aus den Lösungen der kleineren Aufgaben die Lösung der ganzen Aufgabe zusammenzusetzen und

3.  eine Möglichkeit, kleine Aufgaben direkt zu lösen (Basisfall).

Diese Elemente übersetzen sich dann direkt auf die entsprechenden Aspekte der rekursiven Programmierung.

Bereits im Alten Rom wurden übrigens eroberte Territorien in kleine, gut überschaubare und vor allem leichter verwaltbare Provinzen aufgeteilt. Die Strategie als solche ist also alt, die Bezeichnung [Divide et Impera](https://de.wikipedia.org/wiki/Divide_et_impera) entstand aber wohl erst später.

#### 5.3. Alle Kombinationen testen: das Rucksack-Problem

Eine rekursive Strategie eignet sich auch, um alle Kombinationen unabhängig zu treffender Entscheidungen aufzuzählen.

Ein beliebtes Illustrations-Beispiel ist das "Knapsack-Problem" oder auf Deutsch "Rucksack-Problem":  
Stell Dir vor, Du musst einen Rucksack mit möglichst wertvollen Gegenständen beladen, ohne dass er so schwer wird, dass Du ihn nicht mehr tragen kannst. Welche Gegenstände, mit je unterschiedlichem Wert und Gewicht packst Du ein?

Für eine exakte Lösung musst Du eine Maximumsuche für den Wert jeder möglichen Kombination von Gegenständen berechnen, deren Gesamtgewicht nicht zu hoch ist.

Betrachte dieses konkrete Beispiel mit vier Gegenständen:

| Gegenstand | Index i | Gewicht \\(g\_i\\) | Wert \\(w\_i\\) |
| ---------- | ------- | ------------------ | --------------- |
| ●          | 0       | 7                  | 70              |
| ▲          | 1       | 6                  | 54              |
| ◆          | 2       | 5                  | 50              |
| ■          | 3       | 3                  | 24              |

Welche Gegenstände sollen in den Rucksack eingepackt werden, um einen möglichst hohen Gesamtwert zu erreichen, *ohne das Gewicht von 9 zu überschreiten*?

Gegenstand Nummer 0 (●) ist am wertvollsten. Soll man ihn mitnehmen? Leider ist sein Gewicht so hoch, dass jeder weitere Gegenstand dazu bereits zu einem Rucksack-Gewicht von mehr als 9 führt. Vielleicht ist es ja besser, mehrere leichtere Gegenstände einzupacken?

[Abbildung 8](#table:knapsack.empty) zeigt, wie der Reihe nach für je einen Gegenstand die Varianten "liegen lassen" und "einpacken" ausprobiert werden können. Das führt letztlich in den hinteren Spalten zur Aufzählung aller möglichen *Kombinationen* von eingepackten Gegenständen. Zu all diesen Kombinationen kannst Du Gesamtwert und Gesamtgewicht bestimmen und so die eigentliche Aufgabe lösen.



Abbildung 8. **Visualisierung der Entscheidungen für das Rucksack-Problem. Grüne Pfeile bedeuten "Gegenstand einpacken", rote Pfeile bedeuten "Gegenstand nicht einpacken".**

**Aufgabe**

Ergänze in [Abbildung 8](#table:knapsack.empty) für jede Kombination das Gesamtgewicht \\(\\sum g\_i\\) und den Gesamtwert \\(\\sum w\_i\\). Welche Kombinationen sind zu schwer? Welche Kombination ist die beste Lösung des Rucksack-Problems?

**Lösung**

| Eingepackt | \\(\\sum g\_i\\) | \\(\\sum w\_i\\) | Gewicht ≤ 9 |
| ---------- | ---------------- | ---------------- | ----------- |
| –          | 0                | 0                | ✓           |
| ■          | 3                | 24               | ✓           |
| ◆          | 5                | 50               | ✓           |
| ◆■         | 8                | 74               | ✓           |
| ▲          | 6                | 54               | ✓           |
| **▲■**     | **9**            | **78**           | ✓           |
| ▲◆         | 11               | 104              | ✗           |
| ▲◆■        | 14               | 128              | ✗           |
| ●          | 7                | 70               | ✓           |
| ●■         | 10               | 94               | ✗           |
| ●◆         | 12               | 120              | ✗           |
| ●◆■        | 15               | 144              | ✗           |
| ●▲         | 13               | 124              | ✗           |
| ●▲■        | 16               | 148              | ✗           |
| ●▲◆        | 18               | 174              | ✗           |
| ●▲◆■       | 21               | 198              | ✗           |

Die beste Lösung ist ▲■ mit Gewicht 9 und Wert 78. Der wertvollste Gegenstand ● gehört also nicht dazu.

Das Aufzählen aller Kombinationen lässt sich als rekursives Programm formulieren:

  - Für einige Gegenstände (Index 0 bis `i`-1) sei bereits entschieden, ob sie in der aktuellen "Rucksack-Version" eingepackt werden.

  - Für den Gegenstand mit Index `i` hast Du zwei Möglichkeiten: Du kannst ihn liegen lassen oder einpacken.

  - Für beide Möglichkeiten möchtest Du alle möglichen Kombinationen der restlichen Gegenstände mit Index ab `i`+1 ausprobieren. Das kannst Du mit einem rekursiven Selbstaufruf erreichen.

Diese Idee ist in folgendem Java Code vorbereitet. Du musst nur noch den rekursiven Teil, die Methode `pack`, fertig programmieren. [Abbildung 9](#fig:knapsack_single_step) zeigt einen Ausschnitt aus dem Baum in [Abbildung 8](#table:knapsack.empty). Die Methode `pack` muss genau so einen Ausschnitt abbilden.



Abbildung 9. **Entscheidung über Gegenstand mit Nummer i im Rucksack**

**Aufgabe**

Programmiere die Methode `pack`:

``` rouge highlight nowrap
// task description
private int[] weights = {7, 6, 5, 3};
private int[] values = {70, 54, 50, 24};
private int maxWeight = 9;

// knapsack state
private int currWeight = 0;
private int currValue = 0;
private int maxValue = 0;

void main() {
    IO.println(maxValue());
}

private int maxValue() {            // Fassade
    currWeight = 0;                 // Knapsack init
    currValue = 0;
    maxValue = 0;
    pack(0);                        // start recursion with item 0
    return maxValue;
}

private void pack(int i) {          // decide on item i
    // TODO: Base Case: no more items to consider
    {
        // TODO: continue process without item i
        // TODO: continue process with item i
    }
}

// helper methods to load / unload item
private void loadItem(int i) {
    currWeight = currWeight + weights[i];
    currValue = currValue + values[i];
}

private void unloadItem(int i) {
    currWeight = currWeight - weights[i];
    currValue = currValue - values[i];
}
```

**Lösung**

``` rouge highlight nowrap
private void pack(int i) {          // decide on item i
    if (i == weights.length) {      // everything decided, evaluate combination
        if (currWeight <= maxWeight && currValue > maxValue) {
            maxValue = currValue;
        }
    } else {
        pack(i + 1);
        loadItem(i);
        pack(i + 1);
        unloadItem(i);
    }
}
```

Zusatzfrage: Wieso braucht es in `pack` einen Aufruf von `unloadItem(i)`?

**Lösung der Zusatzfrage**

Die rekursive Methode `pack` ist so programmiert, dass davon ausgegangen wird, dass ein *rekursiver Selbstaufruf* den Rucksack *unverändert* lässt bzw. eben alle Änderungen am Rucksack wieder rückgängig macht. Oder anders gesagt: Die Annahme ist, dass der Rucksack nach `pack(i + 1)` genauso aussieht wie vorher.

Deswegen ist `pack` verpflichtet, am Ende der Methode den Zustand vom Anfang wieder herzustellen.

Das ist ein Beispiel, wie Vor- und Nachbedingungen sich auf Innen- und Aussensicht auswirken und bei rekursiven Programmen eine direkte Verbindung schaffen.

#### 5.4. Pruning

Im [vorherigen Abschnitt](#sec_knapsack) stand im Vordergrund, *alle* Kombinationen auswählbarer Gegenstände aufzuzählen. Erst im Basisfall der Rekursion wird die Auswahl bewertet.

Wenn die Anzahl der Gegenstände zunimmt, wird das Verfahren rasch langsamer. Du kannst Dir das relativ leicht überlegen:  
Für die Entscheidung, ob der Gegenstand mit Index 0 eingepackt werden soll, gibt es zwei Möglichkeiten. In jedem dieser beiden Fälle gibt es zwei weitere Möglichkeiten: nämlich zu entscheiden, ob der Gegenstand mit Index 1 eingepackt werden soll. Das lässt sich so für alle \\(n\\) Gegenstände überlegen. Die Anzahl aufgezählter Fälle ist daher \\(2^n\\).

Es handelt sich hier also um einen exponentiellen \\(O(2^n)\\)-Algorithmus\!

Das lässt sich zwar nicht grundsätzlich verbessern, aber je nach Datenlage doch deutlich abmildern, indem Du darauf verzichtest, Wege im Baum der [Abbildung 8](#table:knapsack.empty) zu verfolgen, bei denen klar ist, dass sie zu keinem Erfolg führen können. Beim Rucksack-Problem ist das offensichtlich der Fall, wenn das Gewicht des Rucksacks bereits zu gross geworden ist. Zumindest, wenn es keine Gegenstände mit negativem Gewicht wie Heliumballone gibt, kann der Rucksack ja nicht mehr leichter werden und sein Wert das Resultat nicht beeinflussen. [Abbildung 10](#figure:knapsack.pruning) zeigt das für unser konkretes Beispiel.



Abbildung 10. **Visualisierung der Entscheidungen für das Rucksack-Problem. Grüne Pfeile bedeuten "Gegenstand einpacken", rote Pfeile bedeuten "Gegenstand nicht einpacken", lila Pfeile bedeuten: Rucksack wird zu schwer, Weg wird nicht weiterverfolgt.**

Je früher so ein Fall einer Gewichtsüberschreitung eintritt, desto grössere *Teilbäume* können aus dem Gesamtbild herausgeschnitten werden.

Das *Abschneiden* von Ästen oder ganzen Teilbäumen aus einem nach Lösungen abzusuchenden Baum bezeichnet man als *Pruning*.

**Frage**

Wo und wie würdest Du einen entsprechenden Teilabbruch der Suche in Deine Lösung [der Rucksack-Aufgabe](#task_knapsack) einbauen?

**Lösung**

Sobald der Rucksack zu schwer ist, braucht `pack` nichts mehr zu tun. Am einfachsten lässt sich das zu Beginn der Methode prüfen, zusammen mit dem Basisfall:

``` rouge highlight nowrap
private void pack(int i) {
    if (i == weights.length) {
        ...                                 // evaluate combination as before
    } else if (currWeight <= maxWeight) {   // too heavy: skip whole subtree
        pack(i + 1);
        loadItem(i);
        pack(i + 1);
        unloadItem(i);
    }
}
```

Die Überschreitung wird erst erkannt, nachdem der Gegenstand eingepackt und `pack(i + 1)` aufgerufen wurde. Ab dort werden aber keine weiteren Gegenstände mehr ausprobiert.

Alternativ kann schon vor dem Einpacken geprüft werden, ob der Gegenstand noch Platz hat:

``` rouge highlight nowrap
    } else {
        pack(i + 1);
        if (currWeight + weights[i] <= maxWeight) {
            loadItem(i);
            pack(i + 1);
            unloadItem(i);
        }
    }
```

So wird der Rucksack nie zu schwer und die Gewichtsprüfung im Basisfall ist überflüssig.

Um einen *Baum von Möglichkeiten* abzusuchen, wobei die Verzweigungen jeweils durch eine zu fällende Entscheidung entstehen, eignet sich ein rekursives Programm dann, wenn diese Entscheidungen immer gleicher Art sind.

*Pruning* bedeutet, bei Entscheidungen, die zur Folge haben, dass dann das Ziel der Suche als Ganzes nicht mehr erfüllt werden kann, die weiteren nachgelagerten Entscheidungsmöglichkeiten nicht mehr in Betracht gezogen werden. Es wird also der entsprechende *Teilbaum* von der weiteren Suche ausgeschlossen. Stattdessen wird sofort zu einer Alternative der eben gefällten Entscheidung gewechselt.

Dieser Ausschluss ganzer Teilbäume kann den Laufzeitaufwand deutlich spürbar reduzieren bzw. das Lösungsverfahren überhaupt erst praktikabel machen.

Du könntest auch noch einen Schritt weitergehen und neben der Prüfung des Rucksack-Gewichts eine *zweite Pruning-Regel* einführen: Die Suche soll auch dann abbrechen, wenn ein Teilbaum zwar gültige Lösungen enthält, aber keine, die *besser sein kann als die beste bisher gefundene*.

Dazu braucht es eine *obere Schranke* (englisch *bound*) für den Wert, der in einem Teilbaum noch erreichbar ist.

Eine einfache obere Schranke für den noch erreichbaren Rucksackwert ist der aktuelle Wert plus die Werte *aller* noch nicht entschiedenen Gegenstände, die *einzeln* noch ins Restgewicht passen. Das zu prüfen ist allerdings ein \\(O(n)\\)-Schritt bei jedem Aufruf von `pack`.

Im Beispiel: Ist ● eingepackt, bleibt noch ein Restgewicht von 2. Kein weiterer Gegenstand passt, die Schranke ist also 70. Da zu diesem Zeitpunkt bereits die Kombination ▲■ mit Wert 78 gefunden wurde, kann der ganze Teilbaum unter ● sofort übersprungen werden.

Wird nicht nur *irgendeine Lösung* gesucht, sondern eine *optimale Lösung*, wie der maximale Wert beim Rucksack-Problem, kann man *Pruning* einsetzen, um Teilbäume abzuschneiden, sobald erkennbar ist, dass darin keine *bessere* Lösung als die bereits bekannte mehr erreichbar ist.

Dann spricht man auch von *Branch-and-Bound*-Verfahren.

Probiere das in der [Basisaufgabe](basisaufgaben.html#_branch_and_bound_beim_rucksack_problem) zu Branch and Bound aus.

#### 5.5. Backtracking

Wird nur eine einzige Lösung gesucht und *Pruning* benutzt, sobald erkennbar ist, dass eine Entscheidung eine Lösung verhindert, sodass man diese Entscheidung *zurücknehmen* muss, spricht man auch von *Backtracking*.

Wenn Du schon einmal ein anspruchsvolles Sudoku gelöst hast, wirst Du das schon selbst ausprobiert haben. Bei solchen anspruchsvollen Rätseln kann man meist nicht für alle Felder eindeutig erkennen, welche Werte sie enthalten müssen. Stattdessen entsteht irgendwann eine Situation, wie sie [Abbildung 11](#fig:sudoku_1) zeigt. Die schwarzen Zahlen sind die Vorgabe des Rätsels, die roten Zahlen konnten eindeutig ergänzt werden. In den Feldern, in denen mehrere kleine Zahlen stehen, erscheinen alle diese Zahlen möglich.



Abbildung 11. **Sudoku, nachdem alle fix erschliessbaren Felder gefüllt wurden (schwarz: Originalrätsel, rot: erschlossene Zahlen)**

In einer solchen Situation bleibt Dir nichts anderes übrig, als einen Versuch zu starten und in einem der Felder einen möglichen Wert auszuprobieren. [Abbildung 12](#fig:sudoku_2) zeigt, was passiert, wenn Du in der obersten Reihe im sechsten Feld der 1 den Vorzug gibst. Nachdem Du konsequent daraus ableitbar weitere Felder gefüllt hast, bleibt für ein Feld kein möglicher Wert mehr übrig. Das Rätsel ist so nicht lösbar. In der Mathematik würdest Du das einen *Beweis durch Widerspruch* nennen.



Abbildung 12. **Widerspruch nach Annahme, dass das sechste Feld in oberster Reihe 1 enthält.**

Damit weisst Du, dass im sechsten Feld in der obersten Reihe keine 1 stehen darf. Du kannst also die alternative Zahl 5 einsetzen. Vorher musst Du aber in allen Feldern, in denen Du aufgrund Deiner Annahme einen Wert eingesetzt hattest, den vorherigen Zustand wieder herstellen. So wie Du nach Deiner Annahme Schritt für Schritt Zahlen für Felder abgeleitet hast, musst Du jetzt beim *Zurückgehen* die vorherigen Werte wieder restaurieren. Das riecht nach einem rekursiven Programm: Wie beim [Rucksack-Problem](#sec_knapsack) muss erst eine Entscheidung getroffen, dann das restliche Rätsel vervollständigt werden, und anschliessend (vielleicht) wieder der vorherige Zustand hergestellt werden.

[Abbildung 13](#fig:sudoku_3) zeigt die tatsächliche Lösung des Rätsels.



Abbildung 13. **Fertig gelöstes Sudoku**

In den Vertiefungsaufgaben kannst Du das ausprobieren und einen ganzen Sudoku-Solver auf der Basis von Backtracking programmieren.

---

# W09-Rekursion-Backtracking – Basisaufgaben

## [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w09-rekursion-backtracking/basisaufgaben.html)

[**](basisaufgaben.pdf)

### 1\. Umformungsaufgaben

Schreibe die folgenden Programme in eine rekursive Form um.

Aufgabe 1

``` rouge highlight nowrap
public int[] addArr(int[] a, int[] b) {
    assert a.length == b.length : "length of a and b has to match";

    int[] c = new int[a.length];
    for (int i = 0; i < a.length; ++i) {
        c[i] = a[i] + b[i];
    }

    return c;
}
```

**Lösung 1**

``` rouge highlight nowrap
public int[] addArr(int[] a, int[] b) {
    assert a.length == b.length : "length of a and b has to match";

    int[] c = new int[a.length];
    addRec(a, b, c, 0);
    return c;
}

private void addRec(int[] a, int[] b, int[] c, int i) {
    if (i == a.length) {
        return;
    } else {
        c[i] = a[i] + b[i];
        addRec(a, b, c, i + 1);
    }
}
```

oder kurz

``` rouge highlight nowrap
private void addRec(int[] a, int[] b, int[] c, int i) {
    if (i < a.length) {
        c[i] = a[i] + b[i];
        addRec(a, b, c, i + 1);
    }
}
```

Aufgabe 2

``` rouge highlight nowrap
public int findMax(int[] a) {
    int max = Integer.MIN_VALUE;
    for (int i = 0; i < a.length; i++) {
        if (a[i] > max) {
            max = a[i];
        }
    }
    return max;
}
```

**Lösung 2**

``` rouge highlight nowrap
public int findMax(int[] a) {
    return findMaxRec(a, 0, Integer.MIN_VALUE);
}

private int findMaxRec(int[] a, int i, int max) {
    if (i == a.length) {
        return max;
    } else {
        return findMaxRec(a, i + 1, Math.max(max, a[i]));
    }
}
```

oder mit einem echt rekursiv gedachten Lösungsansatz:  
*Der maximale Wert in `a` bis und mit Index `i` ist  
das Maximum von `a[i]` und  
dem maximalen Wert in `a` bis und mit Index `i - 1`.*

``` rouge highlight nowrap
public int findMax(int[] a) {
    return a.length > 0 ? findMaxRec(a, a.length - 1) : Integer.MIN_VALUE;
}

private int findMaxRec(int[] a, int i) {
    if (i == 0) {
        return a[0];
    } else {
        return Math.max(a[i], findMaxRec(a, i - 1));
    }
}
```

Aufgabe 3

``` rouge highlight nowrap
public String reverse(String s) {
    String res = "";
    for (int i = s.length() - 1; i >= 0; i--) {
        res += s.charAt(i);
    }
    return res;
}
```

**Lösung 3**

``` rouge highlight nowrap
public String reverse(String s) {
    return reverseRec(s, s.length() - 1, "");
}

private String reverseRec(String s, int i, String res) {
    if (i < 0) {
        return res;
    } else {
        res += s.charAt(i);
        return reverseRec(s, i - 1, res);
    }
}
```

oder mit einem echt rekursiv gedachten Lösungsansatz:  
*Der umgekehrte String in `s` ab Index `i` ist  
der umgekehrte String in `s` ab Index `i + 1`  
konkateniert mit dem Zeichen `s[i]`.*

``` rouge highlight nowrap
public String reverse(String s) {
    return reverseRec(s, 0);
}

private String reverseRec(String s, int i) {
    if (i == s.length()) {
        return "";
    } else {
        return reverseRec(s, i + 1) + s.charAt(i);
    }
}
```

### 2\. Stack untersuchen

Zu der iterativen Version aus der [Aufgabe 3](#aufgabe::3) gibt Dir jede anständige IDE den Hinweis: **String concatenation += in a loop**. Was bedeutet das?

Verwende den [Java Visualizer](https://cscircles.cemc.uwaterloo.ca/java_visualize) für diese Aufgabe. Wähle dazu dort die Option «*Show String/Integer/etc objects, not just values*»:



<table>
<colgroup>
<col style="width: 50%" />
<col style="width: 50%" />
</colgroup>
<tbody>
<tr class="odd">
<td><em></em></td>
<td><div class="paragraph">
<p>Der Java Visualizer verwendet eine ältere Java-Version und braucht deswegen ein vollständiges Programm mit einer Klasse und einer klassischen <code>main</code>-Methode. Füge die zu untersuchende Methode in diese Vorlage ein:</p>
</div>
<div class="listingblock">
<div class="content">
<pre class="rouge highlight nowrap"><code>public class Main {
    public static void main(String[] args) {
        System.out.println(new Main().reverse(&quot;hallo&quot;));
    }

    // insert reverse (and reverseRec) here
}</code></pre>
</div>
</div></td>
</tr>
</tbody>
</table>

1.  Kopiere zunächst die iterative Programm-Version in den Java Visualizer und lasse das Programm ausführen. Erkennst Du etwas Verdächtiges?

2.  Kopiere nun die rekursive Version in den Java Visualizer und lasse sie ausführen. Erkennst Du jetzt etwas Verdächtiges?

3.  Implementiere je eine iterative und eine rekursive Version, die von diesem Problem nicht betroffen sind.

**Lösung**

1.  Nein 😇

2.  Da Strings unveränderlich (*immutable*) sind, wird bei jeder Konkatenation ein neues String-Objekt erzeugt. Im Java Visualizer siehst Du deutlich, dass jeder Aufruf von `reverseRec` seinen eigenen String `res` festhält. Bis der Basisfall erreicht ist, existieren gleichzeitig \\(n+1\\) Strings, wenn \\(n\\) die Länge des ursprünglichen Strings ist.
    
    Für einen Aufruf mit `"hallo"` erhältst Du:  
    `""`  
    `"o"`  
    `"ol"`  
    `"oll"`  
    `"olla"`  
    `"ollah"`
    
    Diese Strings sind zusammen \\(0 + 1 + \\ldots + n\\) Zeichen lang. Das entspricht einem Speicherbedarf in \\(O(n^2)\\).
    
    In der iterativen Version werden dieselben Strings ebenfalls erzeugt. Der Visualizer zeigt sie aber nicht, weil `res` jeweils mit dem neuen String überschrieben wird und der alte nicht mehr gebraucht wird. Gleichzeitig im Speicher sind dort also nur wenige Strings. Das Problem ist hier die Laufzeit: Bei jeder Konkatenation werden alle bisherigen Zeichen kopiert, insgesamt also \\(O(n^2)\\) Zeichen. Genau davor warnt die IDE. Für kurze Strings sagt die asymptotische Komplexität allerdings wenig über die tatsächliche Laufzeit aus.

3.  Du kannst anstelle der String-Variablen den Typ `StringBuilder` verwenden, oder ein `char[]` in geeigneter Länge.

Iterative Version

``` rouge highlight nowrap
public String reverse(String s) {
    StringBuilder res = new StringBuilder();
    for (int i = s.length() - 1; i >= 0; i--) {
        res.append(s.charAt(i));
    }
    return res.toString();
}
```

Rekursive Version

``` rouge highlight nowrap
public String reverse(String s) {
    StringBuilder res = new StringBuilder();
    reverseRec(s, s.length() - 1, res);
    return res.toString();
}

private void reverseRec(String s, int i, StringBuilder res) {
    if (i >= 0) {
        res.append(s.charAt(i));
        reverseRec(s, i - 1, res);
    }
}
```

### 3\. Branch and Bound beim Rucksack-Problem

Im Lernprogramm hast Du das Rucksack-Problem kennengelernt. In der Beispielaufgabe war aus vier Gegenständen die wertvollste Kombination mit einem Gesamtgewicht von höchstens 9 zu finden.

Hier nochmals die Tabelle aus dem Lernprogramm:

| Gegenstand | Index i | Gewicht \\(g\_i\\) | Wert \\(w\_i\\) |
| ---------- | ------- | ------------------ | --------------- |
| ●          | 0       | 7                  | 70              |
| ▲          | 1       | 6                  | 54              |
| ◆          | 2       | 5                  | 50              |
| ■          | 3       | 3                  | 24              |

Als Teil des Lernprogramms hast Du einen *Brute-Force-Ansatz* implementiert. Dabei wurden *alle* möglichen Kombinationen von Gegenständen abgesucht.

In einer weiteren Frage hast Du überlegt, wie Du diesen Ansatz mit *Pruning* bei zu schwer gewordenem Rucksack verfeinern kannst. Wenn Du das noch nicht gemacht hast, erweitere Dein ursprüngliches Programm damit.

Programmiere nun eine weitere Variante mit der im Lernprogramm beschriebenen [*Pruning*-Regel für *Branch and Bound*](lernprogramm.html#branch_and_bound).

Für die Berechnung des jeweils aktuellen *Bounds* programmierst Du am besten eine eigene Methode `int bound(int i)`.

**Lösung**

``` rouge highlight nowrap
// task description
private int[] weights = {7, 6, 5, 3};
private int[] values = {70, 54, 50, 24};
private int maxWeight = 9;

// knapsack state
private int currWeight = 0;
private int currValue = 0;
private int maxValue = 0;

void main() {
    IO.println(maxValue());
}

private int maxValue() {            // Fassade
    currWeight = 0;                 // Knapsack init
    currValue = 0;
    maxValue = 0;
    pack(0);                        // start recursion with item 0
    return maxValue;
}

private void pack(int i) {          // decide on item i
    if (i == weights.length) {      // everything decided, evaluate combination
        if (currWeight <= maxWeight && currValue > maxValue) {
            maxValue = currValue;
        }
    } else if (currWeight <= maxWeight && bound(i) > maxValue) {
        pack(i + 1);
        loadItem(i);
        pack(i + 1);
        unloadItem(i);
    }
}

private void loadItem(int i) {
    currWeight = currWeight + weights[i];
    currValue = currValue + values[i];
}

private void unloadItem(int i) {
    currWeight = currWeight - weights[i];
    currValue = currValue - values[i];
}

private int bound(int i) {
    int value = currValue;
    for (int j = i; j < weights.length; j++) {
        if (currWeight + weights[j] <= maxWeight) {
            value += values[j];
        }
    }
    return value;
}
```

---

# W09-Rekursion-Backtracking – Vertiefungsaufgaben

## [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w09-rekursion-backtracking/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

### 1\. Türme von Hanoi

*Türme von Hanoi* ist eine klassische Aufgabe, um einen rekursiven Lösungsansatz zu studieren.

Es gibt drei Stapel (im Bild Stäbe): *A*, *B* und *C*. Auf dem Stapel *A* liegen `n` Scheiben, die von unten nach oben immer kleiner werden. Ziel ist es, alle Scheiben von *A* nach *C* zu bewegen — unter Verwendung von *B* als Hilfsstapelplatz.

Dabei gelten diese Regeln:

  - Es darf immer nur eine Scheibe gleichzeitig bewegt werden.

  - Es darf nur die oberste Scheibe eines Stapels bewegt werden.

  - Es darf nie eine grössere Scheibe auf einer kleineren liegen.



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

### 2\. Mergesort Top-Down

Programmiere ein rekursives *Top-Down*-Verfahren von Mergesort, das so abläuft, wie im Abschnitt [Motivation](lernprogramm.html#_motivation) im Lernprogramm beschrieben. Ergänze dazu zur Rekapitulation dieses Bild:



In Woche 2 hast Du bereits eine `merge`-Methode programmiert, die Du für diese Aufgabe unverändert verwenden kannst, und eventuell auch Bottom-Up-Mergesort. Da das Verhalten der beiden Varianten von *Mergesort* von aussen betrachtet identisch ist, kannst Du das Programmierprojekt aus Woche 2 und auch die Tests darin wiederverwenden. Du findest den Link darauf auf der [Index-Seite von Woche 2](../w02-dekomposition_und_invarianten/index.html).

1.  Analysiere die Speicher- und Laufzeitkomplexität von Mergesort.

2.  Mini-Challenge: Kommst Du auf ein smartes Verfahren, um den aufgewendeten Zusatzspeicher auf die Hälfte zu verkleinern?

### 3\. Rekursive Figuren zeichnen

In dieser Aufgabe geht es darum, rekursiv Figuren zu zeichnen. Es gibt diese sogenannten [Fraktale](https://de.wikipedia.org/wiki/Fraktal) in allen möglichen Formen.

Ziel ist es, folgende Formen zu zeichnen:



Im Package ….fractal in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation.

1.  Schaue Dir zunächst die Klasse `Fractal` an und mache Dich vertraut mit dem Code in der `main`-Methode.

2.  Implementiere die beiden `draw`-Methoden in den Klassen `Boxes` und `Triangles`. Die Fassade für beide Implementationen ist bereits mit Werten, welche auf eine Fenstergrösse von 800 × 800 Pixel passen, vorgegeben. Falls Du die Fenstergrösse verändern möchtest, denke daran, diese Werte auch anzupassen.

### 4\. Knapsack: n gleiche Gegenstände zur Auswahl

Im Lernmaterial hast Du das Rucksack-Problem gesehen und programmiert. Diese Aufgabe ist eine erweiternde Variante davon: Jeder Gegenstand ist nicht nur einmal, sondern in `n` Exemplaren vorhanden, kann also auch bis zu `n`-mal eingepackt werden.

Im Package ….knapsack in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation.

In welche Komplexitätsklasse fällt diese Variante des Knapsack-Problems?

### 5\. Sudoku

In der letzten Vertiefungsaufgabe geht es darum, ein Sudoku mit einem Backtracking-Algorithmus zu lösen.

Im Package ….sudoku in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation.



1.  Falls Du Sudoku nicht kennst, mach Dich vertraut mit den [Regeln](https://sudoku.com/de/wie-man-spielt/sudoku-regeln-fur-komplette-anfanger/)

2.  Implementiere die Methode `solved` in ….sudoku/solver/SudokuSolverImpl.java

3.  Überlege Dir, wie Du statt das Sudoku "nur" zu lösen, die Anzahl Lösungen zählen kannst.

4.  Implementiere Deine Überlegungen in der Methode `nofSolutions`.
