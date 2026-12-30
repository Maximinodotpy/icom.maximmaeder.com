---
aliases:
  - Zwischenwinkel
  - orthogonal
---
> [!abstract] Satz
> Aus dem [[Skalarprodukt_(Vektor)|Skalarprodukt]] $\vec{a} \cdot \vec{b} = \lVert\vec{a}\rVert \, \lVert\vec{b}\rVert \cos(\alpha)$ folgt durch Auflösen der <span style='color: var(--custom-word-green, green)'>Winkel zwischen zwei Vektoren</span>:
> $$\alpha = \arccos\left(\frac{\vec{a} \cdot \vec{b}}{\lVert\vec{a}\rVert \cdot \lVert\vec{b}\rVert}\right), \qquad 0° \leq \alpha \leq 180°$$
>
> Schon das **Vorzeichen** des Skalarprodukts verrät die Art des Winkels:
>
> | $\vec{a} \cdot \vec{b}$ | Winkel |
> | --- | --- |
> | $> 0$ | spitz ($< 90°$) |
> | $= 0$ | rechter Winkel, $\vec{a}$ und $\vec{b}$ sind <span style='color: var(--custom-word-green, green)'>orthogonal</span> |
> | $< 0$ | stumpf ($> 90°$) |
> ^definition

> [!tip] Vorgehen
> 1. $\vec{a} \cdot \vec{b}$ berechnen. Ist es $0$, ist man fertig: $90°$.
> 2. Beide [[Betrag eines Vektors|Beträge]] berechnen.
> 3. Quotient bilden, $\arccos$ (Taschenrechner auf Grad!).

> [!example]+ Beispiel
> | $\vec{a}$ | $\vec{b}$ | $\vec{a} \cdot \vec{b}$ | Beträge | $\alpha$ |
> | --- | --- | --- | --- | --- |
> | $(1, 0)$ | $(1, 1)$ | $1$ | $1, \sqrt{2}$ | $\arccos\frac{1}{\sqrt{2}} = 45°$ |
> | $(3, 4)$ | $(4, 3)$ | $24$ | $5, 5$ | $\arccos\frac{24}{25} \approx 16.26°$ |
> | $(1, 2, 2)$ | $(2, 1, -2)$ | $2 + 2 - 4 = 0$ | | $90°$ |
> | $(1, 0)$ | $(-1, 1)$ | $-1$ | $1, \sqrt{2}$ | $\arccos\left(-\frac{1}{\sqrt{2}}\right) = 135°$ |
>
> ```desmos-graph
> (1, 0)
> (1, 1)
> (-1, 1)
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 6.3 Skalarprodukt berechnen und Winkel deuten]]
>
> ![[Beispiel 6.4 Winkel zwischen zwei Vektoren berechnen]]
