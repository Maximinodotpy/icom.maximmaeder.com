---
aliases:
  - allgemeine Lösung
---
> [!abstract] Definition
> Be einer linearen Rekursionsgleichung erster Ordnung $f(n) = a \cdot f(n-1)$ heisst $c \cdot a^n$ <span style='color: var(--custom-word-green, green)'>allgemeine Lösung</span>. Hierbei ist $c \in \mathbb{R}$ eine Konstante.
>
>

## <u>homogene</u> lineare Rekursionsgleichungen

Zu lösen ist eine Gleichung des Typs: $f(n) = a \cdot f(n-1)$ (es hat also keinen Störterm = homogen)

Hier gilt: $f(n) = a^1 \cdot f(n-1) = a^2 \cdot f(n-2) = ... = a^n \cdot f(0)$

Die Lösung der Rekursionsgleichung $f(n) = a \cdot f(n-1)$ mit der Anfangsbedingung $f(0) = A$ ist also $f(n) = A \cdot a^n$.

> [!example]+ Beispiel
> Die allgemeine Lösung der homogenen Gleichung $f(n) = 2 \cdot f(n-1)$ ist $c \cdot 2^n$. ($c$ ist hier noch ein Platzhalter weil die Anfangsbedingung nicht bekannt ist, $c$ muss hier stehen denn wenn nichts dort stehen würde wäre die Anfangsbedingung $f(0) = 1$)
>
> Die allgemeine Lösung der homogenen Gleichung $f(n) = 2 \cdot f(n-1)$ mit der Anfangsbedingung $f(0) = 3$ ist $3 \cdot 2^n$

## <u>inhomogene</u> lineare Rekursionsgleichungen

Zu lösen ist eine Gleichung des Typs: $f(n) = a \cdot f(n-1) + s(n)$ (es hat also einen Störterm)

Wir betrachten beispielhaft die Gleichung $f(n) = 2 \cdot f(n-1) + 3^n$

Der <u>Störterm</u> ist also: $s(n) = 3^n$

Damit kommt auf der rechten Seite der Gleichung der Exponentialausdruck $3^n$ vor.

Damit die Gleichung erfüllt sein kann, muss $3^n$ also auch auf der linken Seite der Gleichung vorkommen. $f(n)$ muss also $3^n-1 = \frac{1}{3} \cdot 3^n$

$3^n$ kann es aber nicht alleine sein, da auf der rechten Seite ja noch $2 \cdot f(n-1)$ vorkommt. In $f(n-1)$ muss also $3^{n-1} = \frac{1}{3} \cdot 3^n$ drinstecken.

In $f(n)$ steckt also ein Vielfaches von $3^n$ drin.

> Ein mögliches vorgehen zum lösen einer inhomogenen Rekursionsgleichung ist also, den Störterm anzuschauen und dann eine allgemeine Form (mit noch zu bestimmenden Unbekannten) als Lösung anzusetzen. diesen sogenannte Ansatz in die Gleichung einsetzen und damit die Unbekannten zu bestimmen!

Das funktioniert für Störterme vom Typ:

- **Polynom** (zb. $s(n) = n^2$, $s(n) = n^3 + 1$ oder $s(n) = 2n^2 + n - 5$)
  Dann wählt man als Ansatz ein allgemeines Polynom.

  $n = an + b$ (Polynom 1. Grades)
  $n^2 = an^2 + bn + c$ (Polynom 2. Grades)
  $n^3 = an^3 bn^2 + cn + d$ (Polynom 3. Grades)
  etc.

- **Exponentialfunktion** (zb. $s(n) = 2^n$ oder $s(n) = 3 \cdot 5^n$)
  Dann wählt man als Ansatz eine Konstante mal die Exponentialfunktion.
- **Polynom mal Exponentialfunktion** (zb. $s(n) = (n^2 + 1) \cdot 2^n$)
  Dann wählt man als Ansatz ein allgemeines Polynom mal die Exponentialfunktion.

## Ansatz-Tabelle

| Störterm Beispiele                                 | Ansatz                     |
| -------------------------------------------------- | -------------------------- |
| $n$<br>(Polynom 1. Grades)                         | $b_1n + b_0$               |
| $3n^2 + 1$<br>(Polynom)                            | $b_2n^2 + b_1n + b_0$      |
| $2^n$<br>(Exponentialfunktion)                     | $b \cdot 2^n$              |
| $n \cdot 2^n$<br>(Polynom mal Exponentialfunktion) | $(b_1n + b_0) \cdot 2^n$   |
| $f(n) = 1.1 \cdot f(n-1) - 10'000$<br>(Konstant)   | $a = 1.1 \cdot a - 10'000$ |

## Schritte Rezept

1. **Homogene Lösung** $\rightarrow c \cdot a^n$
2. **Spezielle Lösung**
	1. Ansatz wählen (Konstant, Polynom festen Grades, Exponentialfunktion oder Polynom mal Exponentialfunktion)
	2. (Neuer Ansatz $\cdot n$ sofern der Resonanzfall eintritt (Ein Resonanzfall liegt vor, wenn der gewählte Ansatz für die spezielle (inhomogene) Lösung **bereits ganz oder teilweise in der homogenen Lösung steckt** (also dieselbe Funktionsform / Basis hat – typischerweise bei einer Störfunktion der Form $k \cdot a^n$, bei der die Basis $a$ mit dem Wachstumsfaktor $a$ aus der homogenen Lösung $c \cdot a^n$ übereinstimmt))
	3. Einsetzen und soweit vereinfachen damit man sehen kann welche Werte ($a, b, c, ...$) sind.
3. allgemeine Lösung $f(n) = f_{hom} + f_{inh}(n)$
4. mit bekanntem $f(0)$ oder $f(1)$ das $c$ herausfinden.
5. Lösung $f(n) = c \cdot a^n + f_{inh}(n)$

