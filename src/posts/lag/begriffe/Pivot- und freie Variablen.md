---
aliases:
  - Pivot
  - Pivotvariable
  - freie Variable
  - freie Variablen
---
> [!abstract] Definition
> In der [[Zeilenstufenform]] heisst der erste Eintrag $\neq 0$ jeder Zeile <span style='color: var(--custom-word-green, green)'>Pivot</span>. Die Variable seiner Spalte ist eine <span style='color: var(--custom-word-green, green)'>Pivotvariable</span>.
>
> Variablen, deren Spalte **keinen** Pivot hat, sind <span style='color: var(--custom-word-green, green)'>freie Variablen</span>. Man darf sie beliebig wählen ($x_k = t$, $t \in \mathbb{R}$), die Pivotvariablen werden dann durch sie ausgedrückt.
>
> Anzahl freie Variablen $=$ Anzahl Variablen $-$ [[Rang einer Matrix|Rang]]. Gibt es mindestens eine freie Variable (und keinen Widerspruch), hat das LGS **unendlich viele** Lösungen.
> ^definition

> [!tip] Vorgehen
> 1. Matrix auf (am besten [[reduzierte Zeilenstufenform|reduzierte]]) Zeilenstufenform bringen.
> 2. Pivots einkreisen. Spalten ohne Pivot $=$ freie Variablen, je einen Parameter $t, s, \dots$ dafür einsetzen.
> 3. Jede Zeile nach ihrer Pivotvariable auflösen.
> 4. Lösung als Vektor schreiben: konstanter Teil $+ \; t \cdot (\dots)$.

> [!example]+ Beispiel
> $$\left(\begin{array}{ccc|c} \boxed{1} & 2 & 0 & 3 \\ 0 & 0 & \boxed{1} & -1 \end{array}\right)$$
> Pivots in Spalte 1 und 3, also sind $x_1, x_3$ Pivotvariablen und $x_2 = t$ ist frei.
> $$x_3 = -1, \qquad x_1 = 3 - 2t \qquad\Rightarrow\qquad \vec{x} = \begin{pmatrix} 3 \\ 0 \\ -1 \end{pmatrix} + t \begin{pmatrix} -2 \\ 1 \\ 0 \end{pmatrix}$$
>
> **Eine einzige Gleichung** $x + 2y - z = 4$ hat einen Pivot ($x$) und zwei freie Variablen $y = s$, $z = t$:
> $$\vec{x} = \begin{pmatrix} 4 \\ 0 \\ 0 \end{pmatrix} + s \begin{pmatrix} -2 \\ 1 \\ 0 \end{pmatrix} + t \begin{pmatrix} 1 \\ 0 \\ 1 \end{pmatrix}$$
> Das ist eine Ebene in [[Parameterform]].
>
> ```lag
> gauss
> 1 2 0 | 3
> 0 0 1 | -1
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 1.5 Allgemeine Lösung bei einer einzigen Gleichung]]
>
> ![[Beispiel 1.6 Pivot- und freie Variablen]]
