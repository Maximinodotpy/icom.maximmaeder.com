---
aliases:
  - Matrizenmultiplikation
---
> [!abstract] Definition
> Das Produkt $A \cdot B$ entsteht, indem jede Zeile von $A$ mit jeder Spalte von $B$ als Skalarprodukt verrechnet wird.
>
> Es ist genau dann möglich, wenn **A so viele Spalten hat, wie B Zeilen hat**.
>
> Die Ergebnis-[[Matrix]] hat **so viele Zeilen wie A und so viele Spalten wie B**, die innere Dimension $n$ verschwindet:
> $\underbrace{\begin{pmatrix} 1 & 2 & 3 \\ 4 & 5 & 6 \end{pmatrix}}_{2 \times 3} \cdot \underbrace{\begin{pmatrix} 7 & 8 \\ 9 & 10 \\ 11 & 12 \end{pmatrix}}_{3 \times 2} = \underbrace{\begin{pmatrix} 58 & 64 \\ 139 & 154 \end{pmatrix}}_{2 \times 2}$
>
> Grundsätzlich ist das Matrixprodukt nicht kommutativ, es gibt aber Ausnahmen mit der [[Nullmatrix]] und der [[Einheitsmatrix]].

^defintion

> [!example]+ Beispiel
> $\begin{pmatrix} 3 & 1 \\ 6 & 8 \end{pmatrix} \cdot \begin{pmatrix} 8 & 9 \\ -1 & 2 \end{pmatrix} = \begin{pmatrix} 23 & 29 \\ 40 & 70 \end{pmatrix}$
>
> $\begin{pmatrix} 1 & 2 & 3 \\ 4 & 5 & 6 \end{pmatrix} \cdot \begin{pmatrix} 7 \\ 8 \\ 9 \end{pmatrix} = \begin{pmatrix} 50 \\ 122 \end{pmatrix}$
>
> $\begin{pmatrix} 1 & 2 \\ 3 & 4 \end{pmatrix} \cdot \begin{pmatrix} 5 & 6 \\ 7 & 8 \\ 9 & 10 \end{pmatrix} \quad \text{nicht definiert}$

> [!example]+ Beispiel
> ![[Beispiel 2.1 Matrixprodukt mit dem Falk-Schema]]

