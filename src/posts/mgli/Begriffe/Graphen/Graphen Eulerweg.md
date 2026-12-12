---
aliases:
  - Eulerweg
  - Eulerwege
  - Eulerbedingung
  - Eulerbedingungen
  - Algorithmus von Hierholzer
---

> [!abstract] Eulerbedienung für Eulerweg
> In einem ungerichteten [[Graph|Graphen]], in dem ein Eulerweg existiert, haben alle [[Graphen Knoten|Knoten]] bis auf höchsten zwei (Start- und Endknoten des Weges) einen geraden Grad.
>
> Bei einem Eulerweg wird jede [[Graphen Kanten|Kante]] genau einmal besucht.
>
> **Bei einem <u>ungerichteten</u> Graphen:**
> * er zusammenhängend ist (bis auf isolierte [[Graphen Knoten|Knoten]]) und
> * die Euelerbedingung erfüllt ist, d.h. genau 2 [[Graphen Knoten|Knoten]] einen ungeraden [[Winkel|Grad]] haben
>   
>   ![[mgli/lektionen/7-graphen/zeichnungen/Graphen Eulerweg_beispiel ungerichtet||100%]]
>   
> **Bei einem gerichteten [[Graph|Graphen]]:**
> * er ist schwach zusammenhängend (bis auf isolierte Knoten) und
> * Der Startknoten $deg_{\text{out}}(v) - deg_{\text{in}}(v) = 1$ (Es geht eine Kante mehr weg als hin)
> * Der Endknoten $deg_{\text{in}}(v) - deg_{\text{out}}(v) = 1$ (Es geht eine Kante mehr hin als weg)
> * Bei allen anderen $deg_{\text{in}}(v) - deg_{\text{out}}(v) = 0$ (Es gehen gleich viel Kanten hin wie weg)
> 
>   ![[Graphen Eulerweg_beispiel gerichtet||100%]]

^definition

> [!abstract] Algorithmus von Hierholzer
> Eingabe: [[Graph]] $G = (V,E)$ zusammenhängend bis auf isolierte [[Graphen Knoten|Knoten]], höchstens zwei [[Graphen Knoten|Knoten]] mit ungeradem Grad.
>
> 1. Wähle $v \in V$ mit ungeradem Grad (falls existent) (und nicht isoliert)
> 2. Wähle ausgehen von $v$ unbesuchte [[Graphen Kanten|Kanten]], bis dies nicht mehr möglich ist. Nenne diesen [[Graphen Wege|Weg]] $K_0$. Dieser [[Graphen Wege|Weg]] endet im zweiten [[Graphen Knoten|Knoten]] mit ungeradem Grad (falls existent), sonst in $v$.
> 3. Wenn $K_0$ Eulerweg: Gib $K_0$ aus.
> 4. Es sei $K_1 = K_0$. Wähle beliebigen [[Graphen Knoten|Knoten]] $w$ in $K_1$, der noch eine unbesucht [[Graphen Kanten|Kante]] besitzt (So ein [[Graphen Knoten|Knoten]] existiert, da $K_0$ sonst Eulerweg wäre)
> 5. Konstruiere wie in 2. einen $K_2$ der nur unbesuchte [[Graphen Kanten|Kanten]] enthält. Dieser [[Graphen Wege|Weg]] endet in $w$ (Wenn man aus $G$ die [[Graphen Kanten|Kanten]] $K_1$ entfernt, hat jeder [[Graphen Knoten|Knoten]] geraden Grad)
> 6. Füge $K_1$ und $K_2$ zu $K_0$ wie folgt zusammen: Durchläufe $K_1$ von $v$ bis $w$, dann $K_2$ dann den Rest von $K_1$.
> 7. Gehe zu Schritt 3. (Der Algorithmus terminiert, da $K$ in jeder Iteration grösser wird, und es nur endlich viele [[Graphen Kanten|Kanten]] gibt.)
>    
>    ![[Graphen Eulerweg_beispiel||100%]]

