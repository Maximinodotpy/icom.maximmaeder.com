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

> [!example]+ Beispiel
> $$\det\begin{pmatrix} 1 & 1 & -3 \\ 3 & -5 & 0 \\ -3 & 4 & 1 \end{pmatrix}$$
> Entwicklung nach der zweiten Zeile (enthält eine Null):
> $$= -3\cdot\det\begin{pmatrix} 1 & -3 \\ 4 & 1 \end{pmatrix} + (-5)\cdot\det\begin{pmatrix} 1 & -3 \\ -3 & 1 \end{pmatrix} \text{ mit Vorzeichen } - \text{ bzw. } +$$
> $$= -3\cdot(1+12) -5\cdot(1-9) = -39 + 40 = 1 \neq 0$$
> Also invertierbar.