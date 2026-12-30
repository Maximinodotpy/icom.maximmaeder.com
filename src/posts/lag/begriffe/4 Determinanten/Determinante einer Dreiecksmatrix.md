> [!abstract] Satz
> Ist $A$ eine obere oder untere [[Dreiecksmatrix]], so ist die [[Determinante]] das <span style='color: var(--custom-word-green, green)'>Produkt der Diagonaleinträge</span>:
> $$\det(A) = a_{11} \cdot a_{22} \cdot a_{33} \cdots a_{nn}$$
>
> Das gilt für jede Grösse, auch $4 \times 4$ und mehr. Steht eine $0$ auf der Diagonalen, ist $\det(A) = 0$.
> ^definition

> [!tip] Trick für beliebige Matrizen
> Mit der [[Gauss-Elimination]] auf Dreiecksform bringen und dann die Diagonale multiplizieren. Dabei die Regeln aus [[Operationen an einer Matrix und ihre Wirkung]] beachten:
> - Vielfaches einer Zeile addieren: $\det$ bleibt gleich.
> - Zeilen tauschen: Vorzeichen wechselt.
> - Zeile mit $k$ multiplizieren: $\det$ wird mit $k$ multipliziert.

> [!example]+ Beispiel
> $$\det\begin{pmatrix} 2 & 5 & -1 \\ 0 & 3 & 4 \\ 0 & 0 & -2 \end{pmatrix} = 2 \cdot 3 \cdot (-2) = -12$$
> Die Einträge über der Diagonale ($5, -1, 4$) spielen keine Rolle.
>
> **Mit Gauss auf Dreiecksform:**
> $$\det\begin{pmatrix} 1 & 2 \\ 3 & 4 \end{pmatrix} \xrightarrow{Z_2 - 3Z_1} \det\begin{pmatrix} 1 & 2 \\ 0 & -2 \end{pmatrix} = 1 \cdot (-2) = -2$$
> Kontrolle: $1 \cdot 4 - 2 \cdot 3 = -2$ $\checkmark$
>
> ```lag
> det
> 2 5 -1
> 0 3 4
> 0 0 -2
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 4.1 Determinante einer Dreiecksmatrix]]
