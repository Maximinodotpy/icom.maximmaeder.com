---
aliases:
  - Vektoren
  - Vektor
  - Vektors
---
> [!abstract] Definition
> Ein **mathematischer Vektor** ist ein Element eines **Vektorraums** (in der Schulmathematik meist ein geordnetes Tupel von Zahlen wie $\vec{v} = (v_1, v_2, \dots, v_n)$, das geometrisch als gerichtete Verschiebung mit [[Betrag eines Vektors|Länge]] und Richtung gedeutet werden kann).
>
>
>
>Die [[Betrag eines Vektors|Länge]] eines Vektors versteht man als seinen [[Betrag eines Vektors|Betrag]], also $|\vec{a}|$

^definition
## Addition

> [!abstract] Satz (Vektoraddition)
> Zwei [[Vektoren]] $\vec{a} = (a_1, a_2, \dots, a_n)$ und $\vec{b} = (b_1, b_2, \dots, b_n)$ werden **komponentenweise** addiert:
> $$\vec{a} + \vec{b} = (a_1 + b_1,\ a_2 + b_2,\ \dots,\ a_n + b_n)$$
> Geometrisch entspricht das dem Aneinanderhängen der Pfeile (Dreiecksregel) bzw. der Diagonale des von $\vec{a}$ und $\vec{b}$ aufgespannten Parallelogramms (Parallelogrammregel).

^vektoraddition

> [!example]+ Beispiel
> $$\begin{pmatrix} 2 \\ 3 \end{pmatrix} + \begin{pmatrix} 4 \\ -1 \end{pmatrix} = \begin{pmatrix} 2 + 4 \\ 3 + (-1) \end{pmatrix} = \begin{pmatrix} 6 \\ 2 \end{pmatrix}$$

Eigenschaften der Addition:

- **Kommutativ:** $\vec{a} + \vec{b} = \vec{b} + \vec{a}$
- **Assoziativ:** $(\vec{a} + \vec{b}) + \vec{c} = \vec{a} + (\vec{b} + \vec{c})$
- **Neutrales Element:** $\vec{a} + \vec{0} = \vec{a}$ mit dem [[Nullvektor_(Vektor)|Nullvektor]] $\vec{0} = (0, \dots, 0)$
- **Inverses Element:** $\vec{a} + (-\vec{a}) = \vec{0}$

## Multiplikation

Die Multiplikation eines Vektors sorgt dafür, dass er verlängert ([[Strecken_(Vektor)|gestreckt]]) oder gekürzt ([[Stauchen_(Vektor)|gestaucht]]) wird.

Dazu muss man alle Komponenten jeweils multiplizieren.