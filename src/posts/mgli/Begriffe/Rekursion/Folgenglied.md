---
aliases:
  - Folgenglied
  - Folgenglieder
---


> [!abstract] Definition
> Eine **Zahlenfolge** $(a_n)$ (bzw. $(a_n)_{n \in \mathbb{N}}$) ordnet jedem Index $n$ (ab einem Startindex $n_0$, meist $n_0 = 0$ oder $n_0 = 1$) eindeutig ein **Folgenglied** $a_n$ zu. Je nachdem, wie der Wert eines Folgenglieds bestimmt wird, unterscheidet man zwischen einer **expliziten** und einer **rekursiven** Darstellung.
>
> ## 1. [[explizite Darstellung|Explizite Darstellung]]
>
> Bei einer **expliziten Darstellung** wird jedes Folgenglied $a_n$ **direkt** in Abhängigkeit von seinem Index $n$ angegeben. Um ein bestimmtes Folgenglied zu berechnen, werden keine vorherigen Folgenglieder benötigt.
>
> **Formale Definition:** Ein Folgenglied $a_n$ ist explizit definiert, wenn es eine Vorschrift der Form
>   $$a_n = f(n) \quad \text{für alle } n \ge n_0$$
>   gibt, bei der $f(n)$ ein direkter Term in $n$ ist.
>
>   **Eigenschaft:** Jedes beliebige Folgenglied (z. B. $a_{100}$) lässt sich unabhängig von den übrigen Gliedern sofort berechnen.
>
>   **Beispiel:** Für $a_n = 3n + 1$ ($n \ge 1$) ergeben sich direkt:
>   $$a_1 = 4, \quad a_2 = 7, \quad a_3 = 10$$
>
>   ## 2. [[Rekursion rekursive Darstellung|Rekursive Darstellung]]
>
>   Bei einer **rekursiven Darstellung** wird ein Folgenglied $a_n$ **mithilfe eines oder mehrerer vorhergehender Folgenglieder** (z. B. $a_{n-1}$, $a_{n-2}$) bestimmt. Damit die Folge eindeutig festgelegt ist, werden zwingend ein oder mehrere **Startwerte** benötigt.
>
>   **Formale Definition:** Ein Folgenglied $a_n$ ist rekursiv definiert durch:
>   1. **Rekursionsanfang (Startwert):** Festlegung des/der ersten Folgenglieder(s), z. B. $a_0$ oder $a_1$.
>   2. **Rekursionsvorschrift:** Eine Formel, die $a_n$ aus vorangehenden Folgengliedern (und ggf. $n$) berechnet, z. B.:
>    $$a_n = g(a_{n-1}, a_{n-2}, \dots, n) \quad \text{für } n > n_0$$
>    
>    **Eigenschaft:** Um ein Folgenglied $a_n$ zu erhalten, muss die Berechnung schrittweise ab dem Startwert durchgeführt werden.
>    **Beispiel:** Mit dem Startwert $a_1 = 4$ und der Rekursionsvorschrift $a_n = a_{n-1} + 3$ (für $n \ge 2$) folgen schrittweise:
>    $$a_2 = a_1 + 3 = 7, \quad a_3 = a_2 + 3 = 10$$
>
>    ## Gegenüberstellung
>
>    | Merkmal | Explizite Darstellung | Rekursive Darstellung
>    | ----- | ----- | ----- |
>    | **Berechnung von** $a_n$ | Direkt über den Index $n$ | Über vorherige Folgenglieder ($a_{n-1}, \dots$) |
>    | **Startwert(e) erforderlich?** | Nein | Ja (Rekursionsanfang) |
>    | **Direkter Zugriff auf** $a_n$ | Ja (sofort berechenbar) | Nein (schrittweises Vorgehen nötig) |

