# W05-O-Notation – Uebersicht

## [Woche 5: Asymptotische Komplexität & O-Notation](https://prog1.pages.fhnw.ch/2026hs/docs/w05-o-notation/)

[**](index.pdf)

Welche allgemeingültigen Aussagen kann man über die Laufzeit eines Programms machen, ohne die genauen Rahmenbedingungen kennen zu müssen? Wie kann man die Leistungsfähigkeit von Algorithmen einschätzen und ggf. vergleichen? Woran lässt sich erkennen, welche Probleme zu gross sind, um sie mit einem vorhandenen Lösungsansatz noch bearbeiten zu können?

Diese und ähnliche Fragen — auch der Bedarf an Speicher oder anderen Ressourcen kann wichtig sein — lassen sich in zwei Schritten beantworten:

1.  Modelliere den infragestehenden Aspekt durch eine mathematische Funktion.

2.  Klassifiziere das so erhaltene Modell gemäss der asymptotischen Komplexität, die sich mit der O-Notation ausdrücken lässt.

Aus der asymptotische Komplexitätsklasse, die beschreibt, wie sich ein Lösungsverfahren bei zunehmender Problemgrösse entwickelt, kann man charakteristische Eigenschaften ableiten und Fragen beantworten, wie: Wie viel mehr Daten können in der gleichen Zeit verarbeitet werden, wenn ein doppelt so schneller Computer verwendet wird?

### Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ das Konzept der *asymptotischen Komplexitätsklassen* verstehen und die Angaben solcher Klassen z. B. in der Dokumentation von Operationen in Bibliotheken korrekt interpretieren können.

  - …​ die häufigsten in der Informatik anzutreffenden Komplexitätsklassen kennen und wissen, in welchem Verhältnis sie zueinander stehen.

  - …​ die wichtigsten Rechenregeln, die helfen, die asymptotische Komplexitätsklasse einer Funktion zu ermitteln, kennen und anwenden.

  - …​ für einfache eigene Programme die asymptotische Komplexität von Laufzeit und Speicheraufwand angeben.

  - …​ die asymptotische Komplexitätsklasse der Laufzeit von Programmen, die aus mehreren ineinander geschachtelten Schleifen bestehen, systematisch berechnen.

  - …​ situativ sinnvoll zwischen *Best-Case*, *Average-Case* und *Worst-Case*-Szenarien unterscheiden und relevante Anwendungsfälle kennen.

### Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

