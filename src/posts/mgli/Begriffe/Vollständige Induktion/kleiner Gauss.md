---
aliases:
  - Gaußsche Summenformel
  - Gausssche Summenformel
  - kleiner Gauss
  - kleiner Gauß
---
**Satz**: für alle $n \in \mathbb{N}$ gilt

$$\sum_{i=1}^{n}i = \frac{n*(n+1)}{2}$$

^kleinergaussformel

Mit dieser Formel kann man schnell die Summe von den ersten $n$ natürlichen Zahlen herausfinden.

![[kleiner Gauss_visuelle herleitung||100%]]

**Beweis**
1. Induktionsverankerung $n = 1$: $\sum_{i=1}^{1}i = \frac{1*(1+1)}{2}$
2. Induktionsschritt: Wir zeigen, dass die Aussage für $n + 1$ gilt, wenn sie für $n$ gilt.

   Zu sagen ist also: $\sum_{i=1}^{n+1}i = \frac{(n+1)*((n+1)+1)}{2}$

   Dabei dürfen wir verwenden, dass die Aussage für n gilt, also dass $\sum_{i=1}^{n}i = \frac{n*(n+1)}{2}$ gilt.

   Also  $\sum_{i=1}^{n+1} i = \sum_{i=1}^{n} i + (n+1) = \frac{n \cdot (n+1)}{2} + (n+1) = \frac{n \cdot (n+1)}{2} + \frac{2 \cdot (n+1)}{2} =$

   $\frac{n \cdot (n+1) + 2 \cdot (n+1)}{2} = \frac{(n+1) \cdot (n+2)}{2} = \frac{(n+1) \cdot ((n+1)+1)}{2}$

   Damit ist bewiesen dass die Formel für alle $n \in \{1, 2, ...\}$ gilt.

Siehe: [Gausssche Summenformel – Wikipedia](https://de.wikipedia.org/wiki/Gau%C3%9Fsche_Summenformel)