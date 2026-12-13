---
title: Spick MSP PROG1 – Papierteil
date: 2026-12-13
---

# Spick MSP PROG1 – Papierteil (max. 4 Seiten A4)

## 1. Suchen & Invarianten (W01/W02)

**Sequenzielle Suche** – Abbruch beim ersten Treffer:
```java
int i = 0;
while (i < a.length && !(a[i] erfüllt E)) i++;
boolean found = i < a.length;     // a[i] ist das erste solche Element
```
Zählen/Summe/Max: alle anschauen (for ohne Abbruch). `&&` ist kurzschliessend → Indexprüfung zuerst!

**Binäre Suche** (Kurs-Variante, Index des ersten Elements >= x = Einfügeposition):
```java
int low = -1, high = a.length;           // Inv: a[0..low] < x, a[high..] >= x
while (low + 1 != high) {
    int m = (low + high) / 2;            // overflow-sicher: low + (high - low) / 2
    if (a[m] < x) low = m; else high = m;
}
return high;   // gefunden falls high < a.length && a[high] == x
```
- letztes Element <= x: Bedingung `a[m] <= x`, Resultat `low`.
- geschlossen [l, r]: `l = 0, r = n-1`, `while (l <= r)`, `l = m+1` / `r = m-1`.
- halboffen [l, r): `r = n`, `while (l < r)`. `r = n` + `<=` → IndexOutOfBounds!

**Invariante**: Aussage über Variablen, die vor und nach jedem Schleifendurchlauf gilt.
Vorgehen: 1. Schritt so programmieren, dass Inv. wieder gilt → 2. Initialisierung so, dass Inv. am Anfang gilt → 3. Abbruchkriterium: Inv. + Abbruch ⇒ Ziel.

## 2. Sortieren (W02/W09)

| Verfahren | Idee / Invariante | Zeit | stabil | in-place |
|---|---|---|---|---|
| Selection | a[0..i-1] sortiert & die i kleinsten; Min aus Rest nach i tauschen | O(n²) immer | nein | ja |
| Insertion | a[0..i-1] sortiert; a[i] nach links einschieben | O(n²), best O(n) | ja | ja |
| Bubble | Nachbarn tauschen, Grösstes wandert nach hinten | O(n²) | ja | ja |
| Mergesort | halbieren, rekursiv sortieren, merge | O(n log n) immer | ja (`<=`) | nein, O(n) |

**Stabil** = gleiche Elemente behalten ihre Reihenfolge.

**Dutch Flag**: Inv. `[0..r)` rot, `[r..w)` weiss, `[w..b)` unbekannt, `[b..n)` blau. weiss → `w++`; rot → `swap(r,w); r++; w++`; blau → `b--; swap(w,b)`. Ende `w == b`. O(n).

**merge mit Iteratoren (LinkedList, O(n+m))** – aktuelles Element *vorhalten*:
```java
Iterator<T> it1 = list1.iterator(), it2 = list2.iterator();
T x1 = it1.hasNext() ? it1.next() : null;
T x2 = it2.hasNext() ? it2.next() : null;
while (x1 != null && x2 != null) {
    if (x1.compareTo(x2) <= 0) { result.add(x1); x1 = it1.hasNext() ? it1.next() : null; }
    else                       { result.add(x2); x2 = it2.hasNext() ? it2.next() : null; }
}
if (x1 != null) result.add(x1);           // vorgehaltenes nicht vergessen!
if (x2 != null) result.add(x2);
while (it1.hasNext()) result.add(it1.next());
while (it2.hasNext()) result.add(it2.next());
```
Fehlerquellen: Variablen mit `null` starten und direkt `compareTo` → NPE; `next()` ohne `hasNext()` → NoSuchElementException; `list.get(i)` auf LinkedList ist O(n) → gesamt O(n²).

**Mergesort Top-Down**: `if (hi - lo <= 1) return; mid = (lo+hi)/2; sort(lo,mid); sort(mid,hi); merge(lo,mid,hi);`

## 3. O-Notation (W05)

f ∈ O(g) ⇔ ∃ c > 0, n₀: f(n) <= c·g(n) für alle n >= n₀ (obere Schranke, Konstanten egal).

O(1) < O(log n) < O(√n) < O(n) < O(n log n) < O(n²) < O(n³) < O(2ⁿ) < O(n!)

