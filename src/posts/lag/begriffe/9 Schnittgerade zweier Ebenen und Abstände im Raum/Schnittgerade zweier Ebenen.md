---
aliases:
  - Schnittgerade
---
> [!abstract] Definition
> Zwei nicht parallele Ebenen $E$ und $F$ schneiden sich in einer Geraden, der <span style='color: var(--custom-word-green, green)'>Schnittgeraden</span>. Ihre Punkte erfüllen **beide** [[Koordinatenform|Koordinatengleichungen]] gleichzeitig.
>
> - **Richtungsvektor:** Die Schnittgerade liegt in beiden Ebenen, steht also senkrecht auf beiden [[Normalenvektor|Normalenvektoren]]:
> $$\vec{v} = \vec{n}_E \times \vec{n}_F$$
> - **Aufpunkt:** irgendeine Lösung des LGS aus den beiden Ebenengleichungen (2 Gleichungen, 3 Unbekannte, also eine Variable frei wählen, meist $= 0$).
>
> Ist $\vec{n}_E \times \vec{n}_F = \vec{0}$, sind die Ebenen parallel oder identisch und es gibt keine Schnittgerade.
> ^definition

> [!tip] Vorgehen
> 1. Normalenvektoren ablesen, $\vec{v} = \vec{n}_E \times \vec{n}_F$ berechnen (evtl. kürzen).
> 2. LGS mit dem [[Gauss-Jordan Verfahren|Gauss-Verfahren]] auf [[Zeilenstufenform]] bringen.
> 3. Eine Variable frei wählen (z. B. $z = 0$), die anderen ausrechnen. Das ist der Aufpunkt $\vec{A}$.
> 4. Kontrolle: $\vec{A}$ in beide Ebenengleichungen einsetzen.
> 5. $g: \vec{x} = \vec{A} + \lambda\vec{v}$
>
> Klappt $z = 0$ nicht (Widerspruch), dann $x = 0$ oder $y = 0$ wählen.

> [!example]+ Beispiel
> $E: x + y + z = 2$, $F: x - y = 1$
>
> **Richtungsvektor:**
> $$\vec{v} = \begin{pmatrix} 1 \\ 1 \\ 1 \end{pmatrix} \times \begin{pmatrix} 1 \\ -1 \\ 0 \end{pmatrix} = \begin{pmatrix} 1 \cdot 0 - 1 \cdot (-1) \\ 1 \cdot 1 - 1 \cdot 0 \\ 1 \cdot (-1) - 1 \cdot 1 \end{pmatrix} = \begin{pmatrix} 1 \\ 1 \\ -2 \end{pmatrix}$$
>
> **Aufpunkt:** $L_2' = L_2 - L_1$:
> $$\begin{aligned} L_1&: \; x + y + z = 2 \\ L_2'&: \; -2y - z = -1 \end{aligned}$$
> $z = 0$ frei gewählt: $y = \frac{1}{2}$, dann $x = 2 - \frac{1}{2} = \frac{3}{2}$.
>
> Kontrolle: $E$: $\frac{3}{2} + \frac{1}{2} + 0 = 2$ $\checkmark$, $F$: $\frac{3}{2} - \frac{1}{2} = 1$ $\checkmark$
>
> $$g: \vec{x} = \begin{pmatrix} 3/2 \\ 1/2 \\ 0 \end{pmatrix} + \lambda \begin{pmatrix} 1 \\ 1 \\ -2 \end{pmatrix}$$
>
> Die Grafik unten zeigt den Aufpunkt $(7/6, 1/6, 2/3)$. Das ist auch richtig (mit $\lambda = -\frac{1}{3}$ oben), denn der Aufpunkt ist nicht eindeutig.
>
> ```lag
> 3d
> E: x + y + z = 2
> F: x - y = 1
> s = schnitt E F
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 9.1 Schnittgerade zweier Ebenen]]
