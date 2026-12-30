---
aliases:
  - erweiterte Koeffizienten Matrix
  - Koeffizientenmatrix
  - erweiterte Koeffizientenmatrix
---
> [!abstract] Definition
> Schreibt man nur die Koeffizienten eines LGS in [[Standardform eines linearen Gleichungssystems|Standardform]] als [[Matrix]], erhält man die <span style='color: var(--custom-word-green, green)'>Koeffizientenmatrix</span> $A$.
>
> Ergänzt man $A$ um die Spalte der rechten Seiten (der Konstanten), erhält man die <span style='color: var(--custom-word-green, green)'>erweiterte Koeffizientenmatrix</span> $(A \mid \vec{b})$.
>
> Jede Zeile ist eine Gleichung, jede Spalte gehört zu einer Variablen. So muss man beim Rechnen die Variablen nicht mitschreiben.
> ^definition

> [!example]+ Beispiel
> $$\begin{aligned} 2x + 3y - z &= 5 \\ -x + y \phantom{{}-z} &= 4 \\ 4y + 2z &= 0 \end{aligned}$$
> Fehlende Variablen bekommen eine $0$:
> $$A = \begin{pmatrix} 2 & 3 & -1 \\ -1 & 1 & 0 \\ 0 & 4 & 2 \end{pmatrix}, \qquad (A \mid \vec{b}) = \left(\begin{array}{ccc|c} 2 & 3 & -1 & 5 \\ -1 & 1 & 0 & 4 \\ 0 & 4 & 2 & 0 \end{array}\right)$$
>
> Als Matrixgleichung geschrieben: $A \cdot \vec{x} = \vec{b}$ mit $\vec{x} = \begin{pmatrix} x \\ y \\ z \end{pmatrix}$ ([[Matrixprodukt]]).
>
> ```lag
> gauss
> 2 3 -1 | 5
> -1 1 0 | 4
> 0 4 2 | 0
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 1.3 Gauss-Elimination mit drei Unbekannten]]
