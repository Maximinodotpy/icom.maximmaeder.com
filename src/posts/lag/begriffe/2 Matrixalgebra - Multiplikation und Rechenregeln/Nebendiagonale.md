---
aliases:
  - Gegendiagonale
---
> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>Nebendiagonale</span> (Gegendiagonale) einer $n \times n$-[[Matrix]] besteht aus den Einträgen $a_{i,\,n+1-i}$, also von oben rechts nach unten links.
> ^nebendiagonale

> [!example]+ Beispiel
> Nebendiagonale: $3, 4, 0$ ([[Hauptdiagonale]]: $1, 4, 6$)
> $$A = \begin{pmatrix} 1 & 2 & 3 \\ 0 & 4 & 5 \\ 0 & 0 & 6 \end{pmatrix}$$
>
> Bei der [[Inverse Matrix|Inversen einer $2 \times 2$-Matrix]] bekommt die Nebendiagonale ein Minus, die Hauptdiagonale wird vertauscht:
> $$\begin{pmatrix} a & b \\ c & d \end{pmatrix}^{-1} = \frac{1}{ad - bc}\begin{pmatrix} d & -b \\ -c & a \end{pmatrix}$$
