---
aliases:
  - skalare Projektion
  - Schattenlänge
---
> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>skalare Projektion</span> (der <span style='color: var(--custom-word-green, green)'>Schatten</span>) von $\vec{a}$ auf $\vec{b}$ ist
> $$s = \frac{\vec{a} \cdot \vec{b}}{\lVert\vec{b}\rVert}$$
>
> Sie gibt an, wie lang der Schatten von $\vec{a}$ ist, wenn man senkrecht auf die Gerade durch $\vec{b}$ leuchtet. Herleitung aus dem [[Skalarprodukt_(Vektor)|Skalarprodukt]]: $\vec{a} \cdot \vec{b} = \lVert\vec{b}\rVert \cdot \big(\cos(\alpha)\lVert\vec{a}\rVert\big)$, und $\cos(\alpha)\lVert\vec{a}\rVert$ ist genau die Schattenlänge.
>
> **Merke:** Das Skalarprodukt berechnet den Schatten. Unter dem Bruchstrich steht der Vektor, **auf den** der Schatten fällt.
>
> ![[Projektion 2026-12-30 14.50.00.excalidraw]]
>
> Das Ergebnis ist eine **Zahl** (kein Vektor). Sie kann negativ sein:
> - $s > 0$: spitzer Winkel, Schatten zeigt in Richtung $\vec{b}$
> - $s = 0$: $\vec{a} \perp \vec{b}$, kein Schatten
> - $s < 0$: stumpfer Winkel, Schatten zeigt entgegen $\vec{b}$
> ^definition

> [!example]+ Beispiel
> $\vec{a} = \begin{pmatrix} 4 \\ 2 \end{pmatrix}$ auf $\vec{b} = \begin{pmatrix} 3 \\ 4 \end{pmatrix}$:
> $$s = \frac{4 \cdot 3 + 2 \cdot 4}{\sqrt{9 + 16}} = \frac{20}{5} = 4$$
>
> Negativer Schatten: $\vec{a} = \begin{pmatrix} -2 \\ 1 \end{pmatrix}$ auf $\vec{b} = \begin{pmatrix} 3 \\ 4 \end{pmatrix}$:
> $$s = \frac{-6 + 4}{5} = -0.4$$
> Der Schatten ist $0.4$ lang und zeigt entgegen $\vec{b}$.
>
> In $\mathbb{R}^3$: $\vec{a} = \begin{pmatrix} 1 \\ 2 \\ 2 \end{pmatrix}$ auf $\vec{b} = \begin{pmatrix} 2 \\ 1 \\ 2 \end{pmatrix}$:
> $$s = \frac{2 + 2 + 4}{\sqrt{4 + 1 + 4}} = \frac{8}{3}$$
>
> **Achtung Reihenfolge:** Der Schatten von $\vec{b}$ auf $\vec{a}$ ist etwas anderes: $\frac{\vec{a} \cdot \vec{b}}{\lVert\vec{a}\rVert} = \frac{20}{\sqrt{20}} \approx 4.47$ im ersten Beispiel.

> [!tip] Wo man sie wieder braucht
> - [[Abstand Punkt-Ebene]]: Der Abstand ist der Schatten von $\overrightarrow{AP}$ auf den Normalenvektor.
> - [[Vektorielle Projektion]]: Schatten mal Einheitsvektor von $\vec{b}$.

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 6.5 Skalare Projektion]]
>
> ![[Beispiel 6.6 Schatten eines Vektors]]
