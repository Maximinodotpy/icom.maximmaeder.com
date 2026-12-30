---
aliases:
  - Standardform
  - lineare Gleichung
  - LGS
---
> [!abstract] Definition
> Ein lineares Gleichungssystem (LGS) befindet sich in <span style='color: var(--custom-word-green, green)'>Standardform</span>, wenn in jeder Gleichung alle Variablen auf der linken und alle Konstanten auf der rechten Seite stehen, also z.B. $c_1x + c_2y + c_3z + . . . = const$
>
> Eine Gleichung ist <span style='color: var(--custom-word-green, green)'>linear</span>, wenn sie sich in diese Form bringen lässt: Jede Variable kommt nur **hoch 1** vor und wird nur mit Zahlen multipliziert. Produkte von Variablen ($xy$), Potenzen ($x^2$), Wurzeln, $\frac{1}{x}$ usw. machen sie nicht linear.
>
> Die Menge aller Lösungen heisst <span style='color: var(--custom-word-green, green)'>allgemeine Lösung</span> $\mathbb{L}$.

^definition

> [!tip] Vorgehen
> 1. Klammern ausmultiplizieren, Brüche wegmultiplizieren.
> 2. Alle Variablen nach links, alle Zahlen nach rechts.
> 3. Variablen in jeder Gleichung in derselben Reihenfolge schreiben ($x, y, z$). Fehlt eine Variable, ist ihr Koeffizient $0$.
> 4. Jetzt kann man die [[Koeffizienten Matrix]] ablesen und mit der [[Gauss-Elimination]] lösen.

> [!example]+ Beispiel
> **In Standardform bringen:**
> $$\begin{aligned} 2x &= 5 - 3y + z \\ y - 4 &= x \end{aligned} \qquad\Rightarrow\qquad \begin{aligned} 2x + 3y - z &= 5 \\ -x + y \phantom{{}-z} &= 4 \end{aligned}$$
>
> **Linear oder nicht?**
> - $3x + y(2 + 2y) = 4 + 2y^2$: ausmultipliziert $3x + 2y + 2y^2 = 4 + 2y^2$, das $y^2$ fällt weg: $3x + 2y = 4$, also **linear**.
> - $xy + z = 1$: Produkt zweier Variablen, **nicht linear**.
> - $\sqrt{2}\,x - \frac{y}{3} = \pi$: Wurzeln und Brüche stehen nur bei den Zahlen, also **linear**.
>
> **Textaufgabe:** Zwei Zahlen haben die Summe $10$, die erste ist um $4$ grösser als die zweite.
> $$\begin{aligned} a + b &= 10 \\ a - b &= 4 \end{aligned} \qquad\Rightarrow\qquad a = 7, \; b = 3$$

^beispiel

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 1.1 Ein Rechteck]]
>
> ![[Beispiel 1.2 Alter von Paul und seiner Mutter]]
>
> ![[Beispiel 1.4 Linearität prüfen]]
