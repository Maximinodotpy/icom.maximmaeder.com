---
aliases:
  - Vektorraum
---
> [!abstract] Definition
> Ein <span style='color: var(--custom-word-green, green)'>Vektorraum</span> über $\mathbb{R}$ ist eine Menge $V$ mit einer Addition $+: V \times V \to V$ und einer Multiplikation mit Zahlen $\cdot: \mathbb{R} \times V \to V$.
>
> Die Schreibweise $\to V$ heisst: Das Ergebnis liegt **wieder in $V$** (die Menge ist <span style='color: var(--custom-word-green, green)'>abgeschlossen</span>). Für uns zählen also zwei Bedingungen:
> - $\vec{v}, \vec{w} \in V \;\Rightarrow\; \vec{v} + \vec{w} \in V$
> - $\vec{v} \in V, \lambda \in \mathbb{R} \;\Rightarrow\; \lambda\vec{v} \in V$
>
> Jeder Vektorraum enthält den [[Nullvektor_(Vektor)|Nullvektor]], denn mit $\lambda = 0$ gilt $0 \cdot \vec{v} = \vec{0} \in V$.
> ^definition

> [!tip] Strategie
> 1. **Nullvektor prüfen:** Ist $\vec{0} \notin V$, ist $V$ sofort **kein** Vektorraum.
> 2. **Vermutung «kein Vektorraum»:** ein Gegenbeispiel suchen, bei dem $\lambda\vec{v} \notin V$ oder $\vec{v} + \vec{w} \notin V$ (oft hilft $\lambda = -1$ oder $\lambda = 2$).
> 3. **Vermutung «Vektorraum»:** allgemein zeigen, dass Summe und Vielfaches wieder die Bedingung von $V$ erfüllen.
>
> Merke für $\mathbb{R}^2$ und $\mathbb{R}^3$: Vektorräume sind nur $\{\vec{0}\}$, Geraden **durch den Ursprung**, Ebenen **durch den Ursprung** und der ganze Raum.

> [!example]+ Beispiel
> **Gerade durch den Ursprung:** $V = \left\{\begin{pmatrix} x \\ y \end{pmatrix} \;\middle|\; y = 2x\right\}$
>
> Summe: $\begin{pmatrix} a \\ 2a \end{pmatrix} + \begin{pmatrix} b \\ 2b \end{pmatrix} = \begin{pmatrix} a + b \\ 2(a + b) \end{pmatrix} \in V$ $\checkmark$, Vielfaches: $\lambda\begin{pmatrix} a \\ 2a \end{pmatrix} = \begin{pmatrix} \lambda a \\ 2(\lambda a) \end{pmatrix} \in V$ $\checkmark$. Also ein Vektorraum.
>
> **Verschobene Gerade:** $V = \left\{\begin{pmatrix} x \\ y \end{pmatrix} \;\middle|\; y = 2x + 1\right\}$
>
> $\begin{pmatrix} 0 \\ 0 \end{pmatrix}$: $0 \neq 2 \cdot 0 + 1$, der Nullvektor fehlt, also **kein** Vektorraum.
>
> **Halbebene:** $V = \left\{\begin{pmatrix} x \\ y \end{pmatrix} \;\middle|\; x \geq 0\right\}$
>
> Enthält $\vec{0}$, aber $(-1) \cdot \begin{pmatrix} 1 \\ 0 \end{pmatrix} = \begin{pmatrix} -1 \\ 0 \end{pmatrix} \notin V$. Gegenbeispiel gefunden, also **kein** Vektorraum.
>
> ```desmos-graph
> y = 2x
> y = 2x + 1
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 11.1 Ist V ein Vektorraum]]
>
> ![[Beispiel 11.2 Warum enthält jeder Vektorraum den Nullvektor]]
