---
aliases:
  - Inverse
  - invertierbar
  - singulär
  - regulär
---
> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>inverse [[Matrix]]</span> $A^{-1}$ zu einer [[Quadratmatrix]] $A$ ist die [[Matrix]], die mit $A$ multipliziert die [[Einheitsmatrix]] ergibt: $A^{-1} \cdot A = I$.
>
> Sie existiert genau dann, wenn $\det(A) \neq 0$ ist;
>
> dann heisst $A$ <span style='color: var(--custom-word-green, green)'>invertierbar</span> (regulär), sonst <span style='color: var(--custom-word-green, green)'>singulär</span>.
>
> Weitere gleichwertige Bedingungen stehen im [[Äquivalenzsatz zur Invertierbarkeit]].
> ^definition

> [!example]+ Beispiel
> $$A = \begin{pmatrix} 2 & 1 \\ 1 & 1 \end{pmatrix} \qquad A^{-1} = \begin{pmatrix} 1 & -1 \\ -1 & 2 \end{pmatrix}$$
> Probe: $A \cdot A^{-1} = \begin{pmatrix} 1 & 0 \\ 0 & 1 \end{pmatrix} = I$

## Inverse eine 2x2-[[Matrix]]

> [!abstract] Satz
> Für $A = \begin{pmatrix} a & b \\ c & d \end{pmatrix}$ mit $\det(A) = ad - bc \neq 0$ gilt:
> $$A^{-1} = \frac{1}{ad - bc} \begin{pmatrix} d & -b \\ -c & a \end{pmatrix}$$
> In Worten: [[Hauptdiagonale]] vertauschen, [[Nebendiagonale]] mit Minus, alles durch die [[Determinante]] teilen.
> ^inverse-2x2

> [!example]+ Beispiel
> $$A = \begin{pmatrix} 4 & 3 \\ 2 & 1 \end{pmatrix}, \quad \det(A) = 4 \cdot 1 - 3 \cdot 2 = -2$$
> $$A^{-1} = \frac{1}{-2} \begin{pmatrix} 1 & -3 \\ -2 & 4 \end{pmatrix} = \begin{pmatrix} -\frac{1}{2} & \frac{3}{2} \\ 1 & -2 \end{pmatrix}$$


## Inverse einer beliebigen [[Matrix]] ([[Gauss-Jordan Verfahren]])

![[Gauss-Jordan Verfahren]]

## LGS mit der Inversen lösen

> [!abstract] Satz
> Ist $A$ invertierbar, hat $A\vec{x} = \vec{b}$ genau eine Lösung:
> $$\vec{x} = A^{-1}\vec{b}$$
> (beide Seiten **von links** mit $A^{-1}$ multiplizieren). Lohnt sich, wenn man dasselbe $A$ mit mehreren rechten Seiten $\vec{b}$ lösen muss.
> ^lgs

> [!example]+ Beispiel
> $2x + y = 3, \; x + y = 2$, also $A = \begin{pmatrix} 2 & 1 \\ 1 & 1 \end{pmatrix}$, $\vec{b} = \begin{pmatrix} 3 \\ 2 \end{pmatrix}$:
> $$\vec{x} = \begin{pmatrix} 1 & -1 \\ -1 & 2 \end{pmatrix}\begin{pmatrix} 3 \\ 2 \end{pmatrix} = \begin{pmatrix} 1 \\ 1 \end{pmatrix}$$

## Rechenregeln

> [!abstract] Satz
> Für invertierbare $A, B \in \mathbb{R}^{n \times n}$ und $c \neq 0$:
> $$(A^{-1})^{-1} = A, \qquad (A \cdot B)^{-1} = B^{-1} \cdot A^{-1}, \qquad (A^T)^{-1} = (A^{-1})^T, \qquad (cA)^{-1} = \tfrac{1}{c}A^{-1}$$
>
> **Achtung:** Wie bei Zahlen ($\frac{1}{s + 2} \neq \frac{1}{s} + \frac{1}{2}$) gilt im Allgemeinen $(A + B)^{-1} \neq A^{-1} + B^{-1}$.
> ^rechenregeln

> [!tip] Matrixgleichungen nach $X$ auflösen
> Man darf nicht durch Matrizen teilen, sondern multipliziert mit der Inversen, und zwar **auf derselben Seite** wie $A$ steht:
> - $AX = B \;\Rightarrow\; X = A^{-1}B$ (von links)
> - $XA = B \;\Rightarrow\; X = BA^{-1}$ (von rechts)
> - $AX + C = B \;\Rightarrow\; AX = B - C \;\Rightarrow\; X = A^{-1}(B - C)$
> - $AXB = C \;\Rightarrow\; X = A^{-1}CB^{-1}$
>
> Siehe auch [[Operationen an einer Matrix und ihre Wirkung]].

> [!example]+ Beispiel
> Die Inverse mit dem Gauss-Jordan-Verfahren (rechts die Einheitsmatrix anhängen, Ziel «reduzierte Zeilenstufenform»):
> ```lag
> gauss
> 2 1 | 1 0
> 1 1 | 0 1
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 3.1 LGS mit der inversen Matrix lösen]]
>
> ![[Beispiel 3.3 Matrixgleichungen nach X auflösen]]