3.  Gemeinsame Diskussion der Aufgabe [Vertiefungsaufgabe 2 "Laufzeitanalyse InsertionSort"](vertiefungsaufgaben.html#insertionsort_analysis)

### Zusätzliches Material

[Java-Projekt *Asymptotic-Complexity-and-O-Notation* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/eee1a9dd-7621-46e5-9030-f995dcf4e96e/accept)

---

# W05-O-Notation – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w05-o-notation/lernprogramm.html)

[**](lernprogramm.pdf)

### 1\. Motivation

#### 1.1. Eine Vorüberlegung

Die Ausführung eines Computerprogramms oder eines Teils davon nimmt Zeit in Anspruch. Mit *Laufzeit* eines Programms bezeichnet man die Dauer, die benötigte wird, um das jeweilige Ziel des Programms zu erreichen.

Diese *Laufzeit* hängt von einer Menge verschiedener Einflüsse ab. Welche fallen Dir ein?

Was beeinflusst alles die Laufzeit eines Programms?

-----

-----

-----

-----

-----

**Lösung (ein paar Vorschläge)**

  - Art und Alter der Hardware

  - Power-Management (Energy Saver)

  - Andere gleichzeitig laufende Programme

  - Programmiersprache (Compiliert wie z.B. *Java* oder interpretiert wie z.B. *Python*)

  - Gewähltes Verfahren bzw. Algorithmus (z.B. *sequenzielle* oder *binäre Suche*)

  - Datenmenge (z.B. Anzahl Elemente in denen gesucht werden muss), als "Problemgrösse" bezeichnet

#### 1.2. Beispiel: Einfacher Primzahltest

Hast Du die Challenge-Aufgabe [*Primzahltest mit sequenzieller Suche*](../w01-programmieren/challengeaufgaben.html#challenge_isprime) aus der Woche 1 gelöst? Hier findest Du ein paar Lösungsvarianten. Um die Laufzeit sichtbar zu machen, kannst Du mit der `main`-Methode jeder dieser Lösungen alle Primzahlen kleiner als 1 Million auf die Konsole schreiben.

Probiere die verschiedenen Programmvarianten aus und beobachte die Laufzeiten. Was fällt Dir auf?

**Direkte einfache sequenzielle Suche nach kleinstem Teiler**

Suche den kleinsten Teiler \\(t\\) von \\(x\\) ab 2. Wenn \\(t = x\\), ist \\(x\\) prim.

``` rouge highlight nowrap
boolean isPrime(int x) {
    int t = 2;
    while (x % t != 0) {
        t++;
    }
    return t == x;
}

void main() {
    for (int x = 2; x < 1_000_000; x++) {
        if (isPrime(x)) IO.println(x);
    }
}
```

**Suche in den ungeraden Zahlen**

Falls \\(x\\) gerade: \\(x\\) ist prim, genau dann wenn \\(x = 2\\).  
Andernfalls suche nach dem kleinsten *ungeraden* Teiler \\(t\\) von \\(x\\) ab 3. Wenn \\(t = x\\), ist \\(x\\) prim.

``` rouge highlight nowrap
boolean isPrime(int x) {
    if (x % 2 == 0) {
        return x == 2;
    } else {
        int t = 3;
        while (x % t != 0) {
            t = t + 2;
        }
        return t == x;
    }
}

void main() {
    for (int x = 2; x < 1_000_000; x++) {
        if (isPrime(x)) IO.println(x);
    }
}
```

**Suche in den ungeraden Zahlen bis \\(\\frac{x}{2}\\)**

Falls \\(x\\) gerade: \\(x\\) ist prim, genau dann wenn \\(x = 2\\).  
Andernfalls suche nach dem kleinsten *ungeraden* Teiler \\(t\\) von \\(x\\) ab 3 solange \\(t \< \\frac{x}{2}\\). Wenn \\(t \>= \\frac{x}{2}\\), ist \\(x\\) prim.

**Warum genügt das?**

Wenn \\(t\\) ein Teiler von \\(x\\) ist, muss es einen *Kofaktor* \\(s\\) geben, sodass \\(t \\cdot s = x\\).  
\\(s\\) muss eine ganze Zahl grösser als 1 sein. 2 als Teiler wurde aber ebenfalls bereits ausgeschlossen. Daher gilt \\(2 \\lt s\\).  
Multiplikation dieser Ungleichung mit \\(t\\) ergibt \\(2 t \\lt s \\cdot t = x\\). Division durch 2 führt zu \\(t \\lt \\frac{x}{2}\\).

``` rouge highlight nowrap
boolean isPrime(int x) {
    if (x % 2 == 0) {
        return x == 2;
    } else {
        int t = 3;
        while (t < x / 2 && x % t != 0) {
            t = t + 2;
        }
        return t >= x / 2;
    }
}

void main() {
    for (int x = 2; x < 1_000_000; x++) {
        if (isPrime(x)) IO.println(x);
    }
}
```

**Suche in den ungeraden Zahlen, die nicht durch 3 teilbar sind bis \\(\\frac{x}{2}\\)**

Falls \\(x\\) gerade: \\(x\\) ist prim, wenn \\(x = 2\\).  
Falls \\(x\\) teilbar durch 3: \\(x\\) ist prim, wenn \\(x = 3\\).  
Andernfalls suche in 6er-Schritten ab 6 das kleinste \\(t\\), sodass \\(t-1\\) oder \\(t+1\\) Teiler von \\(x\\) ist.  
Wenn kein solches \\(t \< \\frac{x}{2}+1\\) existiert, ist \\(x\\) prim.

``` rouge highlight nowrap
boolean isPrime(int x) {
    if (x % 2 == 0) {
        return x == 2;
    } else if (x % 3 == 0) {
        return x == 3;
    } else {
        int t = 5;
        while (t < x / 2 && x % t != 0 && x % (t + 2) != 0) {
            t = t + 6;
        }
        return t >= x / 2;
    }
}

void main() {
    for (int x = 2; x < 1_000_000; x++) {
        if (isPrime(x)) IO.println(x);
    }
}
```

**Einfache sequenzielle Suche bis \\(\\sqrt{x}\\)**

Suche den kleinsten Teiler \\(t\\) von \\(x\\) ab 2 bis \\(\\sqrt{x}\\). Wenn keiner existiert, ist \\(x\\) prim.

**Warum genügt das?**

Wenn \\(t\\) ein Teiler von \\(x\\) ist, muss es einen *Kofaktor* \\(s\\) geben, sodass \\(t \\cdot s = x\\). Die sequenzielle Suche findet den *kleinsten* Teiler von \\(x\\). Daher muss gelten: \\(t \\le s\\).  
Multiplikation dieser Ungleichung mit \\(t\\) ergibt \\(t \\cdot t \\le s \\cdot t = x\\). Daher gilt \\(t^2 \\le x\\) bzw. \\(t \\le \\sqrt{x}\\).

``` rouge highlight nowrap
boolean isPrime(int x) {
    int t = 2;
    while (t * t <= x && x % t != 0) {
        t++;
    }
    return t * t > x;
}

void main() {
    for (int x = 2; x < 1_000_000; x++) {
        if (isPrime(x)) IO.println(x);
    }
}
```

**Analyse**

Im Verhältnis zum ersten Programm, das bei Primzahlen alle kleineren Zahlen als mögliche Teiler absucht, braucht  
das *zweite* Programm *halb so viel* Zeit,  
das *dritte* *ein Viertel so viel* Zeit  
das *vierte* *ein Sechstel so viel* Zeit.

Das *fünfte* Programm braucht hingegen sehr viel weniger — weniger als *ein Hundertstel* — der Zeit, die das erste Programm braucht.

Offenbar fällt dieses fünfte Programm in eine substanziell andere Klasse, was die benötigte Zeit betrifft. Diese Beobachtung bezieht sich auf den Algorithmus, also das Lösungsverfahren, und ist unabhängig von anderen Faktoren, wie z.B. der Rechengeschwindigkeit des Computers.

In den folgenden Abschnitten wirst Du sehen, wie sich die Unterschiede der verschiedenen Programme beschreiben und analysieren lassen. Mit dem dahinter stehenden Werkzeug von *asymptotischen Komplexitätsklassen* kannst Du Vorhersagen über die Laufzeit eines Programms unter bestimmten Bedingungen machen.

### 2\. Instruktionen zählen

#### 2.1. Erste Beispiele

Eine einfache Idee um eine Vorstellung von der Laufzeit eines Programms zu bekommen, ist zu zählen, wie viele Instruktionen während des Programmablaufs ausgeführt werden. Als *Instruktion* zählen dabei Zuweisungen oder für Fallunterscheidungen oder Schleifenbedingungen auszuwertende Ausdrücke.

Wie oft wird in folgendem Programm jede Instruktion ausgeführt?

``` rouge highlight nowrap
int i = 0;
while(i < 3) {
    IO.println(i);
    i++;
}
```

|                  |            |
| ---------------- | ---------- |
| **Instruktion**  | **Anzahl** |
| `int i = 0;`     |            |
| `i < 3`          |            |
| `IO.println(i);` |            |
| `i++;`           |            |
| *Summe*          |            |

**Lösung**

|                  |            |                      |
| ---------------- | ---------- | -------------------- |
| **Instruktion**  | **Anzahl** |                      |
| `int i = 0;`     | 1          |                      |
| `i < 3`          | 4          | für `i` = 0, 1, 2, 3 |
| `IO.println(i);` | 3          | für `i` = 0, 1, 2    |
| `i++;`           | 3          |                      |
| *Summe*          | \\(11\\)   |                      |

Beachte: Die Bedingung (hier `i < 3`) in der `while`-Anweisung wird immer *einmal öfter* ausgeführt, als die Anweisungen im wiederholten Block innerhalb der Schleife. Kannst Du erklären warum?

Versuche es doch gleich noch einmal mit dem nächsten Programm. Wenn die Anzahl der Ausführungen vom Wert der Variablen `n` abhängt, trage in der Tabelle eine Formel in Abhängigkeit von `n` ein.

``` rouge highlight nowrap
int i = 0;
while(i < n) {
    IO.println(i);
    i++;
}
```

|                  |            |
| ---------------- | ---------- |
| **Instruktion**  | **Anzahl** |
| `int i = 0;`     |            |
| `i < n`          |            |
| `IO.println(i);` |            |
| `i++;`           |            |
| *Summe*          |            |

**Lösung**

|                  |               |                              |
| ---------------- | ------------- | ---------------------------- |
| **Instruktion**  | **Anzahl**    |                              |
| `int i = 0;`     | 1             |                              |
| `i < n`          | `n` + 1       | für `i` = 0, 1, 2, …​, `n`   |
| `IO.println(i);` | `n`           | für `i` = 0, 1, 2, …​, `n`-1 |
| `i++;`           | `n`           |                              |
| *Summe*          | \\(3 n + 2\\) |                              |

Die Gesamtzahl der vom Programm ausgeführten Instruktionen hängt in diesem Fall vom Wert der Variablen `n` ab. Das könnte ein Parameter einer Methode sein oder die Länge eines zu bearbeitenden Arrays. So oder so beschreibt es *die Grösse der zu bewältigenden Aufgabe* oder in anderen Worten *die Grösse des zu lösenden Problems* oder kurz *die Problemgrösse*.

Wie viele Instruktionen muss das obige Programm ausführen, wenn die Problemgrösse `n` = 100 ist?

Ein wie grosses Problem kann das Programm lösen, wenn es insgesamt 800 Instruktionen ausführt?

**Lösung**

\\(3 \\cdot 100 + 2 = 302\\)

\\((800 - 2) / 3 = 266\\)

#### 2.2. Zwei Beispiele im Detail

Versuche es zum Abschluss noch mit zwei etwas umfangreicheren Programmen. Die sind sehr ähnlich, aber es gibt einen wichtigen Unterschied zu beachten\!

Zur Erinnerung: `for`-Anweisungen sind in Java durch gleichwertige `while`-Anweisungen definiert. Du kannst also die gleichen Überlegungen anwenden, wie in den Beispielen vorher.

**🤓 Genau genommen: `for` im Detail**

``` rouge highlight nowrap
for (int i = 0; i < n; i++) {
    IO.println(i);
}
```

erzeugt (bis auf Kleinigkeiten) denselben Byte Code wie

``` rouge highlight nowrap
int i = 0;
while (i < n) {
    IO.println(i);
    i++;
}
```

**Programm A**

``` rouge highlight nowrap
int sum = 0;
for (int i = 0; i < n; i++) {
    for (int j = 0; j < 500; j++) {
        sum = sum + i * j;
    }
}
```

|                      |            |
| -------------------- | ---------- |
| **Instruktion**      | **Anzahl** |
| `int sum = 0;`       |            |
| `int i = 0;`         |            |
| `i < n`              |            |
| `int j = 0;`         |            |
| `j < 500`            |            |
| `sum = sum + i * j;` |            |
| `j++;`               |            |
| `i++;`               |            |
| *Summe*              |            |

**Programm B**

``` rouge highlight nowrap
int sum = 0;
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        sum = sum + i * j;
    }
}
```

|                      |            |
| -------------------- | ---------- |
| **Instruktion**      | **Anzahl** |
| `int sum = 0;`       |            |
| `int i = 0;`         |            |
| `i < n`              |            |
| `int j = 0;`         |            |
| `j < n`              |            |
| `sum = sum + i * j;` |            |
| `j++;`               |            |
| `i++;`               |            |
| *Summe*              |            |

**Lösungen**

**Programm A**

|                      |                         |                                                |
| -------------------- | ----------------------- | ---------------------------------------------- |
| **Instruktion**      | **Anzahl**              |                                                |
| `int sum = 0;`       | 1                       |                                                |
| `int i = 0;`         | 1                       |                                                |
| `i < n`              | `n` + 1                 | für `i` = 0, 1, 2, …​, `n`                     |
| `int j = 0;`         | `n`                     | für `i` = 0, 1, 2, …​, `n`-1                   |
| `j < 500`            | `n` · 501               | für jeden Wert von `i` für `j` = 0, 1, …​, 500 |
| `sum = sum + i * j;` | `n` · 500               | für jeden Wert von `i` für `j` = 0, 1, …​, 499 |
| `j++;`               | `n` · 500               | für jeden Wert von `i` für `j` = 0, 1, …​, 499 |
| `i++;`               | `n`                     |                                                |
| *Summe*              | \\(1504 \\cdot n + 3\\) |                                                |

**Programm B**

|                      |                      |                                                    |
| -------------------- | -------------------- | -------------------------------------------------- |
| **Instruktion**      | **Anzahl**           |                                                    |
| `int sum = 0;`       | 1                    |                                                    |
| `int i = 0;`         | 1                    |                                                    |
| `i < n`              | `n` + 1              | für `i` = 0, 1, 2, …​, `n`                         |
| `int j = 0;`         | `n`                  | für `i` = 0, 1, 2, …​, `n`-1                       |
| `j < n`              | `n` · (`n` + 1)      | für jeden Wert von `i` für `j` = 0, 1, …​, `n`     |
| `sum = sum + i * j;` | `n` · `n`            | für jeden Wert von `i` für `j` = 0, 1, …​, `n`     |
| `j++;`               | `n` · `n`            | für jeden Wert von `i` für `j` = 0, 1, …​, `n` - 1 |
| `i++;`               | `n`                  |                                                    |
| *Summe*              | \\(3 n^2 + 4n + 3\\) |                                                    |

Bei beiden Programmen hängt die Gesamtzahl der vom Programm ausgeführten Instruktionen wieder von der Problemgrösse `n` ab. Berechne für einige Werte von `n`, wie viele Instruktionen *Programm A* und *Programm B* jeweils ausführen. Überlege zum Schluss in der hintersten Spalte für jedes der beiden Programme, wie sich die einzelnen Resultate verändern, wenn Du ein doppelt so grosses Problem lösen willst. Hier genügt eine ungefähre Angabe.

**Prog. A**: \\(1504 \\cdot n + 3\\)  
**Prog. B**: \\(3 n^2 + 4n + 3\\)

|             |               |               |               |               |                |         |
| ----------- | ------------- | ------------- | ------------- | ------------- | -------------- | ------- |
|             | **`n` = 100** | **`n` = 200** | **`n` = 400** | **`n` = 800** | **`n` = 1600** | `n` · 2 |
| **Prog. A** |               |               |               |               |                |         |
| **Prog. B** |               |               |               |               |                |         |

**Lösung**

|             |               |               |               |               |                |          |
| ----------- | ------------- | ------------- | ------------- | ------------- | -------------- | -------- |
|             | **`n` = 100** | **`n` = 200** | **`n` = 400** | **`n` = 800** | **`n` = 1600** | `n` · 2  |
| **Prog. A** | 150'403       | 300'803       | 601'603       | 1'203'203     | 2'406'403      | ca.  · 2 |
| **Prog. B** | 30'403        | 120'803       | 481'603       | 1'923'203     | 7'686'403      | ca.  · 4 |

#### 2.3. Eine Zwischenbilanz

Wenn Du zählst, wie viele Instruktionen von einem Programm ausgeführt werden, um ein Problem gegebener Grösse zu lösen, *modellierst* Du das Laufzeitverhalten des Programms mit einer mathematischen *Funktion*. Das heisst, Du findest zu einem gegebenen Programm eine Berechnungsformel, deren Resultate einen Bezug zu den Laufzeiten bei verschiedenen Problemgrössen haben. Dieser grundlegende Ansatz der Modellierung von Ressourcenbedarf mit einer Funktion lässt sich übrigens auch verwenden, wenn es um Speicherbedarf, Datenmenge bei der Datenübertragung und ähnlichem geht.

[Abbildung 1](#instructions-counted) zeigt einen Plot dieser Funktionen für die "Laufzeit" der Programme A und B. Du kannst darin gut erkennen, dass Programm B für kleine Probleme weniger Zeit braucht als Programm A, sich das aber für wachsende Problemgrössen umkehrt.



Abbildung 1. **Anzahl ausgeführte Instruktionen der Programme A und B (y-Achse) in Abhängigkeit der Problemgrösse (x-Achse)**

Vielleicht fragst Du Dich jetzt, ob dieses Zählen von Instruktionen tatsächlich ein sinnvolles Mass ist, das Rückschlüsse auf die Laufzeit eines Programms erlaubt. Die Entscheidung, was als Instruktion zählt und was nicht, ist doch recht willkürlich und die tatsächliche Ausführungszeit der einzelnen Instruktionen kann sehr verschieden sein.

Vergleiche daher nun die Resultate der theoretischen Überlegungen mit tatsächlichen Laufzeiten. Dazu findest Du hier ein Testprogramm, mit dem Du die Laufzeiten der Programme A und B in Millisekunden messen kannst. Experimentiere mit verschiedenen Problemgrössen und vergleiche die Verhältnisse der gemessenen Zeiten mit denen der berechneten Werte. Natürlich kannst Du dabei nicht einfach direkt die Zahlen (*Millisekunden* bzw. *Anzahl Instruktionen*) miteinander vergleichen. Aber welches Programm bei einer bestimmten Problemgrösse schneller abläuft und wie sich die Laufzeiten bei verdoppelter Problemgrösse verändern kannst Du mit den entsprechenden Verhältnissen der berechneten Werte vergleichen.

**Mess-Programm**

In der ersten Zeile kannst Du die Problemgrösse `n` für verschiedene Experimente setzen.

Die `main`-Methode führt beide Programme jeweils 100 Mal aus und misst die dafür insgesamt benötigte Zeit.

Damit nicht allenfalls Schleifenläufe durch Formelberechnungen "wegoptimiert" werden, hängen die Rechenschritte zusätzlich von Zufallswerten ab. Damit die Berechnungen auch gemacht werden müssen, werden die Resultate alle miteinander verrechnet und das Gesamtergebnis auf die Konsole geschrieben.

``` rouge highlight nowrap
int n = 100;  // problem size

int progA(int n) {
    int sum = 0;
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < 500; j++) {
            sum = sum + i * j * rand.nextInt(100);
        }
    }
    return sum;
}

int progB(int n) {
    int sum = 0;
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            sum = sum + i * j * rand.nextInt(100);
        }
    }
    return sum;
}

Random rand = new Random();

void main() {
    int repetitions = 100;

    progA(n);  // warm-up
    int sumA = 0;
    long timeA = System.nanoTime();
    for (int i = 0; i < repetitions; i++) {
        sumA = sumA + progA(n);
    }
    timeA = System.nanoTime() - timeA;

    progB(n);  // warm-up
    int sumB = 0;
    long timeB = System.nanoTime();
    for (int i = 0; i < repetitions; i++) {
        sumB = sumB + progB(n);
    }
    timeB = System.nanoTime() - timeB;

    IO.println(sumA + sumB);  // just to "use" computed results, value ist random
    IO.println();
    IO.println((timeA + 500_000) / 1_000_000);
    IO.println((timeB + 500_000) / 1_000_000);
}
```

Sowohl die Berechnungen als auch die Messungen zeigen, dass bei *Programm B* die Laufzeit mit zunehmender Problemgrösse viel schneller anwächst als bei *Programm A*. Wenn Du die Problemgrösse verdoppelst, werden von *Programm A* ca. 2-mal so viele Instruktionen ausgeführt, von *Programm B* aber ca. 4-mal so viele. Auch wenn für kleine Probleme *Programm A* länger braucht; irgendwann "überholt" die Laufzeit von *Programm B* und wächst dann weiterhin schneller an, als die von Programm A.

### 3\. Asymptotische Komplexität

Für kleine Probleme wird die Laufzeit (oder sonstiger Ressourcenbedarf) oft nicht als kritisch angesehen, weil die Aufgaben ohnehin schnell (oder mit wenig zusätzlichem Speicher etc.) abgearbeitet werden. Für immer grössere Probleme jedoch steigt der Aufwand, wird irgendwann deutlich spürbar und schliesslich so gross, dass ein Verfahren nicht mehr praktikabel ist. Es braucht dann zu lange oder zu viele andere Ressourcen, um in der Praxis zur Lösung der Aufgabe genutzt werden zu können.

Diese Grenzen werden immer wieder insbesondere durch leistungsfähigere Hardware verschoben. *Modell-Funktionen*, wie Du sie im vorangegangenen Kapitel gesehen hast, helfen zu verstehen, wie stark sich diese Veränderungen auf die Anwendbarkeit eines Verfahrens auswirken. Du kannst damit beispielsweise die Frage beantworten, wie viel grössere Probleme ein Verfahren in derselben Zeit lösen kann, wenn sich die Rechengeschwindigkeit verdoppelt.

#### 3.1. Definition Asymptotische Komplexität

Gemeinsam ist solchen *Modell-Funktionen*, dass

  - ihr Parameter die Problemgrösse repräsentiert,

  - die Funktionswerte mit zunehmender Problemgrösse zunehmen und

  - in den allermeisten Fällen das Verhalten dieser Funktionswerte für grosse Probleme am interessantesten ist.

Im Extrem betrachtet interessiert, wie sich die Funktionen bei der Annäherung ans Unendliche verhalten. "Unendlich" ist ja nicht wirklich erreichbar. Man kann aber überlegen, was passiert, wenn man sich immer weiter darauf zu bewegt. Diese "Annäherung" wird auch als "Asymptotik" bezeichnet. (Aus dem Altgriechischen "nicht zusammenfallend", [Wikipedia](https://de.wikipedia.org/wiki/Asymptote).)

Praktisch heisst das, die Funktionswerte nur für Situationen zu betrachten, in denen nichts Spezielles mehr passiert: Das Wachstum ist gleichmässig, und Funktionen, die schneller ansteigen, haben bereits überholt.

Die *O-Notation klassifiziert Funktionen* unter solchen Gesichtspunkten.

#### 3.2. Definition O-Notation

\\(O(g)\\) bezeichnet die *Menge von Funktionen*, die *im Unendlichen* nicht schneller wachsen als die Funktion \\(g(n)\\).

Oder andersherum:  
Eine Funktion \\(f\\) ist Element der Menge \\(O(g)\\), falls für alle Werte \\(n\\) ab einer Grenze \\(n\_0\\) der Wert von \\(g(n)\\) den von \\(f(n)\\) nach oben begrenzt. Dabei darf \\(g(n)\\) noch mit einem konstanten Wert \\(c\\) multipliziert werden.

Formal:  

\\\[f \\in O(g) = (\\exists c \\gt 0, n\_0 \\gt 0 ∶ (\\forall n \\ge n\_0 ∶ f(n) ≤ c \\cdot g(n)))\\\]

In Worten:  

\\(f(n)\\) ist Element der Menge \\(O(g)\\), genau dann,  
wenn es positive Zahlen \\(c\\) und \\(n\_0\\) gibt,  
sodass für alle \\(n\\) ab (gleich oder grösser als) \\(n\_0\\)  
der Wert von \\(f(n)\\) den von \\(c \\cdot g(n)\\) nicht übersteigt.

#### 3.3. Ein Beispiel

Betrachte als Beispiel \\(f(x) = \\frac{x^3+x+42}{4}\\).

##### 3.3.1. \\(f \\in O(n)\\)?

Ist \\(f\\) Element von \\(O(n)\\)?

[Abbildung 2](#f-inOn) zeigt Plots der Funktionen \\(f(x)\\) und \\(c \\cdot g(x)\\), wobei \\(g(x) = x\\) und \\(c=15\\). Auf den ersten Blick sieht es so aus, als seien ab dem Schnittpunkt der Kurven die Werte von \\(c \\cdot g(x)\\) immer grösser als die von \\(f(x)\\).

[Abbildung 3](#f-not-inOn) zeigt dann aber, dass das so nicht stimmt, wenn man den Ausschnitt grösser wählt. Nun ist erkennbar, dass für \\(x \\ge 8\\) gilt \\(f(x) \\gt 15 \\cdot x\\).



Abbildung 2. Funktionsplot \\(f(x) = \\frac{x^3+x+42}{4}\\) (rot) und \\(15 \\cdot x\\) (grün).



Abbildung 3. Funktionsplot \\(f(x) = \\frac{x^3+x+42}{4}\\) (rot) und \\(15 \\cdot x\\) (grün). Der schwarze Kasten markiert den in [Abbildung 2](#f-inOn) gezeigten Ausschnitt.

Bei zunehmendem \\(x\\) überholen die Werte der Funktion \\(f(x)\\) die von \\(c \\cdot x\\) und bleiben dann grösser bis ins Unendliche. Während die rote Kurve weiterhin immer steiler wird, steigt die grüne Gerade gleichmässig an und bleibt somit unter der roten Kurve.

Du kannst aus [Abbildung 3](#f-not-inOn) ablesen, dass für alle \\(n \\ge 8\\) gilt \\(f(n) \\gt 15 \\cdot n\\). Die Forderung der Definition ist also nicht erfüllt.

Könnte die Bedingung der Definition durch eine andere Wahl für \\(c\\) erfüllt werden? Der Wert \\(c=15\\) war ja im Beispiel willkürlich gewählt.

Im Fall von \\(g(x)=x\\) ist \\(c \\cdot g(x)\\) eine Gerade, deren Steigung durch \\(c\\) verändert werden kann. Gibt es eine Gerade, die so steil verläuft, dass sie nie von \\(f(x)\\) eingeholt wird?

Die Antwort ist nein. Selbst für riesig grosse \\(c\\) nahe unendlich, wird es immer noch einen Schnittpunkt geben, sodass für alle \\(x\\) rechts von diesem Schnittpunkt gilt \\(f(x) \> c \\cdot x\\). Der Schnittpunkt, verschiebt sich einfach nur immer weiter.

Das bedeutet, die Definition für \\(f \\in O(n)\\) ist nicht erfüllbar. Man schreibt auch \\(f \\notin{O(n)}\\).

##### 3.3.2. \\(f \\in O(n^3)\\)?

Eine naheliegende Vermutung ist, dass \\(f\\) in \\(O(n^3)\\) liegt. [Abbildung 4](#f-in-On3) zeigt einen Vergleich von \\(f(x)\\) mit \\(g(x)=x^3\\), was einer Wahl von \\(c=1\\) entspricht. Es ist gut erkennbar, dass für grosse Werte (\\(x \\ge 3\\)) die Werte von \\(f(x)\\) unterhalb denen von \\(g(x)\\) bleiben. Die Schere zwischen der roten und der grünen Kurve geht sogar immer weiter auseinander.



Abbildung 4. Funktionsplot: \\(f(x) = \\frac{x^3+x+42}{4}\\) (rot) und \\(g(x) = x^3\\) (grün).

**🤓 Genau genommen (kann man das auch berechnen)**

**1. Es gilt \\(f(3) \\le g(3)\\)**, denn:

\\(f(3)=\\frac{3^3 + 3 + 42}{4}=\\frac{27 + 3 + 42}{4}=\\frac{72}{4}=18\\)

\\(g(3)=3^3=27\\)

**2. \\(n^3\\) wächst auf die Dauer schneller als \\(f(n)\\)**

Betrachte dazu die Differenzen der Funktionswerte von \\(n+1\\) und \\(n\\):

\\(\\Delta f = f(n+1)-f(n)=\\frac{(n+1)^3+(n+1)+42}{4}-\\frac{n^3+n+42}{4}\\)

\\(=\\frac{(n+1)^3-n^3+1}{4}=\\frac{n^3+3n^2+3n+1-n^3+1}{4}\\)

\\(=\\frac{3n^2 + 3n + 2}{4}\\)

sowie:

\\(\\Delta g = g(n+1)-g(n)=(n+1)^3-n^3\\)

\\(=n^3+3n^2+3n+1-n^3\\)

\\(=3n^2+3n+1\\)

Die Differenz des Wachstums der beiden Funktionen ist also:

\\(\\Delta g-\\Delta f:(3n^2 + 3n + 1)-\\frac{3n^2 + 3n + 2}{4}=\\frac{12n^2 + 12n + 4 - 3n^2 - 3n - 2}{4}\\)

\\(=\\frac{9n^2 + 9n + 2}{4} \\gt 0\\), für alle \\(n \\gt 0\\).

##### 3.3.3. Schlussbemerkung

Die durch die *O-Notation* definierten Komplexitätsklassen sind *Mengen von Funktionen*. Zwischen zwei solchen Mengen besteht jeweils eine Teilmengenbeziehung.

**🤓 Genau genommen (Beweis)**

Stelle Dir dazu zwei solche Mengen vor: \\(O(g\_1)\\) und \\(O(g\_2)\\). Nimm an, es sei \\(g\_1 \\in O(g\_2)\\).

Gemäss Definition gibt es dann \\(c\_1\\) und \\(n\_1\\), sodass \\(g\_1(n) \\le c\_1 \\cdot g\_2(n)\\) für alle \\(n \\ge n\_1\\).

Sei nun \\(f\\) eine beliebige Funktion aus \\(O(g\_1)\\). Dann gibt es gemäss Definition \\(c\_0\\) und \\(n\_0\\), sodass \\(f(n) \\le c\_0 \\cdot g\_1(n)\\) für alle \\(n \\ge n\_0\\).

Daraus folgt, dass \\(f(n) \\le c\_0 \\cdot c\_1 \\cdot g\_2(n)\\) für alle \\(n \\ge \\max(n\_0,n\_1)\\). Somit ist \\(f \\in O(g\_2)\\). Da dies für alle Elemente von \\(O(g\_1)\\) gilt, ist \\(O(g\_1) \\subset O(g\_2)\\).

Funktionen sind also Elemente unendlich vieler Komplexitätsklassen. Für praktische Aussagen versucht man aber jeweils eine möglichst kleine solche Klasse zu einer Funktion zu finden.

### 4\. Gängige Komplexitätsklassen

Es gibt unendlich viele Komplexitätsklassen. In der folgenden Tabelle findest Du die am häufigsten anzutreffenden:

**Klasse**

**Bezeichnung**

**Beispiel**

**Zuwachs** \\(\\frac{f(2n)}{f(n)}\\)

**Wachstum**

\\(O(1)\\)

Konstant

Array Access

1

sublinear

\\(O(\\log{n})\\)

Logarithmisch

Binäre Suche

\\(1 + \\frac{\\log{2}}{\\log{n}}\\)

\\(O(n)\\)

Linear

Sequenzielle Suche

2

polynomial

\\(O(n \\log{n})\\)

Log-Linear

Mergesort

\\(2 + \\frac{2 \\times \\log{2}}{\\log{n}}\\)

\\(O(n^2)\\)

Quadratisch

Selectionsort

4

\\(O(n^3)\\)

Kubisch

naive Matrix Multiplikation

8

\\(O(2^n)\\)

Exponentiell

Brute Force Knapsack

\\(2^n\\)

exponentiell

\\(O(3^n)\\)

Exponentiell

Brute Force Coloring Problem (3 Colors)

\\(3^n\\)

\\(O(n\!)\\)

Fakultät

Naive Traveling Salesman

\\(\\prod\_{i=n+1}^{2n} i\\)

In dieser Tabelle sind die Komplexitätsklassen nach ihrer Grösse angeordnet. Die kleinste ist die Klasse der "konstanten Funktionen", die grösste die der "Fakultät-Funktionen". Es gibt noch viel mehr Komplexitätsklassen, die hier nicht aufgelistet sind. Eine (oder eigentlich sogar zwei) davon sind Dir in [Abschnitt 1.2](#prime-testing) schon begegnet.

Die in der Tabelle oben aufgelisteten Komplexitätsklassen lassen sich nochmal grob in drei Gruppen aufteilen.

1.  *Polynomiale Funktionen* sind alle diejenigen, deren Wachstum durch einen *konstanten Faktor* ausgedrückt werden kann. D.h., egal wie gross \\(n\\) ist, \\(f(n)\\) wird immer gleich schnell wachsen.

2.  *Sublineare Funktionen* sind alle diejenigen Funktionen \\(f(n)\\), deren Wachstum für grössere Werte von \\(n\\) *abnimmt*. Je grösser \\(n\\) ist, desto langsamer nehmen die Funktionswerte von \\(f(n)\\) zu.

3.  *Exponentielle Funktionen* sind alle diejenigen Funktionen \\(f(n)\\), deren Wachstum mit dem Wert von \\(n\\) *zunimmt*. Je grösster \\(n\\) bereits ist, desto mehr nimmt der Wert von \\(f(n)\\) zu.

Wenn \\(f(n)\\) die Laufzeit eines Programms der Problemgrösse \\(n\\) modelliert, wirst Du froh sein, wenn Du eine *sublineare Funktion* hast. Umgekehrt signalisieren *exponentielle Funktionen*, dass es nicht möglich sein wird, sehr grosse Probleme zu lösen.

**Aufgabe: Wachstum von Laufzeiten**

Asymptotische Komplexitätsklassen ergeben keine Laufzeitangaben in Sekunden. Dennoch lässt sich daraus grob erkennen, ob ein Verfahren für eine Aufgabe praktikabel sein kann. Mache dazu folgendes kleines Gedankenexperiment:

Nimm an, ein Computer führe \\(10^9\\) Instruktionen pro Sekunde aus, also jede Nanosekunde eine.

Berechne für eine Problemgrösse von \\(n = 1'000\\) wie viele Instruktionen (Grössenordnung) ausgeführt werden, wenn deren Anzahl in einer der unten angegebenen Komplexitätsklassen liegt, und berechne daraus die in Grössenordnung der zu erwartenden Laufzeit. Rechne der Einfachheit halber bei \\(O(\\log{n})\\) mit dem \\(\\log\_{10}\\).

|                   |                          |                               |
| ----------------- | ------------------------ | ----------------------------- |
| **Klasse**        | **Anzahl Instruktionen** | **Laufzeit bei 1 ns / Inst.** |
| \\(O(\\log{n})\\) |                          |                               |
| \\(O(n)\\)        |                          |                               |
| \\(O(n^2)\\)      |                          |                               |
| \\(O(n^3)\\)      |                          |                               |
| \\(O(2^n)\\)      |                          |                               |

**Lösung**

|                   |                          |                               |
| ----------------- | ------------------------ | ----------------------------- |
| **Klasse**        | **Anzahl Instruktionen** | **Laufzeit bei 1 ns / Inst.** |
| \\(O(\\log{n})\\) | 3                        | 3 ns                          |
| \\(O(n)\\)        | 1'000                    | 1 µs                          |
| \\(O(n^2)\\)      | 1'000'000                | 1 ms                          |
| \\(O(n^3)\\)      | 1'000'000'000            | 1 s                           |
| \\(O(2^n)\\)      | \\(10^{300}\\)           | \> Alter d. Universums        |

Zum Vergleich: Wie entwickeln sich diese Zeiten, wenn die Problemgrösse auf \\(1 Million = 10^6\\) ansteigt?

|                   |                          |                               |
| ----------------- | ------------------------ | ----------------------------- |
| **Klasse**        | **Anzahl Instruktionen** | **Laufzeit bei 1 ns / Inst.** |
| \\(O(\\log{n})\\) |                          |                               |
| \\(O(n)\\)        |                          |                               |
| \\(O(n^2)\\)      |                          |                               |
| \\(O(n^3)\\)      |                          |                               |

**Lösung**

|                   |                          |                               |
| ----------------- | ------------------------ | ----------------------------- |
| **Klasse**        | **Anzahl Instruktionen** | **Laufzeit bei 1 ns / Inst.** |
| \\(O(\\log{n})\\) | \\(6\\)                  | 6 ns                          |
| \\(O(n)\\)        | \\(10^6\\)               | 1 ms                          |
| \\(O(n^2)\\)      | \\(10^{12}\\)            | 1'000 s ≈ 17 min              |
| \\(O(n^3)\\)      | \\(10^{18}\\)            | 1'000'000'000 s ≈ 32 Jahre    |

**Zusammengefasst:**

1.  Laufzeit, Speicherbedarf und andere Aspekte von Programmen können *mit Funktionen modelliert* werden, mit der Grösse der zu lösenden Aufgabe (*Problemgrösse*) als Parameter.

2.  Diese Funktionen lassen sich *in asymptotische Komplexitätsklassen einteilen*.

3.  Die asymptotische Komplexitätsklasse sagt etwas über das *Wachstum der Funktion* und damit über das *Wachstum des modellierten Programmaspekts* aus.

4.  Daraus lassen sich Rückschlüsse ziehen, für wie grosse Probleme ein Program noch *praktikabel* ist, d. h. wie grosse Probleme, das Programm mit angemessenem Aufwand noch lösen kann.

### 5\. Rechenregeln mit der O-Notation

Um nicht immer direkt mit der Definition der O-Notation argumentieren zu müssen, solltest Du ein paar einfache Rechenregeln kennen. Damit kannst Du eine Funktion, die Programmverhalten beschreibt, rasch vereinfachen, und so ihre Komplexitätsklasse ermitteln.

**1. Konstante Faktoren darf man streichen.**

Es gilt \\(k \\cdot f ∈ O(f)\\).

Der konstante Faktor ändert nichts an der Komplexitätsklasse. Beispielsweise gilt sowohl \\(\\frac{n^3}{100} \\in O(n^3)\\) als auch \\(12 \\cdot n^3 \\in O(n^3)\\).  

**🤓 Genau genommen (Beweis)**

Wähle für das \\(c\\) der Definition der O-Notation den Wert \\(k\\). Es gilt dann für alle Werte von \\(n \\gt 0\\), \\(k \\cdot f(n) \\le c \\cdot f(n)\\).

**2. Bei Summen kommt es nur auf den am schnellsten wachsenden Term an.**

Falls \\(f \\in O(g)\\) folgt, dass auch \\(f+g \\in O(g)\\).

Beispielsweise \\(n^2+100n+10'000 \\in O(n^2)\\) und \\(n + \\log{n} \\in O(n)\\).

**🤓 Genau genommen (Beweis)**

Wenn \\(f \\in O(g)\\), dann gibt es Werte \\(c\\) und \\(n\_0\\), sodass für alle \\(n \\ge n\_0\\) gilt \\(f(n) \\le c \\cdot g(n)\\).

Addition von \\(g(n)\\) auf beiden Seiten der Ungleichung ergibt

\\(f(n) + g(n) \\le c \\cdot g(n) + g(n) = (c+1) \\cdot g(n)\\).

Mit der Multiplikationskonstanten \\(c+1\\) ist die Definition für \\(f+g \\in O(g)\\) erfüllt.

**3. Von Polynomen ist nur der Grad ausschlaggebend.**

Beispiel: \\(10n^5+20n^4+30n^3+40n^2+50n+60 \\in O(n^5)\\).

Diese oft nutzbare Regel ergibt sich direkt aus der Kombination der beiden vorangegangenen Regeln.

**4. Die Basis von Logarithmen ist bei der O-Notation egal und wird weggelassen.**

Beispiele: \\(\\log\_{2}{n}\\), \\(\\log\_{10}{n}\\) und \\(\\log\_{42}{n}\\) sind alle in der Klasse \\(O(\\log{n})\\).

**🤓 Genau genommen (Beweis)**

Für Logarithmusfunktionen gilt der *Basisaustauschsatz*:

\\(\\log\_{a}{n}=\\frac{\\log\_{b}{n}}{\\log\_{b}{a}}=\\frac{1}{\\log\_{b}{a}} \\cdot \\log\_{b}{n}\\).

\\(\\frac{1}{\\log\_{b}{a}}\\) ist für gegebene Basen \\(a\\) und \\(b\\) jeweils konstant. Das heisst, die Logarithmen mit zwei verschiedenen Basen unterscheiden sich nur durch eine Konstante, die gemäss der ["Konstanten-Regel"](#konst-regel) entfallen kann.

**5. Exponentialfunktionen mit grösserer Basis wachsen schneller.**

Das bedeutet beispielsweise \\(3^n\\) ∉ \\(O(2^n)\\), aber \\(2^n\\) ∈ \\(O(3^n)\\).

Exponentialfunktionen sind die Umkehrfunktionen von Logarithmen. Im Gegensatz zu diesen sind bei Exponentialfunktionen die Basen für die asymptotische Komplexitätsklasse relevant\!

**🤓 Genau genommen (Beweis)**

Betrachte zwei Exponentialfunktionen \\(f(n)=a^n\\) mit Basis \\(a\\) und \\(g(n)=b^n\\) mit Basis \\(b\\).

Nimm an, \\(a \\lt b\\).

Für \\(n \\gt 0\\) gilt dann

\\(g(n)=b^n=\\frac{a^n}{a^n} \\cdot b^n=a^n \\cdot \\frac{b^n}{a^n}=f(n) \\cdot (\\frac{b}{a})^n\\).

Aus \\(a \\lt b\\) folgt \\(1 \\lt \\frac{b}{a}\\) und daraus wiederum, dass für wachsende \\(n\\) der Wert von \\((\\frac{b}{a})^n\\) immer weiter gegen unendlich wächst. Somit gibt es *für jeden* festgelegten Wert von \\(c\\) ein \\(n\_0\\), sodass für alle \\(n \\ge n\_0\\) gilt \\((\\frac{b}{a})^n \\gt c\\).

Gesamthaft folgt dann für alle \\(n \\gt n\_0\\):

\\(f(n) \\cdot (\\frac{b}{a})^n \\gt c \\cdot f(n)\\)

was identisch ist zu

\\(g(n) \\gt c \\cdot f(n)\\).

Das widerspricht der Definition für \\(f \\in O(g)\\). Es gilt also das Gegenteil: \\(f \\notin O(g)\\).

**6. Exponentialfunktionen wachsen schneller als jedes Polynom.**

\\(b^n \\notin O(n^k)\\) für *beliebige* Werte von \\(b \\gt 0\\) und \\(k \\gt 0\\).

Merke: wenn die Problemgrösse \\(n\\) in einem Exponenten sitzt, dann handelt es sich um eine Exponentialfunktion 🧐.

**7. Produkte von Funktionen bilden jeweils eigene Klassen.**

\\(n \\cdot log(n) \\in O(n \\cdot log(n))\\)

\\(2^n \\cdot n^2 \\in O(2^n \\cdot n^2)\\)

Produkte von Funktionen sind in der Komplexitätsklasse des Produkts. Das heisst, Du kannst daran nichts vereinfachen, es wird aber auch nicht komplexer: \\(f \\cdot g \\in O(f \\cdot g)\\).

### 6\. Programmlaufzeitanalyse

#### 6.1. Rekapitulation: Wie gehst Du vor?

Aus den vorangegangenen Kapiteln solltest Du folgende Dinge gelernt haben:

  - Um eine Vorstellung davon zu bekommen, wie sich die Laufzeit eines Programms bei wachsender Problemgrösse entwickelt, *modellierst* Du die Anzahl auszuführender Schritte mit einer mathematischen *Funktion*.

  - Diese Funktion kannst Du mit den [Rechenregeln der O-Notation](#o-rechenregeln) vereinfachen, und so eine asymptotische Komplexitätsklasse ermitteln.

  - Ordne die Komplexitätsklasse in der [Tabelle gängiger Komplexitätsklassen](#complexity-classes) ein. Dann weisst schon einiges darüber, wie sich die Programmlaufzeit im allgemeinen Vergleich entwickeln wird, wenn Du grössere Aufgaben mit Deinem Programm lösen willst.

In [Abschnitt 2](#count-instructions) hast Du recht aufwändig alle ausgeführten Instruktionen während eines Programmlaufs gezählt und diese Anzahl in Abhängigkeit von der Problemgrösse als Funktion beschrieben.

Jetzt weisst Du, warum das tatsächlich ausreicht: Der genaue Zeitaufwand für die einzelnen Instruktionen ist letztlich eine *Konstante* und beeinflusst die Komplexitätsklasse nicht. Das Gleiche gilt für die Frage, ob man einzelne Schritte als eine oder mehrere Instruktionen zählen soll. Da zeigt die [Summen-Regel](#sum-regel), dass es letztlich nicht darauf ankommt.

Mit dem Ziel der asymptotischen Komplexitätsklasse vor Augen, kannst Du sogar noch einfacher vorgehen: Es ist gar nicht nötig, *alle* Instruktionen zu zählen. Es genügt *die eine* am häufigsten ausgeführte Instruktion zu finden und herauszufinden, wie oft die ausgeführt wird.

Schaue Dir mit diesem Wissen nun noch einmal die Resultate aus [Abschnitt 2](#count-instructions) an.

Welches sind die jeweils am häufigsten ausgeführten Instruktionen? (Schau die Tabellen nochmal an\!) Zu welcher Komplexitätsklasse gehören die jeweiligen Programme?

**Lösungen**

``` rouge highlight nowrap
int i = 0;
while(i < 3) {
    IO.println(i);
    i++;
}
```

Am häufigsten wird ausgeführt: `i < 3`.

Laufzeit: \\(O(1)\\)

-----

``` rouge highlight nowrap
int i = 0;
while(i < n) {
    IO.println(i);
    i++;
}
```

Am häufigsten wird ausgeführt: `i < n`.

Laufzeit: \\(O(n)\\)

-----

``` rouge highlight nowrap
int sum = 0;
for (int i = 0; i < n; i++) {
    for (int j = 0; j < 500; j++) {
        sum = sum + i * j;
    }
}
```

Am häufigsten wird ausgeführt: `j < 500`.

Laufzeit: \\(O(n)\\)

-----

``` rouge highlight nowrap
int sum = 0;
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        sum = sum + i * j;
    }
}
```

Am häufigsten wird ausgeführt: `j < n`.

Laufzeit: \\(O(n^2)\\)

#### 6.2. Geschachtelte Schleifen mit Abhängigkeiten modellieren

Bei den bisherigen Beispielen mit geschachtelten Schleifen war die Anzahl Läufe der inneren Schleifen unabhängig von Variablen der äusseren Schleifen. So konntest Du die Anzahl Läufe der inneren Schleife und die der äusseren Schleife unabhängig überlegen und die Resultate einfach multiplizieren. Das ist nicht immer so.

Hier ist ein Beispiel, bei dem die äussere Schleife die Anzahl Läufe der inneren Schleife über eine Variable beeinflusst, deren Wert schrittweise erhöht wird:

``` rouge highlight nowrap
for (int i = 0; i < n; i++) {
    for(int j = 0; j < i; j++) {
        // Some Code
    }
}
```

Die in diesem Beispiel am häufigsten ausgeführte Instruktion ist das Schleifenkriterium der inneren Schleife: `j < i`. Dieser Test wird einmal mehr ausgeführt, als die ganze Schleife selbst, weil ja erkannt werden muss, dass das Ziel erreicht ist. Du hast aber auch im [Abschnitt 5](#o-rechenregeln) gesehen, dass dieser Unterschied von 1 auf die asymptotische Komplexitätsklasse keinen Einfluss hat.

Die Anzahl Schleifenausführungen der inneren Schleife ist vom jeweiligen Wert der Variablen `i` abhängig, der von der äusseren Schleife jedes Mal geändert wird.

In der folgenden Tabelle ist der Ablauf des Programms für `n` = 5 protokolliert. Die Tabelle zeigt für jeden Wert von `i` die jeweiligen Start- und End-Werte für `j`. Daraus ergibt sich die Folge aller Werte für `j`, mit denen die Anweisungen in der inneren Schleife ausgeführt werden. Für die asymptotische Komplexitätsklasse ist die Länge dieser Folge ausschlaggebend, also *die Anzahl* der Werte, die `j` zugewiesen werden.

|         |             |                 |                   |            |
| ------- | ----------- | --------------- | ----------------- | ---------- |
| **`i`** | **`j` von** | **`j` bis vor** | **Werte von `j`** | **Anzahl** |
| 0       | 0           | 0               | \-                | 0          |
| 1       | 0           | 1               | 0                 | 1          |
| 2       | 0           | 2               | 0, 1              | 2          |
| 3       | 0           | 3               | 0, 1, 2           | 3          |
| 4       | 0           | 4               | 0, 1, 2, 3        | 4          |

Um die Laufzeit des gesamten Programms abzuschätzen, musst Du wissen, wie oft *insgesamt* der Programmblock in der innersten Schleife ausgeführt wird. Das entspricht *der Summe* der Zahlen in der hintersten Spalte: \\(0 + 1 + 2 + 3 + 4 = 10\\).

Die Programmanalyse mit so einer Tabelle funktioniert für kleine Probleme, wie hier mit `n` = 5, aber nicht mehr für grosse Werte.

Die Tabelle zeigt aber eine Systematik, aus der sich eine allgemeinere Analyse-Methode ableiten lässt.

Starte damit zu überlegen, wie oft *die innerste Schleife* ausgeführt wird. Wenn diese Anzahl von veränderlichen Werten abhängt, dann schreibe das genau so auf. Du kannst den Zusammenhang ganz explizit als Funktion für die Laufzeit (time \\(T\\)) der inneren Schleife (\\(T\_{inner}\\)) in Abhängigkeit der Variablen \\(i\\) formulieren: \\(T\_{inner}(i)\\).

Im [obigen Programmbeispiel](#code-example-2) entspricht die Anzahl Läufe der inneren Schleife ganz einfach dem jeweils gerade aktuellen Wert der Variablen `i`: \\(T\_{inner}(i) = i\\).

Im folgenden Beispiel ist das anders:

``` rouge highlight nowrap
for (int i = n; i >= 0; i--) {
    for(int j = 0; j < i * i; j++) {
        // Some Code
    }
}
```

Die Anzahl der Läufe der inneren Schleife ist in diesem Fall \\(i^2\\). Du erhältst also \\(T\_{inner}(i)=i^2\\).

Dieser innere Programmblock wird durch die äussere Schleife *mehrfach nacheinander* ausgeführt, allerdings mit verschiedenen Werten für die Variable `i`. Um eine Funktion \\(T(n)\\) für die Gesamtlaufzeit zu erhalten, musst Du diese einzelnen Laufzeiten *aufsummieren*:

\\\[T(n) = T\_{inner}(0) + T\_{inner}(1) + T\_{inner}(2) + ... + T\_{inner}(n-1).\\\]

Die Schreibweise mit den Auslassungspunkten (…​) ist etwas unhandlich und man kann damit schlecht rechnen. Deswegen verwendet man dafür meist die Notation mit *Gross-Sigma*:

\\\[\\sum\_{i=0}^{n-1} T\_{inner}(i) = T\_{inner}(0) + T\_{inner}(1) + ... + T\_{inner}(n-1).\\\]

Für das [mit der Tabelle oben untersuchte Programmbeispiel](#code-example-2) kannst Du für \\(T\_{inner}(i)\\) gerade \\(i\\) einsetzen:

\\\[T(n) = \\sum\_{i=0}^{n-1} i\\\]

Für das [andere Programmbeispiel](#code-example-3) setzt Du stattdessen \\(i^2\\) ein.

Du musst aber auch berücksichtigen, für *welche Werte von* `i` die innere Schleife "angestossen" wird. Bei diesem zweiten Beispiel sind das alle Werte ab `n` abwärts zählend bis einschliesslich 0. Für das Resultat der Summe ist die Reihenfolge allerdings egal und es gilt die Konvention bei *Gross-Sigma* immer den kleineren Wert unten zu schreiben und den grösseren oben. So erhältst Du:

\\\[T(n) = \\sum\_{i=0}^{n} i^2\\\]

Der Vorteil der *Gross-Sigma*-Schreibweise ist, dass es für solche Summen Formeln gibt. Eine davon, die sich lohnt auswendig zu kennen, ist bekannt als *Summenformel von Gauss*:

\\\[\\sum\_{i=1}^{n} i = \\frac{n \\cdot (n+1)}{2}\\\]

|    |                                                                                                                                                                                                                                                                                                                |
| -- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| ** | Wenn Du mit der Schreibweise und dem Rechnen mit der *Gross-Sigma*-Notation noch nicht geübt bist, hilft Dir vielleicht das Blatt [Keine Angst vor Gross-Sigma](resources/Keine%20Angst%20vor%20Gross-Sigma.pdf) weiter, auf dem wir Rechenregeln und auch ein paar nützliche Summenformeln aufgelistet haben. |

Setzt Du diese Schritte für das erste unserer beiden Programme zusammen, erhältst Du:

\\\[T(n) = \\sum\_{i=0}^{n-1} i = \\frac{(n-1) \\cdot n}{2} = \\frac{n^2}{2} - \\frac{n}{2}\\\]

Zusammen mit der [Regel für die asymptotische Komplexität von Polynomen](#polynom-regel) führt das dann schliesslich zu:

\\\[T(n) = \\frac{n^2}{2} - \\frac{n}{2} \\in O(n^2)\\\]

Etwas anders sieht der Fall aus für das zweite Beispielprogramm:

\\\[T(n) = \\sum\_{i=0}^{n} i^2 = \\frac{n^3}{3} + \\frac{n^2}{2} + \\frac{n}{6} \\in O(n^3)\\\]

Die beiden Beispiele zeigen, dass eine beliebte Faustregel zur Bestimmung von Komplexitätsklassen mit Vorsicht zu geniessen ist. Manchmal — aber eben nicht in unserem zweiten Beispiel — kannst Du die Komplexitätsklasse einfach dadurch ablesen, dass Du zählst, wie viele Schleifen ineinander geschachtelt sind.

Für Programme wie eine Matrix-Multiplikation funktioniert das gut. Nimm zur Vereinfachung an, die Matrizen `m1` und `m2` seien quadratisch mit Dimension `n`:

``` rouge highlight nowrap
for (int i = 0; i < n; i++) {
    for (j = 0; j < n; j++) {
        for (k = 0; k < n; k++) {
            m3[i][j] += m1[i][k] * m2[k][j];
        }
    }
}
```

Hier sind drei Schleifen ineinander geschachtelt und aus der Multiplikation der Laufzeiten (jeweils `n`) ergibt sich ein Polynom dritten Grades:

\\\[T(n) \\in O(n^3)\\\]

Betrachte zum Schluss dieses Abschnitts noch dieses Programm. In welche Komplexitätsklasse fällt es?

``` rouge highlight nowrap
for (int i = 1; i <= n; i++) {
    int j = 1;
    while (j * j <= i) {
        // do something here
        j++;
    }
}
```

Notiere zunächst die Funktion \\(T(n)\\) als Summe. (Denke daran, mit \\(T\_{inner}(i)\\) zu beginnen.) Vermutlich brauchst Du danach etwas Hilfe mit der Summenformel. Die findest Du in der *Lösung*.

**Lösung**

\\\[T\_{inner}(i) = \\sqrt(i)\\\]

\\\[T(n) = \\sum\_{i=1}^{n} \\sqrt{i}\\\]

Mithilfe der Summenformel

\\\[\\sum\_{i=1}^{n} \\sqrt{i} ≈ \\frac{2}{3} n^\\frac{3}{2}\\\]

erhältst Du:

\\\[T(n) \\in O(n^\\frac{3}{2}) = O(n \\sqrt{n})\\\]

Wo würdest Du diese Klasse in der [Tabelle gängiger Komplexitätsklassen](#_gängige_komplexitätsklassen_und_deren_anwendungen) einordnen?

**Programme mit geschachtelten Schleifen analysieren - so gehst Du vor**

1.  Analysiere zunächst nur die *innerste* Schleife. *Ignoriere* dabei zunächst das Programm darum herum.
    
    Modelliere das Verhalten mit einer *mathematischen Funktion* \\(T\_{inner}(...)\\). Modelliere *alle* Variablen, die das Verhalten dieses Programmstücks beeinflussen, als *Parameter dieser Funktion*.

2.  Modelliere *die jeweils nächste, weiter aussen liegende Schleife* als *Summe von Funktionswerten \\(T\_{inner}\\)*. Setze für Parameter von \\(T\_{inner}(...)\\), denen in der gerade betrachteten Schleife pro Aufruf Werte zugewiesen sind, diese Werte ein.
    
    So erhältst Du eine neue Funktion \\(T(...)\\) evtl. mit weniger Parametern.
    
    Oft eignet sich für diesen Schritt die Schreibweise mit dem Summenzeichen \\(\\sum\\).

3.  *Wiederhole Punkt 2*, bis Du das *gesamte Programm modelliert* hast. Leite die dann immer noch verbliebenen Parameter aus der Problemgrösse ab.

4.  Vereinfache die schliesslich so erhaltene Funktion \\(T(...)\\) z. B. mit Formeln und Rechenregeln von [Keine Angst vor Gross-Sigma](resources/Keine%20Angst%20vor%20Gross-Sigma.pdf) und ermittle z. B. mit den [Rechenregeln der O-Notation](#o-rechenregeln) die \_asymptotische Komplexitätsklasse.

5.  Ziehe aus dieser Komplexitätsklasse *Schlüsse über das Wachstumsverhalten* Deines Programms bei zunehmender Problemgrösse.

### 7\. Worst, Best und Average Case

Betrachte als Beispiel folgende Aufgabe: Suche in einem Array `a` den kleinsten Index `i` für den gilt: `a[i]` = 42.

Das lässt sich leicht mit dem Muster der sequenziellen Suche erledigen:

``` rouge highlight nowrap
int i = 0;
while (i < a.length && a[i] != 42) {
    i++;
}
```

Im Vergleich zu den bisher in diesem Kapitel untersuchten Programmen gibt es aber einen wichtigen Unterschied: Wie oft wird die `while`-Schleife ausgeführt? Wie würdest Du den Laufzeitaufwand des Programms mit der O-Notation beschreiben?

**Lösung**

Das lässt sich nicht genau beantworten, denn je nachdem, ob im Array der Wert 42 überhaupt, eher am Ende oder eher am Anfang enthalten ist, wird die Schleife öfter oder weniger oft ausgeführt.

Betrachte dazu folgende Situationen:



Abbildung 5. Die gesuchte Zahl ist im Array nicht enthalten.



Abbildung 6. Die gesuchte Zahl findet sich an der ersten Position im Array.



Abbildung 7. Es werden mehrmals hintereinander verschiedene Elemente gesucht, deren Position nicht vorhersagbar ist.

In den bisher betrachteten Programmbeispielen, war die Laufzeit immer *nur* von der Problemgrösse abhängig, aber nie von den Daten selbst. Das ist hier anders. Die Laufzeit hängt davon ab, ob und wenn wo in der abzusuchenden Sequenz sich ein "Treffer" ergibt.

Um die Frage nach der asymptotischen Laufzeitkomplexität zu beantworten, musst Du also zunächst klären, für welche Situation die Antwort gesucht ist. Zu unterscheiden sind:

  - *Worst Case*: Der ungünstigste Fall bzw. der maximal zu erwartende Aufwand.  
    Eine solche Situation ist dann ausschlaggebend, wenn die Analyse zeigen muss, mit welchem Aufwand in jedem Fall eine Lösung der Aufgabe möglich ist.  
    Die *Worst Case Analyse* untersucht die Situationen, in denen das Programm die maximale Anzahl Schritte macht.  
    Bei der sequenziellen Suche beispielsweise tritt dieser Fall ein, wenn die `while`-Schleife erst beendet wird, wenn `i < a.length` nicht mehr gilt. Das passiert, wenn das gesuchte Element gar nicht in der Sequenz zu finden ist. Die Laufzeit fällt dann in \\(O(n)\\).

  - *Best Case*: Der günstigste Fall bzw. der minimal zu erwartende Aufwand.  
    Eine solche Situation ist dann ausschlaggebend, wenn zu erwarten ist, dass die zu bearbeitenden Daten so strukturiert sind, dass sich die Aufgabe auf spezielle Art schnell erledigen lässt. Algorithmen, die von dieser Situation Gebrauch machen können, haben dann einen Vorteil gegenüber Verfahren, bei denen das nicht der Fall ist. Die *Best-Case-Analyse* untersucht die Situationen, in denen das Programm die minimale Anzahl Schritte macht.  
    Bei der sequenziellen Suche beispielsweise tritt dieser Fall ein, wenn die `while`-Schleife bei der ersten möglichen Gelegenheit beendet wird, weil `a[i] != 42` nicht gilt. Das passiert, wenn das gesuchte Element gerade am Anfang der Sequenz zu finden ist. Die Laufzeit fällt dann in \\(O(1)\\).

  - *Average Case*: Der durchschnittlich zu erwartende Fall.  
    Wird das Programm sehr oft und in unterschiedlichen Situationen ausgeführt, stellt sich die Frage, was der zu erwartende durchschnittliche Aufwand ist. Das beantwortet die *Average-Case-Analyse*, die jedoch meist weniger leicht fällt als die von Worst oder Best Case. Sie benötigt die Mittel der Wahrscheinlichkeitsrechnung und als Ausgangslage eine *Wahrscheinlichkeitsverteilung* der verschiedenen möglichen Fälle.  
      
    Im Fall der sequenziellen Suche stellt sich dazu einerseits die Frage, wie oft nach Elementen gesucht wird, die gar nicht in der Sequenz vorhanden sind, oder andersherum formuliert, mit welcher Wahrscheinlichkeit das gesuchte Element überhaupt gefunden wird. Die zweite Frage ist, wie verschiedene Elemente auf die Plätze verteilt sind. Hier kann man oft annehmen, dass alle `n` Plätze gleich wahrscheinlich sind, oder andersherum, dass für jeden Platz \\(i\\) die Wahrscheinlichkeit das Element dort das erste Mal anzutreffen gerade \\(\\frac{1}{n}\\) ist.  
      
    Die im Mittel zu erwartende Anzahl Schleifendurchläufe berechnest Du dann als Summe der mit der jeweiligen Wahrscheinlichkeit gewichteten Anzahl Schleifenläufe für jeden Platz:

\\\[\\sum\_{i=0}^{n-1} (\\frac{1}{n} \\cdot (i+1)) = \\frac{1}{n} \\cdot \\sum\_{i=1}^{n} i = \\frac{n \\cdot (n+1)}{2n} = \\frac{n+1}{2} \\in O(n)\\\]

*Average Case Analyse* werden wir im Modul *Programmieren 1* nicht weiter vertiefen.

### 8\. Komplexitätsklassen und kleine Problemgrössen

Das Mass der Asymptotischen Komplexität mit seiner O-Notation wurde bewusst so definiert, dass es für Problemgrössen etwas aussagt, die gegen unendlich wachsen. Das passt insofern zur Praxis, als Algorithmen auf immer grössere Probleme angewendet werden und ein Mass für den Zuwachs der Rechenzeit (oder des Bedarfs an anderen Ressourcen wie Speicher) dann wichtig ist. Ausserdem ist oft der Grenzwert \\(n\_0\\) aus der Definition der O-Notation genügend klein, um von realen Problemgrössen bereits überschritten zu werden.

Andererseits erklärt diese Grenze bei \\(n\_0\\), warum für kleine Probleme ein asymptotisch effizienter Algorithmus langsamer sein kann, als ein asymptotisch ineffizienter.

Achte auf diese Möglichkeit\!



Abbildung 8. Laufzeit-Modelle von zwei Algorithmen: \\(f(n \\cdot log\_2{n}+40)\\) (rot) und \\(g(n^2 + 2)\\) (grün).

Obwohl der Algorithmus mit der Komplexität \\(n \\cdot log\_2{n}+40\\) in die effizientere Komplexitätsklasse \\(O(n \\cdot log(n))\\) fällt, wird er bei einer kleinen Problemgrösse, vom Algorithmus mit der Komplexität \\(n^2 + 2\\), welcher in die schneller wachsende Komplexitätsklasse \\(O(n^2)\\) fällt, überholt.

Falls Schnittpunkt der Funktionen bekannt ist oder sich einigermassen genau abschätzen lässt, kann man sich dies zunutze machen und einen Cutoff im Code einführen:

``` rouge highlight nowrap
if(n < CUTOFF){
    algoN2(...); // faster until CUTOFF
}
else {
    algoNLogN(...); // faster after CUTOFF
}
```

### 9\. Zum Abschluss: Analyse des Motivations-Beispiels

Nun kannst Du den Kreis schliessen und die Programme [vom Anfang](#prime-testing) nochmals anschauen.

Die Methode `isPrime` ist jeweils eine sequenzielle Suche nach dem kleinsten Teiler. Ein genaues Modell, wann diese Suche genau abbricht, ist zu schwierig zu finden, da Primzahlen sehr unregelmässig verteilt sind. Beschränke Dich daher auf eine Worst Case Analyse.

Die Worst Case Laufzeit der fünf Versionen von `isPrime` zur Suche eines Teilers von `x` lassen sich durch die folgenden Funktionen beschreiben: \\(f\_1(x)=x\\), \\(f\_2(x) = \\frac{x}{2}\\), \\(f\_3(x) = \\frac{x}{4}\\), \\(f\_(x)=\\frac{x}{6}\\), \\(f\_5(x)=\\sqrt{x}\\).

Da konstante Faktoren auf die asymptotische Komplexitätsklasse keinen Einfluss haben, gehören die Funktionen \\(f\_1(n)\\) bis \\(f\_4(n)\\) allesamt zu \\(O(n)\\). Für alle vier Programme gilt deswegen gleichermassen, dass sie auf eine Verdoppelung der Problemgrösse mit einer Verdoppelung der Laufzeit reagieren.

Anders sieht es bei dem fünften Programm aus. Es gilt \\(f\_5(n) \\in O(\\sqrt{n})\\).

Es gilt: \\(\\frac{\\sqrt{2n}}{\\sqrt{n}} = \\sqrt{\\frac{2n}{n}}=\\sqrt{2}=1.41421...\\). Diese Rechnung zeigt, dass bei einer Verdoppelung der Problemgrösse die Zeit nur um den Faktor 1.41421 …​ anwächst. [Abbildung 9](#plot_isprime_o) zeigt diese Verhältnisse. Auch für anwachsende Werte bleibt \\(f\_5\\) vergleichsweise nahe bei der x-Achse, während sich die Geraden von \\(f\_1\\) bis \\(f\_4\\) klar davon entfernen.



Abbildung 9. **Funktionen \\(f\_1\\) bis \\(f\_5\\)**

Noch deutlicher wird dieser Unterschied, wenn Du in [Abbildung 10](#plot-million-primes-o) die Summen der Funktionen betrachtest, entsprechend der Berechnung aller Primzahlen bis zur Grenze `n`. Hier kannst Du gut den Unterschied zwischen dem Wachstum *irgendeiner* quadratisch anwachsenden Funktion zu einer Funktion aus \\(O(n\\sqrt{n})\\) erkennen.



Abbildung 10. **Summen der Funktionswerte von \\(f\_1\\) bis \\(f\_5\\)**

---

# W05-O-Notation – Basisaufgaben

## [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w05-o-notation/basisaufgaben.html)

[**](basisaufgaben.pdf)

### 1\. Laufzeit-Analyse

Gegeben sind mehrere Codesnippets. Es gilt nun für jedes Snipped folgende Fragen, ohne den Computer, zu beantworten:

1.  Findet das für die Laufzeitkomplexität relevante Codestück / Das Codestück welches am meisten ausgeführt wird.

2.  Wie oft wird dieser Teil ausgeführt?

3.  Gib die asymptotische Komplexität des Codestücks mit der O-Notation an.

a)

``` rouge highlight nowrap
int t = 0, i = 0;
while (i < 20 * n) {
    t += i;
    i++;
}
```

**Lösung**

1.  Die Schleifenbedingung `i < 20 * n`

2.  \\(T(n) = 20 \* n +1\\)

3.  \\(T(n) ∈ O(n)\\)

b)

``` rouge highlight nowrap
int t = 0;
for (int i = n; i >= 0; i--) {
    for (int j = 0; j < n; j++) {
        t += i * j;
    }
}
```

**Lösung**

1.  Die innere Schleifenbedingung `j < n`

2.  \\(T(n) = (n+1)^2\\)

3.  \\(T(n) ∈ O(n^2)\\)

c)

``` rouge highlight nowrap
int t = 0;
for (int i = 1; i <= n; i++) {
    for (int j = 0; j < n / 2; j++) {
        t += i * j;
    }
    for (int j = 0; j < n; j++){
        t += i * j;
    }
    for (int j = 0; j * j < n; j++) {
        t += i * j;
    }
}
```

**Lösung**

Die drei innere Schleifenbedingungen `j < n / 2`, `j < n` und `j * j < n`

Wir finden zuerst die Laufzeit der inneren Loops:

\\(T\_1(n) = \\frac{n}{2}+1\\)

\\(T\_2(n) = n+1\\)

\\(T\_3(n) = \\sqrt{n}+1\\)

Somit ergibt sich eine Gesamtkomplexität:

\\\[T(n) = n × (T\_1(n) + T\_2(n) + T\_3(n)) = n × (\\frac{n}{2}+1 + n+1 + \\sqrt{n}+1)\\\]

Dies vereinfachen wir:

\\\[T(n) = \\frac{n^2}{2}+n + n^2+n + n^{\\frac{3}{2}}+n = \\frac{3}{2}n^2 + n^{\\frac{3}{2}} + 3n\\\]

Und kommen zum Fazit:

\\(T(n) ∈ O(n^2)\\)

d)

``` rouge highlight nowrap
int i = 0;
while (i < n) {
    if (i * 2 == 4) {
        break;
    } else {
        i++;
    }
}
```

**Lösung**

Zuerst sollte man das Program umschreiben:

``` rouge highlight nowrap
int i = 0;
while (i < n && i * 2 != 4) {
    i++;
}
```

Der meist ausgeführte / relevante Codeteil ist auch hier die Schleifenbedingung. Sobald das `i` den Wert 2 erreicht, brechen wir ab. Somit lässt sich sagen:

\\(T(n) = 3\\) | \\(n\>2\\)

\\(T(n) ∈ O(1)\\)

### 2\. Programm Vergleich

Für zwei Programme A und B wurden folgende Laufzeiten ermittelt:

\\(f\_A(n)=150n \\times log\_2 n\\)

\\(f\_B(n)=n^2\\)

Beantworte dazu folgende Fragen:

1.  Welches Programm läuft schneller für Problemgrössen von n \> 10‘000?

2.  Welches Programm läuft schneller für Problemgrössen von n \< 100?

3.  Welches Programm läuft schneller für eine Problemgrösse von n = 1000?

4.  Welcher Cutoff Punkt sollte man wählen um die Geschwindigkeit zu maximieren? Löse dies grafisch mit [Geogebra](https://www.geogebra.org/calculator).

**Lösung**

|    |        |               |    |               |
| -- | ------ | ------------- | -- | ------------- |
|    | n      | \\(f\_A(n)\\) |    | \\(f\_B(n)\\) |
| a. | 10'001 | 19'933'778.14 | \< | 100'020'001   |
| b. | 99     | 98'445.95     | \> | 9'801         |
| c. | 1'000  | 1'494'867.64  | \> | 1'000'000     |

Lösung zu d.



Figure 1. Man erkennt die beiden Funktionen für \\(f\_A\\) und \\(f\_B\\). Folgt man der im Schnittpunkt A gelegten Senkrechten sieht man den Punkt B auf der x-Achse. Der Cutoff Punkt liegt somit bei \~ 1600.

### 3\. Komplexität von Funktionen

Du hast die O-Notation als Werkzeug kennengelernt, mit dem Funktionen nach ihrem Wachstumsverhalten für annähernd ins Unendliche wachsende Parameter klassifiziert werden können.

a) Gebe zu den folgenden Funktionen die Komplexitätsklasse mit der O-Notation an:

\\(f\_1(n) = 24 + 2^n + 4^n + n \\times log\_4(n)\\)

\\(f\_2(n) = 5n^3 + 25n + 125\\)

\\(f\_3(n) = 2n + 4 \\times log\_{10}(n) + 8n\\)

\\(f\_4(n) = 7n \\times (log\_2(n) + 15)\\)

b) Ordne die Funktionen \\(f\_1\\) bis \\(f\_4\\) aus a) aufsteigend nach ihrem asymptotischen Wachstum. Gruppiere gleich schnell wachsende Funktionen dabei klar erkennbar.

**Lösung**

a)

\\(f\_1(n) ∈ O(4^n)\\)  
\\(f\_2(n) ∈ O(n^3)\\)  
\\(f\_3(n) ∈ O(n)\\)  
\\(f\_4(n) ∈ O(n \\times log(n))\\)

b)

\\(f\_3\\), \\(f\_4\\), \\(f\_2\\), \\(f\_1\\)

---

# W05-O-Notation – Vertiefungsaufgaben

## [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w05-o-notation/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

### 1\. Laufzeitanalyse der binären Suche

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

### 2\. Laufzeitanalyse InsertionSort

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

### 3\. The Wolf of While Street

Angenommen, man handelt mit Aktien und möchte rückblickend den grössten möglichen Kursgewinn berechnen, d.h. den optimalen Einstiegs- (Kauf) und Ausstiegszeitpunkt (Verkauf) bestimmen. Oft sieht man die Kurse in einem Graphen. Die folgende Abbildung illustriert die Aufgabe.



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
