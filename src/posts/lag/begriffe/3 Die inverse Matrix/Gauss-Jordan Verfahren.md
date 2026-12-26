> [!abstract] Definition
> Das **Gauss-Jordan-Verfahren** ist ein Algorithmus, der eine Matrix durch elementare Zeilenoperationen (Hauptsächlich Subtraktion und Multiplikation) in die reduzierte Zeilenstufenform bringt. Zur Bestimmung der Inversen schreibt man $[A \mid I]$ und formt um, bis links die Einheitsmatrix steht: $[I \mid A^{-1}]$. Entsteht links eine Nullzeile, ist $A$ singulär und besitzt keine Inverse.
> ^gauss-jordan

> [!example]+ Gauss-Jordan an einem Zahlenbeispiel
> $$A = \begin{pmatrix} 2 & 1 \\ 1 & 3 \end{pmatrix}$$
>
> **1. Erweiterte Matrix aufstellen** $[A \mid I]$:
> $$\left(\begin{array}{cc|cc} 2 & 1 & 1 & 0 \\ 1 & 3 & 0 & 1 \end{array}\right)$$
>
> **2. Pivot wählen:** Spalte 1, Pivot ist die $2$ oben links (kein Tausch nötig).
>
> **3. Pivot auf 1 normieren:** Zeile 1 durch $2$ teilen:
> $$\left(\begin{array}{cc|cc} 1 & \frac{1}{2} & \frac{1}{2} & 0 \\ 1 & 3 & 0 & 1 \end{array}\right)$$
>
> **4. Spalte ausräumen:** Zeile 2 − Zeile 1:
> $$\left(\begin{array}{cc|cc} 1 & \frac{1}{2} & \frac{1}{2} & 0 \\ 0 & \frac{5}{2} & -\frac{1}{2} & 1 \end{array}\right)$$
>
> **5. Nächste Spalte:** Pivot ist jetzt die $\frac{5}{2}$ in Zeile 2, Spalte 2. Normieren (Zeile 2 $\cdot \frac{2}{5}$):
> $$\left(\begin{array}{cc|cc} 1 & \frac{1}{2} & \frac{1}{2} & 0 \\ 0 & 1 & -\frac{1}{5} & \frac{2}{5} \end{array}\right)$$
>
> **6. Spalte ausräumen, bis links $I$ steht:** Zeile 1 − $\frac{1}{2}$ · Zeile 2:
> $$\left(\begin{array}{cc|cc} 1 & 0 & \frac{3}{5} & -\frac{1}{5} \\ 0 & 1 & -\frac{1}{5} & \frac{2}{5} \end{array}\right)$$
>
> **7. Ablesen:**
> $$A^{-1} = \begin{pmatrix} \frac{3}{5} & -\frac{1}{5} \\ -\frac{1}{5} & \frac{2}{5} \end{pmatrix}$$

