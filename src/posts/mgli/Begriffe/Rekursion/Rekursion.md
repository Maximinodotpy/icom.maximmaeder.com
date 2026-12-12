---
aliases:
  - rekursiv
  - Rekusion
---

## Suchalgorithmen

### [[Linear Search]]

![[Linear Search]]

### [[Binary Search]]

![[Binary Search]]

## Ziel: Geschlossene Formel für $T(n)$ finden (zb. um die Algorithmen miteinander zu vergleichen)

### [[reelle Zahlenfolge]]

![[reelle Zahlenfolge]]

### [[explizite Darstellung]]

![[explizite Darstellung]]

### rekursive Darstellung

![[Rekursion rekursive Darstellung]]

### [[Fibonacci-Folge]]

![[Fibonacci-Folge]]

### [[Rekursion Rekursionsbaum|Rekursionsbaum]]

![[Rekursion Rekursionsbaum]]

## eine rekursive Darstellung in eine [[explizite Darstellung]] umwandeln. (induktives Schliessen)

In der expliziten Darstellung ist es viel einfach ein beliebiges [[Folgenglied]] zu berechnen. Es kann daher nützlich sein, eine Zahlenfolge in rekursiver Darstellung in die [[explizite Darstellung]] umzuwandeln.

Bei einfachen Folgen in rekursiver Darstellung kann man die ersten [[Folgenglied|Folgenglieder]] ausrechnen und dann hoffen, dass man eine [[explizite Darstellung]] "sieht"

Von der gefundenen Vermutung muss man dann noch beweisen, dass sei tatsächlich korrekt ist.

Dieses Vorgehen nennt man <span style='color: var(--custom-word-green, green)'>induktives Schliessen</span>.

Es funktioniert nur bei sehr einfachen Folgen. wir werden aber noch ein Verfahren kennen, wie man zu einer grossen Klasse von rekursiv gegebenen Folgen eine explizite Darstellung bestimmen kann, ohne dass man Glück haben muss, eine explizite Formel ablesen zu können.

> [!example]+ Beispiel
> ![[mgli/lektionen/9-rekursion/9-rekursion-übungen.md#^frame=UAJmsafG]]

### Strategien

#### Nicht sofort ausrechnen, Struktur stehen lassen!
Das ist der effektivste Trick überhaupt: Rechne Zwischenergebnisse **nicht** komplett aus, sondern lass sie als **Potenzen, Produkte oder Summen** stehen.
- _Beispiel:_ Statt $1, -2, 4, -8, 16$ schreibst du direkt:$$f(1) = 1, \quad f(2) = (-2)^1, \quad f(3) = (-2)^2, \quad f(4) = (-2)^3$$
- So springt dir der Zusammenhang zwischen Index $n$ und Exponent ($n-1$) sofort ins Auge.

#### Den „Rekursions-Typ“ an der Formel ablesen
Schau dir an, _was_ in der Rekursionsvorschrift mit $f(n-1)$ gemacht wird:

| **Rekursions-Muster** | **Typische explizite Form** | **Beispiel** |
| --- | --- | --- |
|**$f(n-1) + d$** (fester Summand)|**Linear:** $f(1) + (n-1) \cdot d$|$+3$ pro Schritt $\rightarrow 3n + \dots$|
|**$q \cdot f(n-1)$** (fester Faktor)|**Exponential:** $f(1) \cdot q^{n-1}$|$\cdot (-2)$ pro Schritt $\rightarrow (-2)^{n-1}$|
|**$q \cdot f(n-1) + d$** (Faktor + Konstante)|**Verschobene Potenz:** $a \cdot q^n + b$|$2 \cdot f(n-1) + 1 \rightarrow 2^n - 1$|
|**$(f(n-1))^k$** (Folge wird potenziert)|**Doppelpotenz:** $(f(1))^{k^{n-1}}$|$(\dots)^3$ pro Schritt $\rightarrow (-2)^{3^{n-1}}$|
|**$f(n-1) + g(n)$** (variabler Summand)|**Summe / Polynom** (z. B. $n^2$ oder $\frac{n(n+1)}{2}$)|$+n$ pro Schritt $\rightarrow \frac{n(n+1)}{2}$|

#### Bekannte Vergleichsfolgen danebenlegen
Wenn eine Folge krumm aussieht, schreib direkt darüber oder darunter die Standard-Reihen für $n = 1, 2, 3, 4, 5$:
- **Zweier- / Dreierpotenzen:** $2, 4, 8, 16, 32$ bzw. $3, 9, 27, 81$ _(oft liegt die Folge genau $\pm 1$ oder $\pm c$ daneben)_
- **Quadratzahlen:** $1, 4, 9, 16, 25$ _(erkennst du daran, dass die Differenzen zwischen zwei Gliedern immer um $+2$ wachsen)_
- **Dreieckszahlen:** $1, 3, 6, 10, 15 \implies \frac{n(n+1)}{2}$
- **Fakultäten:** $1, 2, 6, 24, 120 \implies n!$ _(wenn bei jedem Schritt mit $n$ multipliziert wird)_

#### Vorzeichen und Startindex getrennt behandeln
- **Wechselndes Vorzeichen ($+, -, +, -$):** Sofort $(-1)^{n-1}$ (startet mit $+$) oder $(-1)^n$ (startet mit $-$) herausziehen und nur noch die Beträge anschauen.
- **Index-Verschiebung ($n$ vs. $n-1$):** Prüfe immer mit $n=1$ (oder $n=0$, falls die Folge dort startet). Wenn deine Formel bei $n=1$ einen Schritt zu weit ist, ersetze im Exponenten oder Faktor einfach $n$ durch $(n-1)$.

### Differenzen- und Quotiententest (wenn man gar nichts sieht)
- **Differenzen bilden:** Zieh jeweils $f(n) - f(n-1)$ ab.
    - Sind die Differenzen konstant $\rightarrow$ lineare Formel ($a \cdot n + b$).
    - Wachsen die Differenzen gleichmässig ($+2, +4, +6, \dots$) $\rightarrow$ quadratische Formel ($a \cdot n^2 + b \cdot n + c$).
- **Quotienten bilden:** Teile $\frac{f(n)}{f(n-1)}$. Ist das Verhältnis konstant $q \rightarrow$ Exponentialformel mit $q^{n-1}$.