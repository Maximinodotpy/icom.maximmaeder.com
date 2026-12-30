---
aliases:
  - Normalenvektoren
---
> [!abstract] Definition
> Ein <span style='color: var(--custom-word-green, green)'>Normalenvektor</span> $\vec{n}$ einer Geraden in $\mathbb{R}^2$ bzw. einer Ebene in $\mathbb{R}^3$ ist ein [[Vektor_(Mathematik)|Vektor]] $\neq \vec{0}$, der **senkrecht** auf ihr steht, d. h. senkrecht auf allen Richtungsvektoren:
> $$\vec{n} \cdot \vec{v} = 0 \quad (\text{und bei der Ebene zusätzlich } \vec{n} \cdot \vec{w} = 0)$$
>
> Er ist nur bis auf ein Vielfaches bestimmt, man darf ihn also kürzen oder mit $-1$ multiplizieren.
> ^definition

> [!tip] So findet man ihn
> | Gegeben | Normalenvektor |
> | --- | --- |
> | Gerade in $\mathbb{R}^2$ mit Richtung $\vec{v} = \begin{pmatrix} a \\ b \end{pmatrix}$ | Komponenten tauschen, ein Vorzeichen wechseln: $\vec{n} = \begin{pmatrix} b \\ -a \end{pmatrix}$ |
> | Ebene in Parameterform mit $\vec{v}, \vec{w}$ | [[Vektorprodukt]]: $\vec{n} = \vec{v} \times \vec{w}$ |
> | Koordinatenform $ax + by + cz = d$ (bzw. $ax + by = c$) | Koeffizienten ablesen: $\vec{n} = \begin{pmatrix} a \\ b \\ c \end{pmatrix}$ |
>
> Achtung: Eine Gerade in $\mathbb{R}^3$ hat keinen eindeutigen Normalenvektor (unendlich viele Richtungen stehen senkrecht auf ihr). Darum braucht es dort andere Abstandsformeln, siehe [[Abstand Punkt-Gerade im Raum]].

> [!example]+ Beispiel
> **Gerade in $\mathbb{R}^2$:** $g: y = \frac{3}{4}x + 1$ hat den Richtungsvektor $\vec{v} = \begin{pmatrix} 4 \\ 3 \end{pmatrix}$, also
> $$\vec{n} = \begin{pmatrix} 3 \\ -4 \end{pmatrix}, \qquad \text{Probe: } \vec{n} \cdot \vec{v} = 12 - 12 = 0 \;\checkmark$$
>
> **Ebene in Parameterform:** $\vec{v} = \begin{pmatrix} 1 \\ 1 \\ 0 \end{pmatrix}$, $\vec{w} = \begin{pmatrix} 0 \\ 2 \\ 1 \end{pmatrix}$
> $$\vec{n} = \vec{v} \times \vec{w} = \begin{pmatrix} 1 \cdot 1 - 0 \cdot 2 \\ 0 \cdot 0 - 1 \cdot 1 \\ 1 \cdot 2 - 1 \cdot 0 \end{pmatrix} = \begin{pmatrix} 1 \\ -1 \\ 2 \end{pmatrix}$$
> Probe: $\vec{n} \cdot \vec{v} = 1 - 1 + 0 = 0$, $\vec{n} \cdot \vec{w} = 0 - 2 + 2 = 0$ $\checkmark$
>
> **Koordinatenform:** $E: 2x - y + 3z = 7 \;\Rightarrow\; \vec{n} = \begin{pmatrix} 2 \\ -1 \\ 3 \end{pmatrix}$
>
> **Kürzen:** $\vec{n} = \begin{pmatrix} -7 \\ 14 \\ -21 \end{pmatrix}$ darf man durch $-7$ teilen: $\begin{pmatrix} 1 \\ -2 \\ 3 \end{pmatrix}$. Das macht die weitere Rechnung einfacher.
>
> ```lag
> 3d
> v = (1, 1, 0)
> w = (0, 2, 1)
> n = kreuz v w
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 8.2 Abstand Punkt-Gerade]]
>
> ![[Beispiel 8.3 Abstand Punkt-Ebene]]