**Rechenregeln**: Konstanten weg: O(3n+5) = O(n). Summe → Maximum: O(n² + n log n) = O(n²). Sequenz addieren, Verschachtelung multiplizieren. log-Basis egal.

| Schleife | Aufwand |
|---|---|
| `for (i = 0; i < n; i++)` | O(n) |
| `for (i = 0; i < 1000; i++)` (konstant) | O(1) |
| `for (i = 1; i < n; i *= 2)` / `j /= 2` | O(log n) |
| `for (i = 0; i * i < n; i++)` | O(√n) |
| `for i<n { for j<i }` → 0+1+…+(n-1) = n(n-1)/2 | O(n²) |
| `for i<n { for j<n*n }` | O(n³) |
| `for i<=n { while j*j<=i }` → Σ√i | O(n√n) |
| äussere O(n), innere j=1; j<n; j*=2 | O(n log n) |

Worst / Best / Average Case unterscheiden (z. B. Insertion: best sortiert O(n), worst umgekehrt O(n²)). Seq. Suche O(n), binäre O(log n). Primzahltest bis √x: O(√x). Rekursion: Anzahl Aufrufe × Arbeit pro Aufruf (binärer Baum Tiefe n → 2ⁿ).

## 4. Collections (W06/W08/W10)

| Operation | ArrayList | LinkedList | HashSet / HashMap | TreeSet / TreeMap |
|---|---|---|---|---|
| get(i) / set(i) | O(1) | O(n) | – | – |
| add am Ende | O(1) amort. | O(1) | add/put O(1) | O(log n) |
| add/remove vorne / Mitte | O(n) | O(1) mit Iterator, sonst O(n) | remove O(1) | O(log n) |
| contains | O(n) | O(n) | O(1) | O(log n) |
| Ordnung | Einfügereihenfolge | Einfügereihenfolge | keine | sortiert (compareTo) |

**Auswahl**: Reihenfolge/Index → List. Keine Duplikate / "gibt es schon?" / "wie viele verschiedene" → **Set** (`size()`). Zuordnung Schlüssel → Wert ("wie oft pro Artikel") → **Map**. Sortiert → Tree…; schnell → Hash….
```java
Map<String, Integer> m = new HashMap<>();
m.put(k, m.getOrDefault(k, 0) + n);       // oder m.merge(k, n, Integer::sum);
for (Map.Entry<String, Integer> e : m.entrySet()) { e.getKey(); e.getValue(); }
for (String k : m.keySet()) ...           m.values(), m.containsKey(k)
```
`List`/`Set`/`Map` sind Interfaces: `List<Integer> l = new ArrayList<>();` (Variable mit Interface-Typ). Generics nur mit Objekttypen (`Integer`, nicht `int`); Autoboxing. `Integer` mit `==` vergleichen → Referenzvergleich (nur −128..127 gecacht)!

**Iteratoren**: `hasNext()`, `next()`, `remove()` (entfernt das zuletzt per next gelieferte Element).
- Während for-each/Iterator die Collection direkt ändern (`list.remove(x)`) → **ConcurrentModificationException**. Nur `it.remove()` verwenden.
- for-each funktioniert auf allem, was `Iterable` ist, und auf Arrays.
- `toArray(T[]::new)`. Josephus: ArrayList O(n²), LinkedList + Iterator O(n·k).
- `ArrayList.remove(int index)` vs. `remove(Object o)` – bei `List<Integer>` aufpassen!

## 5. Rekursion (W09)

Bestandteile: **Fassade** (Startwerte) → **Basisfall** (ohne Selbstaufruf) → **Reduktion** auf kleinere Teilaufgabe → Teilergebnisse **kombinieren**. Jeder Aufruf hat eigene lokale Variablen/Parameter (Stack-Frame). Kein erreichbarer Basisfall → **StackOverflowError**.

**Aufrufe nachverfolgen**: Baum zeichnen, von unten Werte einsetzen. Beispiel MSP:
f(i) = i<2 ? i+1 : (gerade ? 3f(i−1)−i : 2f(i−2)+5) → f(1)=2, f(3)=2·2+5=9, f(4)=3·9−4=**23**.
g(i) = i<=0 ? 0 : g(i+1)/2+1, g(2) → i wächst → nie Basisfall → StackOverflowError.

