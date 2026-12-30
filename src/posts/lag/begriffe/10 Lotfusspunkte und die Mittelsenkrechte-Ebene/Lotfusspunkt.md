---
aliases:
  - Lotfusspunkte
  - Lot
---
> [!abstract] Definition
> Der <span style='color: var(--custom-word-green, green)'>Lotfusspunkt</span> $F$ eines Punktes $P$ auf einer Geraden oder Ebene ist der Punkt darauf, der $P$ **am nächsten** liegt. Die Verbindung $\overrightarrow{PF}$ (das <span style='color: var(--custom-word-green, green)'>Lot</span>) steht senkrecht auf der Geraden/Ebene, und $\lVert\overrightarrow{PF}\rVert$ ist der Abstand.
> ^definition

## Lotfusspunkt auf einer Geraden

> [!abstract] Satz
> Für $g: \vec{x} = \vec{A} + \lambda\vec{v}$ und einen Punkt $P$: Zuerst den Schatten $\vec{f}$ von $\overrightarrow{AP}$ auf $\vec{v}$ bestimmen ([[Vektorielle Projektion]]), dann vom Aufpunkt aus abtragen:
> $$\vec{f} = \frac{\overrightarrow{AP} \cdot \vec{v}}{\vec{v} \cdot \vec{v}}\,\vec{v}, \qquad \vec{F} = \vec{A} + \vec{f}$$
> Abstand: $h = \lVert\vec{P} - \vec{F}\rVert$. Kontrolle mit [[Abstand Punkt-Gerade im Raum|$h = \frac{\lVert\overrightarrow{AP} \times \vec{v}\rVert}{\lVert\vec{v}\rVert}$]].
> ^lot-gerade

> [!example]+ Beispiel
> $g: \vec{x} = \begin{pmatrix} 1 \\ 0 \\ 0 \end{pmatrix} + \lambda \begin{pmatrix} 1 \\ 2 \\ 2 \end{pmatrix}$, $P = (1, 3, 0)$
>
> **a) Schatten:** $\overrightarrow{AP} = \begin{pmatrix} 0 \\ 3 \\ 0 \end{pmatrix}$, $\overrightarrow{AP} \cdot \vec{v} = 6$, $\vec{v} \cdot \vec{v} = 9$
> $$\vec{f} = \frac{6}{9} \begin{pmatrix} 1 \\ 2 \\ 2 \end{pmatrix} = \begin{pmatrix} 2/3 \\ 4/3 \\ 4/3 \end{pmatrix}$$
> **b) Lotfusspunkt:**
> $$\vec{F} = \begin{pmatrix} 1 \\ 0 \\ 0 \end{pmatrix} + \begin{pmatrix} 2/3 \\ 4/3 \\ 4/3 \end{pmatrix} = \begin{pmatrix} 5/3 \\ 4/3 \\ 4/3 \end{pmatrix}$$
> **c) Abstand:**
> $$\overrightarrow{PF} = \begin{pmatrix} 2/3 \\ -5/3 \\ 4/3 \end{pmatrix}, \qquad h = \sqrt{\tfrac{4 + 25 + 16}{9}} = \sqrt{5} \;\checkmark$$
> Stimmt mit dem Ergebnis aus [[Abstand Punkt-Gerade im Raum]] überein. Probe Senkrechte: $\overrightarrow{PF} \cdot \vec{v} = \frac{2 - 10 + 8}{3} = 0$ $\checkmark$
>
> ```lag
> 3d
> g: (1,0,0) + t(1,2,2)
> P = (1, 3, 0)
> F = lot P g
> ```

## Lotfusspunkt auf einer Ebene

> [!abstract] Satz
> **Vom Ursprung** auf die Ebene $E$ mit Aufpunkt $\vec{A}$ und [[Normalenvektor]] $\vec{n}$:
> $$\vec{F} = \frac{\vec{A} \cdot \vec{n}}{\vec{n} \cdot \vec{n}}\,\vec{n}, \qquad \text{Abstand Ursprung–}E = \lVert\vec{F}\rVert = \vec{A} \cdot \frac{\vec{n}}{\lVert\vec{n}\rVert}$$
> In der [[Koordinatenform]] $\vec{n} \cdot \vec{x} = c$ ist $\vec{A} \cdot \vec{n} = c$, man braucht also gar keinen Aufpunkt.
>
> **Von einem beliebigen Punkt** $P$ aus läuft man entlang $\vec{n}$ zurück auf die Ebene:
> $$\vec{F} = \vec{P} - \frac{(\vec{P} - \vec{A}) \cdot \vec{n}}{\vec{n} \cdot \vec{n}}\,\vec{n}$$
> ^lot-ebene

> [!example]+ Beispiel
> $E: x - y + 2z = 5$, also $\vec{n} = \begin{pmatrix} 1 \\ -1 \\ 2 \end{pmatrix}$, $\vec{n} \cdot \vec{n} = 6$, $c = 5$.
>
> **Vom Ursprung:**
> $$\vec{F} = \frac{5}{6} \begin{pmatrix} 1 \\ -1 \\ 2 \end{pmatrix} = \begin{pmatrix} 5/6 \\ -5/6 \\ 5/3 \end{pmatrix}$$
> Probe: $\frac{5}{6} + \frac{5}{6} + \frac{10}{3} = 5$ $\checkmark$ liegt in $E$. Abstand $= \frac{5}{\sqrt{6}} \approx 2.04$.
>
> **Von $P = (3, 1, 5)$** (Aufpunkt $\vec{A} = (1, 0, 2)$): $(\vec{P} - \vec{A}) \cdot \vec{n} = (2, 1, 3) \cdot (1, -1, 2) = 7$
> $$\vec{F} = \begin{pmatrix} 3 \\ 1 \\ 5 \end{pmatrix} - \frac{7}{6} \begin{pmatrix} 1 \\ -1 \\ 2 \end{pmatrix} = \begin{pmatrix} 11/6 \\ 13/6 \\ 8/3 \end{pmatrix}$$
> Probe: $\frac{11}{6} - \frac{13}{6} + \frac{16}{3} = 5$ $\checkmark$
>
> ```lag
> 3d
> E: x - y + 2z = 5
> O = (0, 0, 0)
> F = lot O E
> P = (3, 1, 5)
> G = lot P E
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 10.1 Lotfusspunkt des Ursprungs auf eine Ebene]]
>
> ![[Beispiel 10.3 Lotfusspunkt auf einer Geraden]]
