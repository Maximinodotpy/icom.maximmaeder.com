---
aliases:
  - Matrizen
  - Zeilenindex
  - Spaltenindex
---
> [!abstract] Definition
> Eine <span style='color: var(--custom-word-green, green)'>Matrix</span> ist ein rechteckiges Schema aus Zahlen (Einträgen), angeordnet in $m$ Zeilen und $n$ Spalten. Man schreibt $A \in \mathbb{R}^{m \times n}$ und bezeichnet den Eintrag in Zeile $i$ und Spalte $j$ mit $a_{ij}$.
>
> Zuerst kommt immer die Zeile, dann die Spalte («Zeile zuerst, Spalte später»): $i$ ist der <span style='color: var(--custom-word-green, green)'>Zeilenindex</span>, $j$ der <span style='color: var(--custom-word-green, green)'>Spaltenindex</span>.
> $$A = \begin{pmatrix} a_{11} & a_{12} & a_{13} & \cdots \\ a_{21} & a_{22} & a_{23} & \cdots \\ \vdots & \vdots & \vdots & \ddots \end{pmatrix}$$
> ^matrix

> [!tip] Lage eines Eintrags
> - $i > j$: **unter** der [[Hauptdiagonale|Diagonalen]]
> - $i = j$: **auf** der Diagonalen
> - $i < j$: **über** der Diagonalen
>
> Damit lassen sich Matrizen mit einer Formel beschreiben, z. B. $a_{ij} = 0$ für $i > j$ ist eine obere [[Dreiecksmatrix]].

> [!example]+ Beispiel
> $A \in \mathbb{R}^{2 \times 3}$, mit $a_{12} = 2$ und $a_{23} = 5$:
> $$A = \begin{pmatrix} 1 & 2 & 3 \\ 0 & 4 & 5 \end{pmatrix}$$
>
> **Matrix aus einer Formel:** $A \in \mathbb{R}^{3 \times 3}$ mit $a_{ij} = i + j$ für $i \leq j$ und $a_{ij} = 0$ sonst:
> $$A = \begin{pmatrix} 1+1 & 1+2 & 1+3 \\ 0 & 2+2 & 2+3 \\ 0 & 0 & 3+3 \end{pmatrix} = \begin{pmatrix} 2 & 3 & 4 \\ 0 & 4 & 5 \\ 0 & 0 & 6 \end{pmatrix}$$
> Zeile für Zeile durchgehen, für jede Position $(i, j)$ prüfen, welcher Fall gilt, und einsetzen.

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 2.5 Matrix mit allgemein definierten Einträgen]]