Parameter: primitive Werte & Referenzen werden **kopiert** (call by value). Array-Inhalt ändern wirkt nach aussen, neue Zuweisung `arr = new int[1]` nicht. `meth(i++, ++j)`: i++ übergibt alten Wert, ++j den neuen.

```java
int sum(int[] a) { return sumRec(a, 0); }                       // Fassade
int sumRec(int[] a, int i) { if (i == a.length) return 0; return a[i] + sumRec(a, i + 1); }
void hanoi(int n, from, to, help) { if (n == 0) return; hanoi(n-1, from, help, to); move(from, to); hanoi(n-1, help, to, from); }   // 2ⁿ−1 Züge
```
**Rekursive Dreiecke** (MSP 4):
```java
void drawTriangle(Gui g, Point p1, Point p2, Point p3) {
    g.drawLine(p1.x, p1.y, p2.x, p2.y); g.drawLine(p2.x, p2.y, p3.x, p3.y); g.drawLine(p3.x, p3.y, p1.x, p1.y);
}
Point midPoint(Point p1, Point p2) { return new Point((p1.x + p2.x) / 2, (p1.y + p2.y) / 2); }
void drawRecTriangles(Gui g, Point p1, Point p2, Point p3, int depth) {
    if (depth == 0) return;
    drawTriangle(g, p1, p2, p3);
    Point a = midPoint(p1, p2), b = midPoint(p2, p3), c = midPoint(p1, p3);
    drawRecTriangles(g, p1, a, c, depth - 1);
    drawRecTriangles(g, a, p2, b, depth - 1);
    drawRecTriangles(g, c, b, p3, depth - 1);
}
```
Parameternamen genau aus der Signatur nehmen (`g`, nicht `gui`)!

**Divide & Conquer**: Aufgabe teilen, Teile rekursiv lösen, kombinieren (Mergesort, binäre Suche).
**Alle Kombinationen / Rucksack** (2ⁿ):
```java
void pack(int i) {
    if (i == n) { if (currW <= maxW && currV > best) best = currV; }
    else if (currW <= maxW && bound(i) > best) {    // Pruning / Branch & Bound
        pack(i + 1);                                // ohne i
        load(i); pack(i + 1); unload(i);            // mit i, danach zurücksetzen (Backtracking)
    }
}
```
**Backtracking**: Teillösung schrittweise erweitern, bei Sackgasse letzten Schritt rückgängig machen (Sudoku, Labyrinth). Bei Schlaufen besuchte Positionen in `HashSet` merken (→ equals/hashCode!).

## 6. Objekte, Kapselung (W03/W04)

- Klasse = Bauplan, Objekt = Instanz. `static` gehört zur Klasse, nicht zum Objekt (kein `this`).
- Konstruktor: gleicher Name, kein Rückgabetyp; ohne eigenen gibt es Default-Konstruktor. **Overloading** = gleicher Name, andere Parameterliste (Rückgabetyp allein reicht nicht).
- **Aliasing**: Zuweisung kopiert nur die Referenz. Abhilfe: **Defensive Copying** (Kopie rein/raus) oder **Immutability** (`private final`, keine Setter, Methoden liefern neue Objekte).
- **Kapselung**: Attribute `private`, Zugriff via Getter; Klasseninvariante im Konstruktor/Methoden sichern.
- **Precondition** verletzt → `throw new IllegalArgumentException("…");` Postcondition = was Methode garantiert.
- Sichtbarkeit: `private` < (package) < `protected` < `public`.
- `null.methode()` → NullPointerException.

## 7. Interfaces & Polymorphie (W10)

```java
interface Shape { double area(); }                 // nur Signaturen (+ default-Methoden)
class Circle implements Shape { public double area() { … } }   // implementierte Methoden public!
Shape s = new Circle(2);   // statischer Typ Shape, dynamischer Typ Circle
s.area();                  // dynamische Bindung: Methode des dynamischen Typs
```
- Erlaubte Zuweisung: Subtyp → Supertyp (Upcast, implizit). Supertyp → Subtyp nur mit Cast (Downcast), falsch → **ClassCastException** zur Laufzeit.
- Compiler prüft nur den **statischen** Typ: `s.radius()` geht nicht, auch wenn Objekt ein Circle ist.
- Interface kann nicht instanziiert werden (`new Shape()` ✗). Klasse kann mehrere Interfaces implementieren; Interface kann andere `extends`.
- Duck-Typing (Python) vs. Interfaces (Java: Typ muss explizit deklariert sein).
- Information Hiding: Clients kennen nur die Schnittstelle → Implementation austauschbar, Arbeitsteilung.

