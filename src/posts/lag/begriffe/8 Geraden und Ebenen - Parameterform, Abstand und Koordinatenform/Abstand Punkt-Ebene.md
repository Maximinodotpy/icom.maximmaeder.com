---
aliases:
  - Abstand Punkt-Gerade in R2
  - Abstand eines Punktes von einer Ebene
---
> [!abstract] Satz
> Der <span style='color: var(--custom-word-green, green)'>Abstand</span> eines Punktes $P$ von einer Geraden in $\mathbb{R}^2$ (bzw. einer Ebene in $\mathbb{R}^3$) mit Aufpunkt $\vec{A}$ und [[Normalenvektor]] $\vec{n}$ ist $|s|$ mit
> $$s = (\vec{P} - \vec{A}) \cdot \frac{\vec{n}}{\lVert\vec{n}\rVert}$$
>
> $s$ ist der «Schatten» ([[Skalare Projektion]]) des Verbindungsvektors $\overrightarrow{AP}$ auf die Normalenrichtung: Nur der Anteil senkrecht zur Ebene zählt, alles parallel zur Ebene fällt weg.
>
> Das **Vorzeichen** von $s$ sagt, auf welcher Seite $P$ liegt: $s > 0$ heisst, $P$ liegt auf der Seite, in die $\vec{n}$ zeigt. $s = 0$ heisst, $P$ liegt auf der Geraden/Ebene.
>
> ![[Abstand Punkt-Ebene 2026-12-30 14.40.00.excalidraw]]
> ^definition

> [!tip] Vorgehen
> 1. Aufpunkt $\vec{A}$ und Normalenvektor $\vec{n}$ bestimmen (bei Parameterform: $\vec{n} = \vec{v} \times \vec{w}$).
> 2. $\vec{w} = \vec{P} - \vec{A}$ berechnen.
> 3. $\lVert\vec{n}\rVert$ berechnen.
> 4. $s = \dfrac{\vec{w} \cdot \vec{n}}{\lVert\vec{n}\rVert}$, Abstand $= |s|$.

> [!example]+ Beispiel
> **Gerade in $\mathbb{R}^2$:** $g: y = \frac{3}{4}x + 1$, $P = (7, -2)$
>
> Aufpunkt $\vec{A} = \begin{pmatrix} 0 \\ 1 \end{pmatrix}$, Richtung $\begin{pmatrix} 4 \\ 3 \end{pmatrix}$, also $\vec{n} = \begin{pmatrix} 3 \\ -4 \end{pmatrix}$ mit $\lVert\vec{n}\rVert = \sqrt{9 + 16} = 5$.
> $$\vec{P} - \vec{A} = \begin{pmatrix} 7 \\ -3 \end{pmatrix}, \qquad s = \begin{pmatrix} 7 \\ -3 \end{pmatrix} \cdot \begin{pmatrix} 3 \\ -4 \end{pmatrix} \cdot \frac{1}{5} = \frac{21 + 12}{5} = 6.6$$
> Der Abstand ist $6.6$. Weil $s > 0$, liegt $P$ auf der Seite, in die $\vec{n}$ zeigt (hier unterhalb der Geraden).
>
> ```desmos-graph
> y = 3/4 x + 1
> (7, -2)
> ```

> [!example]+ Beispiel
> **Ebene in Parameterform:** $E: \vec{x} = \begin{pmatrix} 1 \\ 0 \\ 2 \end{pmatrix} + \mu \begin{pmatrix} 1 \\ 1 \\ 0 \end{pmatrix} + \nu \begin{pmatrix} 0 \\ 2 \\ 1 \end{pmatrix}$, $P = (3, 1, 5)$
>
> $$\vec{n} = \begin{pmatrix} 1 \\ 1 \\ 0 \end{pmatrix} \times \begin{pmatrix} 0 \\ 2 \\ 1 \end{pmatrix} = \begin{pmatrix} 1 \\ -1 \\ 2 \end{pmatrix}, \qquad \lVert\vec{n}\rVert = \sqrt{6}$$
> $$\vec{P} - \vec{A} = \begin{pmatrix} 2 \\ 1 \\ 3 \end{pmatrix}, \qquad s = \frac{2 - 1 + 6}{\sqrt{6}} = \frac{7}{\sqrt{6}} \approx 2.86$$
>
> **Liegt ein Punkt in der Ebene?** $Q = (3, 0, 1)$: $\vec{Q} - \vec{A} = (2, 0, -1)$, $s = \frac{2 - 0 - 2}{\sqrt{6}} = 0$, also liegt $Q$ in $E$.
>
> ```lag
> 3d
> E: (1,0,2) + s(1,1,0) + t(0,2,1)
> P = (3, 1, 5)
> F = lot P E
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 8.2 Abstand Punkt-Gerade]]
>
> ![[Beispiel 8.3 Abstand Punkt-Ebene]]
