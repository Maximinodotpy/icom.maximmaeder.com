---
aliases:
  - obere Dreiecksmatrix
  - untere Dreiecksmatrix
---
> [!abstract] Definition
> Eine <span style='color: var(--custom-word-green, green)'>Dreiecksmatrix</span> ist eine quadratische [[Matrix]], bei der alle Einträge auf einer Seite der Hauptdiagonalen null sind.
>
> - **Obere Dreiecksmatrix:** alle Einträge _unterhalb_ der Diagonalen sind 0 ($a_{ij} = 0$ für $i > j$).
> - **Untere Dreiecksmatrix:** alle Einträge _oberhalb_ der Diagonalen sind 0 ($a_{ij} = 0$ für $i < j$).
> ^definition

> [!abstract] Satz
> Sind $A$ und $B$ obere Dreiecksmatrizen, so ist auch $A \cdot B$ eine obere Dreiecksmatrix. Die Diagonale des Produkts ist das Produkt der Diagonalen.
> ^produkt

> [!example]+ Beispiel
> Obere Dreicksmatrix
>
> $A = \begin{pmatrix} 2 & 3 & 1 \\ 0 & -1 & 4 \\ 0 & 0 & 5 \end{pmatrix}$
>
> Untere Dreiecksmatrix
>
> $B = \begin{pmatrix} 2 & 0 & 0 \\ 3 & -1 & 0 \\ 1 & 4 & 5 \end{pmatrix}$
>
> Diagonalmatrix
>
> $C = \begin{pmatrix} 2 & 0 & 0 \\ 0 & -1 & 0 \\ 0 & 0 & 5 \end{pmatrix}$
>
> **Produkt zweier oberer:**
> $$\begin{pmatrix} 1 & 2 \\ 0 & 3 \end{pmatrix} \cdot \begin{pmatrix} 4 & 1 \\ 0 & 2 \end{pmatrix} = \begin{pmatrix} 4 & 5 \\ 0 & 6 \end{pmatrix}$$
> Wieder obere Dreiecksmatrix, Diagonale $1 \cdot 4 = 4$ und $3 \cdot 2 = 6$.


## Determinante

Die [[Determinante]] einer Dreiecksmatrix ist einfach das Produkt der Diagonaleinträge, also z. B. $\det(A) = 2 \cdot (-1) \cdot 5 = -10$. Mehr dazu unter [[Determinante einer Dreiecksmatrix]].

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 2.4 Dreiecksmatrizen, Einheitsmatrix, Nullmatrix]]
