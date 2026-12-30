---
aliases:
  - Hesse'sche Normalform
  - HNF
---
> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>Hesse-Normalform</span> ist die [[Koordinatenform]], umgestellt auf $0$ und durch die Länge des [[Normalenvektor|Normalenvektors]] geteilt:
> $$h(x, y, z) = \frac{n_x x + n_y y + n_z z - c}{\lVert\vec{n}\rVert}$$
> Setzt man einen Punkt ein, ist $|h(x, y, z)|$ direkt sein **Abstand** von der Ebene. Das Vorzeichen zeigt wie beim [[Abstand Punkt-Ebene|Abstand]] die Seite: $h > 0$ auf der Seite, in die $\vec{n}$ zeigt, $h = 0$ in der Ebene.
>
> Es ist dieselbe Formel wie $s = (\vec{P} - \vec{A}) \cdot \frac{\vec{n}}{\lVert\vec{n}\rVert}$, nur schon ausmultipliziert.
> ^definition

> [!tip] Vorgehen
> 1. Koordinatenform auf $0$ bringen: $n_x x + n_y y + n_z z - c = 0$.
> 2. $\lVert\vec{n}\rVert = \sqrt{n_x^2 + n_y^2 + n_z^2}$ berechnen.
> 3. Durch $\lVert\vec{n}\rVert$ teilen, fertig ist $h(x, y, z)$.
> 4. Für jeden Punkt: Koordinaten einsetzen, Betrag nehmen.

> [!example]+ Beispiel
> $E: 2x - y + 2z = 9$
>
> $\lVert\vec{n}\rVert = \sqrt{4 + 1 + 4} = 3$, also
> $$h(x, y, z) = \frac{2x - y + 2z - 9}{3}$$
>
> | Punkt | $h$ | Abstand | Lage |
> | --- | --- | --- | --- |
> | $P = (4, 1, 5)$ | $\frac{8 - 1 + 10 - 9}{3} = \frac{8}{3}$ | $\approx 2.67$ | Seite von $\vec{n}$ |
> | $O = (0, 0, 0)$ | $\frac{-9}{3} = -3$ | $3$ | andere Seite |
> | $Q = (1, 1, 4)$ | $\frac{2 - 1 + 8 - 9}{3} = 0$ | $0$ | in $E$ |
>
> $P$ und $O$ liegen auf verschiedenen Seiten der Ebene, weil die Vorzeichen verschieden sind.
>
> ```lag
> 3d
> E: 2x - y + 2z = 9
> P = (4, 1, 5)
> O = (0, 0, 0)
> abstand P E
> abstand O E
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 8.5 Abstand mit der Hesse-Normalform]]
