---
aliases:
  - lineare Abbildungen
  - linear
  - Abbildung
  - Homogenität
  - Additivität
---
> [!abstract] Definition
> Eine <span style='color: var(--custom-word-green, green)'>Abbildung</span> $\mathcal{L}$ ordnet jedem Element der Definitionsmenge $D$ genau ein Element der Zielmenge $Z$ zu:
> $$\mathcal{L}: D \to Z, \quad x \mapsto y$$
> $x$ heisst Argument (Urbild, «Input»), $y$ Funktionswert (Bild, «Output»). Für $f: \mathbb{R} \to \mathbb{R}$ sagt man Funktion.
> ^definition-abbildung

> [!abstract] Definition
> Eine Abbildung $\mathcal{L}$ heisst <span style='color: var(--custom-word-green, green)'>linear</span>, falls für alle $\lambda \in \mathbb{R}$ und $\vec{v}, \vec{w} \in V$ gilt:
> $$\mathcal{L}(\lambda \cdot \vec{v}) = \lambda \cdot \mathcal{L}(\vec{v}) \quad \text{(Homogenität)}$$
> $$\mathcal{L}(\vec{v} + \vec{w}) = \mathcal{L}(\vec{v}) + \mathcal{L}(\vec{w}) \quad \text{(Additivität)}$$
>
> In Worten: Es spielt keine Rolle, ob man zuerst streckt bzw. addiert und dann abbildet, oder umgekehrt.
> ^definition

> [!tip] Strategie
> - **Schnelltest:** Ist $\mathcal{L}(\vec{0}) \neq \vec{0}$, ist $\mathcal{L}$ sofort **nicht linear**.
> - **Faustregel:** Linear ist $\mathcal{L}$, wenn jede Komponente nur aus Termen «Zahl $\cdot$ Variable» besteht. Konstanten ($+1$), Produkte ($xy$), Potenzen ($x^2$), Beträge ($|x|$), $\sin x$ usw. machen sie nicht linear.
> - **Nicht linear zeigen:** ein konkretes Gegenbeispiel mit Zahlen angeben (z. B. $\lambda = -1$ oder $\lambda = 2$).
> - **Linear zeigen:** Homogenität und Additivität **allgemein** nachrechnen, mit $(x, y)$ und $(a, b)$ statt Zahlen.

> [!example]+ Beispiel
> **Linear:** $\mathcal{L}\begin{pmatrix} x \\ y \end{pmatrix} = \begin{pmatrix} 2x + y \\ x - 3y \end{pmatrix}$
>
> Homogenität:
> $$\mathcal{L}\begin{pmatrix} \lambda x \\ \lambda y \end{pmatrix} = \begin{pmatrix} 2\lambda x + \lambda y \\ \lambda x - 3\lambda y \end{pmatrix} = \lambda\begin{pmatrix} 2x + y \\ x - 3y \end{pmatrix} = \lambda\,\mathcal{L}\begin{pmatrix} x \\ y \end{pmatrix} \;\checkmark$$
> Additivität:
> $$\mathcal{L}\begin{pmatrix} x + a \\ y + b \end{pmatrix} = \begin{pmatrix} 2(x + a) + (y + b) \\ (x + a) - 3(y + b) \end{pmatrix} = \begin{pmatrix} 2x + y \\ x - 3y \end{pmatrix} + \begin{pmatrix} 2a + b \\ a - 3b \end{pmatrix} = \mathcal{L}\begin{pmatrix} x \\ y \end{pmatrix} + \mathcal{L}\begin{pmatrix} a \\ b \end{pmatrix} \;\checkmark$$
>
> **Nicht linear (Konstante):** $\mathcal{L}\begin{pmatrix} x \\ y \end{pmatrix} = \begin{pmatrix} x + 1 \\ y \end{pmatrix}$, denn $\mathcal{L}(\vec{0}) = \begin{pmatrix} 1 \\ 0 \end{pmatrix} \neq \vec{0}$.
>
> **Nicht linear (Produkt):** $\mathcal{L}\begin{pmatrix} x \\ y \end{pmatrix} = x \cdot y$. Gegenbeispiel mit $\lambda = 2$:
> $$\mathcal{L}\begin{pmatrix} 2 \\ 2 \end{pmatrix} = 4, \quad \text{aber} \quad 2 \cdot \mathcal{L}\begin{pmatrix} 1 \\ 1 \end{pmatrix} = 2 \quad\Rightarrow\quad \text{Homogenität verletzt}$$
>
> **Nicht linear (Betrag):** $\mathcal{L}(x) = |x|$ mit $\lambda = -1$: $\mathcal{L}(-1) = 1$, aber $-1 \cdot \mathcal{L}(1) = -1$.

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 12.1 Linearität nachweisen]]
>
> ![[Beispiel 12.2 Nicht-Linearität nachweisen]]
>
> ![[Beispiel 12.3 Konstante Terme zerstören Linearität]]
>
> ![[Beispiel 12.4 Skalarprodukt-Abbildungen sind linear]]
