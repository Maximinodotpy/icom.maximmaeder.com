---
aliases:
  - Transponierte
  - transponiert
  - symmetrisch
---

> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>Transponierte</span> $A^T$ einer [[Matrix]] $A$ entsteht durch Vertauschen von Zeilen und Spalten, also $A^T_{ij}=A_{ji}$​.
>
> Anschaulich: Spiegelung an der Hauptdiagonalen. Aus einer $m×n$-[[Matrix]] wird eine $n×m$-[[Matrix]].
>
> Des weiteren gilt für <u>alle Matrizen</u>: $(A \cdot B)^T = B^T \cdot A^T$ (Reihenfolge beachten)
> ^definition

> [!example]+ Beispiel
> $A = \begin{pmatrix} 1 & 2 & 3 \\ 0 & 4 & 5 \\ 0 & 0 & 6 \end{pmatrix} \qquad A^T = \begin{pmatrix} 1 & 0 & 0 \\ 2 & 4 & 0 \\ 3 & 5 & 6 \end{pmatrix}$
>
> $B = \begin{pmatrix} 1 & 2 & 3 \\ 0 & 4 & 5 \end{pmatrix} \qquad B^T = \begin{pmatrix} 1 & 0 \\ 2 & 4 \\ 3 & 5 \end{pmatrix}$
>
> $C = \begin{pmatrix} 2 & 3 \\ 3 & 5 \end{pmatrix} \qquad C^T = \begin{pmatrix} 2 & 3 \\ 3 & 5 \end{pmatrix} = C$
>
> $C$ ist symmetrisch und daher ist die Transponierte gleich der regulären.

## Rechenregeln

> [!abstract] Satz
> $$(A^T)^T = A, \qquad (A \cdot B)^T = B^T \cdot A^T,$$
> $$(A + B)^T = A^T + B^T, \qquad (c \cdot A)^T = c\,A^T, \qquad (A^{-1})^T = (A^T)^{-1}$$
>
> Wie bei der [[Inverse Matrix|Inversen]] dreht sich beim Produkt die Reihenfolge um.
> ^rechenregeln

> [!example]+ Beispiel
> $A = \begin{pmatrix} 1 & 2 \\ 0 & 1 \end{pmatrix}$, $B = \begin{pmatrix} 1 & 0 \\ 3 & 1 \end{pmatrix}$, $A \cdot B = \begin{pmatrix} 7 & 2 \\ 3 & 1 \end{pmatrix}$
> $$(A \cdot B)^T = \begin{pmatrix} 7 & 3 \\ 2 & 1 \end{pmatrix}, \qquad B^T \cdot A^T = \begin{pmatrix} 1 & 3 \\ 0 & 1 \end{pmatrix}\begin{pmatrix} 1 & 0 \\ 2 & 1 \end{pmatrix} = \begin{pmatrix} 7 & 3 \\ 2 & 1 \end{pmatrix} \;\checkmark$$
> Falsch wäre $A^T \cdot B^T = \begin{pmatrix} 1 & 0 \\ 2 & 1 \end{pmatrix}\begin{pmatrix} 1 & 3 \\ 0 & 1 \end{pmatrix} = \begin{pmatrix} 1 & 3 \\ 2 & 7 \end{pmatrix}$.
>
> ```lag
> falk
> A = 1 3; 0 1
> B = 1 0; 2 1
> ```
