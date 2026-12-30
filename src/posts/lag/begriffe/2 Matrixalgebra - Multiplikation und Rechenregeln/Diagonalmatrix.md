---
aliases:
  - Diagonalmatrizen
---
> [!abstract] Definition
> Eine <span style='color: var(--custom-word-green, green)'>Diagonalmatrix</span> ist eine [[Quadratmatrix]], bei der alle Einträge ausserhalb der [[Hauptdiagonale|Hauptdiagonalen]] null sind, also $a_{ij} = 0$ für $i \neq j$. Sie ist gleichzeitig obere und [[Dreiecksmatrix|untere Dreiecksmatrix]].
> Diagonalmatrizen kommutieren immer miteinander.
> ^diagonalmatrix

> [!example]+ Beispiel
> $$D = \begin{pmatrix} 2 & 0 & 0 \\ 0 & -1 & 0 \\ 0 & 0 & 5 \end{pmatrix}$$
> Die [[Einheitsmatrix]] $I$ ist der Spezialfall mit lauter Einsen auf der Diagonalen.
>
> **Rechnen ist einfach**, man multipliziert nur die Diagonalen:
> $$\begin{pmatrix} 2 & 0 \\ 0 & 3 \end{pmatrix} \cdot \begin{pmatrix} 4 & 0 \\ 0 & -1 \end{pmatrix} = \begin{pmatrix} 8 & 0 \\ 0 & -3 \end{pmatrix} = \begin{pmatrix} 4 & 0 \\ 0 & -1 \end{pmatrix} \cdot \begin{pmatrix} 2 & 0 \\ 0 & 3 \end{pmatrix}$$
>
> Als [[Geometrische lineare Abbildungen|Abbildung]] ist eine Diagonalmatrix eine Streckung entlang der Achsen:
> ```lag
> abbildung
> A = 2 0; 0 3
> v = 1 1
> ```
