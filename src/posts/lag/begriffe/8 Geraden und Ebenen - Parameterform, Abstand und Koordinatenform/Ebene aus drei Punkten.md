> [!abstract] Definition
> Drei Punkte $A, B, C$, die nicht auf einer Geraden liegen, bestimmen genau eine <span style='color: var(--custom-word-green, green)'>Ebene</span>.
>
> Die beiden [[Verbindungsvektor|Verbindungsvektoren]] $\overrightarrow{AB}$ und $\overrightarrow{AC}$ liegen in der Ebene, also
> $$\vec{n} = \overrightarrow{AB} \times \overrightarrow{AC}, \qquad E: \vec{n} \cdot \vec{x} = \vec{n} \cdot \vec{A}$$
> Ist $\vec{n} = \vec{0}$, liegen die drei Punkte auf einer Geraden und bestimmen keine Ebene.
> ^definition

> [!tip] Vorgehen
> 1. $\overrightarrow{AB} = \vec{B} - \vec{A}$ und $\overrightarrow{AC} = \vec{C} - \vec{A}$ berechnen.
> 2. $\vec{n} = \overrightarrow{AB} \times \overrightarrow{AC}$ (evtl. kürzen).
> 3. $c$ mit einem Punkt bestimmen: $c = \vec{n} \cdot \vec{A}$.
> 4. **Kontrolle** mit den anderen beiden Punkten: $\vec{n} \cdot \vec{B} = c$ und $\vec{n} \cdot \vec{C} = c$.
>
> Als [[Parameterform]] geht es noch direkter: $E: \vec{x} = \vec{A} + \mu\,\overrightarrow{AB} + \nu\,\overrightarrow{AC}$.

> [!example]+ Beispiel
> $A = (1, 0, 0)$, $B = (0, 2, 0)$, $C = (0, 0, 3)$
> $$\overrightarrow{AB} = \begin{pmatrix} -1 \\ 2 \\ 0 \end{pmatrix}, \qquad \overrightarrow{AC} = \begin{pmatrix} -1 \\ 0 \\ 3 \end{pmatrix}$$
> $$\vec{n} = \begin{pmatrix} 2 \cdot 3 - 0 \cdot 0 \\ 0 \cdot (-1) - (-1) \cdot 3 \\ (-1) \cdot 0 - 2 \cdot (-1) \end{pmatrix} = \begin{pmatrix} 6 \\ 3 \\ 2 \end{pmatrix}$$
> $$c = \vec{n} \cdot \vec{A} = 6 \quad\Rightarrow\quad E: 6x + 3y + 2z = 6$$
> Kontrolle: $B$: $0 + 6 + 0 = 6$ $\checkmark$, $C$: $0 + 0 + 6 = 6$ $\checkmark$
>
> Die drei Punkte sind hier die Schnittpunkte der Ebene mit den Achsen (Achsenabschnitte $1, 2, 3$).
>
> ```lag
> 3d
> A = (1, 0, 0)
> B = (0, 2, 0)
> C = (0, 0, 3)
> E = ebene A B C
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 8.6 Ebene aus drei Punkten]]
