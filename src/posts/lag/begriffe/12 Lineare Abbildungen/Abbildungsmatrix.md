---
aliases:
  - Matrixdarstellung
  - darstellende Matrix
---
> [!abstract] Satz
> Zu jeder [[Lineare Abbildung|linearen Abbildung]] $\mathcal{L}$ gibt es eine Matrix $A$, die <span style='color: var(--custom-word-green, green)'>Abbildungsmatrix</span>, sodass
> $$\mathcal{L}(\vec{v}) = A \cdot \vec{v}$$
>
> In der [[Basis eines Vektorraums|Standardbasis]] besteht $A$ **spaltenweise aus den Bildern der Basisvektoren**:
> $$A = \Big[\, \mathcal{L}(\vec{e}_1) \;\; \mathcal{L}(\vec{e}_2) \;\; \dots \,\Big]$$
>
> Für $\mathcal{L}: \mathbb{R}^n \to \mathbb{R}^m$ ist $A$ eine $m \times n$-Matrix (Zeilen = Dimension des Ziels, Spalten = Dimension der Definitionsmenge).
> ^definition

> [!tip] Vorgehen
> 1. $\vec{e}_1 = (1, 0, \dots)$, $\vec{e}_2 = (0, 1, \dots)$, … in $\mathcal{L}$ einsetzen.
> 2. Die Ergebnisse als Spalten nebeneinander schreiben.
> 3. Kontrolle mit einem beliebigen Vektor: $A \cdot \vec{v} = \mathcal{L}(\vec{v})$? ([[Matrixprodukt]])
>
> Abkürzung: Bei $\mathcal{L}(x, y) = (2x + y, \; x - 3y)$ stehen in Zeile $i$ einfach die Koeffizienten der $i$-ten Komponente.

> [!example]+ Beispiel
> $\mathcal{L}\begin{pmatrix} x \\ y \end{pmatrix} = \begin{pmatrix} 2x + y \\ x - 3y \end{pmatrix}$
> $$\mathcal{L}(\vec{e}_1) = \mathcal{L}\begin{pmatrix} 1 \\ 0 \end{pmatrix} = \begin{pmatrix} 2 \\ 1 \end{pmatrix}, \qquad \mathcal{L}(\vec{e}_2) = \mathcal{L}\begin{pmatrix} 0 \\ 1 \end{pmatrix} = \begin{pmatrix} 1 \\ -3 \end{pmatrix} \quad\Rightarrow\quad A = \begin{pmatrix} 2 & 1 \\ 1 & -3 \end{pmatrix}$$
> Kontrolle: $A\begin{pmatrix} 1 \\ 1 \end{pmatrix} = \begin{pmatrix} 3 \\ -2 \end{pmatrix} = \mathcal{L}\begin{pmatrix} 1 \\ 1 \end{pmatrix}$ $\checkmark$
>
> **Ins Eindimensionale:** $\mathcal{L}\begin{pmatrix} x \\ y \\ z \end{pmatrix} = x - 2y + 4z$ ist $\mathbb{R}^3 \to \mathbb{R}^1$, also eine $1 \times 3$-Matrix: $A = \begin{pmatrix} 1 & -2 & 4 \end{pmatrix}$
>
> ```lag
> abbildung
> A = 2 1; 1 -3
> v = 1 1
> ```

## Abbildungsmatrix aus Bildpunkten

> [!abstract] Satz
> Kennt man die Bilder zweier linear unabhängiger Vektoren, $\vec{Q} \mapsto \vec{Q}'$ und $\vec{P} \mapsto \vec{P}'$, dann gilt $A \cdot [\vec{Q} \;\, \vec{P}] = [\vec{Q}' \;\, \vec{P}']$, also
> $$A = \big[\vec{Q}' \;\; \vec{P}'\big] \cdot \big[\vec{Q} \;\; \vec{P}\big]^{-1}$$
> Die [[Inverse Matrix]] existiert, weil $\vec{Q}, \vec{P}$ unabhängig sind. Reihenfolge der Spalten links und rechts gleich halten!
> ^aus-bildpunkten

> [!example]+ Beispiel
> $\vec{Q} = \begin{pmatrix} 1 \\ 1 \end{pmatrix} \mapsto \begin{pmatrix} 3 \\ 1 \end{pmatrix}$, $\vec{P} = \begin{pmatrix} 1 \\ -1 \end{pmatrix} \mapsto \begin{pmatrix} 1 \\ 3 \end{pmatrix}$
> $$\begin{pmatrix} 1 & 1 \\ 1 & -1 \end{pmatrix}^{-1} = \frac{1}{-1 - 1}\begin{pmatrix} -1 & -1 \\ -1 & 1 \end{pmatrix} = \begin{pmatrix} 1/2 & 1/2 \\ 1/2 & -1/2 \end{pmatrix}$$
> $$A = \begin{pmatrix} 3 & 1 \\ 1 & 3 \end{pmatrix}\begin{pmatrix} 1/2 & 1/2 \\ 1/2 & -1/2 \end{pmatrix} = \begin{pmatrix} 2 & 1 \\ 2 & -1 \end{pmatrix}$$
> Kontrolle: $A\vec{Q} = \begin{pmatrix} 3 \\ 1 \end{pmatrix}$ $\checkmark$, $A\vec{P} = \begin{pmatrix} 1 \\ 3 \end{pmatrix}$ $\checkmark$. Jetzt lässt sich jeder Punkt abbilden, z. B. $A\begin{pmatrix} 2 \\ 0 \end{pmatrix} = \begin{pmatrix} 4 \\ 4 \end{pmatrix}$.

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 12.5 Matrixdarstellung bestimmen]]
>
> ![[Beispiel 12.8 Matrix aus Bildpunkten bestimmen]]
