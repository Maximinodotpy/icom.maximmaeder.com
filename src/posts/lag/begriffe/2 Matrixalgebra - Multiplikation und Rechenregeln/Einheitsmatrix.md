---
aliases:
  - Identität
---
> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>Einheitsmatrix</span> $I_n$ ist die $n \times n$-[[Matrix]] mit Einsen auf der [[Hauptdiagonale|Hauptdiagonalen]] und Nullen überall sonst, also $(I_n)_{ij} = 1$ für $i = j$ und $0$ für $i \neq j$.
>
> Sie ist das neutrale Element der [[Matrizenmultiplikation]]: $A \cdot I = I \cdot A = A$.
> ^einheitsmatrix

> [!tip] Wo sie vorkommt
> - Wie die Zahl $1$: Multiplizieren mit $I$ ändert nichts.
> - Definition der [[Inverse Matrix|Inversen]]: $A \cdot A^{-1} = I$.
> - Ihre Spalten sind die Standard-Basisvektoren $\vec{e}_1, \vec{e}_2, \dots$ (siehe [[Basis eines Vektorraums|Standardbasis]]).
> - Als Abbildung lässt sie jeden Vektor, wo er ist ($I\vec{v} = \vec{v}$).

> [!example]+ Beispiel
> $$I_2 = \begin{pmatrix} 1 & 0 \\ 0 & 1 \end{pmatrix} \qquad I_3 = \begin{pmatrix} 1 & 0 & 0 \\ 0 & 1 & 0 \\ 0 & 0 & 1 \end{pmatrix}$$
>
> $$\begin{pmatrix} 3 & 1 \\ 2 & 5 \end{pmatrix} \cdot \begin{pmatrix} 1 & 0 \\ 0 & 1 \end{pmatrix} = \begin{pmatrix} 3 \cdot 1 + 1 \cdot 0 & 3 \cdot 0 + 1 \cdot 1 \\ 2 \cdot 1 + 5 \cdot 0 & 2 \cdot 0 + 5 \cdot 1 \end{pmatrix} = \begin{pmatrix} 3 & 1 \\ 2 & 5 \end{pmatrix}$$
>
> ```lag
> falk
> A = 3 1; 2 5
> B = 1 0; 0 1
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 2.4 Dreiecksmatrizen, Einheitsmatrix, Nullmatrix]]
