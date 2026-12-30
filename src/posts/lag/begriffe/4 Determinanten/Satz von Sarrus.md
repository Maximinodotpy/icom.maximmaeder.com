---
aliases:
  - Regel von Sarrus
  - Sarrus
---
> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>Regel von Sarrus</span> berechnet die Determinante einer $3\times3$-Matrix. Man schreibt die ersten beiden Spalten nochmals rechts daneben und addiert die Produkte der drei Diagonalen von links oben nach rechts unten, minus die Produkte der drei Diagonalen von links unten nach rechts oben:
>
> $$\det\begin{pmatrix} a & b & c \\ d & e & f \\ g & h & i \end{pmatrix} = aei + bfg + cdh - gec - hfa - idb$$
>
> Merkhilfe: Diagonalen «abwärts» zählen plus, Diagonalen «aufwärts» zählen minus.
>
> Achtung: Die Regel funktioniert **nur für $3\times3$**, nicht für grössere Matrizen. Dort braucht es z. B. den Laplaceschen Entwicklungssatz oder Gauss-Umformung auf Dreiecksform.
> ^definition

> [!tip] Schema
> $$\begin{array}{ccc|cc} a & b & c & a & b \\ d & e & f & d & e \\ g & h & i & g & h \end{array}$$
> Abwärts ($+$): $aei$, $bfg$, $cdh$. Aufwärts ($-$): $gec$, $hfa$, $idb$.
>
> Bei $2 \times 2$ würde Sarrus die beiden Diagonalen doppelt zählen, darum dort einfach $ad - bc$.

> [!example]+ Beispiel
> $$\det\begin{pmatrix} 1 & 2 & 3 \\ 3 & 2 & 1 \\ 2 & 1 & 3 \end{pmatrix} = 1\cdot2\cdot3 + 2\cdot1\cdot2 + 3\cdot3\cdot1 - 2\cdot2\cdot3 - 1\cdot1\cdot1 - 3\cdot3\cdot2$$
> $$= 6+4+9 - 12-1-18 = -12 \neq 0$$
> Also invertierbar.
>
> In der Grafik lassen sich die sechs Diagonalen einzeln anschauen:
> ```lag
> det
> 1 2 3
> 3 2 1
> 2 1 3
> ```

> [!example]+ Beispiel
> ![[Beispiel 4.2 Anwendung der Regel von Sarrus]]
>
> ![[Beispiel 4.3 Warum Sarrus nicht für 2 × 2 funktioniert]]
