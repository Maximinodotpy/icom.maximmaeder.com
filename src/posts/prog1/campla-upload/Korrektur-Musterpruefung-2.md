---
title: Korrektur Musterprüfung 2 (Papier-Teil)
date: 2026-12-13
---

# Korrektur Musterprüfung 2 (Papier-Teil)

Grundlage: deine Antworten in `probeprüfung msp.md` (Excalidraw). Punkte sind eine Schätzung nach üblichem Massstab, kein offizielles Feedback.

| Aufgabe | Punkte | Kurzfazit |
|---|---|---|
| 1 merge mit Iteratoren | 4 / 10 | Idee (Iteratoren + vorgehaltenes Element) richtig, Ablauf fehlerhaft |
| 2 Collection-Klassen | 3 / 4 | a) richtig, b) Klasse falsch benannt (HashSet statt HashMap) |
| 3 Rekursion verstehen | 4 / 4 | f(4) = 23 und StackOverflow korrekt begründet |
| 4 Rekursive Dreiecke | 9 / 10 | a) Tippfehler, b) und c) korrekt |
| 5 equals/hashCode | 2.5 / 4 | Idee gut, kompiliert aber nicht |
| 6 Sequenzdiagramm | 5 / 8 | Grundstruktur ok, wichtige Aufrufe fehlen |
| **Total** | **≈ 27.5 / 40 (≈ 69 %)** | |

## Aufgabe 1 – merge mit Iteratoren (4/10)

Gut: `list1.iterator()` / `list2.iterator()`, Vorhalten von `n1`/`n2`, `compareTo(...) <= 0` für Stabilität.

Fehler:
1. `n1` und `n2` starten mit `null` und werden nie vor dem ersten `compareTo` gelesen → **NullPointerException** im ersten Durchlauf.
2. Die beiden `if`-Blöcke stehen hintereinander ohne `else`: Auch wenn eine Liste leer ist, wird danach trotzdem `n1.compareTo(n2)` ausgeführt.
3. Elemente, die mit `it1.next()` direkt hinzugefügt werden, umgehen `n1`/`n2` → das vorgehaltene Element geht verloren bzw. die Reihenfolge stimmt nicht.
4. `n1 = it1.next()` ohne `hasNext()` → **NoSuchElementException** am Listenende; das zuletzt vorgehaltene Element wird nie hinzugefügt.
5. `>= 1` statt einfach `else` (compareTo kann jede positive Zahl liefern, das funktioniert hier zufällig, ist aber unsauber).

Musterlösung:
```java
LinkedList<T> merge(LinkedList<T> list1, LinkedList<T> list2) {
    LinkedList<T> result = new LinkedList<>();
    Iterator<T> it1 = list1.iterator();
    Iterator<T> it2 = list2.iterator();
    T x1 = it1.hasNext() ? it1.next() : null;
    T x2 = it2.hasNext() ? it2.next() : null;
    while (x1 != null && x2 != null) {
        if (x1.compareTo(x2) <= 0) {
            result.add(x1);
            x1 = it1.hasNext() ? it1.next() : null;
        } else {
            result.add(x2);
            x2 = it2.hasNext() ? it2.next() : null;
        }
    }
    if (x1 != null) result.add(x1);
    if (x2 != null) result.add(x2);
    while (it1.hasNext()) result.add(it1.next());
    while (it2.hasNext()) result.add(it2.next());
    return result;
}
```
Aufwand O(n + m), da jedes Element genau einmal gelesen wird (kein `get(i)` auf LinkedList!).

## Aufgabe 2 – Collection-Klassen (3/4)

a) **HashSet** mit Artikelnummern, Duplikate fallen weg, Antwort = `size()`, add O(1). ✔ (2/2)

b) Du schreibst «HashSet», beschreibst aber eine Map (Artikel als Key, Anzahl als Value). Richtig ist **HashMap<String, Integer>**: `put(article, getOrDefault(article, 0) + number)`; Abfrage pro Artikel mit `get` in O(1). Wichtig: Die Anzahlen müssen **aufsummiert** werden, nicht überschrieben. (1/2)

## Aufgabe 3 – Rekursion (4/4)

a) f(1) = 2, f(3) = 2·f(1) + 5 = 9, f(4) = 3·f(3) − 4 = **23**. ✔ Baum und Begründung passen.

b) i wird bei jedem Aufruf grösser → Basisfall `i <= 0` nie erreicht → **StackOverflowError**. ✔

## Aufgabe 4 – Rekursive Dreiecke (9/10)

a) Idee korrekt, aber: Parameter heisst `g`, nicht `gui`, und die dritte Linie hat `p2.y` statt **`p1.y`** → `g.drawLine(p3.x, p3.y, p1.x, p1.y)`. (1.5/2)

b) `p1 + (p2 − p1)/2` ist korrekt. Einfacher: `new Point((p1.x + p2.x) / 2, (p1.y + p2.y) / 2)`. ✔ (2/2)

c) Basisfall `depth == 0`, drei rekursive Aufrufe mit den Ecken + Mittelpunkten und `depth − 1`, dazu `drawTriangle(p1, p2, p3)`: korrekt. ✔ Kleinigkeiten: Methode heisst `drawRecTriangles` (nicht `drawTriangles`), Parameter `g`. (5.5/6)

## Aufgabe 5 – equals/hashCode (2.5/4)

Gut: `instanceof`-Prüfung, equals über `compareTo == 0` und hashCode über die Gesamtsekunden sind tatsächlich konsistent. Das ist eine elegante Idee.

Fehler:
- `this.compareTo(other)` mit `other` vom Typ `Object` kompiliert nicht → die Pattern-Variable **`o`** verwenden: `compareTo(o)`.
- `public` (und Rückgabetypen `boolean` / `int`) fehlen. Ohne `public` gibt es einen Compile-Fehler («weaker access privileges»), da die Methoden aus `Object` überschrieben werden.

Musterlösung:
```java
@Override
public boolean equals(Object o) {
    if (!(o instanceof TimeSpan other)) return false;
    return hours == other.hours && minutes == other.minutes && seconds == other.seconds;
}

@Override
public int hashCode() {
    return Objects.hash(hours, minutes, seconds);
}
```

## Aufgabe 6 – Sequenzdiagramm (5/8)

Vorhanden: `move(x, y)` an Player, `getRectangle` an Player, Schleife über Coins mit `isOverlapping(rectangle)`, `draw(gui)` für Player und Coins, Rückgabepfeile.

Es fehlen:
- Abfrage der Taste beim Gui-Objekt (z. B. `gui.isKeyPressed(...)`), bevor `move` aufgerufen wird. Ein Gui-Lebenslinie bzw. Hinweis gehört dazu.
- Bewegung der Münzen: `coin.move()` / `step()` in der Schleife.
- Was bei Überlappung passiert: Münze entfernen, Zähler erhöhen.
- Anzeige des Punktestands (`gui.drawString(...)`) und `clear()`/`refresh()`.
- Rückgabewerte beschriften (z. B. `Rectangle`, `boolean`).

## Was du bis zur MSP üben solltest

1. **merge / Iteratoren**: Muster mit vorgehaltenem Element auswendig können (steht auf dem Spick).
2. **equals/hashCode-Syntax** exakt: `public boolean equals(Object o)`, Pattern-Variable nutzen.
3. **Collection-Auswahl** begründen: Set = «verschieden / gibt es schon», Map = «Wert pro Schlüssel».
4. **Sequenzdiagramme** vollständig: Eingabe → Bewegung → Kollision → Folgen → Zeichnen.
5. Genau abschreiben: Parameternamen und Methodennamen aus der Signatur übernehmen.
