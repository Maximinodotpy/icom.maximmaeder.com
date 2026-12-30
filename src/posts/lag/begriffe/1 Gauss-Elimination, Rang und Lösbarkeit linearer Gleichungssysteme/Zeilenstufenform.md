> [!abstract] Definition
> Eine [[Matrix]] ist in <span style='color: var(--custom-word-green, green)'>Zeilenstufenform</span>, wenn
> - die Pivots (erste Nicht-Null-Einträge jeder Zeile) eine Treppe nach unten rechts bilden,
> - unter jedem Pivot nur Nullen stehen
> - und Nullzeilen ganz unten sind.
>
> Man erreicht sie mit der [[Gauss-Elimination]]. Aus ihr liest man den [[Rang einer Matrix|Rang]] und die [[Pivot- und freie Variablen|freien Variablen]] ab.

^definition

> [!example]+ Beispiel
> $\begin{pmatrix} 2 & 3 & 1 \\ 0 & -1 & 4 \\ 0 & 0 & 5 \end{pmatrix}$
>
> $\begin{pmatrix} 1 & 2 & 3 & 4 \\ 0 & 0 & 1 & 5 \\ 0 & 0 & 0 & 0 \end{pmatrix}$
>
> Die gebildete Treppe muss also nicht unbedingt diagonal sein.
>
> <u>Nicht</u> in Zeilenstufenform:
>
> $\begin{pmatrix} 0 & 1 & 5 \\ 1 & 0 & 0 \end{pmatrix}$ (Zeilen vertauschen, dann passt es)
>
> $\begin{pmatrix} 1 & 0 & 0 \\ 1 & 0 & 5 \end{pmatrix}$ (unter dem Pivot steht keine $0$, also $L_2 - L_1$)
>
> In der Grafik kannst du jeden Gauss-Schritt einzeln anschauen:
> ```lag
> gauss
> 2 1 -1
> 4 4 1
> -2 3 7
> ```


> [!example]+ Beispiel Aufgaben
> ![[Beispiel 1.6 Pivot- und freie Variablen]]
