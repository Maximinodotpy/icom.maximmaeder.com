---
aliases:
  - Standardbasis
  - Dimension
---
> [!abstract] Definition
> Sei $V$ ein [[Vektorräume|Vektorraum]] und $E = \{\vec{v}_1, \dots, \vec{v}_n\}$ eine Teilmenge von $V$. $E$ heisst <span style='color: var(--custom-word-green, green)'>Basis</span> von $V$, falls
> - $E$ ein [[Erzeugendensystem]] von $V$ ist, **und**
> - $\vec{v}_1, \dots, \vec{v}_n$ [[Lineare Abhängigkeit|linear unabhängig]] sind.
>
> Eine Basis ist also ein Erzeugendensystem ohne überflüssige Vektoren. Jeder Vektor lässt sich dann **eindeutig** als [[Linearkombination_(Vektor)|Linearkombination]] der [[Basis_(Vektor)|Basisvektoren]] schreiben.
>
> Alle Basen von $V$ haben gleich viele Vektoren, diese Anzahl ist die <span style='color: var(--custom-word-green, green)'>Dimension</span> von $V$.
> ^definition

> [!tip] Prüfen in $\mathbb{R}^N$
> - Eine Basis von $\mathbb{R}^N$ hat **genau $N$** Vektoren.
> - $N$ Vektoren in $\mathbb{R}^N$ sind eine Basis $\Leftrightarrow$ sie sind unabhängig $\Leftrightarrow$ sie erzeugen $\mathbb{R}^N$ $\Leftrightarrow$ $\det \neq 0$.
> - Die <span style='color: var(--custom-word-green, green)'>Standardbasis</span> ist $\vec{e}_1 = \begin{pmatrix} 1 \\ 0 \\ \vdots \end{pmatrix}, \vec{e}_2 = \begin{pmatrix} 0 \\ 1 \\ \vdots \end{pmatrix}, \dots$ (die Spalten der [[Einheitsmatrix]]).
>
> | Anzahl Vektoren in $\mathbb{R}^N$ | Erzeugendensystem? | Unabhängig? | Basis? |
> | --- | --- | --- | --- |
> | $< N$ | nie | möglich | nie |
> | $= N$ | wenn $\det \neq 0$ | wenn $\det \neq 0$ | wenn $\det \neq 0$ |
> | $> N$ | möglich | nie | nie |

> [!example]+ Beispiel
> | Menge | Erzeugendensystem von $\mathbb{R}^2$? | unabhängig? | Basis? |
> | --- | --- | --- | --- |
> | $\left\{\begin{pmatrix} 1 \\ 0 \end{pmatrix}, \begin{pmatrix} 1 \\ 1 \end{pmatrix}\right\}$ | ja | ja | **ja** |
> | $\left\{\begin{pmatrix} 1 \\ 2 \end{pmatrix}, \begin{pmatrix} 2 \\ 4 \end{pmatrix}\right\}$ | nein | nein | nein |
> | $\left\{\begin{pmatrix} 1 \\ 0 \end{pmatrix}, \begin{pmatrix} 0 \\ 1 \end{pmatrix}, \begin{pmatrix} 1 \\ 1 \end{pmatrix}\right\}$ | ja | nein | nein |
> | $\left\{\begin{pmatrix} 3 \\ 1 \end{pmatrix}\right\}$ | nein | ja | nein |
>
> Mit der Determinante für die erste Menge: $\det\begin{pmatrix} 1 & 1 \\ 0 & 1 \end{pmatrix} = 1 \neq 0$, also Basis.

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 11.5 Erzeugendensystem und Basis prüfen]]
