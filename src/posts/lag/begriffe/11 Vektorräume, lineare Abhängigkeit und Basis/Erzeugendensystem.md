---
aliases:
  - Erzeugendensysteme
  - erzeugt
---
> [!abstract] Definition
> Sei $V$ ein [[Vektorräume|Vektorraum]] und $E = \{\vec{v}_1, \dots, \vec{v}_n\}$ eine Teilmenge von $V$. $E$ heisst <span style='color: var(--custom-word-green, green)'>Erzeugendensystem</span> von $V$, wenn sich **jeder** Vektor in $V$ als [[Linearkombination_(Vektor)|Linearkombination]] von $\vec{v}_1, \dots, \vec{v}_n$ schreiben lässt.
>
> Anders gesagt: Die [[Lineare Hülle_(Vektor)|lineare Hülle]] von $E$ ist ganz $V$.
> ^definition

> [!tip] Prüfen in $\mathbb{R}^N$
> - Es braucht **mindestens $N$** Vektoren. Weniger reichen nie.
> - $E$ erzeugt $\mathbb{R}^N$ genau dann, wenn die Matrix mit den Vektoren als Spalten **[[Rang einer Matrix|Rang]] $N$** hat (in jeder Zeile ein Pivot).
> - Zu viele Vektoren stören nicht: Ein Erzeugendensystem darf [[Lineare Abhängigkeit|abhängige]] Vektoren enthalten.
> - In $\mathbb{R}^2$ reicht: Gibt es **zwei nicht parallele** Vektoren in $E$, erzeugt $E$ den $\mathbb{R}^2$.

> [!example]+ Beispiel
> **$\left\{\begin{pmatrix} 1 \\ 0 \end{pmatrix}, \begin{pmatrix} 1 \\ 1 \end{pmatrix}\right\}$ erzeugt $\mathbb{R}^2$:** Für einen beliebigen Vektor gilt
> $$\begin{pmatrix} x \\ y \end{pmatrix} = (x - y)\begin{pmatrix} 1 \\ 0 \end{pmatrix} + y\begin{pmatrix} 1 \\ 1 \end{pmatrix}$$
> z. B. $\begin{pmatrix} 5 \\ 3 \end{pmatrix} = 2\begin{pmatrix} 1 \\ 0 \end{pmatrix} + 3\begin{pmatrix} 1 \\ 1 \end{pmatrix}$.
>
> **$\left\{\begin{pmatrix} 1 \\ 2 \end{pmatrix}, \begin{pmatrix} 2 \\ 4 \end{pmatrix}\right\}$ erzeugt $\mathbb{R}^2$ nicht:** Beide liegen auf der Geraden $y = 2x$, man erreicht z. B. $\begin{pmatrix} 1 \\ 0 \end{pmatrix}$ nie.
>
> **$\left\{\begin{pmatrix} 1 \\ 0 \end{pmatrix}, \begin{pmatrix} 0 \\ 1 \end{pmatrix}, \begin{pmatrix} 1 \\ 1 \end{pmatrix}\right\}$ erzeugt $\mathbb{R}^2$**, ist aber keine [[Basis eines Vektorraums|Basis]], weil der dritte Vektor überflüssig ist.

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 11.5 Erzeugendensystem und Basis prüfen]]
