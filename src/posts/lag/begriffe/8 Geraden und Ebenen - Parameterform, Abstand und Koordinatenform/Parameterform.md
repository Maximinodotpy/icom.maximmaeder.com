---
aliases:
  - Parametergleichung
  - Aufpunkt
  - Richtungsvektor
---
> [!abstract] Definition
> In der <span style='color: var(--custom-word-green, green)'>Parameterform</span> beschreibt man eine Gerade oder Ebene durch einen Startpunkt und Richtungen, in die man beliebig weit laufen darf.
>
> **Gerade** (in $\mathbb{R}^2$ oder $\mathbb{R}^3$):
> $$g: \vec{x} = \vec{A} + \lambda\,\vec{v}, \quad \lambda \in \mathbb{R}$$
>
> **Ebene** (in $\mathbb{R}^3$):
> $$E: \vec{x} = \vec{A} + \mu\,\vec{v} + \nu\,\vec{w}, \quad \mu, \nu \in \mathbb{R}$$
>
> - $\vec{A}$ ist der <span style='color: var(--custom-word-green, green)'>Aufpunkt</span>, ein beliebiger [[Ortsvektor]] eines Punktes auf der Geraden/Ebene.
> - $\vec{v}, \vec{w}$ sind <span style='color: var(--custom-word-green, green)'>Richtungsvektoren</span>. Bei einer Ebene dürfen sie nicht parallel sein (sonst ist es nur eine Gerade).
> - Jeder Wert des Parameters ($\lambda$ bzw. $\mu, \nu$) liefert genau einen Punkt.
>
> Weder Aufpunkt noch Richtungsvektor sind eindeutig: Jeder andere Punkt der Geraden und jedes Vielfache von $\vec{v}$ (ausser $\vec{0}$) beschreiben dieselbe Gerade.
> ^definition

> [!tip] Rezepte
> - **Gerade durch zwei Punkte** $A, B$: Aufpunkt $\vec{A}$, Richtungsvektor $\vec{v} = \vec{B} - \vec{A}$ ([[Verbindungsvektor]]).
> - **Von $y = mx + q$ zur Parameterform**: Aufpunkt $(0, q)$, Richtungsvektor $\begin{pmatrix} 1 \\ m \end{pmatrix}$ (eine Einheit nach rechts, $m$ nach oben). Bei Brüchen $m = \frac{a}{b}$ besser $\begin{pmatrix} b \\ a \end{pmatrix}$.
> - **Waagrechte Gerade** $y = c$: Richtung $\begin{pmatrix} 1 \\ 0 \end{pmatrix}$. **Senkrechte Gerade** $x = c$: Richtung $\begin{pmatrix} 0 \\ 1 \end{pmatrix}$ (hat keine Form $y = mx + q$!).
> - **Punktprobe**: Liegt $P$ auf $g$? $\vec{P} = \vec{A} + \lambda\vec{v}$ zeilenweise nach $\lambda$ auflösen. Gibt jede Zeile dasselbe $\lambda$, liegt $P$ auf $g$.

> [!example]+ Beispiel
> **Von der Geradengleichung zur Parameterform:** $g: y = 2x - 1$
> $$g: \begin{pmatrix} x \\ y \end{pmatrix} = \begin{pmatrix} 0 \\ -1 \end{pmatrix} + \lambda \begin{pmatrix} 1 \\ 2 \end{pmatrix}$$
>
> **Gerade durch zwei Punkte:** $A = (1, 2, 0)$, $B = (3, 1, 4)$
> $$\vec{v} = \vec{B} - \vec{A} = \begin{pmatrix} 2 \\ -1 \\ 4 \end{pmatrix} \quad\Rightarrow\quad g: \vec{x} = \begin{pmatrix} 1 \\ 2 \\ 0 \end{pmatrix} + \lambda \begin{pmatrix} 2 \\ -1 \\ 4 \end{pmatrix}$$
>
> **Punktprobe:** Liegt $P = (5, 0, 8)$ auf $g$?
> $$\begin{aligned} 1 + 2\lambda &= 5 &\Rightarrow \lambda &= 2 \\ 2 - \lambda &= 0 &\Rightarrow \lambda &= 2 \\ 4\lambda &= 8 &\Rightarrow \lambda &= 2 \end{aligned}$$
> Überall $\lambda = 2$, also liegt $P$ auf $g$.
>
> ```lag
> 3d
> A = (1, 2, 0)
> B = (3, 1, 4)
> g = gerade A B
> P = (5, 0, 8)
> ```

> [!example]+ Beispiel
> **Ebene** durch $A = (1, 0, 2)$ mit den Richtungsvektoren $\vec{v} = (1, 1, 0)$ und $\vec{w} = (0, 2, 1)$:
> $$E: \vec{x} = \begin{pmatrix} 1 \\ 0 \\ 2 \end{pmatrix} + \mu \begin{pmatrix} 1 \\ 1 \\ 0 \end{pmatrix} + \nu \begin{pmatrix} 0 \\ 2 \\ 1 \end{pmatrix}$$
> Mit $\mu = 1, \nu = 1$ erhält man z. B. den Punkt $(2, 3, 3)$ der Ebene.
>
> ```lag
> 3d
> E: (1,0,2) + s(1,1,0) + t(0,2,1)
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 8.1 Spezielle Geraden in Parameterform]]
