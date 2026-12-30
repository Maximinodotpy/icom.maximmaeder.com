---
aliases:
  - Laplace
  - Laplace-Entwicklung
  - Minor
---
> [!abstract] Definition
> Der <span style='color: var(--custom-word-green, green)'>Laplacesche Entwicklungssatz</span> berechnet die Determinante einer $n\times n$-Matrix, indem man sie entlang einer Zeile oder Spalte «entwickelt» und auf kleinere Determinanten zurückführt.
>
> Entwicklung nach der $i$-ten Zeile:
> $$\det(A) = \sum_{j=1}^{n} (-1)^{i+j}\, a_{ij}\, \det(A_{ij})$$
>
> Dabei ist $A_{ij}$ die Matrix, die entsteht, wenn man in $A$ die $i$-te Zeile und die $j$-te Spalte streicht. Der Faktor $(-1)^{i+j}$ gibt das Vorzeichen nach dem Schachbrettmuster:
> $$\begin{pmatrix} + & - & + \\ - & + & - \\ + & - & + \end{pmatrix}$$
>
> Tipp: Entlang der Zeile oder Spalte mit den meisten Nullen entwickeln, dann fallen viele Terme weg.
> ^definition

> [!tip] Vorgehen
> 1. Zeile oder Spalte mit den meisten Nullen wählen.
> 2. Für jeden Eintrag $\neq 0$: Vorzeichen aus dem Schachbrett, Eintrag, Determinante der Restmatrix (Zeile und Spalte des Eintrags streichen).
> 3. Alles aufsummieren. Bei $4 \times 4$ entstehen $3 \times 3$-Restmatrizen, die man mit [[Satz von Sarrus|Sarrus]] oder nochmals Laplace rechnet.

> [!example]+ Beispiel
> $$\det\begin{pmatrix} 1 & 1 & -3 \\ 3 & -5 & 0 \\ -3 & 4 & 1 \end{pmatrix}$$
> Entwicklung nach der zweiten Zeile (enthält eine Null):
> $$= -3\cdot\det\begin{pmatrix} 1 & -3 \\ 4 & 1 \end{pmatrix} + (-5)\cdot\det\begin{pmatrix} 1 & -3 \\ -3 & 1 \end{pmatrix} \text{ mit Vorzeichen } - \text{ bzw. } +$$
> $$= -3\cdot(1+12) -5\cdot(1-9) = -39 + 40 = 1 \neq 0$$
> Also invertierbar.
>
> ```lag
> det
> 1 1 -3
> 3 -5 0
> -3 4 1
> ```

> [!example]+ Beispiel
> **$4 \times 4$ mit vielen Nullen:**
> $$\det\begin{pmatrix} 2 & 0 & 1 & 0 \\ 1 & 3 & 0 & 0 \\ 0 & 0 & 4 & 0 \\ 5 & 1 & 2 & 1 \end{pmatrix}$$
> Spalte 4 hat nur einen Eintrag ($a_{44} = 1$, Vorzeichen $+$):
> $$= +1 \cdot \det\begin{pmatrix} 2 & 0 & 1 \\ 1 & 3 & 0 \\ 0 & 0 & 4 \end{pmatrix}$$
> Darin hat Zeile 3 nur einen Eintrag ($4$, Vorzeichen $+$):
> $$= 4 \cdot \det\begin{pmatrix} 2 & 0 \\ 1 & 3 \end{pmatrix} = 4 \cdot 6 = 24$$
>
> ```lag
> det
> 2 0 1 0
> 1 3 0 0
> 0 0 4 0
> 5 1 2 1
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 4.6 Entwicklung nach der 2. Spalte]]
>
> ![[Beispiel 4.7 Entwicklung nach Laplace mit vielen Nullen]]
