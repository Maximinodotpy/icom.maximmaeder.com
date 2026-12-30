---
aliases:
  - Spat
  - Parallelepiped
---
> [!abstract] Definition
> Das <span style='color: var(--custom-word-green, green)'>Spatprodukt</span> der Vektoren $\vec{a}, \vec{b}, \vec{c} \in \mathbb{R}^3$ ist
> $$[\vec{a}, \vec{b}, \vec{c}] = \vec{a} \cdot (\vec{b} \times \vec{c})$$
> Sein Betrag ist das **Volumen** des von $\vec{a}, \vec{b}, \vec{c}$ aufgespannten <span style='color: var(--custom-word-green, green)'>Spats</span> (Parallelepipeds, ein «schiefer Quader»).
>
> **Warum:** $\lVert\vec{b} \times \vec{c}\rVert$ ist die Grundfläche $F$ ([[Vektorprodukt]]). Die Höhe $h$ ist der Schatten von $\vec{a}$ auf die Richtung $\vec{b} \times \vec{c}$ ([[Skalare Projektion]]). Also
> $$V = F \cdot h = \lVert\vec{b} \times \vec{c}\rVert \cdot \frac{\vec{a} \cdot (\vec{b} \times \vec{c})}{\lVert\vec{b} \times \vec{c}\rVert} = \vec{a} \cdot (\vec{b} \times \vec{c})$$
>
> Das Spatprodukt ist gleich der [[Determinante]] der Matrix mit $\vec{a}, \vec{b}, \vec{c}$ als Spalten, man kann es also auch mit dem [[Satz von Sarrus]] rechnen.
> ^definition

> [!tip] Bedeutung des Ergebnisses
> - $|[\vec{a}, \vec{b}, \vec{c}]|$ = Volumen des Spats
> - $> 0$: $\vec{a}, \vec{b}, \vec{c}$ bilden ein Rechtssystem, $< 0$: Linkssystem
> - $= 0$: Die drei Vektoren liegen in einer Ebene ([[Komplanarität_(Vektor)|komplanar]]), also [[Lineare Abhängigkeit|linear abhängig]]
> - Vertauscht man zwei Vektoren, ändert nur das Vorzeichen, das Volumen bleibt.

> [!example]+ Beispiel
> $\vec{a} = \begin{pmatrix} 2 \\ 0 \\ 0 \end{pmatrix}$, $\vec{b} = \begin{pmatrix} 1 \\ 3 \\ 0 \end{pmatrix}$, $\vec{c} = \begin{pmatrix} 1 \\ 1 \\ 4 \end{pmatrix}$
> $$\vec{b} \times \vec{c} = \begin{pmatrix} 3 \cdot 4 - 0 \cdot 1 \\ 0 \cdot 1 - 1 \cdot 4 \\ 1 \cdot 1 - 3 \cdot 1 \end{pmatrix} = \begin{pmatrix} 12 \\ -4 \\ -2 \end{pmatrix}, \qquad \vec{a} \cdot (\vec{b} \times \vec{c}) = 24$$
> Volumen $= 24$, Rechtssystem.
>
> Kontrolle mit der Determinante (Dreiecksmatrix, also Produkt der Diagonale):
> $$\det\begin{pmatrix} 2 & 1 & 1 \\ 0 & 3 & 1 \\ 0 & 0 & 4 \end{pmatrix} = 2 \cdot 3 \cdot 4 = 24 \;\checkmark$$
>
> **Komplanar:** $\vec{a} = \begin{pmatrix} 1 \\ 2 \\ 3 \end{pmatrix}$, $\vec{b} = \begin{pmatrix} 4 \\ 5 \\ 6 \end{pmatrix}$, $\vec{c} = \begin{pmatrix} 7 \\ 8 \\ 9 \end{pmatrix}$: $\vec{b} \times \vec{c} = \begin{pmatrix} -3 \\ 6 \\ -3 \end{pmatrix}$, $\vec{a} \cdot (\vec{b} \times \vec{c}) = -3 + 12 - 9 = 0$. Kein Volumen, die drei Vektoren liegen in einer Ebene.
>
> ```lag
> 3d
> a = (2, 0, 0)
> b = (1, 3, 0)
> c = (1, 1, 4)
> spat a b c
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 7.5 Volumen eines Spats]]
>
> ![[Beispiel 7.6 Spatprodukt berechnen]]
