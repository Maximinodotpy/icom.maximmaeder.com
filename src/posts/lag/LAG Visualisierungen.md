Beispiele für den Codeblock `lag` (Plugin «LAG Visualizer»). Block kopieren, Werte anpassen. In der Grafik geänderte Werte werden nicht in der Notiz gespeichert.

Matrizen gehen so: `A = 1 2; 3 4`, Zeilen untereinander oder als eingefügtes LaTeX (`\begin{pmatrix} … \end{pmatrix}`). Brüche wie `3/4` sind erlaubt, Parameter wie `k` nicht.

## Gauss-Elimination

Mit `|` wird die rechte Seite abgetrennt.

```lag
gauss
1 1 1 | 6
0 2 5 | -4
2 5 -1 | 27
```

Mit der Einheitsmatrix rechts entsteht die Inverse:

```lag
gauss
1 2 | 1 0
3 4 | 0 1
```

## Matrixprodukt mit dem Falk-Schema

```lag
falk
A = 1 2 3; 4 5 6
B = 7 8; 9 10; 11 12
```

## Determinante

```lag
det
1 2 3
0 4 5
1 0 6
```

## Lineare Abbildung in 2D

Statt einer Matrix geht auch `drehung 45`, `spiegelung 30` oder `projektion 30` (Winkel in Grad, bei Spiegelung und Projektion der Winkel der Geraden zur x-Achse). `v` ist optional.

```lag
abbildung
A = 1 1; 0 2
v = 2 1
```

```lag
abbildung
drehung 60
```

## Vektorgeometrie in 3D

Grossbuchstabe = Punkt, Kleinbuchstabe = Vektor.

| Eingabe | Bedeutung |
| --- | --- |
| `P = (1, 2, 3)` | Punkt |
| `a = (1, 2, 3)` | Vektor |
| `g: (1,0,0) + t(1,1,1)` | Gerade in Parameterform |
| `E: x + 2y - z = 4` | Ebene in Koordinatenform |
| `E: (1,0,0) + s(1,1,0) + t(0,1,1)` | Ebene in Parameterform |
| `v = vektor A B` | Verbindungsvektor |
| `g = gerade A B`, `E = ebene A B C` | durch Punkte |
| `n = kreuz a b`, `spat a b c` | Vektorprodukt, Spatprodukt |
| `F = lot P E`, `F = lot P g` | Lotfusspunkt und Abstand |
| `abstand g h` | Abstand von Punkten, Geraden oder Ebenen |
| `s = schnitt E F` | Schnittgerade oder Schnittpunkt |

```lag
3d
E: x + 2y - z = 4
P = (1, 2, 3)
F = lot P E
```

```lag
3d
a = (3, 0, 0)
b = (1, 2, 0)
n = kreuz a b
```

```lag
3d
g: (0,0,0) + t(1,0,0)
h: (0,2,2) + s(0,1,-1)
abstand g h
```

```lag
3d
E: x + y + z = 2
F: x - y = 1
s = schnitt E F
```
