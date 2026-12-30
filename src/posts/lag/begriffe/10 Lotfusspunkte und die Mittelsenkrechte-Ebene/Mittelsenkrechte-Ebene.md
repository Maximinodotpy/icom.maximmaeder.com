---
aliases:
  - Mittelsenkrechte Ebene
  - mittelsenkrechte Ebene
---
> [!abstract] Definition
> Die Menge aller Punkte, die von zwei Punkten $A$ und $B$ **gleich weit entfernt** sind, ist eine Ebene, die <span style='color: var(--custom-word-green, green)'>Mittelsenkrechte-Ebene</span>. Sie ist das räumliche Gegenstück zur [[Mittelsenkrechte]] im Dreieck.
>
> - Sie geht durch den **Mittelpunkt** $\vec{M} = \frac{1}{2}(\vec{A} + \vec{B})$.
> - Ihr [[Normalenvektor]] ist $\vec{n} = \overrightarrow{AB} = \vec{B} - \vec{A}$.
> $$E: \vec{n} \cdot \vec{x} = \vec{n} \cdot \vec{M}$$
>
> Jeder Punkt $C \in E$ ergänzt $A, B$ zu einem **gleichschenkligen Dreieck** mit $\lVert\overrightarrow{CA}\rVert = \lVert\overrightarrow{CB}\rVert$.
> ^definition

> [!tip] Typische Aufgabe: Punkt $C$ auf einer Geraden $g$, der mit $A, B$ ein gleichschenkliges Dreieck bildet
> 1. $\vec{M}$ und $\vec{n} = \overrightarrow{AB}$ berechnen, Koordinatenform von $E$ aufstellen.
> 2. Die Gerade $g: \vec{x} = \vec{P} + t\vec{v}$ zeilenweise in $E$ einsetzen, nach $t$ auflösen.
> 3. $t$ in $g$ einsetzen, das ist $C$.
> 4. Kontrolle: $\lVert\overrightarrow{CA}\rVert = \lVert\overrightarrow{CB}\rVert$.

> [!example]+ Beispiel
> $A = (1, 0, 2)$, $B = (3, 4, 0)$
> $$\vec{M} = \tfrac{1}{2}\begin{pmatrix} 4 \\ 4 \\ 2 \end{pmatrix} = \begin{pmatrix} 2 \\ 2 \\ 1 \end{pmatrix}, \qquad \vec{n} = \begin{pmatrix} 2 \\ 4 \\ -2 \end{pmatrix} \parallel \begin{pmatrix} 1 \\ 2 \\ -1 \end{pmatrix}$$
> $$c = \vec{n} \cdot \vec{M} = 2 + 4 - 1 = 5 \quad\Rightarrow\quad E: x + 2y - z = 5$$
>
> **Punkt auf der Ebene:** $C = (5, 0, 0)$ erfüllt $5 + 0 - 0 = 5$. Kontrolle: $\lVert\overrightarrow{CA}\rVert^2 = 16 + 0 + 4 = 20$, $\lVert\overrightarrow{CB}\rVert^2 = 4 + 16 + 0 = 20$ $\checkmark$
>
> **Punkt auf einer Geraden:** $g: \vec{x} = t \begin{pmatrix} 1 \\ 1 \\ 1 \end{pmatrix}$ in $E$ einsetzen:
> $$t + 2t - t = 5 \;\Rightarrow\; t = \tfrac{5}{2} \;\Rightarrow\; C = \left(\tfrac{5}{2}, \tfrac{5}{2}, \tfrac{5}{2}\right)$$
> Kontrolle: $\lVert\overrightarrow{CA}\rVert^2 = 1.5^2 + 2.5^2 + 0.5^2 = 8.75 = \lVert\overrightarrow{CB}\rVert^2$ $\checkmark$
>
> ```lag
> 3d
> A = (1, 0, 2)
> B = (3, 4, 0)
> E: x + 2y - z = 5
> g: (0,0,0) + t(1,1,1)
> C = schnitt g E
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 10.2 Mittelsenkrechte-Ebene und gleichschenkliges Dreieck]]
