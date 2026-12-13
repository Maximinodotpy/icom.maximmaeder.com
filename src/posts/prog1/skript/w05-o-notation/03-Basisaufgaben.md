# [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w05-o-notation/basisaufgaben.html)

[**](basisaufgaben.pdf)

## 1\. Laufzeit-Analyse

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

## 2\. Programm Vergleich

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

![cutoff](../_original/w05-o-notation/resources/cutoff.png)

Figure 1. Man erkennt die beiden Funktionen für \\(f\_A\\) und \\(f\_B\\). Folgt man der im Schnittpunkt A gelegten Senkrechten sieht man den Punkt B auf der x-Achse. Der Cutoff Punkt liegt somit bei \~ 1600.

## 3\. Komplexität von Funktionen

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
