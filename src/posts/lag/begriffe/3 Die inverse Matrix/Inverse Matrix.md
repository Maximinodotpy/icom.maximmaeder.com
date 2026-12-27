> [!abstract] Definition
> Die <span style='color: var(--custom-word-green, green)'>inverse [[Matrix]]</span> $A^{-1}$ zu einer [[Quadratmatrix]] $A$ ist die [[Matrix]], die mit $A$ multipliziert die [[Einheitsmatrix]] ergibt: $A^{-1} \cdot A = I$.
>
> Sie existiert genau dann, wenn $\det(A) \neq 0$ ist;
>
> dann heisst $A$ <span style='color: var(--custom-word-green, green)'>invertierbar</span> (regulär), sonst <span style='color: var(--custom-word-green, green)'>singulär</span>.
>

> [!example]+ Beispiel
> $$A = \begin{pmatrix} 2 & 1 \\ 1 & 1 \end{pmatrix} \qquad A^{-1} = \begin{pmatrix} 1 & -1 \\ -1 & 2 \end{pmatrix}$$
> Probe: $A \cdot A^{-1} = \begin{pmatrix} 1 & 0 \\ 0 & 1 \end{pmatrix} = I$

## Inverse eine 2x2-[[Matrix]]

> [!abstract] Satz
> Für $A = \begin{pmatrix} a & b \\ c & d \end{pmatrix}$ mit $\det(A) = ad - bc \neq 0$ gilt:
> $$A^{-1} = \frac{1}{ad - bc} \begin{pmatrix} d & -b \\ -c & a \end{pmatrix}$$
> ^inverse-2x2

> [!example]+ Beispiel
> $$A = \begin{pmatrix} 4 & 3 \\ 2 & 1 \end{pmatrix}, \quad \det(A) = 4 \cdot 1 - 3 \cdot 2 = -2$$
> $$A^{-1} = \frac{1}{-2} \begin{pmatrix} 1 & -3 \\ -2 & 4 \end{pmatrix} = \begin{pmatrix} -\frac{1}{2} & \frac{3}{2} \\ 1 & -2 \end{pmatrix}$$


## Inverse einer beliebigen [[Matrix]] ([[Gauss-Jordan Verfahren]])

![[Gauss-Jordan Verfahren]]