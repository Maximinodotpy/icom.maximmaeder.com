---
aliases:
  - Cramersche Regel
  - Cramer
---
> [!abstract] Satz
> Für das LGS $A\vec{x} = \vec{b}$ mit $A \in \mathbb{R}^{n \times n}$ gilt, falls $\det(A) \neq 0$:
> $$x_k = \frac{\det(A_k)}{\det(A)}$$
> Dabei ist $A_k$ die Matrix $A$, in der die **$k$-te Spalte durch $\vec{b}$ ersetzt** wurde.
>
> Die <span style='color: var(--custom-word-green, green)'>Regel von Cramer</span> liefert jede Unbekannte einzeln, ohne das ganze LGS zu lösen. Für $2 \times 2$ und $3 \times 3$ praktisch, für grössere Systeme ist die [[Gauss-Elimination]] schneller.
>
> Ist $\det(A) = 0$, funktioniert sie nicht (keine oder unendlich viele Lösungen, siehe [[Äquivalenzsatz zur Invertierbarkeit]]).
> ^definition

> [!tip] Vorgehen
> 1. $\det(A)$ berechnen. Ist sie $0$, abbrechen.
> 2. Für jede Unbekannte $x_k$: Spalte $k$ durch $\vec{b}$ ersetzen, [[Determinante]] berechnen.
> 3. Durch $\det(A)$ teilen.
> 4. Probe in einer Originalgleichung.

> [!example]+ Beispiel
> $$\begin{aligned} 2x + y &= 5 \\ x - y &= 1 \end{aligned} \qquad A = \begin{pmatrix} 2 & 1 \\ 1 & -1 \end{pmatrix}, \quad \vec{b} = \begin{pmatrix} 5 \\ 1 \end{pmatrix}$$
> $$\det(A) = 2 \cdot (-1) - 1 \cdot 1 = -3$$
> $$x = \frac{\det\begin{pmatrix} \mathbf{5} & 1 \\ \mathbf{1} & -1 \end{pmatrix}}{-3} = \frac{-5 - 1}{-3} = 2, \qquad y = \frac{\det\begin{pmatrix} 2 & \mathbf{5} \\ 1 & \mathbf{1} \end{pmatrix}}{-3} = \frac{2 - 5}{-3} = 1$$
> Probe: $2 \cdot 2 + 1 = 5$ $\checkmark$, $2 - 1 = 1$ $\checkmark$
>
> Kontrolle mit Gauss:
> ```lag
> gauss
> 2 1 | 5
> 1 -1 | 1
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 4.5 LGS mit der Regel von Cramer lösen]]
