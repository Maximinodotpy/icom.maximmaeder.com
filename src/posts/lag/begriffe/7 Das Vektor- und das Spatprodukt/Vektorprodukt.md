---
aliases:
  - Kreuzprodukt
---
> [!abstract] Definition
> Das <span style='color: var(--custom-word-green, green)'>Vektorprodukt</span> (Kreuzprodukt) $\vec{a} \times \vec{b} = \vec{c}$ zweier Vektoren $\vec{a}, \vec{b} \in \mathbb{R}^3$ ist eindeutig festgelegt durch:
> - $\vec{c} \perp \vec{a}$ und $\vec{c} \perp \vec{b}$
> - $\lVert\vec{c}\rVert = \lVert\vec{a}\rVert \cdot \lVert\vec{b}\rVert \cdot \sin(\alpha)$ = Fläche des von $\vec{a}, \vec{b}$ aufgespannten Parallelogramms
> - $\vec{a}, \vec{b}, \vec{c}$ bilden ein <span style='color: var(--custom-word-green, green)'>Rechtssystem</span> (Rechte-Hand-Regel: Daumen $\vec{a}$, Zeigefinger $\vec{b}$, Mittelfinger $\vec{c}$)
>
> Berechnet wird es komponentenweise:
> $$\begin{pmatrix} a_1 \\ a_2 \\ a_3 \end{pmatrix} \times \begin{pmatrix} b_1 \\ b_2 \\ b_3 \end{pmatrix} = \begin{pmatrix} a_2 b_3 - a_3 b_2 \\ a_3 b_1 - a_1 b_3 \\ a_1 b_2 - a_2 b_1 \end{pmatrix}$$
>
> Das Ergebnis ist ein **Vektor** (im Gegensatz zum [[Skalarprodukt_(Vektor)|Skalarprodukt]]) und existiert nur in $\mathbb{R}^3$.
> ^definition

> [!tip] Merkhilfe und Regeln
> **Merkhilfe:** Für die 1. Komponente die 1. Zeile abdecken und mit den Zeilen 2 und 3 «über Kreuz» rechnen ($a_2 b_3 - a_3 b_2$). Die 2. Komponente beginnt mit Zeile 3, die 3. mit Zeile 1 (zyklisch $1 \to 2 \to 3 \to 1$).
>
> - **Anti-kommutativ:** $\vec{a} \times \vec{b} = -\vec{b} \times \vec{a}$
> - $\vec{a} \times \vec{a} = \vec{0}$, und allgemein: $\vec{a} \parallel \vec{b} \Leftrightarrow \vec{a} \times \vec{b} = \vec{0}$
> - **Fläche** Parallelogramm $= \lVert\vec{a} \times \vec{b}\rVert$, Dreieck $= \frac{1}{2}\lVert\vec{a} \times \vec{b}\rVert$
> - Parallelogramm $ABCD$ aus Eckpunkten: $\vec{f} = \overrightarrow{AB} \times \overrightarrow{AD}$
> - Vektoren in $\mathbb{R}^2$: $z$-Komponente $0$ ergänzen, dann steht die Fläche in der 3. Komponente.
> - **Probe** immer möglich: $\vec{c} \cdot \vec{a} = 0$ und $\vec{c} \cdot \vec{b} = 0$.

> [!example]+ Beispiel
> $\vec{a} = \begin{pmatrix} 1 \\ 2 \\ 3 \end{pmatrix}$, $\vec{b} = \begin{pmatrix} 4 \\ 5 \\ 6 \end{pmatrix}$
> $$\vec{a} \times \vec{b} = \begin{pmatrix} 2 \cdot 6 - 3 \cdot 5 \\ 3 \cdot 4 - 1 \cdot 6 \\ 1 \cdot 5 - 2 \cdot 4 \end{pmatrix} = \begin{pmatrix} -3 \\ 6 \\ -3 \end{pmatrix}, \qquad \vec{b} \times \vec{a} = \begin{pmatrix} 3 \\ -6 \\ 3 \end{pmatrix}$$
> Probe: $\vec{c} \cdot \vec{a} = -3 + 12 - 9 = 0$ $\checkmark$, $\vec{c} \cdot \vec{b} = -12 + 30 - 18 = 0$ $\checkmark$
>
> Fläche des Parallelogramms: $\lVert\vec{a} \times \vec{b}\rVert = \sqrt{9 + 36 + 9} = \sqrt{54} \approx 7.35$, Dreieck: $\approx 3.67$
>
> **In $\mathbb{R}^2$:** $\vec{a} = \begin{pmatrix} 3 \\ 1 \end{pmatrix}$, $\vec{b} = \begin{pmatrix} 1 \\ 2 \end{pmatrix}$, mit $z = 0$ ergänzt:
> $$\begin{pmatrix} 3 \\ 1 \\ 0 \end{pmatrix} \times \begin{pmatrix} 1 \\ 2 \\ 0 \end{pmatrix} = \begin{pmatrix} 0 \\ 0 \\ 6 - 1 \end{pmatrix} = \begin{pmatrix} 0 \\ 0 \\ 5 \end{pmatrix} \quad\Rightarrow\quad \text{Fläche } 5$$
>
> ```lag
> 3d
> a = (1, 2, 3)
> b = (4, 5, 6)
> c = kreuz a b
> ```

> [!tip] Wo man es wieder braucht
> [[Normalenvektor]] einer Ebene, [[Ebene aus drei Punkten]], [[Schnittgerade zweier Ebenen]], [[Abstand Punkt-Gerade im Raum]], [[Windschiefe Geraden]], [[Spatprodukt]]

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 7.1 Vektorprodukt berechnen]]
>
> ![[Beispiel 7.2 Fläche eines Parallelogramms]]
>
> ![[Beispiel 7.3 Fäche eines Parallelogramms]]
>
> ![[Beispiel 7.4 Fäche eines Parallelogramms aus Eckpunkten]]
