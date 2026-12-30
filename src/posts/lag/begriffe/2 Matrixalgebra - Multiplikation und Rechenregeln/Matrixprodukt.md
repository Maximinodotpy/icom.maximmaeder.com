---
aliases:
  - Matrizenmultiplikation
  - Falk-Schema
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

> [!abstract] Satz
> **Dimensionsregel:** $A \in \mathbb{R}^{n \times k}$ mal $B \in \mathbb{R}^{p \times m}$ ist genau dann definiert, wenn $k = p$. Dann ist $A \cdot B \in \mathbb{R}^{n \times m}$.
> $$(n \times \underline{k}) \cdot (\underline{k} \times m) = (n \times m)$$
>
> **Nicht kommutativ:** Im Allgemeinen gilt $A \cdot B \neq B \cdot A$. Oft ist eines der beiden Produkte gar nicht definiert.
> ^saetze

> [!tip] Falk-Schema
> $B$ rechts oben hinschreiben, $A$ links unten. Jeder Eintrag des Ergebnisses steht im Schnittpunkt von «seiner» Zeile in $A$ und «seiner» Spalte in $B$:
> $$c_{ij} = \text{Zeile } i \text{ von } A \;\cdot\; \text{Spalte } j \text{ von } B = a_{i1}b_{1j} + a_{i2}b_{2j} + \dots$$
> Zuerst die Dimensionen prüfen, dann rechnen.

> [!example]+ Beispiel
> $\begin{pmatrix} 3 & 1 \\ 6 & 8 \end{pmatrix} \cdot \begin{pmatrix} 8 & 9 \\ -1 & 2 \end{pmatrix} = \begin{pmatrix} 23 & 29 \\ 40 & 70 \end{pmatrix}$
>
> $\begin{pmatrix} 1 & 2 & 3 \\ 4 & 5 & 6 \end{pmatrix} \cdot \begin{pmatrix} 7 \\ 8 \\ 9 \end{pmatrix} = \begin{pmatrix} 50 \\ 122 \end{pmatrix}$
>
> $\begin{pmatrix} 1 & 2 \\ 3 & 4 \end{pmatrix} \cdot \begin{pmatrix} 5 & 6 \\ 7 & 8 \\ 9 & 10 \end{pmatrix} \quad \text{nicht definiert}$
>
> Im Falk-Schema Schritt für Schritt (in der Grafik auf die Einträge zeigen):
> ```lag
> falk
> A = 1 2 3; 4 5 6
> B = 7 8; 9 10; 11 12
> ```

> [!example]+ Beispiel
> **Reihenfolge zählt:** $A = \begin{pmatrix} 1 & 2 \\ 0 & 1 \end{pmatrix}$, $B = \begin{pmatrix} 1 & 0 \\ 3 & 1 \end{pmatrix}$
> $$A \cdot B = \begin{pmatrix} 7 & 2 \\ 3 & 1 \end{pmatrix} \neq \begin{pmatrix} 1 & 2 \\ 3 & 7 \end{pmatrix} = B \cdot A$$
>
> **Dimensionen:** $A \in \mathbb{R}^{2 \times 3}$, $B \in \mathbb{R}^{3 \times 4}$: $A \cdot B \in \mathbb{R}^{2 \times 4}$, aber $B \cdot A$ ist nicht definiert ($4 \neq 2$).

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 2.1 Matrixprodukt mit dem Falk-Schema]]
>
> ![[Beispiel 2.2 Welche Matrizen kommutieren]]
>
> ![[Beispiel 2.3 Wann ist ein Matrixprodukt definiert]]
