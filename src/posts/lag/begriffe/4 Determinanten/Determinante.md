> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>Determinante</span> $\det(A)$ einer quadratischen Matrix $A$ ist eine einzelne Zahl, die entscheidet, ob $A$ invertierbar ist: $A$ ist genau dann invertierbar, wenn $\det(A) \neq 0$.
>
> Für eine $2\times2$-Matrix:
> $$\det\begin{pmatrix} a & b \\ c & d \end{pmatrix} = ad - bc$$
>
> Für eine $3\times3$-Matrix ([[Satz von Sarrus]]):
> $$\det\begin{pmatrix} a & b & c \\ d & e & f \\ g & h & i \end{pmatrix} = aei + bfg + cdh - ceg - bdi - afh$$
>
>Ansonsten gilt auch noch der [[Laplacesche Entwicklungssatz]].

^definition

> [!example]+ Beispiel
> $\det\begin{pmatrix} 3 & -7 \\ -1 & 5 \end{pmatrix} = 3\cdot5 - (-7)(-1) = 15-7 = 8 \neq 0$, also invertierbar.
>
> $\det\begin{pmatrix} 1 & 2 \\ 2 & 4 \end{pmatrix} = 1\cdot4 - 2\cdot2 = 0$, also nicht invertierbar (singulär).

Siehe:
- [[Laplacesche Entwicklungssatz]]
- [[Dreiecksmatrix#Determinante]]
- [[Operationen an einer Matrix und ihre Wirkung]]