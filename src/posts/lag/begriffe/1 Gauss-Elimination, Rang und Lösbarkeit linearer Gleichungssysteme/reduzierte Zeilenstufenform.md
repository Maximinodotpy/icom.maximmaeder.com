> [!abstract] Definition
> Eine [[Matrix]] ist in <span style='color: var(--custom-word-green, green)'>reduzierter Zeilenstufenform</span>, wenn
> - sie sich in [[Zeilenstufenform]] befindet,
> - jeder Pivot eine $1$ ist
> - und zusätzlich über jeder führenden 1 nur Nullen stehen.
>
> **Fehlende Pivots:** Gibt es eine Spalte $j$ ohne führende 1 (eine [[Pivot- und freie Variablen|freie Variable]]), dürfen in dieser Spalte Einträge $\neq 0$ stehen.
>
> Vorteil: Man kann die Lösung direkt ablesen, ohne rückwärts einzusetzen. Man erreicht sie mit dem [[Gauss-Jordan Verfahren]] (zusätzlich nach oben eliminieren und Pivots durch sich selbst teilen).

^definition

> [!example]+ Beispiel
> **Reduziert:**
> $$\begin{pmatrix} 1 & 0 & 0 \\ 0 & 1 & 0 \\ 0 & 0 & 1 \end{pmatrix}, \qquad \begin{pmatrix} 1 & 0 & 3 & 0 \\ 0 & 1 & -2 & 0 \\ 0 & 0 & 0 & 1 \end{pmatrix} \;(\text{Spalte 3 hat keinen Pivot, darf also gefüllt sein})$$
>
> **Nicht reduziert:**
> $$\begin{pmatrix} 1 & 0 & 0 \\ 0 & 2 & 0 \\ 0 & 0 & 1 \end{pmatrix} \;(\text{Pivot } 2 \neq 1, \; L_2 : 2), \qquad \begin{pmatrix} 1 & 4 \\ 0 & 1 \end{pmatrix} \;(\text{über dem Pivot steht } 4, \; L_1 - 4L_2)$$
>
> **Lösung ablesen:**
> $$\left(\begin{array}{ccc|c} 1 & 0 & 0 & 5 \\ 0 & 1 & 0 & 3 \\ 0 & 0 & 1 & -2 \end{array}\right) \quad\Rightarrow\quad x = 5, \; y = 3, \; z = -2$$
>
> In der Grafik als Ziel «reduzierte Zeilenstufenform» wählen, dann zeigt sie jeden Schritt bis zur Lösung:
> ```lag
> gauss
> 1 1 1 | 6
> 0 2 5 | -4
> 2 5 -1 | 27
> ```

^beispiel

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 1.11 Reduzierte Zeilenstufenform erkennen]]
