---
aliases:
  - Abstand Punkt-Gerade in R3
---
> [!abstract] Satz
> Der <span style='color: var(--custom-word-green, green)'>Abstand</span> eines Punktes $P$ von einer Geraden $g: \vec{x} = \vec{A} + \lambda\vec{v}$ im Raum ist
> $$h = \frac{\lVert\overrightarrow{AP} \times \vec{v}\rVert}{\lVert\vec{v}\rVert}$$
>
> **Warum:** $\overrightarrow{AP}$ und $\vec{v}$ spannen ein Parallelogramm auf. Seine Fläche ist einerseits $\lVert\overrightarrow{AP} \times \vec{v}\rVert$ ([[Vektorprodukt]]), andererseits Grundseite mal Höhe $= \lVert\vec{v}\rVert \cdot h$. Nach $h$ auflösen.
>
> ![[Abstand Punkt-Gerade im Raum 2026-12-30 14.41.00.excalidraw]]
>
> In $\mathbb{R}^3$ hat eine Gerade keinen eindeutigen [[Normalenvektor]], darum funktioniert die Formel aus [[Abstand Punkt-Ebene]] hier **nicht**.
> ^definition

> [!tip] Vorgehen
> 1. $\overrightarrow{AP} = \vec{P} - \vec{A}$
> 2. $\overrightarrow{AP} \times \vec{v}$ und davon den [[Betrag eines Vektors|Betrag]]
> 3. $\lVert\vec{v}\rVert$
> 4. Teilen. Ist $h = 0$, liegt $P$ auf $g$.
>
> Kontrolle: über den [[Lotfusspunkt]] $F$ muss $\lVert\overrightarrow{PF}\rVert = h$ herauskommen.

> [!example]+ Beispiel
> $g: \vec{x} = \begin{pmatrix} 1 \\ 0 \\ 0 \end{pmatrix} + \lambda \begin{pmatrix} 1 \\ 2 \\ 2 \end{pmatrix}$, $P = (1, 3, 0)$
> $$\overrightarrow{AP} = \begin{pmatrix} 0 \\ 3 \\ 0 \end{pmatrix}, \qquad \overrightarrow{AP} \times \vec{v} = \begin{pmatrix} 3 \cdot 2 - 0 \cdot 2 \\ 0 \cdot 1 - 0 \cdot 2 \\ 0 \cdot 2 - 3 \cdot 1 \end{pmatrix} = \begin{pmatrix} 6 \\ 0 \\ -3 \end{pmatrix}$$
> $$\lVert\overrightarrow{AP} \times \vec{v}\rVert = \sqrt{36 + 9} = \sqrt{45}, \qquad \lVert\vec{v}\rVert = \sqrt{1 + 4 + 4} = 3$$
> $$h = \frac{\sqrt{45}}{3} = \sqrt{5} \approx 2.24$$
>
> Dasselbe Beispiel mit dem Lotfusspunkt gerechnet steht unter [[Lotfusspunkt]].
>
> ```lag
> 3d
> g: (1,0,0) + t(1,2,2)
> P = (1, 3, 0)
> F = lot P g
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 9.2 Abstand Punkt-Gerade berechnen]]
>
> ![[Beispiel 9.3 Abstand Punkt-Gerade berechnen]]
