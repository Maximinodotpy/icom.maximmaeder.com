---
aliases:
  - Spiegelung an einer Geraden
  - Orthogonalprojektion
  - Spiegelbild
---
> [!abstract] Definition
> Sei $g$ eine Gerade **durch den Ursprung** mit [[Normalenvektor]] $\vec{n}$ und $Q$ ein Punkt. Der Anteil von $\vec{Q}$ in Richtung $\vec{n}$ ([[Vektorielle Projektion]]) ist das Lot von $g$ zu $Q$:
> $$\vec{h} = \frac{\vec{Q} \cdot \vec{n}}{\vec{n} \cdot \vec{n}}\,\vec{n}$$
>
> - <span style='color: var(--custom-word-green, green)'>Orthogonalprojektion</span> (der [[Lotfusspunkt]] auf $g$): $\vec{Q}' = \vec{Q} - \vec{h}$
> - <span style='color: var(--custom-word-green, green)'>Spiegelbild</span>: $\vec{Q}'' = \vec{Q} - 2\vec{h}$ (gleich weit auf die andere Seite)
>
> ![[Spiegelung und Projektion an einer Geraden 2026-12-30 14.42.00.excalidraw]]
>
> Beide Abbildungen sind [[Lineare Abbildung|linear]] (für jede Ursprungsgerade), haben also eine [[Abbildungsmatrix]]. Man bekommt sie, indem man $\vec{e}_1$ und $\vec{e}_2$ mit der Formel abbildet.
> ^definition

> [!tip] Vorgehen
> 1. Richtungsvektor $\vec{v}$ von $g$ bestimmen (bei $y = \frac{a}{b}x$: $\vec{v} = \begin{pmatrix} b \\ a \end{pmatrix}$), daraus $\vec{n}$ (Komponenten tauschen, ein Vorzeichen wechseln).
> 2. $\vec{h}$ mit der Formel.
> 3. $\vec{Q}' = \vec{Q} - \vec{h}$, $\vec{Q}'' = \vec{Q} - 2\vec{h}$.
> 4. Kontrollen: $\vec{Q}'$ muss auf $g$ liegen, und $\lVert\vec{Q}''\rVert = \lVert\vec{Q}\rVert$ (Spiegeln ändert die Länge nicht).

> [!example]+ Beispiel
> $g: y = 2x$, $Q = (4, 3)$
>
> $\vec{v} = \begin{pmatrix} 1 \\ 2 \end{pmatrix}$, $\vec{n} = \begin{pmatrix} 2 \\ -1 \end{pmatrix}$, $\vec{n} \cdot \vec{n} = 5$
> $$\vec{h} = \frac{4 \cdot 2 + 3 \cdot (-1)}{5}\begin{pmatrix} 2 \\ -1 \end{pmatrix} = \frac{5}{5}\begin{pmatrix} 2 \\ -1 \end{pmatrix} = \begin{pmatrix} 2 \\ -1 \end{pmatrix}$$
> $$\vec{Q}' = \begin{pmatrix} 4 \\ 3 \end{pmatrix} - \begin{pmatrix} 2 \\ -1 \end{pmatrix} = \begin{pmatrix} 2 \\ 4 \end{pmatrix}, \qquad \vec{Q}'' = \begin{pmatrix} 4 \\ 3 \end{pmatrix} - 2\begin{pmatrix} 2 \\ -1 \end{pmatrix} = \begin{pmatrix} 0 \\ 5 \end{pmatrix}$$
> Kontrollen: $(2, 4)$ liegt auf $y = 2x$ $\checkmark$, $\lVert\vec{Q}''\rVert = 5 = \lVert\vec{Q}\rVert$ $\checkmark$

> [!example]+ Beispiel
> **Spiegelungsmatrix** an $g: y = 2x$ (mit $\vec{n} = (2, -1)$, $\vec{n} \cdot \vec{n} = 5$):
> $$\mathcal{L}(\vec{e}_1) = \begin{pmatrix} 1 \\ 0 \end{pmatrix} - 2 \cdot \frac{2}{5}\begin{pmatrix} 2 \\ -1 \end{pmatrix} = \begin{pmatrix} -3/5 \\ 4/5 \end{pmatrix}, \qquad \mathcal{L}(\vec{e}_2) = \begin{pmatrix} 0 \\ 1 \end{pmatrix} - 2 \cdot \frac{-1}{5}\begin{pmatrix} 2 \\ -1 \end{pmatrix} = \begin{pmatrix} 4/5 \\ 3/5 \end{pmatrix}$$
> $$S = \frac{1}{5}\begin{pmatrix} -3 & 4 \\ 4 & 3 \end{pmatrix}, \qquad \text{Kontrolle: } S\begin{pmatrix} 4 \\ 3 \end{pmatrix} = \frac{1}{5}\begin{pmatrix} 0 \\ 25 \end{pmatrix} = \begin{pmatrix} 0 \\ 5 \end{pmatrix} \;\checkmark$$
>
> Genauso die **Projektionsmatrix** (nur einmal $\vec{h}$ abziehen): $P = \frac{1}{5}\begin{pmatrix} 1 & 2 \\ 2 & 4 \end{pmatrix}$, $P\begin{pmatrix} 4 \\ 3 \end{pmatrix} = \begin{pmatrix} 2 \\ 4 \end{pmatrix}$ $\checkmark$
>
> ```lag
> abbildung
> A = -3/5 4/5; 4/5 3/5
> v = 4 3
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 12.9 Projektion und Spiegelung eines Punktes]]
>
> ![[Beispiel 12.10 Spiegelungsmatrix bestimmen und Linearität zeigen]]
