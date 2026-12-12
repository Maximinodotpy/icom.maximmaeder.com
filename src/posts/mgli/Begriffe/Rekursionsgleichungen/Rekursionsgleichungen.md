---
aliases:
  - rekursionsgleichungen
  - Rekursionsgleichungen
---
> [!abstract] Definition
> Eine <span style='color: var(--custom-word-green, green)'>Rekursionsgleichung $k$-ter Ordnung</span> ist eine Gleichung
>
> $$
> f(n) = R(n, f(n-1), f(n-2), ..., f(n-k))
> $$
>
> die das n-te Glied $f(n)$ einer Folge mit Hilfe von einem oder mehreren der vorhergehenden Gliedern $f(n-1),...,f(n-k)$ ausdrückt.
>
> Bei Rekursionsgleichungen $k$-ter Ordnung setzen wir voraus, dass $R$ tatsächlich von $f(n-k)$ abhängt.

> [!example]+ Beispiele
> * $f(n) = f(n-1) + 2 * f(n-1)$ ist eine Rekursionsgleichung 2. Ordnung (weil es bis Maximal 2 zurückgeht).
> * $f(n) = f(n-1) + 2^n$ ist eine Rekursionsgleichung 1. Ordnung (weil es nur eines zurückgeht).
> * $f(n) = f(n-1)^2$ ist eine Rekursionsgleichung 1. Ordnung.
> * $f(n) = f(n-1)^2 + 0 * f(n-2)$ ist auch eine Rekursionsgleichung 1. Ordnung (Aufgrund der $0$ spielt das zweite [[Folgenglied]] keine Rolle).
> * $f(n) = f(n-2)$ ist eine Rekursionsgleichung 2. Ordnung.

