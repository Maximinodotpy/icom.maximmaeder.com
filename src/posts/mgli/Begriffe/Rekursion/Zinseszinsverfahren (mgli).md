> [!abstract] Definition
> Wird ein Kapital von $K_0$ Franken zu $p\%$ angelegt und wird am Ende jedes Jahres der Zins zum Kapital geschlagen, so wird vom <span style='color: var(--custom-word-green, green)'>Zinseszinsverfahren</span> gesprochen. Nach einem Jahr erhöht sich das Kapital somit auf den Wert.
>
> $$
> K_1 = K_0 + K_0 * \frac{p}{100} = K_0 * (1 + \frac{p}{100})
> $$
>
> Im zweiten Jahr wird mit Kapital $K_1$ weitergerechnet:
>
> $$
> K_2 = K_1 * (1 + \frac{p}{100})
> $$
>
> Das Kapital $K_n$ nach $n$ Jahren bei gegebenem Startkapital $K_0$ kann somit [[Rekursion rekursive Darstellung|rekursiv (dargestellt)]] beschrieben werden durch
>
> $$
> K_2n = K_{n - 1} * (1 + \frac{p}{100})
> $$
>
>[[explizite Darstellung|explizit]] sieht es dann so aus:
>$$
>K_n = K_0 * (1 + \frac{p}{100})^n
>$$
