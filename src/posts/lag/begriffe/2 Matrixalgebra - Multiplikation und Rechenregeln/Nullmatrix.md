---
aliases:
  - Nullmatrizen
---
> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>Nullmatrix</span> $0$ ist die [[Matrix]], deren Einträge alle $0$ sind. Es gibt sie in jeder Grösse $m \times n$.
>
> Sie verhält sich wie die Zahl $0$:
> $$A + 0 = A, \qquad A \cdot 0 = 0 \cdot A = 0$$
> (für quadratische $A$, sonst passend grosse Nullmatrizen).
> ^definition

> [!warning] Unterschied zu Zahlen
> Bei Zahlen gilt: $a \cdot b = 0 \Rightarrow a = 0$ oder $b = 0$. Bei Matrizen **nicht**! Zwei Matrizen $\neq 0$ können als Produkt die Nullmatrix ergeben:
> $$\begin{pmatrix} 1 & 0 \\ 0 & 0 \end{pmatrix} \cdot \begin{pmatrix} 0 & 0 \\ 0 & 1 \end{pmatrix} = \begin{pmatrix} 0 & 0 \\ 0 & 0 \end{pmatrix}$$

> [!example]+ Beispiel
> $$0_{2 \times 3} = \begin{pmatrix} 0 & 0 & 0 \\ 0 & 0 & 0 \end{pmatrix}, \qquad \begin{pmatrix} 3 & 1 \\ 2 & 5 \end{pmatrix} \cdot \begin{pmatrix} 0 & 0 \\ 0 & 0 \end{pmatrix} = \begin{pmatrix} 0 & 0 \\ 0 & 0 \end{pmatrix}$$
>
> ```lag
> falk
> A = 1 0; 0 0
> B = 0 0; 0 1
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 2.4 Dreiecksmatrizen, Einheitsmatrix, Nullmatrix]]
