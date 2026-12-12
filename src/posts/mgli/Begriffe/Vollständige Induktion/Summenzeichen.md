---
aliases:
  - Summenzeichen
  - Summen
  - Summenschreibweise
  - Summe
---

> [!abstract] Definition des Summenzeichens
>Es sei $I$ eine endliche [[4-mengen|Menge]] und für $i \in I$.
>Dann kürzen wir die Summe all dieser Zahlen mit $\sum_{i \in I}a_i$ ab.
>
>Falls $I$ aus einer ununterbrochenen Folge von ganzen Zahlen besteht (dies ist meist der Fall), also $I = \{s, s + 1, ..., t\}$, dann schreiben wir auch $\sum_{i=s}^{t}a_i$ anstelle von $\sum_{i \in I}a_i$.
>
>Per Definition gilt $\sum_{i \in \emptyset}a_i = 0$
>
>Wir können auch Doppelsummen schreiben
>$$\sum_{i=1}^{n} \sum_{j=1}^{m}a_{ij}$$
>so hiesse das (für $n = 2$ und $m = 3$)
>$$(a_{11} + a_{12} + a_{13}) + (a_{21} + a_{22} + a_{23})$$
>
>Diese Konstrukte kann man sich wie Schlaufen beim programmieren vorstellen.

^definition

> [!example]+ Beispiele
> $$1 + 2 + 3 + 4 + 5 + 6 = \sum_{i=1}^{6}i$$
>
> $$\sum_{i=1}^{3}i^2 = 1 + 4 + 9$$
>
> $$\sum_{k=5}^{8}2k = 10 + 12 + 14 + 16$$
>
> $$\sum_{k=-1}^{1}{(-k)} = 1 + 0 + (-1)$$
>
> $$\sum_{i=1}^{2} \sum_{j=1}^{3}(i * j) \\ = ((1*1) + (1*2) + (1*3)) + ((2*1) + (2*2) + (2*3)) = 18 $$
>
> ![[Summenzeichen_beispiel||100%]]

^beispiel
## Rechenregeln

| Regelname | Schreibweise                                                              | Beispiel                                            |
| --------- | ------------------------------------------------------------------------- | --------------------------------------------------- |
|           | $$\sum_{i\in I}(b * a_i) = b * \sum_{i\in I}(a_i)$$                       | $$\sum_{i\in 1}^{4}(2 * i) = 2 * \sum_{i\in 1}(i)$$ |
|           | $$\sum_{i \in I}(a_i + b_i) = \sum_{i \in I}(a_i) + \sum_{i \in I}(b_i)$$ |                                                     |
|           | Für  $J \subseteq I$ ist                                                  |                                                     |
|           | Für eine Konstante $c$ gilt $\$                                           |                                                     |

> [!example]+ Beispiel
> Content

