---
aliases:
  - rekursive Darstellung k-ter
---
> [!abstract] Definition
> Bei der <span style='color: var(--custom-word-green, green)'>rekursiven Darstellung</span> einer Folge $f: \mathbb{N} \rightarrow \mathbb{R}$ werden
> 1. das erste [[Folgenglied]] $f(1)$ angegeben und
> 2. für $n \ge 2$ eine Vorschrift, wie aus dem $n - 1$-ten [[Folgenglied]] für $f(n-1)$ das $n$-te [[Folgenglied]] $f(n)$ berechnet wird.

> [!example]+ Beispiel
> Wir betrachten die Folge f(n), definiert durch:
> $f(1) = 2$
> $f(n) = f(n-1) + 2$ für $n \ge 2$
>
> Hier ist $f(2) = f(1) + 2 = 4$
> $f(3) = f(2) + 2 = 6$
> $f(4) = f(3) + 2 = 8$
>
> Es ergibt sich also die Folge der geraden Zahlen
>
> ![[Rekursion 2026-11-18 09.38.24.excalidraw]]

> [!abstract] Definition
> Bei der rekursiven Darstellung k-ter Ordnung einer Folge $f: \mathbb{N \rightarrow \mathbb{R}}$ werden
> 1. die ersten k [[Folgenglied|Folgenglieder]] $f(1)$, $f(2)$...$f(k)$ angegeben und
> 2. für $n \ge k + 1$ eine Vorschrift, wie aus den Folgengliedern $f(n-1)$, $f(n-2)$,...,$f(n-k)$ das $n$-te [[Folgenglied]] $f(n)$ berechnet wird.