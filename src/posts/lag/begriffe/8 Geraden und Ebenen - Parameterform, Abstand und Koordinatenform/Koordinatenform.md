---
aliases:
  - Koordinatengleichung
---
> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>Koordinatenform</span> (Koordinatengleichung) einer Ebene in $\mathbb{R}^3$ lautet
> $$E: n_x \cdot x + n_y \cdot y + n_z \cdot z = c$$
> Sie enthält genau die Punkte $(x, y, z)$, die die Gleichung erfüllen. Die Koeffizienten bilden den [[Normalenvektor]] $\vec{n} = \begin{pmatrix} n_x \\ n_y \\ n_z \end{pmatrix}$.
>
> In $\mathbb{R}^2$ beschreibt $n_x x + n_y y = c$ eine Gerade.
>
> **Herleitung:** Ein Punkt $P$ liegt genau dann in der Ebene, wenn sein Abstand $0$ ist, also $(\vec{P} - \vec{A}) \cdot \vec{n} = 0$. Ausmultipliziert:
> $$\vec{n} \cdot \vec{P} = \vec{n} \cdot \vec{A} \quad\Rightarrow\quad c = \vec{n} \cdot \vec{A}$$
> ^definition

> [!tip] Von der Parameterform zur Koordinatenform
> 1. $\vec{n} = \vec{v} \times \vec{w}$ berechnen (evtl. kürzen).
> 2. Koeffizienten hinschreiben: $n_x x + n_y y + n_z z = c$.
> 3. Aufpunkt einsetzen: $c = \vec{n} \cdot \vec{A}$.
> 4. Kontrolle: Ein zweiter Punkt der Ebene (z. B. $\vec{A} + \vec{v}$) muss die Gleichung auch erfüllen.
>
> Punktprobe in der Koordinatenform ist viel einfacher als in der [[Parameterform]]: Koordinaten einsetzen, kommt $c$ heraus, liegt der Punkt in der Ebene.

> [!example]+ Beispiel
> **Aus Aufpunkt und Normalenvektor:** $\vec{A} = \begin{pmatrix} 1 \\ 0 \\ 2 \end{pmatrix}$, $\vec{n} = \begin{pmatrix} 1 \\ -1 \\ 2 \end{pmatrix}$
> $$(\vec{P} - \vec{A}) \cdot \vec{n} = 1(x - 1) - 1(y - 0) + 2(z - 2) = 0$$
> $$\Rightarrow\; x - y + 2z - 5 = 0 \;\Rightarrow\; E: x - y + 2z = 5$$
> Schneller: $c = \vec{n} \cdot \vec{A} = 1 - 0 + 4 = 5$.
>
> **Punktprobe:** $(3, 0, 1)$: $3 - 0 + 2 = 5$ $\checkmark$ liegt in $E$. $(1, 1, 1)$: $1 - 1 + 2 = 2 \neq 5$, liegt nicht in $E$.
>
> **Gerade in $\mathbb{R}^2$:** $y = \frac{3}{4}x + 1 \;\Rightarrow\; \cdot 4: \; 4y = 3x + 4 \;\Rightarrow\; 3x - 4y = -4$, Normalenvektor $\begin{pmatrix} 3 \\ -4 \end{pmatrix}$.
>
> Dieselbe Ebene einmal in Parameterform ($E$) und einmal in Koordinatenform ($F$), die beiden liegen genau aufeinander:
> ```lag
> 3d
> E: (1,0,2) + s(1,1,0) + t(0,2,1)
> F: x - y + 2z = 5
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 8.4 Koordinatenform einer Ebene herleiten]]
>
> ![[Beispiel 8.6 Ebene aus drei Punkten]]
