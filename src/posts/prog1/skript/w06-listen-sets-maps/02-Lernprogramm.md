# [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w06-listen-sets-maps/lernprogramm.html)

[**](lernprogramm.pdf)

## 1\. Collections: Sammlungen von Objekten

Schon [bei den ersten Zeichnungen von Objektdiagrammen](../w03-objekte-klassen/lernprogramm.html#webshop) mussten immer wieder Referenzen auf mehrere Objekte dargestellt werden. In den Programmieraufgaben haben wir Arrays verwendet, um beispielsweise Referenzen auf mehrere Lampen in einem Raum-Objekt speichern zu können, oder um eine wechselnde Anzahl von Bällen eines Pong-Spiels zusammenzuhalten.

Für derartige Aufgaben gibt es in wohl allen Programmiersprachen spezielle *Sammlungstypen* (englisch. *Collections*). Werte solcher Datentypen sind eben gerade *(An-)Sammlungen* einer unterschiedlichen Anzahl von Objekten.

In Java sind *Collections* als Klassen für Objekte im *Collection Framework* programmiert. In anderen Sprachen, z.B. Python, sind solche Datentypen direkt in die Sprache integriert.

Es gibt drei wesentliche Grundtypen von *Collections*, die sich dadurch unterscheiden, wie die Daten organisiert sind: *Liste*, *Menge* und *Map*.

## 2\. Lists

### 2.1. Motivation

Bei unserer [SmartHome-Aufgabe](../w04-objekte-verbinden-kapseln/vertiefungsaufgaben.html#_smart_home) sind wir davon ausgegangen, dass sich am einmal konfigurierten `Home` nichts mehr verändert. Es wäre doch aber denkbar, dass einmal in einem Raum eine Lampe entfernt oder in einem anderen eine neue montiert wird.

Um ein solches Szenario zu unterstützen, müsste `Room` mit Methoden wie `void removeLamp(int index)` und `void installLamp(Lamp l)` erweitert werden.

``` rouge highlight nowrap
class Room {
    private Lamp[] lamps;
    public Room(String name, Lamp[] lamps) {
        this.lamps = new Lamp[lamps.length];
        for (int i = 0; i < lamps.length; i++) {
            this.lamps[i] = lamps[i];
        }
    }
    public Lamp[] getLamps() { ... }
    public void installLamp (Lamp l) { ... }
    public void removeLamp (int index) { ... }
}
```

Aus Klientenseite sähe das dann beispielsweise so aus:

``` rouge highlight nowrap
// create Hallway with initial lamps
Room hallway = new Room("Hallway", new Lamp[]{
        new Lamp("Ceiling Lamp", 22.4),
        new Lamp("Sofa Lamp", 7.8),
        new Lamp("Entry Lamp", 6.6),
        new Lamp("Mirror Lamp 1", 3.5),
        new Lamp("Mirror Lamp 2", 3.8)});

// install a new "Reading Lamp"
hallway.installLamp(new Lamp("Reading Lamp", 8.3));

// remove old "Entry Lamp"
var hallwayLamps = hallway.getLamps();
int i = 0;
while (i < hallwayLamps.length && !hallwayLamps[i].equals("Entry Lamp")) {
    i++;
}
if (i < hallwayLamps.length) {
    hallway.removeLamp(i);
}
```

Wie würdest Du die Methoden `installLamp` und `removeLamp` in `Room` implementieren?

1.  Zeichne auf, wie das Array `lamps` am Anfang und nach jeder der Operationen aussehen muss, damit `getLamps()` wie gewohnt funktioniert.

2.  Was muss man tun dafür? Beschreibe in Stichworten die groben Schritte, die es in den Methoden `installLamp` und der `removeLamp` braucht.

3.  Welche alternativen Lösungsansätze könntest Du Dir vorstellen?

### 2.2. Arrays sind statisch

*Arrays* sind eine hardwarenahe Datenstruktur. Technisch handelt es sich schlicht um einen zusammenhängenden Speicherblock. Das hat den Vorteil, dass die Operationen darauf jeweils sehr schnell ausgeführt werden können. Beispielsweise lässt sich aus dem Index eines Elements sehr einfach und schnell die Speicheradresse berechnen, an der dieses Element zu finden ist.

![array schema](../_original/w06-listen-sets-maps/resources/array_schema.png)

Abbildung 1. In Arrays kann man die Adressen der Elemente aus dem Index direkt berechnen

Weil *Arrays* als Speicherblock praktisch direkt von der Speicherverwaltung der Maschine bezogen werden, können sie nicht verschoben, vergrössert oder verkleinert werden. Sie haben eine fixe Grösse, die man bei der Erzeugung festlegt. Möchte man die Grösse ändern, um wie in unserem Beispiel Platz für zusätzliche Elemente zu schaffen oder damit die Anzahl Plätze exakt der Anzahl tatsächlich enthaltener Elemente entspricht, muss ein neues Array erzeugt werden. Anschliessend müssen alle Elemente dorthin kopiert werden.

### 2.3. Listen sind dynamisch

Listen sind eine verbreitete Art um Informationen zu sammeln und zu präsentieren. Sie werden auch in Computer-Programmen häufig als Datenstruktur oder eben *Collection* von Objekten verwendet.

Listen und Arrays haben denselben Informationsgehalt. Darin enthaltene Objekte haben

  - eine definierte und

  - beeinflussbare Reihenfolge und

  - sind über ihre Position in der Liste, also einen Index, identifizierbar,

  - können in einer Liste mehrfach enthalten sein.

Es gibt verschiedene Möglichkeiten, Listen zu implementieren. Hier geht es aber jetzt ausdrücklich um Implementierungen *auf der Basis von Arrays*. Das ist auch die am meisten genutzte Variante.

Ein typisches solches Array-Listen-Objekt hat zwei Variablen: Ein *Array* als Datenspeicher (`elementData`) und die *Anzahl aktuell enthaltener Elemente* (`size`). Die in der Liste enthaltenen Elemente sind dann in `elementData[0]` bis `elementData[size-1]` gespeichert, also gerade wie in einem Array von der genau richtigen Grösse `size`. Entsprechende [Klassen-Invarianten](../w04-objekte-verbinden-kapseln/lernprogramm.html#_klasseninvarianten) schützen die Einhaltung.

![arraylist schema](../_original/w06-listen-sets-maps/resources/arraylist_schema.png)

Abbildung 2. `ArrayList` mit Datenspeicher und Grössenangabe

Das tatsächlich verwendete Array kann dann grösser sein als die Anzahl gerade darin gespeicherter Elemente. So muss nicht bei jedem Einfügen oder Entfernen eines Elements ein neues Array erzeugt werden.

Solche Array-Listen sind beim Programmieren "komfortabler" zu benutzen, weil sie Operationen auf höherem Abstraktionsniveau anbieten, als die maschinennahen Arrays. Programme, die das höhere Abstraktionsniveau nutzen, werden kürzer und damit schneller zu überschauen. Da diese Abstraktionen aber auch sehr häufig gebraucht werden, lohnt es, sie als fertige Komponente anzubieten.

Array-Listen-Objekte kapseln also oft benötigte Operationen, um aus Arrays allgemeinere Listen zu machen. Gegenüber Arrays benötigen Listen zusätzliche Laufzeit und zusätzlichen Speicher, aber nur im Rahmen von (eher kleinen) konstanten Faktoren. Die asymptotischen Komplexitätsklassen bleiben daher gleich. Als Gewinn dieses Trade-Offs kann man mit den Operationen auf höherem Abstraktionsniveau schneller und kürzer programmieren.

**🤓 Genau genommen …**

Listen auf Array-Basis lösen das Problem der fixen Array-Grösse natürlich auch dadurch, dass sie gelegentlich neue Arrays erzeugen und alle Elemente umkopieren. Wählt man dafür die richtige Vergrösserungsstrategie, wird dieser Zusatzaufwand sich auf die Dauer jedoch nur als (geringer) konstanter Faktor niederschlagen und so kaum auffallen. Man sagt auch, der Aufwand wird *amortisiert*.

Konkret bedeutet das, dass der Aufwand, \\(n\\) Elemente in eine richtig programmierte Liste einzufügen, bei \\(O(n)\\) bleibt, auch wenn dabei einige Male alle bereits eingefügten Elemente in ein grösseres Array umkopiert werden müssen. (Mit einer weniger guten Lösung entsteht Aufwand von \\(O(n^2)\\).)

### 2.4. Java-Klasse `ArrayList`

Die Java-Bibliothek enthält die Klasse `ArrayList` für Objekte dieser Art. Als Bibliotheksklasse muss sie *importiert* werden.

``` rouge highlight nowrap
import java.util.ArrayList;
```

Die folgende Tabelle zeigt, die wesentlichen Entsprechungen zwischen einem Array `arr` und einer `ArrayList` `lst`.

|           | Array         | ArrayList                |
| --------- | ------------- | ------------------------ |
| Typ       | `Lamp[]`      | `ArrayList<Lamp>`        |
| erzeugen  | `new Lamp[n]` | `new ArrayList<Lamp>(n)` |
| lesen     | `l = arr[i]`  | `l = lst.get(i)`         |
| schreiben | `arr[i] = l`  | `lst.set(i, l)`          |
| Grösse    | `arr.length`  | `lst.size()`             |

#### 2.4.1. Wesentliche Unterschiede zwischen Arrays und `ArrayList`

Obwohl diese Deklarationen und Anweisungen auf den ersten Blick recht ähnlich und leicht zu übersetzen aussehen, gibt es doch noch ein paar wesentliche Unterschiede.

  - **Elementare Datentypen nur in Arrays**:  
    Bei Array-Deklarationen gibst Du den sogenannten *Basistyp* an. Das ist der Typ der Elemente im Array. Da kann entweder ein Objekt-Typ (d.h. eine Klasse, die ja eben einen solchen Typ definiert) wie `Lamp` oder `String` stehen oder einer der elementaren Typen wie `ìnt`, `char`, `double` usw.
    
    Bei `ArrayList` ist der in `<>` angegebene Typ ein *Typ-Argument*. Dafür können *nur Objekt-Typen* verwendet werden. Der Grund ist, dass `ArrayList` grundsätzlich Referenzen auf Objekte speichert, wohingegen bei Arrays der Compiler für elementare Typen spezifischen Code erzeugen kann.
    
    **🤓 Genau genommen …**
    
    Zur Begriffsklärung:  
    Bei Deklarationen von Methoden, Klassen usw. spricht man von *Parametern*, bei Werte-Zuweisung daran von *Argumenten*.
    
    Die Deklaration der Klasse `ArrayList` enthält den *Typ-Parameter* `E` für den *Elementtyp*, und die Methode `get` enthält einen Werte-*Parameter* `index`, der die Position des zu lesenden Elements angibt.
    
    ``` rouge highlight nowrap
    // vereinfacht:
    public class ArrayList<E> {
        ...
        public E get(int index) { ... }
        ...
        public E set(int index, E element) { ... }
        ...
    }
    ```
    
    Die Methoden `E get (int index)`, `E set (int index, E element)` usw. enthalten denselben *Typ-Parameter* wie die Klasse, um anzuzeigen, dass beim Aufruf von `get` ein Element des entsprechenden Typs zurückkommt und bei `set` ein solcher erwartet wird. (Das Funktionsresultat von `set` ist übrigens das Element, das zuvor den Platz an Position `i` in der Liste belegt hatte und jetzt dort entfernt wurde.)
    
    Deklariert man eine Variable vom Typ `ArrayList<String>`, ist `String` ein *Typ-Argument*, das in diesem Kontext dem Parameter `E` zugewiesen wird.
    
    In einer mit `new ArrayList<String>` erzeugten `ArrayList`, funktionieren die oben deklarierten Methoden dann wie `String get(int index)` und `String set(int index, String element)`.
    
    Soweit also alles ziemlich ähnlich zu Arrays.
    
    Ach ja: Und in `String s = get(0)` ist `0` das *Argument* für den Werte-Parameter `index`.

  - **Wrapper-Klassen als Rettung:**  
    Damit Du `ArrayList`-Objekte (und andere Collections) mit Werten elementarer Datentypen benutzen kannst, gibt es in Java *Wrapper-Klassen* `Integer` für `int`, `Character` für `char`, `Double` für `double` usw. Eine Array-Liste ganzer Zahlen würdest Du also deklarieren als `ArrayList<Integer>`.
    
    Die *Wrapper-Klassen* definieren Umwandlungsmethoden `valueOf(…​)` und `intValue()` bzw. `charValue()` usw. je nach Datentyp. Damit kann zwischen Werten dieser Klassen und der elementaren Datentypen hin- und her konvertiert werden.
    
    Die gute Nachricht ist jedoch, dass der Compiler diese Aufrufe fast immer von selbst einfügt, Du Dich also nicht darum zu kümmern brauchst, wie das folgende Beispiel zeigt:
    
    ``` rouge highlight nowrap
    var list = new ArrayList<Integer>();
    int x = 42;
    list.add(42);  // method `add` will be introduced below
    x = list.get(0);
    ```
    
    Wrapper-Klassen brauchst Du übrigens auch nicht extra zu importieren. Du kannst sie einfach benutzen.

  - **Abkürzungsmöglichkeiten bei der Deklaration und Erzeugung:**  
    Wenn Du ein Array deklarierst, schreibst Du den Basistyp oft sowohl in die Typ-Deklaration als auch in die `new`-Anweisung. Mit `ArrayList` könntest Du das analog, aber üblicherweise schreibt man nur das nötige auf. Entweder lässt man das Typ-Argument im `new`-Teil weg (`<>` musst Du trotzdem hinschreiben), oder man verwendet die Typ-Deklaration mit `var`, wo zulässig (also nicht für Instanz-Variablen). So oder muss in der Variablendeklaration das Typ-Argument aber mindestens einmal vorkommen, damit der Compiler den Typ der Variablen herausfinden kann.
    
    ``` rouge highlight nowrap
    ArrayList<Double> list1 = new ArrayList<>();
    
    var list2 = new ArrayList<Double>();  // eher ungebräuchlich
    ```

  - **Argumente im Konstruktor**:  
    Dem Konstruktor von `ArrayList` brauchst Du keine Argumente mitzugeben, Du kannst das aber tun. Zwei Varianten sind hier interessant:
    
    1.  Wenn Du schon weisst, wie gross die `ArrayList` wird, kannst Du diese Grösse als Zahlen-Argument mitgeben. Damit lassen sich bei grossen Listen Array-Vergrösserungsschritte vermeiden, weil von vornherein mehr Speicher bereitgestellt wird.
        
        ``` rouge highlight nowrap
        var myList = new ArrayList<String>(125);
        ```
    
    <!-- end list -->
    
    2.  Wenn Du schon ein *Collection*-Objekt hast, kannst Du das als Argument mitgeben und erhältst eine *neue* `ArrayList` mit allen diesen Elementen. Das ist eine einfache Möglichkeit, um Kopien von Listen zu erhalten.
        
        ``` rouge highlight nowrap
        var otherList = new ArrayList<>(oldList);
        // type argument will be taken from type of `oldList`
        ```

#### 2.4.2. Weitere Operationen auf `ArrayList`

Auf `ArrayList`-Objekten kannst Du noch weitere oft benutzte Operationen aufrufen, die Du für Arrays selbst programmieren müsstest. Hier findest Du eine Auswahl der wichtigsten davon. Mehr Informationen auch über noch mehr Operationen der Klasse `ArrayList` findest Du in der [Java Dokumentation zur Klasse `ArrayList`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ArrayList.html).

Überlege, wie Du die Operationen jeweils selbst programmieren würdest, und welche Laufzeitkomplexitätsklasse Deine Lösungen für allgemeine Fälle hätten, in der Annahme, dass gerade keine Array-Vergrösserung nötig ist.

Da auch die Klasse `ArrayList` keine Magie enthält, fallen die Operationen dort in dieselben Komplexitätsklassen.

Für die Beispiele setze jeweils frisch folgende Liste `lst` voraus mit den Werten \[1, 2, 3, 2\].

<table>
<colgroup>
<col style="width: 25%" />
<col style="width: 25%" />
<col style="width: 37%" />
<col style="width: 12%" />
</colgroup>
<thead>
<tr class="header">
<th>Methode</th>
<th>Beschreibung</th>
<th>Beispiel → <code>lst</code> wird zu …</th>
<th>Laufzeit</th>
</tr>
</thead>
<tbody>
<tr class="odd">
<td><p><code>boolean add (E element)</code></p></td>
<td><p>Hänge <code>element</code> am Ende der Liste an.</p></td>
<td><p><code>lst.add(0)</code> → <code>true</code><br />
<code>lst</code> → [1, 2, 3, 2, 0]</p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="even">
<td><p><code>void add (int index, E element)</code></p></td>
<td><p>Füge <code>element</code> an Position <code>index</code> der Liste hinzu. Verschiebe die Elemente dahinter entsprechend.</p></td>
<td><p><code>lst</code> → [1, 9, 2, 3, 2]</p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="odd">
<td><p><code>boolean remove (int index)</code></p></td>
<td><p>Entferne das Element an der Stelle <code>index</code> aus der Liste. Verschiebe die Elemente dahinter entsprechend.</p></td>
<td><p><code>lst.remove(1)</code> → <code>true</code><br />
<code>lst</code> → [1, 3, 2]</p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="even">
<td><p><code>boolean remove (Object o)</code></p></td>
<td><p>Entferne das erste Element gleich <code>o</code> aus der Liste. Verschiebe die Elemente dahinter entsprechend.</p></td>
<td><p><code>lst.remove(Integer.valueOf(1))</code> → <code>true</code><br />
<code>lst</code> → [2, 3, 2]</p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="odd">
<td><p><code>boolean contains (Object o)</code></p></td>
<td><p>Prüft, ob <code>o</code> in der Liste enthalten ist.</p></td>
<td><p><code>lst.contains(2)</code> → <code>true</code></p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="even">
<td><p><code>int indexOf (Object o)</code></p></td>
<td><p>Sucht ersten Index, an dem <code>o</code> in der Liste enthalten ist.</p></td>
<td><p><code>lst.indexOf(2)</code> → 1</p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="odd">
<td><p><code>int size ()</code></p></td>
<td><p>Anzahl aktuell in der Liste enthaltener Elemente.</p></td>
<td><p><code>lst.size()</code> → <code>4</code></p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="even">
<td><p><code>boolean isEmpty ()</code></p></td>
<td><p>Testet, ob die Liste keine Elemente enthält.</p></td>
<td><p><code>lst.isEmpty()</code> → <code>false</code></p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="odd">
<td><p><code>void clear ()</code></p></td>
<td><p>Entfernt sämtliche Elemente aus der Liste.</p></td>
<td><p><code>lst</code> → [ ]</p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
</tbody>
</table>

**Lösung**

`add(element)`: \\(O(1)\\)  
`add(index, element)`, `remove(index)`,`remove(o)`, `contains(o)`, `indexOf(o)`: \\(O(n)\\)  
`size()` `isEmpty()`, `clear()`: \\(O(1)\\)

Die `boolean` Resultate der die Liste ändernden Funktionen zeigen an, ob der Inhalt der Liste durch die Operation *verändert* wurde. Wenn eine Funktion gar nicht ausgeführt werden kann, z.B. weil der Index ungültig ist, wird eine Exception geworfen.

Wenn Du anstelle eines *Arrays* ein `ArrayList`-Objekt verwendest, stehen Dir augenscheinlich "mächtigere" bzw. "komfortablere" Operationen zur Verfügung. Auf jeden Fall sind es Operationen, auf einem höheren Abstraktionsniveau. Das hilft Programme kürzer zu machen.

Gleichzeitig verstecken diese Operationen hinter der Abstraktion aber auch Details, die man sonst explizit sichtbar gemacht hätte. Du musst deswegen bisweilen auch hinter die Abstraktion schauen, bzw. genau überlegen, was passiert, wie folgendes Beispiel etwas illustriert. Abstraktionen können also gleichzeitig Dinge klarer und unklarer machen. 🧐

Was ist die Ausgabe dieses Programms — und warum?

``` rouge highlight nowrap
ArrayList<Integer> list = new ArrayList<>();
list.add(1);
list.add(2);
list.add(2);
list.add(2);
list.add(2);
list.add(2);
list.add(3);
for (int i = 0; i < list.size(); i++) {
    if (list.get(i) == 2) {
        list.remove(i);
    }
}
IO.println(list.size());
```

**Array oder ArrayList?**

1.  Beantworte für Deine Aufgabe:
    
      - Bleibt der Inhalt der Datenstruktur über die Zeit hinweg unverändert oder zumindest die Anzahl der Elemente?
    
      - Ist die Anzahl der Elemente von vornherein bekannt?
    
      - Müssen auf der Datenstruktur nur einfache Operationen ausgeführt werden, die Du in sehr wenigen Zeilen selbst programmieren kannst oder sehr spezielle Operationen, die Du selbst programmieren musst?
    
      - Ist der Typ der zu speichernden Elemente elementar?

2.  Hast Du die meisten oder alle Fragen mit "Ja" beantwortet? Dann ist vermutlich ein Array das Richtige für Dein Programm. Andernfalls ist vermutlich eine ArrayList besser geeignet.

## 3\. Sets

Arrays und Listen sind einfach verständliche Datenstrukturen. Die Idee einer Liste mit durchnummerierten Plätzen ist aus dem Alltagsleben gut bekannt.

Für manche Anwendungen spielen jedoch Positionen und Reihenfolge von Elementen in einer Ansammlung gar keine Rolle. Ein Index als Platznummer ist dann nicht nötig. Oft genügt es auch, wenn Elemente nur einmalig enthalten sein können und nicht in unterschiedlicher Anzahl, beispielsweise immer dann, wenn man einfach prüfen können möchte, ob bestimmte Objekte in der Sammlung vorhanden sind.

Stelle Dir beispielsweise Eintritts-Tickets zu einer Veranstaltung vor. Von diesen wird ein Code gescannt und es muss geprüft werden, ob der gültig ist, d.h. ob ein Ticket mit diesem Code verkauft wurde und ob dieses Ticket nicht schon benutzt wurde. Müsstest Du das anhand einer Papierdokumentation prüfen, wäre das sicher eine Liste, auf der Du den Code suchen und nachher streichen könntest.

![eingangskontrolle](../_original/w06-listen-sets-maps/resources/eingangskontrolle.png)

Abbildung 3. Ticketkontrolle anhand einer Liste gültiger Codes

In einem Computerprogramm könntest Du die Aufgabe in einer Klasse `Tickets` lösen, die für den Ticket-Verkauf eine Methode `newTicket` und für die Eingangskontrolle eine Methode `checkIn` implementiert. Die *Klasseninvariante* soll dafür sorgen, dass `checkIn` nur dann Erfolg meldet, wenn ein zuvor durch `newTicket` verkauftes Ticket zum ersten Mal verwendet wird.

``` rouge highlight nowrap
import java.util.ArrayList;

class Tickets {
    private final ArrayList<String> validTickets = new ArrayList<>();

    private String randomString() {
        // returns some randomly generated String
    }

    // generate and register a unique string representing a ticket
    public String newTicket() {
        var s = randomString();
        while (validTickets.contains(s)) {
            s = randomString();
        }
        validTickets.add(s);
        return s;
    }

    // allow check-in only if a string generated by `newTicket`
    // is presented for the first time
    public boolean checkIn(String ticket) {
        // remove returns `true` if ticket was found
        return validTickets.remove(ticket);
    }
}
```

Analog zur Papierliste eines Menschen an der Eingangskontrolle verwendet die Klasse `Tickets` in dieser Version eine `ArrayList`. Die Listenstruktur braucht es im Computer aber gar nicht. Keine der hier von `ArrayList` verwendeten Operationen (`contains`, `add`, `remove`) basiert auf der Position bzw. dem Index eines Elements. Jedes Element soll auch höchstens einmal in der Liste enthalten sein.

Die tatsächlich benötigten Operationen passen gut zur mathematischen Struktur *Menge*: Ein Container, der ein Objekt entweder enthält oder eben nicht. Für *Mengen* gibt es drei Grund-Operationen:

  - Ein Objekt hinzufügen,

  - ein Objekt entfernen und

  - prüfen, ob ein Objekt in der Menge enthalten ist.

Die Informatik hat Wege gefunden, solche Operationen mit minimaler Laufzeit umzusetzen, jenseits von alltagstauglichen Werkzeugen wie Listen auf Papier oder Stapeln von Karten. In Java ist eine solche Datenstruktur für Mengen in der Klasse `HashSet` implementiert. (In anderen Programmiersprachen, wie z.B. Python, wird auch einfach der Name `set` verwendet.)

Wenn Du aus der Tabelle von [Listenoperationen oben](#tab_listoperations) alle Operationen weglässt, die mit der *Position eines Elements auf der Liste* zu tun haben, erhältst Du die Operationen, die Du auf einer Menge verwenden kannst.

Anders ist dann eigentlich nur, dass `add` ein Element, das schon in der Menge enthalten ist, nicht ein zweites Mal einfügt. Die Menge bleibt in diesen Fällen einfach unverändert, was durch das Resultat `false` des `add`-Aufrufs angezeigt wird.

Die Spalte mit der asymptotischen Laufzeitkomplexität kannst Du füllen, nachdem Du das [Experiment zum Laufzeitvergleich](#hashset-experiment) weiter unten gemacht hast.

| **Methode**                   | **Beschreibung**                                  | **Laufzeit**           |
| ----------------------------- | ------------------------------------------------- | ---------------------- |
| `boolean add (E element)`     | Füge `element` der Menge hinzu.                   | \\(O(\\)       \\()\\) |
| `boolean remove (Object o)`   | Entferne das Element gleich `o` aus der Menge.    | \\(O(\\)       \\()\\) |
| `boolean contains (Object o)` | Prüft, ob `o` in der Menge enthalten ist.         | \\(O(\\)       \\()\\) |
| `int size ()`                 | Anzahl aktuell in der Menge enthaltener Elemente. | \\(O(\\)       \\()\\) |
| `boolean isEmpty ()`          | Testet, ob die Menge keine Elemente enthält.      | \\(O(\\)       \\()\\) |
| `void clear ()`               | Entfernt sämtliche Elemente aus der Menge.        | \\(O(\\)       \\()\\) |

Weil diese Operationen aber gleich aufgerufen werden, kannst Du in der [Klasse `Tickets` oben](#class_tickets) die Deklaration der Instanzvariablen einfach ersetzen durch:

``` rouge highlight nowrap
private final HashSet<String> validTickets = new HashSet<>();
```

Analog zur Deklaration und Instanziierung einer `ArrayList` wird in Java so eine Variable `validTickets` vom Typ eines `HashSet` mit Typ-Argument `String` deklariert und ein neu erzeugtes Objekt dieses Typs als Wert zugewiesen.

`HashSet` bietet weniger Operationen an als `ArrayList` und weniger Information: kein Index, keine Position bzw. Reihenfolge der Elemente. Im Gegenzug können die von `Tickets` verwendeten Operationen deutlich schneller ausgeführt werden. Du kannst das ausprobieren, indem Du die `Tickets`-Implementierungen mit `ArrayList` bzw. `HashSet` mit vielen (mehr als 100'000) einzelnen Tickets ausprobierst. Du kannst aber auch die Bibliotheksdatenstrukturen direkt in der folgenden Aufgabe untersuchen.

**Experiment zum Laufzeitvergleich**

Mache folgendes Experiment, um die Laufzeit der Operationen von `HashSet` und `ArrayList` zu vergleichen:

``` rouge highlight nowrap
void main () {
    var n = 100_000;
    var numbers = new ArrayList<Integer>();
    for (int i = 0; i < n; i++) {
        numbers.add(i);
    }
    IO.println("starting search...");
    long start = System.currentTimeMillis();
    int c = 0;
    for (int i = 0; i < n; i++) {
        if (numbers.contains(i)) {
            c++;
        }
    }
    long end = System.currentTimeMillis();
    IO.println("...done. Found " + c + " elements in " + (end - start) + " ms.");
}
```

Dieses Programm füllt eine `ArrayList` mit den Zahlen von 0 bis 100'000. Anschliessend prüft es für jede dieser Zahlen, ob sie tatsächlich in der Liste enthalten ist, was natürlich der Fall ist.

1.  Wie lange braucht dieser zweite Teil ungefähr? Wenn Du findest, das Programm braucht zu wenig Zeit für eine Einschätzung, verwende für `n` den Wert 200'000.

2.  Wie lange braucht dasselbe Programmstück, wenn Du jetzt den Wert von `n` verdoppelst? Was kannst Du daraus für die asymptotische Komplexitätsklasse der Laufzeit schliessen? Stimmt das mit Deinen Erwartungen überein?

3.  Ersetze jetzt `ArrayList` durch `HashSet`. Du brauchst sonst nichts am Programm zu ändern (ausser der `import`-Anweisung).
    
    Wiederhole das Experiment sowohl mit dem ursprünglichen Wert von `n` als auch mit dem doppelten davon. Was beobachtest Du?
    
    Was kannst Du daraus über das Laufzeitverhalten der `HashSet`-Operation `contains` ableiten?

4.  Kannst Du das Experiment verändern, um auch etwas über die Laufzeit von `add` und `remove` bei `HashSet` herauszufinden?
    
    Ergänze in der Tabelle oben mit den `HashSet`-Operationen die asymptotischen Komplexitätsklassen. Nutze dazu, was Du in den Aufgaben hier herausgefunden hast.

So ein `HashSet` könntest Du beispielsweise auch verwenden, wenn Du herausfinden möchtest, wie viele verschiedene Wörter in einem Text vorkommen. Dann genügt es, ein Programm zu machen, das alle Wörter dort einfügt. Da ja jedes Element nur "enthalten sein" aber nicht "mehrfach vorkommen" kann, genügt das, bzw. braucht es keinen Test zuvor, ob das Wort schon in der Menge ist.

Die Grösse der Menge entspricht am Ende gerade der Anzahl verschiedener Wörter.

**`ArrayList` oder `HashSet`?**

Eine wichtige frühe Entscheidung beim Programmieren ist, wie die vom Programm zu bearbeitenden Daten im Speicher repräsentiert werden sollen. Als *Container*- oder *Sammlungs*-Datenstrukturen haben *Listen* und *Mengen* einiges gemeinsam. Die Programmlaufzeit kannst Du jedoch eventuell deutlich beeinflussen, indem Du die eine oder die andere Datenstruktur wählst.

Im Alltag sind *Listen* ein gängiges Werkzeug für nahezu alle "Datensammlungsaufgaben". Du solltest Dich davon aber nicht allzu sehr beeinflussen lassen, denn im Computerspeicher ergeben sich andere Möglichkeiten, als mit Papier und Stift. Insbesondere die nötige Laufzeit, um ein Element zu finden, bzw. um herauszufinden, dass es nicht enthalten ist, liegt in einer anderen kleineren Komplexitätsklasse, wenn Du eine reine *Mengen-Datenstruktur* verwenden kannst.

Überlege also für die Aufgabe, die Du lösen musst:

1.  Ist für die in der Sammlung zu speichernden Elemente eine bestimmte Anordnung (Reihenfolge) wichtig?

2.  Braucht die Lösung Deiner Aufgabe unbedingt *andere* Operationen als
    
      - Elemente *hinzuzufügen*,
    
      - zu *entfernen*,
    
      - zu testen, ob ein bestimmtes Element *enthalten* ist, und
    
      - allenfalls die Möglichkeit etwas *mit allen Elementen* zu tun?
        
        (Verschiedene Techniken, wie Programme auf alle Elemente in einer Sammlung zugreifen können, wirst Du in einer der folgenden Wochen genauer kennenlernen.)

3.  Müssen einzelne Elemente *mehrfach* in die Sammlung eingefügt werden können?

Wenn Du alle die Fragen mit "Nein" beantwortest hast, ist es meist sinnvoll, ein `HashSet` zu verwenden. Andernfalls hast Du vermutlich ein Argument gefunden, warum Du eine `ArrayList` brauchst.

**Bemerkung 1**: Wenn Du nur sehr wenige Elemente (\~10) speichern musst, kann es sinnvoll sein, in jedem Fall eine `ArrayList` zu verwenden, denn die asymptotische Komplexität macht ja keine Aussage für kleine Probleme.

**Bemerkung 2**: Wenn die einzige Frage, die Du mit "Ja" beantwortet hast, die dritte Frage ist, solltest Du ein Lösungsmuster mit einer `HashMap` in Betracht ziehen, dass Du [im nächsten Abschnitt](#maps) findest.

Welche Anwendungen für so ein `HashSet` fallen Dir sonst noch ein?

Ein spezieller Datentyp für *Mengen* sollte natürlich auch die eigentlichen typischen Mengen-Operationen kennen: *Vereinigung*, *Durchschnitt* und *Differenz*.

Diese Operationen lassen sich mit drei weiteren Methoden nachbilden, die sowohl für `HashSet` als auch für `ArrayList` vorhanden sind. Als Argument kannst Du ebenfalls wahlweise eine dieser Klassen verwenden.

  - `addAll` fügt alle Elemente hinzu, die in der als Argument angegebenen Sammlung enthalten sind (Vereinigung),

  - `retainAll` entfernt alle Elemente, die nicht in der als Argument angegebenen Sammlung enthalten sind, (Durchschnitt) und

  - `removeAll` entfernt alle Elemente, die auch in der als Argument angegebenen Sammlung enthalten sind (Differenz).

## 4\. Maps

Eine dritte wichtige Art von Objekt-Sammlungen basiert auf der gleichen Technik wie `HashSet`, erlaubt Dir aber noch zusätzliche Information mit den Elementen zu verbinden.

Diese Datenstruktur lässt sich für alle möglichen Arten von *Verzeichnissen* brauchen, bei denen Informationen mit einem *Schlüssel* gefunden werden sollen. Auch solche Datenstrukturen sind allgemein üblich, in Python beispielsweise unter dem Namen *Dictionary*.

Beispiele aus dem Alltag sind Wörterbücher, Lexika, Telefonbücher etc.

**Beispiel**:  
Bei den [SmartHome-Aufgaben](../w04-objekte-verbinden-kapseln/vertiefungsaufgaben.html#_smart_home) mussten unter anderem Räume anhand ihres Namens gesucht werden. Auch die Lampen haben Namen. Wenn Dein Programm eine Operation auf der "Ceiling-Lamp" in der "Hallway" ausführen soll, muss es zuerst mit einer sequenziellen Suche nach dem Raum "Hallway" und dann dort nach der "Ceiling-Lamp" suchen. Für das Mengengerüst dieser Aufgabe ist das kein grosses Problem, aber Du kannst Dir sicher Aufgaben ausdenken, bei denen es sehr viel mehr Objekte gibt, die man absuchen müsste. (Im Übrigen: [Der Buckingham Palace hat 775 Räume…​](https://www.google.com/url?sa=t&source=web&rct=j&opi=89978449&url=https://www.royal.uk/royal-residences-buckingham-palace&ved=2ahUKEwirhZ3kis-QAxU_0AIHHTehOpIQFnoECBkQAQ&usg=AOvVaw1yN-fTSwZpjSDOqw0Oq8m4))

Eine wesentlich elegantere Lösung wäre es, ein Verzeichnis zu haben, das zu den Namen direkt die benötigten Objekte liefert. Du könntest sogar Raum- und Lampennamen zu einem String kombinieren (z.B. mit `key = roomName + "/" + lampName`) und dann in einem "Lampenverzeichnis" mit diesem Namen suchen, um das Lampen-Objekt zu erhalten.

Mit einer `HashMap` kannst Du genau so etwas programmieren:

``` rouge highlight nowrap
HashMap<String, Lamp> lampDirectory = new HashMap<>();

// fill the map with many method calls like this:
lampDirectory.put("Hallway/Ceiling-Lamp", hallway.lamp[0]);

// to find a certain `Lamp` by name use
Lamp l = lampDirectory.get("Hallway/Ceiling-Lamp");
```

Gerade am Anfang des Beispiels siehst Du, dass der Typ `HashMap` zwei Typ-Argumente braucht: Je eines für den Typ der *Schlüssel* und den der damit assoziierten *Werte*. `lampDirectory` im Beispiel oben assoziiert also `String` mit `Lamp`-Objekten.

Eine solche `HashMap` assoziiert mit einem "Schlüsselwert", der nur einmal vorhanden sein kann, wie in einem `HashSet`, einen weiteren Wert. Man spricht auch von einem "Key-Value-Store", weil Paare aus Schlüsseln und zugehörigen Werten gespeichert werden.

So wie die `containsKey`-Methode des `HashSet` sehr schnell prüfen kann, ob ein Schlüssel in der Menge enthalten ist, kann die `get`-Methode der `HashMap` sehr schnell den zugehörigen Wert finden. Ist der Schlüssel nicht vorhanden, ist das Resultat von `get` der Wert `null`.

Mit der Methode `put(K key, V value)` kannst Du Einträge der `HashMap` hinzufügen oder vorhandene ändern.

Die Methoden `size`, `isEmpty` und `clear` funktionieren gleich wie bei `ArrayList` und `HashSet`.
