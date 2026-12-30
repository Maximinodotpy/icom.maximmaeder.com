---
aliases:
  - Äquivalenzsatz
---
> [!abstract] Satz
> Für $A \in \mathbb{R}^{n \times n}$ sind folgende Aussagen <span style='color: var(--custom-word-green, green)'>äquivalent</span> (gleichbedeutend: gilt eine, gelten alle):
>
> 1. $A^{-1}$ existiert ([[Inverse Matrix|invertierbar]]).
> 2. Das LGS $A\vec{x} = \vec{b}$ hat für jedes $\vec{b}$ **genau eine** Lösung.
> 3. $\text{rang}(A) = n$ ([[Rang einer Matrix|voller Rang]]).
> 4. $\det(A) \neq 0$ ([[Determinante]], Kapitel 4).
> 5. Die Spalten von $A$ sind [[Lineare Abhängigkeit|linear unabhängig]] (Kapitel 11).
> ^satz

> [!tip] Warum das zusammenhängt
> - (1) $\Rightarrow$ (2): Mit $\vec{x} = A^{-1}\vec{b}$ gibt es eine Lösung, und jede Lösung muss so aussehen (von links mit $A^{-1}$ multiplizieren).
> - (2) $\Rightarrow$ (3): Genau eine Lösung heisst nach dem [[Rang einer Matrix|Rang-Kriterium]] Rang $= n$.
> - (3) $\Rightarrow$ (1): Mit vollem Rang landet das [[Gauss-Jordan Verfahren]] bei $(I \mid A^{-1})$.
>
> Praktisch: Man prüft die Bedingung, die am einfachsten zu rechnen ist (bei $2 \times 2$ und $3 \times 3$ meist die Determinante) und weiss dann alles andere auch.
>
> Umgekehrt: Ist **eine** Bedingung verletzt, sind alle verletzt. Dann hat $A\vec{x} = \vec{b}$ je nach $\vec{b}$ **keine oder unendlich viele** Lösungen, nie genau eine.

> [!example]+ Beispiel
> $A = \begin{pmatrix} 1 & 2 \\ 2 & 4 \end{pmatrix}$: $\det A = 4 - 4 = 0$, also gilt **keine** der Aussagen:
> - $\text{rang}(A) = 1 < 2$ (zweite Zeile ist das Doppelte der ersten)
> - keine Inverse
> - $\vec{b} = \begin{pmatrix} 3 \\ 6 \end{pmatrix}$: unendlich viele Lösungen. $\vec{b} = \begin{pmatrix} 3 \\ 5 \end{pmatrix}$: keine Lösung.
>
> $B = \begin{pmatrix} 2 & 1 \\ 1 & 1 \end{pmatrix}$: $\det B = 1 \neq 0$, also gelten **alle**: Rang $2$, $B^{-1} = \begin{pmatrix} 1 & -1 \\ -1 & 2 \end{pmatrix}$, jedes LGS hat genau eine Lösung.
>
> ```lag
> gauss
> 1 2 | 3
> 2 4 | 5
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 3.4 Begründung der Äquivalenzen]]
>
> ![[Beispiel 3.5 Eine nicht invertierbare Matrix]]
