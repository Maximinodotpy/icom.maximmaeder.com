---
aliases:
  - Drehmatrix
  - Spiegelungsmatrix
  - Projektionsmatrix
  - Streckungsmatrix
---
> [!abstract] Definition
> Viele geometrische Abbildungen der Ebene sind [[Lineare Abbildung|linear]]: <span style='color: var(--custom-word-green, green)'>Spiegelung</span> und <span style='color: var(--custom-word-green, green)'>Projektion</span> an Geraden durch den Ursprung, <span style='color: var(--custom-word-green, green)'>Drehung</span> um den Ursprung und <span style='color: var(--custom-word-green, green)'>Streckung</span> entlang der Achsen.
>
> Ihre [[Abbildungsmatrix]] findet man immer gleich: Man überlegt sich (am besten mit einer Skizze), wohin $\vec{e}_1 = \begin{pmatrix} 1 \\ 0 \end{pmatrix}$ und $\vec{e}_2 = \begin{pmatrix} 0 \\ 1 \end{pmatrix}$ abgebildet werden. Die Bilder sind die Spalten.
>
> **Nicht linear** sind alle Abbildungen, die den Ursprung verschieben: Verschiebungen, Drehungen um einen anderen Punkt als den Ursprung, Spiegelungen an Geraden, die nicht durch den Ursprung gehen. Dort ist $\mathcal{L}(\vec{0}) \neq \vec{0}$.
> ^definition

> [!tip] Übersicht
> | Abbildung | $\vec{e}_1 \mapsto$ | $\vec{e}_2 \mapsto$ | Matrix |
> | --- | --- | --- | --- |
> | Spiegelung an der $x$-Achse | $(1, 0)$ | $(0, -1)$ | $\begin{pmatrix} 1 & 0 \\ 0 & -1 \end{pmatrix}$ |
> | Spiegelung an der $y$-Achse | $(-1, 0)$ | $(0, 1)$ | $\begin{pmatrix} -1 & 0 \\ 0 & 1 \end{pmatrix}$ |
> | Spiegelung an $y = x$ | $(0, 1)$ | $(1, 0)$ | $\begin{pmatrix} 0 & 1 \\ 1 & 0 \end{pmatrix}$ |
> | Spiegelung an $y = -x$ | $(0, -1)$ | $(-1, 0)$ | $\begin{pmatrix} 0 & -1 \\ -1 & 0 \end{pmatrix}$ |
> | Projektion auf die $x$-Achse | $(1, 0)$ | $(0, 0)$ | $\begin{pmatrix} 1 & 0 \\ 0 & 0 \end{pmatrix}$ |
> | Projektion auf die $y$-Achse | $(0, 0)$ | $(0, 1)$ | $\begin{pmatrix} 0 & 0 \\ 0 & 1 \end{pmatrix}$ |
> | Drehung um $\theta$ (gegen den Uhrzeigersinn) | $(\cos\theta, \sin\theta)$ | $(-\sin\theta, \cos\theta)$ | $\begin{pmatrix} \cos\theta & -\sin\theta \\ \sin\theta & \cos\theta \end{pmatrix}$ |
> | Streckung mit $k_x$, $k_y$ | $(k_x, 0)$ | $(0, k_y)$ | $\begin{pmatrix} k_x & 0 \\ 0 & k_y \end{pmatrix}$ |
>
> Spiegelung und Projektion an einer beliebigen Ursprungsgeraden: siehe [[Spiegelung und Projektion an einer Geraden]].

> [!example]+ Beispiel
> **Drehung um $90°$:** $\cos 90° = 0$, $\sin 90° = 1$
> $$R = \begin{pmatrix} 0 & -1 \\ 1 & 0 \end{pmatrix}, \qquad R\begin{pmatrix} 2 \\ 1 \end{pmatrix} = \begin{pmatrix} -1 \\ 2 \end{pmatrix}$$
> Der Punkt $(2, 1)$ landet nach einer Vierteldrehung bei $(-1, 2)$.
>
> **Drehung um $60°$:**
> $$R = \begin{pmatrix} \frac{1}{2} & -\frac{\sqrt{3}}{2} \\ \frac{\sqrt{3}}{2} & \frac{1}{2} \end{pmatrix}$$
>
> **Drehung um den Punkt $(1, 2)$** ist nicht linear: Der Ursprung bleibt nicht liegen (ausser bei Vielfachen von $360°$), also $\mathcal{L}(\vec{0}) \neq \vec{0}$, und es gibt keine Matrix $A$ mit $\mathcal{L}(\vec{v}) = A\vec{v}$.
>
> ```lag
> abbildung
> drehung 90
> ```
>
> ```lag
> abbildung
> A = 1/2 0; 0 2
> v = 2 1
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 12.6 Matrizen geometrischer Abbildungen]]
