---
aliases:
  - Verkettung
  - Hintereinanderausführung
---
> [!abstract] Definition
> Führt man zwei [[Lineare Abbildung|lineare Abbildungen]] nacheinander aus, ist das wieder eine lineare Abbildung, die <span style='color: var(--custom-word-green, green)'>Verkettung</span>. Ihre [[Abbildungsmatrix]] ist das [[Matrixprodukt]] der einzelnen Matrizen.
>
> **Reihenfolge:** Bei $M = R \cdot P$ wird **zuerst $P$** und **dann $R$** ausgeführt. Man liest von rechts nach links, weil $M\vec{v} = R \cdot (P\vec{v})$ ist: $P$ steht näher beim Vektor.
>
> Da das Matrixprodukt nicht kommutativ ist, ergibt die andere Reihenfolge meistens etwas anderes.
> ^definition

> [!tip] Vorgehen
> 1. Matrizen der einzelnen Abbildungen bestimmen (siehe [[Geometrische lineare Abbildungen]]).
> 2. In der Reihenfolge «zuletzt ausgeführt ganz links» multiplizieren.
> 3. Kontrolle mit $\vec{e}_1$: einmal Schritt für Schritt, einmal mit $M$.

> [!example]+ Beispiel
> $S = \begin{pmatrix} 1 & 0 \\ 0 & -1 \end{pmatrix}$ (Spiegelung an der $x$-Achse), $R = \begin{pmatrix} 0 & -1 \\ 1 & 0 \end{pmatrix}$ (Drehung um $90°$)
>
> **Zuerst spiegeln, dann drehen:**
> $$R \cdot S = \begin{pmatrix} 0 & -1 \\ 1 & 0 \end{pmatrix}\begin{pmatrix} 1 & 0 \\ 0 & -1 \end{pmatrix} = \begin{pmatrix} 0 & 1 \\ 1 & 0 \end{pmatrix} \quad (\text{Spiegelung an } y = x)$$
> Kontrolle mit $\vec{e}_1$: $S\vec{e}_1 = (1, 0)$, dann $R(1, 0) = (0, 1)$. Mit der Matrix: $\begin{pmatrix} 0 & 1 \\ 1 & 0 \end{pmatrix}\begin{pmatrix} 1 \\ 0 \end{pmatrix} = \begin{pmatrix} 0 \\ 1 \end{pmatrix}$ $\checkmark$
>
> **Zuerst drehen, dann spiegeln:**
> $$S \cdot R = \begin{pmatrix} 1 & 0 \\ 0 & -1 \end{pmatrix}\begin{pmatrix} 0 & -1 \\ 1 & 0 \end{pmatrix} = \begin{pmatrix} 0 & -1 \\ -1 & 0 \end{pmatrix} \quad (\text{Spiegelung an } y = -x)$$
>
> Gleiche Bausteine, andere Reihenfolge, anderes Ergebnis.
>
> ```lag
> falk
> A = 0 -1; 1 0
> B = 1 0; 0 -1
> ```
>
> ```lag
> abbildung
> A = 0 1; 1 0
> v = 2 1
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 12.7 Verkettung von Projektion und Drehung]]
