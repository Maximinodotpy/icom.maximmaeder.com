---
aliases:
  - Verbindungsvektoren
---
> [!abstract] Definition
> Der <span style='color: var(--custom-word-green, green)'>Verbindungsvektor</span> von $P$ nach $Q$ ist
> $$\overrightarrow{PQ} = \vec{Q} - \vec{P}$$
> **Merke:** «Spitze minus Fuss», also Ziel minus Start.
>
> Er beschreibt den Weg von $P$ nach $Q$. Seine Länge ([[Betrag eines Vektors|Betrag]]) ist der Abstand der beiden Punkte. Im Gegensatz zum [[Ortsvektor]] darf man ihn beliebig verschieben.
>
> ![[Verbindungsvektor 2026-12-30 15.21.00.excalidraw]]
>
> Umgekehrte Richtung: $\overrightarrow{QP} = -\overrightarrow{PQ}$.
> ^definition

> [!tip] Vorgehen
> 1. Koordinaten von Ziel minus Start, komponentenweise.
> 2. Abstand der Punkte: $d(P, Q) = \lVert\overrightarrow{PQ}\rVert$.
> 3. Kontrolle: $\vec{P} + \overrightarrow{PQ}$ muss $\vec{Q}$ ergeben.

> [!example]+ Beispiel
> $A = (1, 3)$, $B = (4, 1)$ (wie in der Zeichnung):
> $$\overrightarrow{AB} = \begin{pmatrix} 4 - 1 \\ 1 - 3 \end{pmatrix} = \begin{pmatrix} 3 \\ -2 \end{pmatrix}, \qquad \overrightarrow{BA} = \begin{pmatrix} -3 \\ 2 \end{pmatrix}, \qquad \lVert\overrightarrow{AB}\rVert = \sqrt{9 + 4} = \sqrt{13} \approx 3.61$$
> Kontrolle: $\vec{A} + \overrightarrow{AB} = (1 + 3, \; 3 - 2) = (4, 1) = B$ $\checkmark$
>
> Im Raum: $P = (1, 2, 3)$, $Q = (3, 0, 4)$:
> $$\overrightarrow{PQ} = \begin{pmatrix} 2 \\ -2 \\ 1 \end{pmatrix}, \qquad \lVert\overrightarrow{PQ}\rVert = \sqrt{4 + 4 + 1} = 3$$
>
> ```lag
> 3d
> P = (1, 2, 3)
> Q = (3, 0, 4)
> v = vektor P Q
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 5.1 Verbindungsvektor und Betrag]]
>
> ![[Beispiel 5.2 Verbindungsvektor, Betrag und Mittelpunkt]]
