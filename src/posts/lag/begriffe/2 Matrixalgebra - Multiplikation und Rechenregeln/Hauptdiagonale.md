---
aliases:
  - Hauptdiagonalen
  - Diagonale
---
> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>Hauptdiagonale</span> einer [[Matrix]] besteht aus den Einträgen $a_{ii}$, also von oben links nach unten rechts.
>
> Mit den Indizes von $a_{ij}$ liegt ein Eintrag **unter** der Diagonalen, wenn $i > j$, **auf** ihr, wenn $i = j$, und **über** ihr, wenn $i < j$.
> ^hauptdiagonale

> [!example]+ Beispiel
> Hauptdiagonale: $1, 4, 6$ ([[Nebendiagonale]]: $3, 4, 0$)
> $$A = \begin{pmatrix} 1 & 2 & 3 \\ 0 & 4 & 5 \\ 0 & 0 & 6 \end{pmatrix}$$
> Unter der Diagonalen ($i > j$): $a_{21} = 0$, $a_{31} = 0$, $a_{32} = 0$. Also ist $A$ eine obere [[Dreiecksmatrix]].
