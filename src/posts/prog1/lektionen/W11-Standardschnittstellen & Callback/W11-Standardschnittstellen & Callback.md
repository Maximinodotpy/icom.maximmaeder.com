---
aliases:
folien:
lernziele: https://prog1.pages.fhnw.ch/2026hs/docs/w11-standardschnittstellen-und-callback/#_lernziele
---
### Identität und Gleichwertigkeit (Äquivalenz) von Objekten

> [!abstract] Definition
> **Identisch** bedeutet, dass zwei Objekte diesselben Objekte sind (gleiche <u>Referenz</u>).
>
> ```java
> List<Integer> numbers = List.of(42, 7, 13, -1);
> 
> IO.println(numbers.contains(13)); // true
> IO.println(numbers.indexOf(7));   // 1
> ```
>
> Hier wird zb. nach der Gleichwertigkeit jeweils gesucht.
>
> Weil int ein Primitiver Datentyp ist geht das hier.
>
> ```java
> String a = new String("fhnw");
> String b = new String("fhnw");
> 
> IO.println(a == b);       // false (zwei verschiedene Objekte im Speicher)
> IO.println(a.equals(b)); // true  (gleicher Inhalt -> gleichwertig)
> 
> List<String> names = List.of(a, "prog1");
> IO.println(names.contains(b)); // true (contains nutzt equals(), nicht ==)
> ```

> [!abstract] Definition
> **Gleichwertig** bedeutet, dass zwei Objekte anhand von gewissen Merkmalen austauschbar sind.
>
> In eigenen Objekten muss damit dies sinnvoll funktioniert die `equals`-Methode implementiert werden.

^defgleichwertigkeit
### für eigene Objekte Gleichwertigkeit definieren (`equals` Methode)

Mithilfe der `equals`-Methode können wir definieren nach welchen Kriterien unsere Objekte auf [[#^defgleichwertigkeit|Gleichwertigkeit]] überprüft werden.

```java
public class Color {
    public final int r, g, b;

    public Color(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }

    public boolean equals(Color other) {
        if (r == other.r && g == other.g && b == other.b) {
            return true;
        } else {
            return false;
        }
    }
}
```

Diese könnte man dann folgendermassen verwenden.

```java
boolean contains(List<Color> colors, Color target) {  
    for (int i = 0; i < colors.size(); i++) {  
        if (colors.get(i).equals(target)) return true;  
    }  
  
    return false;  
}
```

### `Object` type und `equals`, `toString` und `hashCode`

Die `equals`-Methode akzeptiert als other den Object-Typ. Daher kann man jeden Objekttypen mit jedem Objekttypen vergleichen.

Die `hashCode`-Methode gibt einen Int Wert zurück welcher anhand von den Eigenschaften des Objekts berechnet wird, es ist wichtig dass gleiche Attribute zum gleichen `hashCode` führen aber zwei verschiedene Kombination von Attributen nicht zum gleichen `hashCode` führen. Dieser Wert wird unter anderem für `HashMaps` und `HashSets` benutzt.

### `instanceof`

```java
Object s = "Hello, World!";
Object i = 42;
Object c = new Color(255, 0, 0);

IO.println(s instanceof Color); // false
IO.println(i instanceof Color); // false
IO.println(c instanceof Color); // true
```

nun da wir wissen das c tatsächlich ein Color-Objekt ist müssen wir noch den type Casten.

```java
Object o = new Color(255, 0, 0);
if (o instanceof Color) {
    Color c = (Color) o; // Cast von 'Object' zu 'Color'
    IO.println(c.r);
}
```

### Callbacks

#### Sequenzdiagramme

#### `Comparable.compareTo`

Durch das implementieren von `Comparable` können wir unsere Objekte vergleichbar machen. So sind sie dann in `.sort` Methoden sortierbar oder man kann überprüfen ob ein Objekt "grösser" oder "kleiner" ist.

```java
public interface Comparable<T> {
    int compareTo(T o);
}
```

Die `.compareTo`-Methode wird wie folgt beschrieben.

> Returns a negative integer, zero, or a positive integer as this object is less than, equal to, or greater than the specified object.

![[W11-Standardschnittstellen & Callback 2026-11-26 09.17.59.excalidraw]]

### `TreeSet` und `TreeMap`

`TreeSet` und `TreeMap` halten ihre Hashes im Gegensatz zu `HashSet` und `TreeMap` immer sortiert, dies führt dazu dass ihre Operationen $O(log(n))$ sind. Man könnte auch sagen man macht damit einen Kompromiss aus regulären `List`'s und `LinkedLists`.

Dazu müssen aber die Objekte welche gespeichert werden `Comperable` implementiere.

In der Theorie muss man `equals` und `hashCode` nicht implementieren damit es funktioniert. Trotzdem wäre es sinnvoll dass zwei Objekt welche als Gleichwertig betrachtet werden auch im `compareTo` 0 zurück geben.

## Lernziele

- [ ] …​ situationsgerecht zwischen _Identität_ und _Gleichwertigkeit_ (_Äquivalenz_) von Objekten unterscheiden und daraus abgeleitet die richtigen Vergleichsoperationen verwenden.
- [ ] …​ für eigene Objekte bei Bedarf Gleichwertigkeit entsprechend der Anwendung definieren und in einer `equals`-Methode programmieren.
- [ ] …​ die Rolle des Typs `Object` sowie die der Methoden `equals`, `toString` und `hashCode` in Java verstehen.
- [ ] …​ wo nötig den `instanceof`-Operator (mit oder ohne _Pattern-Variable_) einsetzen und dabei darauf achten, Polymorphie nicht unnötig zu stören.
- [ ] …​ vorhandene Programme mit _Callbacks_ mit Sequenzdiagrammen analysieren und verstehen.
- [ ] …​ in eigenen Lösungen _Callbacks_ situationsgerecht mithilfe von Sequenzdiagrammen planen, erläutern und in Java programmieren.
- [ ] …​ die Methode `compareTo` aus dem Interface `Comparable` sinnvoll implementieren und in eigenen Aufrufen nutzen können.
- [ ] …​ die speziellen Eigenschaften der Datenstrukturen `TreeSet` und `TreeMap` kennen und in vorhandenen Programmen deren Nutzen verstehen, sowie diese Datenstrukturen wo sinnvoll selbst einsetzen.