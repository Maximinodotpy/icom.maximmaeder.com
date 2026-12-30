---
aliases:
  - Mittelpunkt
---
> [!abstract] Satz
> Der <span style='color: var(--custom-word-green, green)'>Mittelpunkt</span> $M$ der Strecke zwischen $P$ und $Q$ ist
> $$\vec{M} = \frac{1}{2}\big(\vec{P} + \vec{Q}\big)$$
> also der Durchschnitt der Koordinaten.
>
> **Herleitung:** Man startet bei $P$ und geht den halben [[Verbindungsvektor]]: $\vec{M} = \vec{P} + \frac{1}{2}\overrightarrow{PQ} = \vec{P} + \frac{1}{2}(\vec{Q} - \vec{P}) = \frac{1}{2}(\vec{P} + \vec{Q})$.
> ^definition

> [!tip] Verallgemeinerung
> Genauso teilt man eine Strecke in einem anderen Verhältnis: Der Punkt bei einem Drittel von $P$ aus ist $\vec{P} + \frac{1}{3}\overrightarrow{PQ}$.
>
> Der [[Schwerpunkt eines Dreiecks]] ist der Durchschnitt der drei Ecken:
> $$\vec{S} = \frac{1}{3}\big(\vec{A} + \vec{B} + \vec{C}\big)$$

> [!example]+ Beispiel
> $P = (1, 2, 3)$, $Q = (3, 0, 4)$:
> $$\vec{M} = \frac{1}{2}\begin{pmatrix} 1 + 3 \\ 2 + 0 \\ 3 + 4 \end{pmatrix} = \begin{pmatrix} 2 \\ 1 \\ 3.5 \end{pmatrix}$$
> Kontrolle: $\vec{P} + \frac{1}{2}\overrightarrow{PQ} = (1, 2, 3) + \frac{1}{2}(2, -2, 1) = (2, 1, 3.5)$ $\checkmark$
>
> **Punkt zurückrechnen:** $M = (2, 1)$ ist der Mittelpunkt von $A = (0, 3)$ und $B$. Dann $\vec{B} = 2\vec{M} - \vec{A} = (4, -1)$.
>
> ```lag
> 3d
> P = (1, 2, 3)
> Q = (3, 0, 4)
> M = (2, 1, 3.5)
> v = vektor P Q
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 5.2 Verbindungsvektor, Betrag und Mittelpunkt]]
>
> ![[Beispiel 5.3 Schwerpunkt eines Dreiecks]]
