---
aliases:
  - Eulerkreis
  - eulerkreis
---

> [!abstract] Definition
> Es sei <span style='color: var(--custom-word-green, green)'>$G = (V,E)$</span> ein (Multi-)[[Graph]]. Ein [[Graphen Wege|Weg]] heisst <span style='color: var(--custom-word-green, green)'>Kreis</span>, falls der [[Graphen Knoten|Startknoten]] gleich dem [[Graphen Knoten|Endknoten]] ist.
>
> Wenn ein [[Graphen Eulerweg]] ein Kreis ist, nennt man ihn <span style='color: var(--custom-word-green, green)'>Eulerkreis</span>.
> Ein [[Graph]], in dem ein Eulerkreis existiert, heisst <span style='color: var(--custom-word-green, green)'>Eulergraph</span>.
>
> Da bei einem Eulerkreis der Startknoten und der Endknoten gleich sein müssen, fällt im Vergleich zu den Eulerwegen der Fall [[Graphen Wege|weg]], dass genau zwei [[Graphen Knoten|Knoten]] ungeraden Grad haben. Es müssen nun alle [[Graphen Knoten|Knoten]] geraden Grad haben.
>
> **Ein <u>ungerichteter</u>er Graph hat genau dann einen Eulerkreis:**
> * er [[Graphen Zusammenhang|zusammenhängend]] ist (bis auf isolierte [[Graphen Knoten|Knoten]]) und
> * alle [[Graphen Knoten|Knoten]] einen geraden Grad haben
>   
> ![[Graphen Eulerweg_beispiel ungerichtet 1||100%]]
>
> Mit dem [[Graphen Eulerweg|Algorithmus von Hierholzer]] kann ein Eulerkreis konstruiert werden.
>
> **Ein <u>gerichteter</u> Graph hat genau dann einen Eulerkreis:**
> * er [[Graphen zusammenhang|schwach zusammenhängend]] ist (bis auf isolierte Knoten) und
> * alle Knoten $deg_{\text{in}}(v) = deg_{\text{out}}(v)$
>
> ![[Graphen Eulerkreis_beispiel gerichtet||100%]]
