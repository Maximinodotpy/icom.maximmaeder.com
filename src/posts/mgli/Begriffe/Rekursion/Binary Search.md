1. Wenn $A$ nur aus einem Element besteht: Überprüfe ob $x$ das Element von $A$ ist.
2. Ansonsten überprüfe, ob $x$ das mittlere Element von $A$ ist.
3. Wenn $x$ kleiner als das mittlere element: Suche ([[Rekursion|rekursiv]]) in der linken Hälft ansonsten in der rechten.

> [!quote] Zeitkomplexität
> Im worst case (zb. zu suchendes Element ist ganz am Schluss)
> Anzahl Schritte $T(n) = T(\frac{n}{2}) + 1$ mit $T(1) = 1$ ($n$ ist die länge des Arrays)