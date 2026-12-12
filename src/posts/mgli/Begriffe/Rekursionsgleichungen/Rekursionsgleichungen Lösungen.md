---
aliases:
  - Lösung einer Rekursionsgleichung
---
> [!abstract] Definition
> Eine Folge $f(n)$ in [[explizite Darstellung|expliziter Darstellung]] die für <span style='color: var(--custom-word-red, red)'>alle $n \in \mathbb{N}$</span>
> $$
> f(n) = R(n, f(n-1), f(n-2), ..., f(n-k))
> $$
> erfüllt, heisst <span style='color: var(--custom-word-green, green)'>Lösung der Rekursionsgleichung</span>.

> [!example]+ Beispiele
> * $f(n) = 2 \cdot n$ ist eine Lösung von $f(n) = f(n - 1) + 2$.
  Es gilt $\underbrace{2 \cdot n}_{f(n)} = \underbrace{2 \cdot (n - 1)}_{f(n - 1)} + 2$ für alle $n \in \mathbb{N}$.
> * $f(n) = 2 \cdot n + 10$ ist auch eine Lösung von $f(n) = f(n - 1) + 2$.
  Es gilt $\underbrace{2 \cdot n + 10}_{f(n)} = \underbrace{2 \cdot (n - 1) + 10}_{f(n - 1)} + 2$ für alle $n \in \mathbb{N}$.
> * $f(n) = n$ ist <u>keine</u> Lösung von $f(n) = f(n - 1) + 2$.


