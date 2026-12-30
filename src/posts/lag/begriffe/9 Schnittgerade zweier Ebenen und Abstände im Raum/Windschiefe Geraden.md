---
aliases:
  - windschief
  - Lagebeziehung von Geraden
  - Abstand zweier windschiefer Geraden
---
> [!abstract] Definition
> Zwei Geraden im Raum heissen <span style='color: var(--custom-word-green, green)'>windschief</span>, wenn sie **weder parallel sind noch sich schneiden**. Das gibt es nur in $\mathbb{R}^3$, in der Ebene schneiden sich nicht parallele Geraden immer.
>
> Für $g: \vec{x} = \vec{A} + \lambda\vec{v}$ und $f: \vec{x} = \vec{B} + \mu\vec{w}$ gibt es vier Fälle:
>
> | $\vec{v} \parallel \vec{w}$? | gemeinsamer Punkt? | Lage |
> | --- | --- | --- |
> | ja | ja | identisch |
> | ja | nein | parallel |
> | nein | ja | schneidend |
> | nein | nein | **windschief** |
>
> Gemeinsamer Punkt: $\vec{A} + \lambda\vec{v} = \vec{B} + \mu\vec{w}$ als LGS lösen (3 Gleichungen, 2 Unbekannte). Widerspruch heisst kein Schnittpunkt.
> ^definition

> [!abstract] Satz
> Der **Abstand** zweier nicht paralleler Geraden ist $|h|$ mit
> $$h = \overrightarrow{AB} \cdot \frac{\vec{n}}{\lVert\vec{n}\rVert}, \qquad \vec{n} = \vec{v} \times \vec{w}$$
>
> $\vec{n}$ steht senkrecht auf beiden Geraden. Man legt durch $f$ eine Ebene mit Normalenvektor $\vec{n}$, $g$ ist dazu parallel, und rechnet den [[Abstand Punkt-Ebene]] von $A$ zu dieser Ebene.
>
> Ist $h = 0$, schneiden sich die Geraden. Sind sie parallel ($\vec{n} = \vec{0}$), nimmt man stattdessen den [[Abstand Punkt-Gerade im Raum]] von $A$ zu $f$.
> ^satz-abstand

> [!example]+ Beispiel
> $g: \vec{x} = \begin{pmatrix} 0 \\ 0 \\ 0 \end{pmatrix} + \lambda \begin{pmatrix} 1 \\ 0 \\ 0 \end{pmatrix}$, $f: \vec{x} = \begin{pmatrix} 0 \\ 2 \\ 2 \end{pmatrix} + \mu \begin{pmatrix} 0 \\ 1 \\ -1 \end{pmatrix}$
>
> **Lage:** $\vec{v}$ und $\vec{w}$ sind keine Vielfachen, also nicht parallel. Gleichsetzen:
> $$\begin{aligned} \lambda &= 0 \\ 0 &= 2 + \mu &\Rightarrow \mu = -2 \\ 0 &= 2 - \mu &\Rightarrow \mu = 2 \end{aligned}$$
> Widerspruch, also kein Schnittpunkt: **windschief**.
>
> **Abstand:**
> $$\vec{n} = \begin{pmatrix} 1 \\ 0 \\ 0 \end{pmatrix} \times \begin{pmatrix} 0 \\ 1 \\ -1 \end{pmatrix} = \begin{pmatrix} 0 \cdot (-1) - 0 \cdot 1 \\ 0 \cdot 0 - 1 \cdot (-1) \\ 1 \cdot 1 - 0 \cdot 0 \end{pmatrix} = \begin{pmatrix} 0 \\ 1 \\ 1 \end{pmatrix}, \qquad \lVert\vec{n}\rVert = \sqrt{2}$$
> $$\overrightarrow{AB} = \begin{pmatrix} 0 \\ 2 \\ 2 \end{pmatrix}, \qquad h = \frac{0 + 2 + 2}{\sqrt{2}} = 2\sqrt{2} \approx 2.83$$
>
> ```lag
> 3d
> g: (0,0,0) + t(1,0,0)
> f: (0,2,2) + s(0,1,-1)
> abstand g f
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 9.4 Abstand zweier windschiefer Geraden berechnen]]
