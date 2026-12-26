> [!abstract] Definition
> In einem [[Graph|Graphen]] $G = (V,E)$ heissen zwei [[Graphen Knoten|Knoten]] $u,v \in V$ <span style='color: var(--custom-word-green, green)'>adjaszent</span>, wenn sie durch eine [[Graphen Kanten|Kante]] $e \in E$ verbunden sind.
>
> $e$ (die [[Graphen Kanten|Kante]]) heisst <span style='color: var(--custom-word-green, green)'>inzident</span> zu $u$ und $v$.
>
> Wir nummerieren die [[Graphen Knoten|Knoten]] von $V$ durch $V = \{v_1, v_2, ..., v_n\}$
>
> Die <span style='color: var(--custom-word-green, green)'>Adjazenzmatrix</span> von $G$ ist eine $n \times n$-[[Matrix]] (also eine [[Matrix]] mit $n$ Zeilen und $n$ Spalten), so dass an der Kreuzung $a_{ij}$ der $i$-ten Zeile an der $j$-ten Spalte die Anzahl [[Graphen Kanten|Kanten]] von $v_1$ nach $v_j$ steht

^definition

> [!example]+ Beispiel einer Adjazenzmatrix
> ![[Graphen Adjazenz_matrix#^frame=CtZICdN0||100%]]
>
> So beschreiben die Zeilen von welchem [[Graphen Knoten|Knoten]] zu welchem [[Graphen Knoten|Knoten]] (die Spalten eine [[Graphen Kanten|Kante]] geht). Wäre der [[Graph]] nun ungerichtet, wäre die [[Matrix]] symmetrisch

^beispiel

> [!info] Isolierte Knoten in der Adjazenzmatrix
> Einen isolierten Knoten erkennt man daran, dass seine Spalte und Zeile nur $0$ enthält.

