---
aliases:
  - Zeilenumformungen
  - elementare Zeilenumformungen
---

| Operation                                                                      | [[Determinante]]                | Rang                                    | Inverse / LGS-Lösung                                                  |
| ------------------------------------------------------------------------------ | ------------------------------- | --------------------------------------- | --------------------------------------------------------------------- |
| Vielfaches einer Zeile zu einer anderen addieren ($Z_2 \leftarrow Z_2 + kZ_1$) | bleibt gleich                   | bleibt gleich                           | LGS-Lösung bleibt gleich                                              |
| Zwei Zeilen vertauschen                                                        | Vorzeichen dreht sich ($-\det$) | bleibt gleich                           | LGS-Lösung bleibt gleich                                              |
| Zeile mit $k \neq 0$ multiplizieren                                            | wird mit $k$ multipliziert      | bleibt gleich                           | LGS-Lösung bleibt gleich, wenn die rechte Seite mitmultipliziert wird |
| Zeile mit $0$ multiplizieren                                                   | wird $0$                        | sinkt (Information geht verloren)       | **verboten** – nicht umkehrbar                                        |
| [[Transponieren]] ($A^\top$)                                                   | bleibt gleich                   | bleibt gleich                           | $(A^{-1})^\top = (A^\top)^{-1}$                                       |
| Ganze [[Matrix]] mit $k$ multiplizieren ($kA$, $n\times n$)                    | wird mit $k^n$ multipliziert    | bleibt gleich (für $k\neq0$)            | $(kA)^{-1} = \frac{1}{k}A^{-1}$                                       |
| Zwei Matrizen multiplizieren ($AB$)                                            | $\det(AB)=\det A\cdot\det B$    | $\le \min(\text{Rang }A,\text{Rang }B)$ | $(AB)^{-1}=B^{-1}A^{-1}$ (Reihenfolge dreht sich!)                    |
| Invertieren ($A^{-1}$, nur falls $\det A \neq 0$)                              | $\det(A^{-1})=\frac{1}{\det A}$ | bleibt gleich ($=n$)                    | $AA^{-1}=A^{-1}A=I$                                                   |


**Nicht erlaubt / existiert nicht:**
- Durch eine [[Matrix]] dividieren – stattdessen mit der Inversen multiplizieren, und auf die Seite achten: $AX=B \Rightarrow X=A^{-1}B$, aber $XA=B \Rightarrow X=BA^{-1}$
- $AB = BA$ annehmen – Matrixmultiplikation ist **nicht kommutativ**
- Inverse einer nicht-quadratischen oder singulären ($\det=0$) [[Matrix]] bilden
- Beim LGS nur die linke Seite umformen und die rechte Seite vergessen
- Bei der [[Determinante]] eine Zeile skalieren und den Faktor vergessen

Merksatz: Zeilenoperationen erhalten die **Lösung**, aber nur das Addieren eines Vielfachen erhält auch die **[[Determinante]]**.

> [!example]+ Beispiel
> Startmatrix $A = \begin{pmatrix} 1 & 2 \\ 3 & 4 \end{pmatrix}$ mit $\det A = 4 - 6 = -2$:
>
> | Umformung | Ergebnis | $\det$ |
> | --- | --- | --- |
> | $Z_2 \leftarrow Z_2 - 3Z_1$ | $\begin{pmatrix} 1 & 2 \\ 0 & -2 \end{pmatrix}$ | $-2$ (gleich) |
> | $Z_1 \leftrightarrow Z_2$ | $\begin{pmatrix} 3 & 4 \\ 1 & 2 \end{pmatrix}$ | $+2$ (Vorzeichen) |
> | $Z_1 \leftarrow 5 \cdot Z_1$ | $\begin{pmatrix} 5 & 10 \\ 3 & 4 \end{pmatrix}$ | $-10$ (mal $5$) |
> | $2A$ | $\begin{pmatrix} 2 & 4 \\ 6 & 8 \end{pmatrix}$ | $-8$ (mal $2^2$) |
>
> ```lag
> det
> 1 2
> 3 4
> ```

> [!example]+ Beispiel Aufgaben
> ![[Beispiel 4.4 Determinanten mit grossen Zahlen vereinfachen]]
