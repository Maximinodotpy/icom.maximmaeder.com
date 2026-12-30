---
aliases:
  - Gauss-Verfahren
  - Gauss-Eliminationsverfahren
  - Gauss
---
> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>Gauss-Elimination</span> löst ein LGS, indem man die [[Koeffizienten Matrix|erweiterte Koeffizientenmatrix]] mit erlaubten Zeilenumformungen auf [[Zeilenstufenform]] bringt und dann von unten nach oben auflöst (Rückwärtseinsetzen).
>
> Erlaubte Umformungen (sie ändern die Lösung nicht, siehe [[Operationen an einer Matrix und ihre Wirkung]]):
> - zwei Zeilen vertauschen,
> - eine Zeile mit einer Zahl $\neq 0$ multiplizieren,
> - ein Vielfaches einer Zeile zu einer anderen addieren.
> ^definition

> [!tip] Vorgehen
> 1. LGS in [[Standardform eines linearen Gleichungssystems|Standardform]] bringen, erweiterte Koeffizientenmatrix aufschreiben.
> 2. **Spalte 1:** Eine Zeile mit Eintrag $\neq 0$ nach oben (Pivot). Darunter alles zu $0$ machen: $L_i \to L_i - \frac{a_{i1}}{a_{11}} L_1$.
> 3. **Nächste Spalte**, eine Zeile tiefer, gleich weiter, bis die Treppe steht.
> 4. **Ablesen:** Widerspruchszeile $(0 \; \dots \; 0 \mid c \neq 0)$ heisst keine Lösung. Sonst sind Spalten ohne Pivot [[Pivot- und freie Variablen|freie Variablen]] ($= t$ setzen).
> 5. **Rückwärtseinsetzen:** unterste Gleichung nach ihrer Pivotvariable auflösen, nach oben einsetzen.
> 6. **Probe** in den Originalgleichungen.
>
> Tipp: Brüche vermeiden, indem man vorher Zeilen passend multipliziert, z. B. $2L_3 - 3L_2$ statt $L_3 - \frac{3}{2}L_2$.

> [!example]+ Beispiel
> **Genau eine Lösung:**
> $$\left(\begin{array}{ccc|c} 1 & 1 & 1 & 6 \\ 0 & 2 & 5 & -4 \\ 2 & 5 & -1 & 27 \end{array}\right) \xrightarrow{L_3 - 2L_1} \left(\begin{array}{ccc|c} 1 & 1 & 1 & 6 \\ 0 & 2 & 5 & -4 \\ 0 & 3 & -3 & 15 \end{array}\right) \xrightarrow{2L_3 - 3L_2} \left(\begin{array}{ccc|c} 1 & 1 & 1 & 6 \\ 0 & 2 & 5 & -4 \\ 0 & 0 & -21 & 42 \end{array}\right)$$
> Rückwärts: $z = \frac{42}{-21} = -2$, dann $2y + 5 \cdot (-2) = -4 \Rightarrow y = 3$, dann $x + 3 - 2 = 6 \Rightarrow x = 5$.
>
> Probe in der 3. Gleichung: $2 \cdot 5 + 5 \cdot 3 - (-2) = 27$ $\checkmark$
>
> ```lag
> gauss
> 1 1 1 | 6
> 0 2 5 | -4
> 2 5 -1 | 27
> ```

> [!example]+ Beispiel
> **Unendlich viele Lösungen:**
> $$\left(\begin{array}{ccc|c} 1 & 1 & -1 & 1 \\ 2 & 3 & 1 & 4 \\ 3 & 4 & 0 & 5 \end{array}\right) \xrightarrow[L_3 - 3L_1]{L_2 - 2L_1} \left(\begin{array}{ccc|c} 1 & 1 & -1 & 1 \\ 0 & 1 & 3 & 2 \\ 0 & 1 & 3 & 2 \end{array}\right) \xrightarrow{L_3 - L_2} \left(\begin{array}{ccc|c} 1 & 1 & -1 & 1 \\ 0 & 1 & 3 & 2 \\ 0 & 0 & 0 & 0 \end{array}\right)$$
> Spalte 3 hat keinen Pivot, also $z = t$ frei. Dann $y = 2 - 3t$ und $x = 1 - y + z = -1 + 4t$:
> $$\mathbb{L} = \left\{ \begin{pmatrix} -1 \\ 2 \\ 0 \end{pmatrix} + t \begin{pmatrix} 4 \\ -3 \\ 1 \end{pmatrix} \;\middle|\; t \in \mathbb{R} \right\}$$
> Geometrisch ist das eine Gerade (siehe [[Parameterform]]).
>
> ```lag
> gauss
> 1 1 -1 | 1
> 2 3 1 | 4
> 3 4 0 | 5
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 1.3 Gauss-Elimination mit drei Unbekannten]]
>
> ![[Beispiel 1.5 Allgemeine Lösung bei einer einzigen Gleichung]]
