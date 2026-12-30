---
aliases:
  - Schwerpunkt
---
> [!abstract] Definition
> Der <span style='color: var(--custom-word-green, green)'>Schwerpunkt</span> $S$ eines [[Dreieck|Dreiecks]] ist der Schnittpunkt der drei [[Seitenhalbierende|Seitenhalbierenden]]. Er teilt jede Seitenhalbierende im Verhältnis $2 : 1$, liegt also bei **zwei Dritteln** ihrer Länge, gemessen von der Ecke aus.
>
> Mit [[Ortsvektor|Ortsvektoren]] ist er der Durchschnitt der drei Ecken:
> $$\vec{S} = \frac{1}{3}\big(\vec{A} + \vec{B} + \vec{C}\big)$$
>
> ![[Schwerpunkt eines Dreiecks 2026-12-30 15.22.00.excalidraw]]
> ^definition

> [!tip] Herleitung über die Seitenhalbierende
> 1. [[Mittelpunkt einer Strecke|Mittelpunkt]] der Seite $c = AB$: $\vec{M}_c = \frac{1}{2}(\vec{A} + \vec{B})$
> 2. [[Verbindungsvektor]] $\overrightarrow{CM_c} = \vec{M}_c - \vec{C}$
> 3. Zwei Drittel davon ab $C$: $\vec{S} = \vec{C} + \frac{2}{3}\overrightarrow{CM_c} = \vec{C} + \frac{2}{3}\cdot\frac{1}{2}(\vec{A} + \vec{B}) - \frac{2}{3}\vec{C} = \frac{1}{3}(\vec{A} + \vec{B} + \vec{C})$

> [!example]+ Beispiel
> $A = (0, 0)$, $B = (6, 0)$, $C = (3, 6)$
>
> $$\vec{M}_c = \begin{pmatrix} 3 \\ 0 \end{pmatrix}, \qquad \overrightarrow{CM_c} = \begin{pmatrix} 0 \\ -6 \end{pmatrix}, \qquad \vec{S} = \begin{pmatrix} 3 \\ 6 \end{pmatrix} + \frac{2}{3}\begin{pmatrix} 0 \\ -6 \end{pmatrix} = \begin{pmatrix} 3 \\ 2 \end{pmatrix}$$
> Kontrolle mit der Formel: $\frac{1}{3}(0 + 6 + 3, \; 0 + 0 + 6) = (3, 2)$ $\checkmark$
>
> ```desmos-graph
> (0, 0)
> (6, 0)
> (3, 6)
> (3, 2)
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 5.3 Schwerpunkt eines Dreiecks]]
