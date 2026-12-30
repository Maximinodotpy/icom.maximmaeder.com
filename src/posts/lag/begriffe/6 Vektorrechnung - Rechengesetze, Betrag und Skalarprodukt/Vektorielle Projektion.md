---
aliases:
  - Schatten
  - Projektionsvektor
---
> [!abstract] Satz
> Die <span style='color: var(--custom-word-green, green)'>vektorielle Projektion</span> von $\vec{a}$ auf $\vec{b}$ ist
> $$\vec{s} = \frac{\vec{a} \cdot \vec{b}}{\vec{b} \cdot \vec{b}} \cdot \vec{b}$$
>
> Sie ist der Schatten als **Vektor**: Man nimmt die [[Skalare Projektion]] $s$ und multipliziert sie mit dem [[Einheitsvektor_(Vektor)|Einheitsvektor]] in Richtung $\vec{b}$:
> $$\vec{s} = s \cdot \frac{\vec{b}}{\lVert\vec{b}\rVert} = \frac{\vec{a} \cdot \vec{b}}{\lVert\vec{b}\rVert} \cdot \frac{1}{\lVert\vec{b}\rVert} \cdot \vec{b}, \qquad \lVert\vec{b}\rVert^2 = \vec{b} \cdot \vec{b}$$
>
> Der Bruch davor ist nur ein Streckungsfaktor für $\vec{b}$. So braucht man nur Skalarprodukte und **keine Wurzel**.
>
> ![[Projektion 2026-12-30 14.50.00.excalidraw]]
>
> $\vec{a}$ zerfällt in zwei senkrechte Teile: $\vec{a} = \vec{s} + (\vec{a} - \vec{s})$, wobei $\vec{s} \parallel \vec{b}$ und $(\vec{a} - \vec{s}) \perp \vec{b}$.
> ^definition

> [!tip] Vorgehen
> 1. $\vec{a} \cdot \vec{b}$ und $\vec{b} \cdot \vec{b}$ berechnen.
> 2. Bruch kürzen.
> 3. Mit $\vec{b}$ multiplizieren.
> 4. Kontrolle: $(\vec{a} - \vec{s}) \cdot \vec{b} = 0$ und $\lVert\vec{s}\rVert = |s|$.

> [!example]+ Beispiel
> $\vec{a} = \begin{pmatrix} 4 \\ 2 \end{pmatrix}$ auf $\vec{b} = \begin{pmatrix} 3 \\ 4 \end{pmatrix}$:
> $$\vec{s} = \frac{12 + 8}{9 + 16} \begin{pmatrix} 3 \\ 4 \end{pmatrix} = \frac{20}{25} \begin{pmatrix} 3 \\ 4 \end{pmatrix} = \begin{pmatrix} 2.4 \\ 3.2 \end{pmatrix}$$
> Kontrollen: $\vec{a} - \vec{s} = \begin{pmatrix} 1.6 \\ -1.2 \end{pmatrix}$, $(\vec{a} - \vec{s}) \cdot \vec{b} = 4.8 - 4.8 = 0$ $\checkmark$. $\lVert\vec{s}\rVert = \sqrt{5.76 + 10.24} = 4 = s$ $\checkmark$ (vgl. [[Skalare Projektion]])
>
> In $\mathbb{R}^3$: $\vec{a} = \begin{pmatrix} 1 \\ 2 \\ 2 \end{pmatrix}$ auf $\vec{b} = \begin{pmatrix} 2 \\ 1 \\ 2 \end{pmatrix}$:
> $$\vec{s} = \frac{8}{9} \begin{pmatrix} 2 \\ 1 \\ 2 \end{pmatrix} = \begin{pmatrix} 16/9 \\ 8/9 \\ 16/9 \end{pmatrix}$$

> [!tip] Wo man sie wieder braucht
> - [[Lotfusspunkt]] auf einer Geraden: $\vec{F} = \vec{A} + $ Projektion von $\overrightarrow{AP}$ auf $\vec{v}$.
> - [[Spiegelung und Projektion an einer Geraden]]: Projektion auf den Normalenvektor ergibt das Lot $\vec{h}$.

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 6.6 Schatten eines Vektors]]
>
> ![[Beispiel 6.7 Vektorielle Projektion berechnen]]
