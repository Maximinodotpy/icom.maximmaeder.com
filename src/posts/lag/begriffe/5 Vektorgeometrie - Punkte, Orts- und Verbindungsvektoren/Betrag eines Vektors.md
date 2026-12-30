---
aliases:
  - Betrag
  - Länge
  - Norm
---
> [!abstract] Definition
> Der <span style='color: var(--custom-word-green, green)'>Betrag</span> (auch <span style='color: var(--custom-word-green, green)'>Länge</span> oder <span style='color: var(--custom-word-green, green)'>Norm</span>) eines [[Vektor_(Mathematik)|Vektors]] $\vec{v} = \begin{pmatrix} v_1 \\ v_2 \\ \vdots \\ v_n \end{pmatrix}$ ist die Länge des Pfeils, den er darstellt:
>
> $$\lVert\vec{v}\rVert = \sqrt{v_1^2 + v_2^2 + \dots + v_n^2}$$
>
> Das ist der [[Satz des Pythagoras]] in $n$ Dimensionen: alle Komponenten quadrieren, addieren, Wurzel ziehen. Der Betrag ist immer $\geq 0$, und nur der [[Nullvektor_(Vektor)|Nullvektor]] hat Betrag $0$.
> ^definition

> [!abstract] Satz
> **Betrag eines Vielfachen:** $\lVert\lambda \cdot \vec{a}\rVert = |\lambda| \cdot \lVert\vec{a}\rVert$. Das Vorzeichen von $\lambda$ dreht nur die Richtung, die Länge wird mit $|\lambda|$ multipliziert.
>
> Insbesondere hat $\frac{1}{\lVert\vec{a}\rVert}\vec{a}$ immer die Länge $1$, das ist der [[Einheitsvektor_(Vektor)|Einheitsvektor]] (normierter Vektor) zu $\vec{a}$.
> ^vielfaches

> [!example]+ Beispiel
> $$\vec{v} = \begin{pmatrix} 3 \\ 4 \end{pmatrix} \quad\Rightarrow\quad \lVert\vec{v}\rVert = \sqrt{3^2+4^2} = \sqrt{25} = 5$$
>
> $$\vec{w} = \begin{pmatrix} 1 \\ 2 \\ 2 \end{pmatrix} \quad\Rightarrow\quad \lVert\vec{w}\rVert = \sqrt{1+4+4} = \sqrt{9} = 3$$
>
> **Vielfache ohne neu zu rechnen:** $\lVert -3\vec{v}\rVert = 3 \cdot 5 = 15$, $\;\lVert \tfrac{1}{5}\vec{v}\rVert = 1$
>
> **Normieren:** $\hat{w} = \frac{1}{3}\begin{pmatrix} 1 \\ 2 \\ 2 \end{pmatrix} = \begin{pmatrix} 1/3 \\ 2/3 \\ 2/3 \end{pmatrix}$, Probe: $\sqrt{\frac{1 + 4 + 4}{9}} = 1$ $\checkmark$
>
> ```lag
> 3d
> w = (1, 2, 2)
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 5.1 Verbindungsvektor und Betrag]]
>
> ![[Beispiel 6.1 Eigenschaften des Betrags]]
>
> ![[Beispiel 6.2 Vektoren normieren]]
