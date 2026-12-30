---
aliases:
  - Rang
  - Rang-Kriterium
  - rang
---
> [!abstract] Definition
> Der <span style='color: var(--custom-word-green, green)'>Rang</span> $\text{rang}(A)$ einer [[Matrix]] $A$ ist die Anzahl Zeilen, die nach dem [[Gauss-Elimination|Gauss-Eliminationsverfahren]] **keine Nullzeilen** sind (= Anzahl Pivots).
>
> Er zählt, wie viele Gleichungen wirklich neue Information enthalten.
> ^definition

> [!abstract] Satz
> Ein LGS besitzt entweder **keine**, **genau eine** oder **unendlich viele** Lösungen.
>
> <span style='color: var(--custom-word-green, green)'>Rang-Kriterium</span>: Sei $A$ die Koeffizientenmatrix, $(A \mid \vec{b})$ die [[Koeffizienten Matrix|erweiterte Koeffizientenmatrix]] und $n$ die Anzahl Variablen. Dann gilt:
>
> | Bedingung | Lösungen | in der Zeilenstufenform sichtbar als |
> | --- | --- | --- |
> | $\text{rang}(A \mid \vec{b}) \neq \text{rang}(A)$ | keine | Widerspruchszeile $(0 \; \cdots \; 0 \mid c)$, $c \neq 0$ |
> | $\text{rang}(A \mid \vec{b}) = \text{rang}(A) = n$ | genau eine | Pivot in jeder Spalte |
> | $\text{rang}(A \mid \vec{b}) = \text{rang}(A) < n$ | unendlich viele | $n - \text{rang}$ [[Pivot- und freie Variablen\|freie Variablen]] |
> ^rang-kriterium

> [!tip] Vorgehen (auch mit Parameter $k$)
> 1. Erweiterte Koeffizientenmatrix auf Zeilenstufenform bringen. Mit Parameter: **nie durch einen Term mit $k$ teilen**, der $0$ sein könnte.
> 2. Kritische Werte finden: Für welche $k$ wird ein Pivot $0$?
> 3. Für jeden Fall (kritische Werte einzeln, alle anderen $k$ zusammen) Rang von $A$ und $(A \mid \vec{b})$ vergleichen.

> [!example]+ Beispiel
> **Rang bestimmen:**
> $$\text{rang}\begin{pmatrix} 1 & 2 \\ 3 & 6 \end{pmatrix} = 1 \;(\text{2. Zeile} = 3 \cdot \text{1. Zeile}), \qquad \text{rang}\begin{pmatrix} 1 & 2 \\ 0 & 5 \end{pmatrix} = 2, \qquad \text{rang}\begin{pmatrix} 1 & 0 & 4 \\ 0 & 1 & 2 \end{pmatrix} = 2$$
>
> **Alle drei Fälle:**
>
> | LGS | Zeile 2 nach Gauss | $\text{rang}(A)$, $\text{rang}(A \mid \vec{b})$ | Lösung |
> | --- | --- | --- | --- |
> | $x + y = 2$, $\; 2x + 2y = 5$ | $(0 \;\; 0 \mid 1)$ | $1 \neq 2$ | keine |
> | $x + y = 2$, $\; x - y = 0$ | $(0 \;\; {-2} \mid {-2})$ | $2 = 2 = n$ | $x = y = 1$ |
> | $x + y = 2$, $\; 2x + 2y = 4$ | $(0 \;\; 0 \mid 0)$ | $1 = 1 < 2$ | unendlich viele |
>
> ```lag
> gauss
> 1 1 | 2
> 2 2 | 5
> ```

> [!example]+ Beispiel
> **Fallunterscheidung:** $\; x + ky = 1, \;\; kx + y = 1$
> $$\left(\begin{array}{cc|c} 1 & k & 1 \\ k & 1 & 1 \end{array}\right) \xrightarrow{L_2 - kL_1} \left(\begin{array}{cc|c} 1 & k & 1 \\ 0 & 1 - k^2 & 1 - k \end{array}\right)$$
> Kritisch ist $1 - k^2 = 0$, also $k = 1$ oder $k = -1$:
> - $k = 1$: Zeile 2 wird $(0 \;\; 0 \mid 0)$, Rang $1 = 1 < 2$, **unendlich viele** Lösungen.
> - $k = -1$: Zeile 2 wird $(0 \;\; 0 \mid 2)$, Rang $1 \neq 2$, **keine** Lösung.
> - sonst: Rang $2 = 2 = n$, **genau eine** Lösung ($x = y = \frac{1}{1 + k}$).

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 1.7 Rang bestimmen]]
>
> ![[Beispiel 1.8 Sonderfälle bei einer Gleichung mit einer Unbekannten]]
>
> ![[Beispiel 1.9 Rang und Lösbarkeit vergleichen]]
>
> ![[Beispiel 1.10 Fallunterscheidung mit einem Parameter k]]
>
> ![[Beispiel 1.12 Vollständige Fallunterscheidung mit einem Parameter k]]
