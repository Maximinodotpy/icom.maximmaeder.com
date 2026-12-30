---
aliases:
  - linear abhängig
  - lineare Unabhängigkeit
  - linear unabhängig
---
> [!abstract] Definition
> Die Vektoren $\vec{a}_1, \dots, \vec{a}_N$ heissen <span style='color: var(--custom-word-green, green)'>linear abhängig</span>, wenn die Gleichung
> $$x_1\vec{a}_1 + x_2\vec{a}_2 + \dots + x_N\vec{a}_N = \vec{0}$$
> eine Lösung besitzt, bei der **nicht alle** $x_i = 0$ sind. Andernfalls (nur $x_1 = \dots = x_N = 0$) heissen sie <span style='color: var(--custom-word-green, green)'>linear unabhängig</span>.
>
> Die linke Seite ist eine [[Linearkombination_(Vektor)|Linearkombination]] mit den Koeffizienten $x_i$.
>
> Anschaulich: Linear abhängig heisst, mindestens ein Vektor lässt sich aus den anderen zusammensetzen, er ist «überflüssig».
> ^definition

> [!tip] Schnelltests
> - **Zwei Vektoren** sind genau dann abhängig, wenn einer ein Vielfaches des anderen ist.
> - Ist der **Nullvektor** dabei, sind sie immer abhängig ($1 \cdot \vec{0} = \vec{0}$).
> - **Zu viele Vektoren:** In $\mathbb{R}^N$ sind $N + 1$ oder mehr Vektoren immer abhängig.
> - **Genau $N$ Vektoren in $\mathbb{R}^N$:** unabhängig $\Leftrightarrow$ [[Determinante]] der Matrix mit den Vektoren als Spalten $\neq 0$.
>
> **Allgemein mit Gauss:**
> 1. Vektoren als **Spalten** in eine Matrix schreiben, rechte Seite $\vec{0}$.
> 2. Auf [[Zeilenstufenform]] bringen.
> 3. Gibt es eine freie Variable ([[Rang einer Matrix|Rang]] $<$ Anzahl Vektoren), sind sie **abhängig**. Sonst unabhängig.
> 4. Für die Linearkombination: freie Variable z. B. $= 1$ setzen und zurückrechnen.

> [!example]+ Beispiel
> **Schnelltests:**
> - $\begin{pmatrix} 2 \\ 4 \end{pmatrix}, \begin{pmatrix} 1 \\ 2 \end{pmatrix}$: abhängig, denn $\begin{pmatrix} 2 \\ 4 \end{pmatrix} = 2 \cdot \begin{pmatrix} 1 \\ 2 \end{pmatrix}$
> - $\begin{pmatrix} 1 \\ 0 \end{pmatrix}, \begin{pmatrix} 1 \\ 1 \end{pmatrix}$: unabhängig, keine Vielfachen
> - $\begin{pmatrix} 1 \\ 0 \end{pmatrix}, \begin{pmatrix} 0 \\ 1 \end{pmatrix}, \begin{pmatrix} 3 \\ 5 \end{pmatrix}$: abhängig, 3 Vektoren in $\mathbb{R}^2$

> [!example]+ Beispiel
> **Mit Gauss:** Sind $\vec{a} = \begin{pmatrix} 1 \\ 2 \\ 3 \end{pmatrix}$, $\vec{b} = \begin{pmatrix} 0 \\ 1 \\ 1 \end{pmatrix}$, $\vec{c} = \begin{pmatrix} 2 \\ 5 \\ 7 \end{pmatrix}$ linear abhängig?
> $$\left(\begin{array}{ccc|c} 1 & 0 & 2 & 0 \\ 2 & 1 & 5 & 0 \\ 3 & 1 & 7 & 0 \end{array}\right) \xrightarrow[L_3 - 3L_1]{L_2 - 2L_1} \left(\begin{array}{ccc|c} 1 & 0 & 2 & 0 \\ 0 & 1 & 1 & 0 \\ 0 & 1 & 1 & 0 \end{array}\right) \xrightarrow{L_3 - L_2} \left(\begin{array}{ccc|c} 1 & 0 & 2 & 0 \\ 0 & 1 & 1 & 0 \\ 0 & 0 & 0 & 0 \end{array}\right)$$
> Rang $2 < 3$, $x_3$ ist frei, also **abhängig**.
>
> $x_3 = -1$ gewählt: $x_2 = -x_3 = 1$, $x_1 = -2x_3 = 2$
> $$2\vec{a} + 1\vec{b} - 1\vec{c} = \vec{0} \qquad (\text{also } \vec{c} = 2\vec{a} + \vec{b})$$
>
> ```lag
> gauss
> 1 0 2 | 0
> 2 1 5 | 0
> 3 1 7 | 0
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 11.3 Lineare Abhängigkeit prüfen]]
>
> ![[Beispiel 11.4 Lineare Abhängigkeit mit dem Gauss-Verfahren prüfen]]
