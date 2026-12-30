---
aliases:
  - Determinanten
  - det
---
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

> [!tip] Geometrische Bedeutung
> $|\det(A)|$ ist die **Fläche** des Parallelogramms (in 2D) bzw. das **Volumen** des [[Spatprodukt|Spats]] (in 3D), das die Spalten von $A$ aufspannen. $\det = 0$ heisst: Die Spalten liegen auf einer Geraden bzw. in einer Ebene, die Fläche bzw. das Volumen ist $0$.
>
> ![[Determinante 2026-12-30 15.20.00.excalidraw]]

> [!tip] Welche Methode wann?
> | Matrix | Methode |
> | --- | --- |
> | $2 \times 2$ | $ad - bc$ |
> | $3 \times 3$ | [[Satz von Sarrus]] |
> | Dreiecksmatrix (jede Grösse) | [[Determinante einer Dreiecksmatrix\|Produkt der Diagonale]] |
> | viele Nullen in einer Zeile/Spalte | [[Laplacesche Entwicklungssatz\|Laplace]] entlang dieser Zeile/Spalte |
> | grosse Zahlen | zuerst [[Operationen an einer Matrix und ihre Wirkung\|Zeilen voneinander abziehen]] (ändert $\det$ nicht) |

> [!example]+ Beispiel
> $\det\begin{pmatrix} 3 & -7 \\ -1 & 5 \end{pmatrix} = 3\cdot5 - (-7)(-1) = 15-7 = 8 \neq 0$, also invertierbar.
>
> $\det\begin{pmatrix} 1 & 2 \\ 2 & 4 \end{pmatrix} = 1\cdot4 - 2\cdot2 = 0$, also nicht invertierbar (singulär).
>
> **Fläche:** Die Vektoren $\begin{pmatrix} 3 \\ 1 \end{pmatrix}$ und $\begin{pmatrix} 1 \\ 2 \end{pmatrix}$ spannen ein Parallelogramm mit Fläche $\left|\det\begin{pmatrix} 3 & 1 \\ 1 & 2 \end{pmatrix}\right| = |6 - 1| = 5$ auf.
>
> **Grosse Zahlen:** $\det\begin{pmatrix} 47 & 45 \\ 67 & 65 \end{pmatrix}$, zuerst $Z_2 - Z_1$: $\det\begin{pmatrix} 47 & 45 \\ 20 & 20 \end{pmatrix} = 20 \cdot \det\begin{pmatrix} 47 & 45 \\ 1 & 1 \end{pmatrix} = 20 \cdot 2 = 40$
>
> ```lag
> det
> 3 1
> 1 2
> ```

Siehe:
- [[Laplacesche Entwicklungssatz]]
- [[Dreiecksmatrix#Determinante]]
- [[Operationen an einer Matrix und ihre Wirkung]]
- [[Regel von Cramer]]

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 4.3 Warum Sarrus nicht für 2 × 2 funktioniert]]
>
> ![[Beispiel 4.4 Determinanten mit grossen Zahlen vereinfachen]]