## 8. Standardschnittstellen (W11)

`==` vergleicht **Referenzen** (Identität), `equals` den **Inhalt** (Gleichwertigkeit). Nicht überschriebenes `equals` = `==`. Strings immer mit `equals`!
```java
@Override
public boolean equals(Object o) {                    // Parameter MUSS Object sein, public!
    if (this == o) return true;
    if (!(o instanceof TimeSpan other)) return false; // auch null → false
    return hours == other.hours && minutes == other.minutes && seconds == other.seconds;
}
@Override
public int hashCode() { return Objects.hash(hours, minutes, seconds); }   // gleiche Felder wie equals!
@Override
public String toString() { return hours + ":" + minutes + ":" + seconds; }
@Override
public int compareTo(TimeSpan o) { return Integer.compare(total(), o.total()); }  // <0, 0, >0
```
- Beim Pattern `o instanceof TimeSpan other` danach **`other`** verwenden, nicht `o`.
- **hashCode-Vertrag**: `a.equals(b)` ⇒ `a.hashCode() == b.hashCode()` (Umkehrung nicht nötig). Konstant über Lebenszeit (bei unveränderten Feldern). `return 0;` ist korrekt, aber HashSet wird O(n).
- Fehlt hashCode trotz equals → HashSet/HashMap findet gleichwertige Objekte nicht (anderer Bucket).
- HashSet: Bucket via `hashCode`, dann `equals` in Bucket. Objekte im Set nicht verändern!
- `compareTo` konsistent mit `equals` (compareTo == 0 ⇔ equals). `a - b` kann overflowen → `Integer.compare`.
- TreeSet/TreeMap nutzen `compareTo` (oder Comparator), nicht equals/hashCode. `Collections.sort(list)`, `list.sort(Comparator.comparing(P::name))`.
- `Object` ist Supertyp aller Klassen (equals, hashCode, toString werden geerbt). `@Override` lässt den Compiler prüfen.
- `instanceof` nicht missbrauchen statt Polymorphie (if-Kaskaden über Typen → besser Methode im Interface).

## 9. Callback & Sequenzdiagramm (W11/W12)

**Callback**: Objekt A übergibt sich (oder Lambda) an B; B ruft später eine Methode von A auf (Listener, `Comparator`, `forEach`).

**Sequenzdiagramm**: Objekte oben, Lebenslinien gestrichelt nach unten. Aufruf = durchgezogener Pfeil `methode(arg)`, Rückgabe = gestrichelter Pfeil mit Wert. Schleife: Rahmen `loop [für jede Münze]`, Bedingung: `alt/opt [overlaps]`.

Spielschleife (MSP 6) – ein Durchlauf, vollständig:
1. GameLoop → Gui: `isKeyPressed()` / `lastKeyPressed()` → Taste
2. GameLoop → Player: `move(dx, dy)` (nur falls Taste)
3. GameLoop → Player: `getBounds()` → Rechteck (x, y, w, h)
4. `loop [jede Coin]`: GameLoop → Coin: `move()`; `overlaps(rect)` → boolean; `opt [true]`: entfernen, `score++`
5. GameLoop → Gui: `clear()`; Player: `draw(gui)`; `loop` Coin: `draw(gui)`; Gui: `drawString(score)`; `refresh()`
Immer Argumente **und** Rückgabewerte eintragen.

## 10. Typische Fallen

- Integer-Division `7 / 2 == 3`, `%` für gerade/ungerade; `char - '0'` → Ziffer.
- Off-by-one: `<` vs `<=`, `length` vs `length - 1`.
- `if` ohne `else` → beide Blöcke laufen nacheinander (MSP 1!).
- `String +=` in Schleife O(n²) → `StringBuilder`.
- Endlosrekursion, fehlender Basisfall; Basisfall vor Zugriff prüfen.
- Methoden aus Interface/Object beim Überschreiben `public` lassen (sonst Compile-Fehler: weaker access).
