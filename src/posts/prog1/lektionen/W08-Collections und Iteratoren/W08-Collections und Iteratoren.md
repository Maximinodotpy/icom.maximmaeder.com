---
Woche: "8"
lernziele: https://prog1.pages.fhnw.ch/2026hs/docs/w08-collections-iteratoren/#_lernziele
---
## `List` zu einer `ArrayList`

```java
ArrayList<ObjectType> arrList = new ArrayList<ObjectType>(Arrays.asList(list));
```
## `ArrayList` zu einer `List`

```java
tasks.toArray(new Task[0]);
```

oder

```java
tasks.toArray(Task[]::new)
```


## Basisaufgaben

```java
int sumOfAll (HashSet<Integer> set) {
    int sum = 0;
    while (set.iterator().hasNext()) {
        sum = sum + set.iterator().next();
    }
    return sum;
}
```

==🔴`set.iterator()` startet jedes mal einenen neuen Iterator so kommt die while schlaufe nicht voran bzw. sie läuft ewig==

```java
int sumOfPositive (HashSet<Integer> set) {
    int sum = 0;
    var it = set.iterator();
    while (it.hasNext()) {
        if (it.next() > 0) {
            sum = sum + it.next();
        }
    }
    return sum;
}
```

==🔴hier wird der iterator immerhin gespeichert aber es wir immer ein wert zur summe dazu getan welcher gar nicht geprüft ist, weil next() geht einen index weiter und gibt gleichzeit den Wert dort mit, daher sollte man next pro schleifen durchgang nur einmal verwenden und den return daraus zwischenspeichern==

## Inhalte

### `Collection.toArray`

Gibt die Werte eine Collection zurück als Array.
Siehe: [Collection (Java Platform SE 8 )](https://docs.oracle.com/javase/8/docs/api/java/util/Collection.html#toArray--)

### `Iterable.iterate()`
Collections implementieren [Iterable](https://docs.oracle.com/javase/8/docs/api/java/lang/Iterable.html), damit haben sie ein `iterate`-Methode. Diese gibt ein Iterator Objekt zurück mit dem man über den Inhalt der Collection iterieren kann.

```java
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorBeispiel {
    public static void main(String[] args) {
        // List implementiert Iterable<String>
        List<String> staedte = new ArrayList<>();
        staedte.add("Zürich");
        staedte.add("Schaffhausen");
        staedte.add("Basel");

        // 1. Direkte Nutzung über iterator()
        Iterator<String> it = staedte.iterator();
        while (it.hasNext()) {
            String stadt = it.next();
            System.out.println(stadt);
        }

        // 2. Kurzschreibweise (for-each): nutzt intern ebenfalls iterator()
        for (String stadt : staedte) {
            System.out.println("Stadt: " + stadt);
        }
    }
}
```

### for-each von `for`
Wenn man mit iterierbaren Collections arbeitet kann man auch folgenden Shorthand verwenden.

```java
// 2. Kurzschreibweise (for-each): nutzt intern ebenfalls iterator()
for (String stadt : staedte) {
    System.out.println("Stadt: " + stadt);
}
```

Es gibt aber verschiedene Fallstricke und Dinge auf die man achten sollte.

#### Löschen oder Hinzufügen während der Iteration (`ConcurrentModificationException`)

```java
// FALSCH: führt oft zu ConcurrentModificationException
for (String stadt : staedte) {
	if (stadt.equals("Basel")) {
		staedte.remove(stadt);
	}
}
```

**Besser:** Nutze explizit `Iterator` mit `it.remove()` oder ab Java 8 `staedte.removeIf(...)`.

#### `null` als Collection (`NullPointerException`)

```java
List<String> staedte = null;
for (String stadt : staedte) { // NullPointerException!
    ...
}
```

**Besser:** Sicherstellen, dass die Collection initialisiert ist (z. B. `Collections.emptyList()` statt `null` zurückgeben).

#### Kein Zugriff auf den Index

In einer `for`-each-Schleife bekommst du nur das Element selbst, nicht aber dessen Position (Index). Wenn du den Index brauchst (z. B. für Nummerierungen oder um Elemente an einer bestimmten Stelle zu ersetzen), ist eine klassische `for`-Schleife mit Zähler oder `ListIterator` oft passender.

#### Elemente neu zuweisen verändert die Collection nicht

```java
for (String stadt : staedte) {
    stadt = stadt.toUpperCase(); // ändert nur die lokale Variable 'stadt', nicht die Liste!
}
```

#### Rückwärts oder schrittweise iterieren geht nicht direkt

Die `for`-each-Schleife läuft immer von vorne bis hinten, ein Element nach dem anderen. Rückwärtslaufen, Elemente überspringen oder zwei Collections synchron durchlaufen ist damit nicht direkt möglich.
#### Ungewolltes Boxing / Unboxing bei Wrapper-Typen

Bei Collections mit Wrapper-Klassen (z. B. `List<Integer>`) findet beim Zugriff ggf. Unboxing zu `int` statt. Enthält die Liste ein `null`-Element und du schreibst `for (int zahl : zahlen)`, entsteht beim Unboxing eine `NullPointerException`.

### `LinkedList`

## Lernziele

- …​ die `toArray`-Methode von Sammlungs-Klassen kennen und situationsgerecht benutzen.
- …​ das Konzept von _Iteratoren_ und dessen Umsetzung in Java verstehen und nutzen, sowie Programme analysieren können, die das tun.
- …​ die _for-each_-Form der `for`-Anweisung in Java situationsgerecht einsetzen.
- …​ verstehen, wie _for-each_-Anweisungen basierend auf _Iteratoren_ arbeiten und so Fallstricke vermeiden.
- …​ die Datenstruktur `LinkedList` zusammen mit der asymptotischen Laufzeitkomplexität ihrer wichtigsten Operationen kennen.
- …​ zwischen verschiedenen _Listen_- und _Mengen_-Datentypen mit geeigneten Kriterien begründet auswählen bzw. eine von anderen getroffene Wahl kritisch hinterfragen.