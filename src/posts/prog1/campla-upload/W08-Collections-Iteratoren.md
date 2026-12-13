# W08-Collections-Iteratoren – Uebersicht

## [Woche 8: Collections und Iteratoren](https://prog1.pages.fhnw.ch/2026hs/docs/w08-collections-iteratoren/)

[**](index.pdf)

Wenn ein Programm etwas mit allen Elementen in einem Array oder in einer `ArrayList` tun soll, kann es über die Indexwerte alle Elemente einzeln erhalten. Nicht alle Sammlungsobjekte bieten aber diese Möglichkeit an. Ein `HashSet` beispielsweise kennt keine Indizierung.

Für solche Anwendungsfälle gibt es in allen Sammlungsklassen *Iteratoren*. Die kannst Du je nach Bedarf direkt benutzen oder indirekt mit einer *for-each-Anweisung*.

### Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ die `toArray`-Methode von Sammlungs-Klassen kennen und situationsgerecht benutzen.

  - …​ das Konzept von *Iteratoren* und dessen Umsetzung in Java verstehen und nutzen, sowie Programme analysieren können, die das tun.

  - …​ die *for-each*-Form der `for`-Anweisung in Java situationsgerecht einsetzen.

  - …​ verstehen, wie *for-each*-Anweisungen basierend auf *Iteratoren* arbeiten und so Fallstricke vermeiden.

  - …​ die Datenstruktur `LinkedList` zusammen mit der asymptotischen Laufzeitkomplexität ihrer wichtigsten Operationen kennen.

  - …​ zwischen verschiedenen *Listen*- und *Mengen*-Datentypen mit geeigneten Kriterien begründet auswählen bzw. eine von anderen getroffene Wahl kritisch hinterfragen.

### Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

3.  Gemeinsame Diskussion von Lösungsansätzen zur [Vertiefungsaufgabe "Text-Analyse"](vertiefungsaufgaben.html#text-analysis)

### Zusätzliches Material

[Java-Projekt *Collections* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/63e8bf94-054b-442b-817e-e3725a1c617c/accept)

---

# W08-Collections-Iteratoren – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w08-collections-iteratoren/lernprogramm.html)

[**](lernprogramm.pdf)

### 1\. Operationen mit allen Elementen einer Collection

Viele Anwendungen von *Sammlungsobjekten* oder *Collections* müssen irgendwann etwas mit jedem einzelnen Objekt in der Sammlung machen oder zumindest mit einem Teil davon. In diesen Fällen braucht es eine Möglichkeit, die Elemente eines nach dem anderen herauszuholen. Sei das, um ein Element mit einer bestimmten Eigenschaft zu suchen, alle (oder z.B. die ersten 100) Elemente in einer Benutzerschnittstelle darzustellen oder eine Berechnung damit zu machen (z.B. den gesamten Stromverbrauch im Smart Home zu berechnen) etc.

Bei einer Liste kann man das selbst programmieren, indem man die Elemente einzeln über ihren Index mit der `get`-Methode bezieht. Bei Mengen besteht diese Möglichkeit aber nicht.

Im Java Collection Framework gibt es zwei grundsätzliche Lösungsansätze, die für alle *Collection*-Objekte funktionieren:

  - `toArray`-Methode

  - `Iterator`-Objekte

#### 1.1. `toArray`

Die Methode `toArray` tut, was der Name sagt: Sie kopiert alle Elemente einer Collection in ein Array. Bei Listen werden Reihenfolge und Positionen der Elemente beibehalten. Bei Mengen werden die Elemente in einer nicht festgelegten Reihenfolge im Array abgelegt.

Bei grossen Datenmengen muss man sich gut überlegen, ob man tatsächlich eine komplette Kopie der *Collection* herstellen möchte. Andererseits, wenn man sowieso eine Kopie braucht, kann `toArray` eine gute Möglichkeit dafür sein, gerade wegen der Einfachheit und Effizienz von Arrays.

An dieser Stelle ist Java ein wenig umständlich zu benutzen. Am einfachsten hältst Du Dich konsequent an folgendes Muster:

``` rouge highlight nowrap
MyBaseType[] myArray = myCollection.toArray(MyBaseType[]::new);
```

Dabei steht

  - `MyBaseType` für den Element-Typ

  - der Collection `myCollection`,

  - deren Werte in das Array `myArray` mit Basistyp `MyBaseType` kopiert werden sollen.

**🤓 Genau genommen …**

Verwende die Schreibweise `MyBaseType[]::new`, auch wenn Du sie jetzt noch nicht genau verstehst. Sie ist Teil der Java-Mechanismen für *funktionales Programmieren*. Im Modul *Programmieren 2* lernst Du damit allgemein umzugehen.

Es braucht ein solches Argument in der `toArray`-Methode nur, weil die Java-Bibliothek von sich aus kein Array mit dem richtigen Basistyp erzeugen kann. Das Problem ist, dass die Collection-Objekte in Java nicht auf den Typ-Parameter zugreifen können. Der einfache Aufruf von `toArray()` ohne Parameter liefert daher nur ein Array mit dem unspezifischen Basistyp `Object`. Damit lässt sich nur wenig anfangen.

Eine ältere (nicht mehr empfohlene) Variante ist, dass Du der `toArray`-Methode bereits ein Array mit dem richtigen Basistyp mitgibst.

Wenn das mitgegebene Array zu klein für alle Elemente der Collection ist, erzeugt `toArray` ein neues Array mit demselben Basistyp. Wenn das mitgegebene Array genug Platz bietet für alle Elemente, wird es direkt benutzt, d.h. mit den Elementen aus der *Collection* gefüllt. Wenn das Array mehr Plätze enthält, wird an der ersten unbenutzten Stelle `null` eingesetzt und der Rest bleibt unverändert:

``` rouge highlight nowrap
ArrayList<Integer> list = new ArrayList<>();
list.add(7);
list.add(7);
Integer[] arr = new Integer[]{1,1,1,1,1};
list.toArray(arr); // führt dazu, dass arr = {7, 7, null, 1, 1}
```

Es empfiehlt sich, diese Situation zu vermeiden und entweder ein Array der Grösse 0 als Argument anzugeben oder eines in der genau passenden Grösse.

Empfohlen ist aber die am Anfang gezeigte Variante.

**Aufgabe**

Betrachte als konkretes Beispiel die Klasse `Room` aus der [Smart Homes Aufgabe](../w04-objekte-verbinden-kapseln/vertiefungsaufgaben.html#_smart_home). Ändere darin den Typ der Instanzvariablen `lamps` von `Lamp[]` zu einer `ArrayList` oder zu einem `HashSet`. Spielt es für diese Anwendung eine Rolle, was für eine *Collection*-Klasse Du verwendest?

Sorge nun dafür, dass die `Room`-Klasse wieder funktioniert, ohne dass Du sonst etwas an den Klassen aus der Aufgabe zu verändern brauchst. Dazu musst Du an drei Stellen etwas ändern. Deine Entwicklungsumgebung (bzw. der Compiler) zeigt Dir mit Fehlermeldungen an, wo das ist.

Verwende in der Methode `getLamps` die `toArray`-Methode nach dem gezeigten Muster.

Diese Änderung führt gegenüber der vorherigen Version zwei zusätzliche Kopierschritte ein. Das braucht etwas Laufzeit. Hat dieser Zusatzaufwand einen Vorteil, der ihn ggf. rechtfertigt?

**Lösung**

``` rouge highlight nowrap
class Room {
    private String name;
    private ArrayList<Lamp> lamps;

    public Room(String name, Lamp[] lamps) {
        this.name = name;
        this.lamps = new ArrayList<>(lamps.length);
        for (int i = 0; i < lamps.length; i++) {
            this.lamps.add(lamps[i]);
        }
        // Alternative: this.lamps = new ArrayList<>(Arrays.asList(lamps));
    }
    ...
    public Lamp[] getLamps() {
        return lamps.toArray(Lamp[]::new);
    }
    ...
    public String toString() {
        return name + " (" + lamps.size() + " lamps)";
    }
}
```

Für diese Anwendung spielt die Wahl der *Collection*-Klasse kaum eine Rolle: Die Reihenfolge der Lampen ist unwichtig und es wird nicht über einen Index auf einzelne Lampen zugegriffen. Ein `HashSet` hätte den Vorteil, dass dieselbe Lampe nicht versehentlich mehrfach im Raum enthalten sein kann.

Dass der Konstruktor und die `getLamps`-Methode jeweils eine Kopie machen, hat nebenbei den Vorteil, dass die Originalliste im `Room`-Objekt versteckt bleibt und so vor versehentlicher unbemerkter Veränderung durch Client Code geschützt ist.

**`toArray` und Wrapper-Klassen**  
`toArray` bietet leider keine Unterstützung beim Umgang mit den Wrapper-Klassen der elementaren Datentypen. Du kannst also nicht einfach ein `int[]` aus einer `ArrayList<Integer>` bekommen, sondern nur ein `Integer[]`.

#### 1.2. Iteratoren

Vor allem bei grossen Collections möchte man nicht immer, dass der ganze Inhalt im Speicher kopiert wird, wenn man einfach ein Element nach dem anderen "herausholen" und verarbeiten will.

Dazu müsste man den Collection-Objekten beispielsweise eine Methode `nextElement()` hinzufügen. Die könnte dann immer wieder aufgerufen werden und würde jedes Mal ein anderes Element der Collection als Resultat liefern.

Damit das funktioniert, muss die Collection in einer Instanzvariable speichern, welche Elemente schon zurückgegeben wurden. Bei einer Liste könnte das einfach ein Index in die Liste sein (s. [Abbildung 1](#collection_nextelement)).



Abbildung 1. **Client einer Collection mit Methode `nextElement`**

Ein wesentlicher Vorteil eines solchen *elementweisen* Lesens wäre, dass man je nach Anwendungszweck auch gar nicht alle Elemente zu lesen braucht. Eine einfache Suche könnte (und sollte) ja enden, sobald das Ergebnis feststeht, also beispielsweise ein gesuchter Wert gefunden wurde. Für eine spätere neue Suche müsste dann die interne Variable `nextElem` der Collection explizit zurückgesetzt werden. Sonst würde diese neue Suche an der Stelle fortgesetzt, an der ein früherer Lese-Prozess zufällig aufgehört hat.

Eine Fehlerquelle ist dann, dass das Zurücksetzen vergessen werden kann. [Abbildung 2](#collection_two_clients) zeigt eine weitere Gefahr: Mehrere Clients stören sich gegenseitig beim Lesen, falls sie wechselweise Elemente aus der Collection lesen. Dann erhalten sie jeweils nur einen Teil der Elemente.



Abbildung 2. **Mehrere (kooperierende) Clients einer Collection mit Methode `nextElement`**

Die Situation ist vergleichbar mit mehreren Personen, die versuchen alle ein und dasselbe Buch zu lesen, wobei immer eine Person das Buch weglegt, nachdem sie einige Seiten gelesen hat und dann jemand anderes einige Seiten liest, bevor die erste Person weiterlesen möchte.

Mit einer `nextElement`-Methode, wie oben skizziert, wäre das dann so, als ob jede Person die gelesenen Seiten aus dem Buch herausreisst, um später jeweils einfach die verbliebenen Seiten weiterlesen zu können. Wenn da nun zwischenzeitlich Andere weitergelesen haben, werden einige Seiten fehlen.

Um solche Probleme zu vermeiden, hat man für Bücher auf Papier *Lesezeichen*, die man zwischen die Buchseiten legen kann, dort wo man später weiterlesen möchte. Jede Person kann ein eigenes solches Lesezeichen haben, oder sogar mehrere.

Übertragen auf unsere Datenstrukturen heisst das, dass wir die *Collection*, welche die Daten enthält (das *Buch*) und die jeweils *aktuelle Leseposition* (das *Lesezeichen*) auf separate Objekte aufteilen müssen. Da so ein *Lesezeichenobjekt* meist dazu verwendet wird, über die Elemente der *Collection* zu *iterieren*, heissen diese zusätzlichen Objekte meist *Iterator*. Jeder Client kann dann einen eigenen Iterator benutzen (s. [Abbildung 3](#iterator_two_clients)).



Abbildung 3. **Clients mit je einem eigenen `Iterator`**

Iterator-Objekte sind über ihre Klasseninvarianten mit der Collection verbunden, über die sie iterieren. Einen neuen Iterator erhält man deswegen von der jeweiligen Collection über die Methode `iterator()`.

Iterator-Objekte selbst implementieren eine Methode `next()`, die jeweils das *nächste* Element aus der zugrundeliegenden *Collection* zurückgibt.

Wurden bereits alle Elemente mit einem Iterator abgeholt, funktioniert der nicht mehr. Weitere Aufrufe von `next()` führen dann zu einer *Exception* (`NoSuchElementException`).

Um diese Exception zu vermeiden, sollte vor einem Aufruf von `next()` mit der Methode `hasNext()` getestet werden, ob noch ein weiteres Element vorhanden ist, das der Iterator lesen kann.

Betrachte als Beispiel eine neue Methode `getActualPowerConsumption`, die den aktuellen Stromverbrauch aller eingeschalteten Lampen in einem `Room` berechnet. Mit einem `Iterator` programmiert, funktioniert das, egal ob die Lampen des Raums in einer `ArrayList` oder in einem `HashSet` gespeichert sind.

``` rouge highlight nowrap
public double getActualPowerConsumption() {
    double p = 0;
    var it = lamps.iterator();
    while (it.hasNext()) {
        Lamp l = it.next();
        if (l.isOn()) {
            p += l.getPowerConsumption() * l.getBrightness();
        }
    }
    return p;
}
```

**Aufgabe**

Programmiere für Deine `Room`-Klasse eine neue Methode `Lamp energySavingLamp()`, welche die Lampe des Raums zurückgibt, die den geringsten Stromverbrauch hat. Der aktuelle Zustand (eingeschaltet, Helligkeit) spielt dabei keine Rolle.

Für Räume ganz ohne Lampen soll das Resultat `null` sein.

Verwende einen `Iterator` für Deine Lösung.

**Lösung**

``` rouge highlight nowrap
public Lamp energySavingLamp() {
    if (lamps.isEmpty()) {
        return null;
    } else {
        var it = lamps.iterator();
        Lamp minLamp = it.next();
        while (it.hasNext()) {
            Lamp l = it.next();
            if (l.getPowerConsumption() < minLamp.getPowerConsumption()) {
                minLamp = l;
            }
        }
        return minLamp;
    }
}
```

#### 1.3. `for`-each-Anweisung

Iteratoren kannst Du wie gezeigt direkt benutzen. Die `iterator()`-Methode eines Sammlungsobjekts liefert immer wieder ein neues `Iterator`-Objekt. Jeder `Iterator` liefert dann mit der Methode `next()` schrittweise die einzelnen Elemente.

Diese Möglichkeit ist vor allem dann interessant, wenn Dein Programm genaue Kontrolle darüber braucht, wann jeweils das nächste Element verarbeitet werden muss oder wann es keine weiteren Elemente mehr benötigt.

Wird aber nur eine einfache Iteration über *alle* Elemente einer Sammlung benötigt, kannst Du anstelle der `while`-Anweisung auch eine spezielle Form der `for`-Anweisung verwenden, die auch als *for-each-Anweisung* bezeichnet wird. Die versteckt einfach den aber trotzdem vorhandenen `Iterator` und die Operationen darauf.

Anstelle von:

``` rouge highlight nowrap
var it = collection.iterator();  // instead of `it` some anonymous name is used
while (it.hasNext()) {
    var x = it.next();
    // do something with `x`
}
```

schreibst Du dann:

``` rouge highlight nowrap
for (var x : collection) {
    // do something with `x`
}
```

**🤓 Genau genommen …**

Tatsächlich passiert im Hintergrund genau das, was das obere Programm mit der `while`-Anweisung zeigt, denn der Compiler übersetzt die `for-each`-Anweisung intern in diese Form. Das wird nachher noch wichtig werden.

Die Programmiersprache ist an dieser Stelle quasi erweiterbar: Objekte irgendwelcher Sammlungsklassen, die einen `Iterator` bereitstellen, können mit der `for-each`-Anweisung verwendet werden.

Die Methode `getActualPowerConsumption` in `Room` lässt sich so verkürzen zu:

``` rouge highlight nowrap
public double getActualPowerConsumption() {
    double p = 0;
    for (Lamp l : lamps) {
        if (l.isOn()) {
            p += l.getPowerConsumption() * l.getBrightness();
        }
    }
    return p;
}
```

Wie schon bei den dreiteiligen `for`-Anweisungen wie `for (int i = 0; i < n; i++)` gilt auch für die *for-each-Anweisung*, dass sie in Java keinerlei technischen Vor- oder Nachteil gegenüber dem ausformulierten gleichwertigen Programm mit `while` hat. Der Java-Compiler generiert jeweils identischen Byte-Code. Du kannst Dich also ohne Rücksicht auf Performance-Überlegungen für die Schreibweise entscheiden, die Deinem Lösungsansatz entspricht.

Die *for-each-Anweisung* lässt sich auch zusammen mit Arrays verwenden. Dabei ist dann ebenfalls  
`for (var x : arr) { …​ }` eine Kurzfassung für  
`for (int i = 0; i < arr.length; i++) { var x = arr[i]; …​ }`.  
Auch hier ist der erzeugte Byte-Code in beiden Varianten praktisch identisch, wobei allerdings die Indexvariable einen versteckten Namen hat und deswegen für Dein Programm nicht sichtbar ist.

**Syntactic Sugar**

Derartige Sprachkonstrukte, die es ermöglichen, ein häufig benötigtes Muster auf eine kürzere Art zu notieren, ohne dass sich deswegen etwas am ausgeführten Programm verändert, nennt man *Syntactic Sugar*. (Syntax-Elemente, die das Programmieren etwas versüssen sollen.) Meist sind sie durch eine Übersetzung in ein gleichwertiges ausführlicheres Programm definiert, so wie die verschiedenen Varianten der `for`-Anweisungen in der Sprache Java.

Würde es diese Anweisungen in der Sprache nicht geben, wäre Java immer noch genauso mächtig, was die formulierbaren Programme angeht. *Syntactic Sugar* kann aber helfen, den Lösungsansatz direkter und kompakter zu beschreiben. Umgekehrt sollte man darauf verzichten, wenn das Programm Elemente der ausführlichen Form braucht, um zu funktionieren.

Es ist also *keine* gute Idee, auch wenn man es oft sieht, zu schreiben:

``` rouge highlight nowrap
int[] arr = ...;
int value = ...;
...
int index = 0;
for (var x : arr) {
    if (x == value) {
        break;  // bad style anyway
    }
    index++;
}
// do something with index
```

Dieses Programm berechnet die Indexvariable zweimal parallel: Einmal explizit programmiert und einmal versteckt in der *for-each-Anweisung*. Es macht daher mehr Rechenschritte als das gleichwertige explizit formulierte Programm:

``` rouge highlight nowrap
int[] arr = ...;
int value = ...;
...
int index = 0;
while (index < arr.length && arr[index] != value) {
    index++;
}
// do something with index
```

### 2\. Konfliktpotenzial: Lesen und Ändern

#### 2.1. ConcurrentModificationException

Wie könntest Du ein Programm schreiben, das aus einer Collection `numbers` mit ganzen Zahlen all jene entfernt, die durch 2 teilbar sind?

Eine naheliegende Lösung wäre:

``` rouge highlight nowrap
for (Integer x : numbers) {
    if (x % 2 == 0) {
        numbers.remove(x);
    }
}
```

Was passiert?

Um genauer zu verstehen, worin das Problem liegt, schau Dir die *ausführlich geschriebene* Version dieses Programms an:

``` rouge highlight nowrap
var it = numbers.iterator();
while (it.hasNext()) {
    Integer x = it.next();
    if (x % 2 == 0) {
        numbers.remove(x);
    }
}
```



Abbildung 4. **`Iterator` auf `ArrayList`, die blauen Pfeile zeigen die Wirkung des `remove`-Aufrufs mit dem Element 4**

[Abbildung 4](#iterator_remove_failure) zeigt, was im Speicher passiert, wenn man das Programm mit einer Liste ausführt, welche die Zahlen \[1, 3, 4, 6, 5, 9\] enthält.

Die erste gerade Zahl ist die 4 an Indexposition 2. Wird die aus der Liste per Aufruf von `remove` entfernt, rutschen alle Elemente dahinter um einen Platz nach vorne. Die 6 von Platz 3 landet dabei auf Platz 2 und die 5 von Platz 4 auf Platz 3.

Würde der Iterator diese Veränderung nicht bemerken, gäbe der nächste Aufruf von `next()` das Element 5 zurück. Die (gerade) 6 wird einfach ausgelassen (und deswegen auch nicht aus der Liste entfernt).

Durch die Veränderung der Liste wird die Klasseninvariante des Iterators zerstört. Dessen Variable `nextIndex` bezeichnet nicht mehr das nächste zurückzugebende Element, sondern das übernächste.

Abhilfe wäre möglich, wenn die Liste alle auf ihr aktiven Iteratoren über den Aufruf der `remove`-Operation informieren würde. Das würde voraussetzen, dass die Liste alle aktiven Iteratoren "kennt", was aber nicht der Fall ist.

Grundsätzlich ist nicht garantiert, dass ein Iterator weiterhin korrekt funktionieren wird, nachdem die zugrundeliegende Collection verändert wurde. In den meisten Fällen wird ein Iterator solche Veränderungen seit dem letzten Iterator-Aufruf bemerken und daraufhin den Betrieb einstellen. Das wird dann durch eine `ConcurrentModificationException` signalisiert. Die Aussage davon: Zwischen zwei Aufrufen des Iterators wurde seine Grundlage, die Datenstruktur, *über die er iteriert*, verändert.

Die `ArrayList` aus dem Beispiel wirft diese Exception tatsächlich schon beim nächsten Aufruf von `next()`. Verlass Dich aber nicht darauf, dass der Fehler immer so auffällt: Wird z.B. aus der Liste \[1, 3, 4, 6\] die 4 entfernt, liefert `hasNext()` gleich danach `false`. Die Schleife endet dann ohne Exception und die 6 bleibt einfach in der Liste.

#### 2.2. Remove-Methode im Iterator

Lässt sich also die Aufgabe, alle geraden Zahlen aus einer Sammlung zu entfernen gar nicht mit einem Iterator lösen?

Um solche Abläufe doch programmieren zu können, hat man den `Iterator`-Objekten eine eigene Methode `remove()` hinzugefügt. Damit kann man jeweils genau das zuletzt mit `next()` bezogene Element aus der Sammlung entfernen, über die dieser Iterator gerade läuft.

Falls es gleichzeitig auch noch andere Iteratoren auf derselben Collection gibt: Die haben Pech und merken wieder nur, dass der Inhalt der Collection verändert wurde und hören auf zu funktionieren.

Die oben gestellte Aufgabe lässt sich so aber lösen:

``` rouge highlight nowrap
Iterator<Integer> it = numbers.iterator();
while (it.hasNext()) {
    if (it.next() % 2 == 0) {
        it.remove();
    }
}
```

Beachte, dass sich die Funktionsweise von `remove` eindeutig auf den vorangegangenen Aufruf von `next` bezieht (Aufrufe von `hasNext` dazwischen sind erlaubt). Du darfst also `remove` nicht aufrufen, bevor überhaupt einmal `next` aufgerufen wurde. Genauso ist es nicht erlaubt, zweimal hintereinander `remove` aufzurufen, ohne einen Aufruf von `next` dazwischen. [Abbildung 5](#iterator_remove_states) zeigt das in einem Zustandsdiagramm.



Abbildung 5. **Zustandsdiagramm: Wann darf `remove` auf einem Iterator aufgerufen werden?**

**🤓 Genau genommen …**

Die hier beschriebenen `Iterator`-Methoden gibt es sowohl für Mengen als auch für Listen. Iteratoren auf Listen (vom Typ `ListIterator`) können jedoch noch mehr. Unter anderem kann man sie nicht nur vorwärts bewegen, sondern auch rückwärts.

### 3\. Linked List

Listen kann man auf verschiedene Arten im Speicher ablegen. Ausser Arrays als Basis zu verwenden, kann man auch einzelne Knoten zu einer *verlinkten Liste* zusammenhängen. [Abbildung 6](#simply_linked_list) zeigt ein Beispiel für so eine Liste mit 6 Elementen sowie einem Iterator, der bereits die ersten beiden Elemente der Liste zurückgegeben hat.



Abbildung 6. **Verkettete Liste mit sechs Elementen und einem Iterator**

Eine solche Liste findet sich ebenfalls im *Java Collection Framework* als `LinkedList`. Tatsächlich sind dort die Knoten in beiden Richtungen miteinander verlinkt, wie das [Abbildung 7](#double_linked_list) andeutet.



Abbildung 7. **Struktur einer doppelt verketteten Liste**

*Linked Lists* lassen sich genauso benutzen wie Listen auf Array-Basis. In beiden Fällen haben die enthaltenen Elemente eine erkennbare und beeinflussbare Reihenfolge und es kann per Index auf die Plätze zugegriffen werden.

Allerdings gibt es Unterschiede im Laufzeitverhalten. Überlege, wie Du die einzelnen Operationen implementieren würdest und ergänze die nachfolgende Tabelle.

Für die Beispiele setze jeweils frisch folgende Liste `lst` voraus mit den Werten \[1, 2, 3, 2\].

<table>
<colgroup>
<col style="width: 25%" />
<col style="width: 25%" />
<col style="width: 37%" />
<col style="width: 12%" />
</colgroup>
<tbody>
<tr class="odd">
<td><p><strong>Methode</strong></p></td>
<td><p><strong>Beschreibung</strong></p></td>
<td><p><strong>Beispiel → lst wird zu …</strong></p></td>
<td><p><strong>Laufzeit</strong></p></td>
</tr>
<tr class="even">
<td><p><code>E get(int index)</code></p></td>
<td><p>Lies das Element an der Stelle <code>index</code>.</p></td>
<td><p><code>lst.get(2)</code> → <code>3</code></p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="odd">
<td><p><code>E set(int index, E element)</code></p></td>
<td><p>Ersetze Element an Position <code>index</code>. Gibt das bisherige Element zurück.</p></td>
<td><p><code>lst.set(2, 0)</code> → <code>3</code><br />
lst → [1, 2, 0, 2]</p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="even">
<td><p><code>boolean add(E element)</code></p></td>
<td><p>Hänge <code>element</code> am Ende der Liste an.</p></td>
<td><p><code>lst.add(0)</code> → <code>true</code><br />
lst → [1, 2, 3, 2, 0]</p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="odd">
<td><p><code>void add(int index, E element)</code></p></td>
<td><p>Füge <code>element</code> an Position <code>index</code> der Liste hinzu. Verschiebe die Elemente dahinter entsprechend.</p></td>
<td><p><code>lst.add(1, 9)</code><br />
lst → [1, 9, 2, 3, 2]</p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="even">
<td><p><code>E remove(int index)</code></p></td>
<td><p>Entferne das Element an der Stelle <code>index</code> aus der Liste und gib es zurück. Verschiebe die Elemente dahinter entsprechend.</p></td>
<td><p><code>lst.remove(1)</code> → <code>2</code><br />
lst → [1, 3, 2]</p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="odd">
<td><p><code>boolean remove(Object o)</code></p></td>
<td><p>Entferne das erste Element gleich <code>o</code> aus der Liste. Verschiebe die Elemente dahinter entsprechend.</p></td>
<td><p><code>lst.remove(   Integer.valueOf(1)  )</code> → <code>true</code><br />
lst → [2, 3, 2]</p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="even">
<td><p><code>boolean contains(Object o)</code></p></td>
<td><p>Prüft, ob <code>o</code> in der Liste enthalten ist.</p></td>
<td><p><code>lst.contains(2)</code> → <code>true</code></p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="odd">
<td><p><code>int indexOf(Object o)</code></p></td>
<td><p>Sucht ersten Index, an dem <code>o</code> in der Liste enthalten ist.</p></td>
<td><p><code>lst.indexOf(2)</code> → <code>1</code></p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="even">
<td><p><code>int size()</code></p></td>
<td><p>Anzahl aktuell in der Liste enthaltener Elemente.</p></td>
<td><p><code>lst.size()</code> → <code>4</code></p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="odd">
<td><p><code>boolean isEmpty()</code></p></td>
<td><p>Testet, ob die Liste keine Elemente enthält.</p></td>
<td><p><code>lst.isEmpty()</code> → <code>false</code></p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
<tr class="even">
<td><p><code>void clear()</code></p></td>
<td><p>Entfernt sämtliche Elemente aus der Liste.</p></td>
<td><p><code>lst.clear()</code><br />
lst → [ ]</p></td>
<td><p>\(O(\)       \()\)</p></td>
</tr>
</tbody>
</table>

**Lösung**

`get(index)`, `set(index, element)`: \\(O(n)\\)  
`add(element)`, `add(0, element)`, `remove(0)`: \\(O(1)\\)  
`add(index, element)`, `remove(index)`, `remove(o)`, `contains(o)`, `indexOf(o)`: \\(O(n)\\)  
`size()`, `isEmpty()`, `clear()`: \\(O(1)\\)

Bei `clear()` wäre konzeptionell \\(O(1)\\) möglich, indem einfach `first` und `last` auf `null` gesetzt werden. Die Implementierung im *Java Collection Framework* hängt aber alle Knoten einzeln ab und braucht deshalb \\(O(n)\\).

Die üblichen Index-basierten Listen-Operationen brauchen mit einer `LinkedList` eher mehr Zeit als mit einer `ArrayList`, weil der sehr schnelle Speicherzugriff anhand des Index nicht mehr möglich ist. Stattdessen müssen die Elemente "abgezählt" werden, was im Allgemeinen in \\(O(n)\\) fällt.

Andererseits sind die Manipulationen der Datenstruktur beim Einfügen oder Entfernen eines Elements mit \\(O(1)\\) möglich, sobald die betreffende Stelle in der Liste gefunden ist, denn im Gegensatz zur `ArrayList` müssen dabei keine Elemente verschoben werden. Dies gilt nicht nur für Einfügen und Entfernen am Ende der Liste, wie bei der `ArrayList`, sondern auch am Anfang (Index 0).

Ausserdem kann ein `Iterator` das zuletzt zurückgegebene Element in \\(O(1)\\) Zeit entfernen. Die `remove`-Operation des Iterators ist also auf einer `LinkedList` schneller als auf einer `ArrayList`.

**Aufgabe**

Was bedeutet das für die Gesamtlaufzeit des Programms, das mit einem Iterator aus einer Liste alle geraden Zahlen entfernt im Vergleich zwischen `ArrayList` und `LinkedList`?

**Lösung**

Bei einer `ArrayList` müssen bei jedem `remove` des Iterators alle Elemente dahinter um einen Platz verschoben werden. Das braucht \\(O(n)\\) pro entferntem Element. Sind viele der \\(n\\) Zahlen gerade, ergibt das insgesamt \\(O(n^2)\\).

Bei einer `LinkedList` braucht jedes `remove` des Iterators nur \\(O(1)\\). Zusammen mit dem einmaligen Durchlauf über alle Elemente ergibt das insgesamt \\(O(n)\\).

### 4\. Wann welchen Collection-Typ verwenden?

#### 4.1. Zusammenfassende Übersicht

Eine grundsätzliche Entscheidung ist, ob Dein Datenmodell einer Liste oder einer Menge entspricht.

**Mengen** können jedes Element nur einmal enthalten und kennen keine Anordnung bzw. Reihenfolge von Elementen. Wenn das für Deine Aufgabe genügt oder die Garantie, dass mehrfach eingefügte Elemente nur einmal enthalten sind, sogar Vorteile bietet, solltest Du Dich für eine Menge entscheiden. Diese Datenstrukturen sind auf schnelles Finden von Elementen optimiert. Die Operationen `add`, `remove` und `contains` laufen in `HashSet` im Mittel in \\(O(1)\\) Zeit ab.

**Bags** sind ähnlich wie Mengen. Sie enthalten Elemente ohne Anordnung bzw. Reihenfolge. Jedoch können Elemente mehr als einmal vorhanden sein. Die Anzahl, wie oft ein Element in einem Bag enthalten ist, nennt man auch "Multiplizität". Dafür verwendest Du am besten eine `HashMap`. Die einzelnen Elemente verwendest Du als Schlüssel (key) und speicherst dazu als Werte (value) die jeweilige Anzahl der Elemente.

**Listen** brauchst Du, wenn Deine Aufgabe eine definierte Reihenfolge oder Positionsangaben von Elementen voraussetzt. Dafür muss die Datenstruktur mehr Information speichern als für eine Menge.

**Array-basierte Listen** sind für die meisten Zwecke gut geeignet. Zugriffe über Index sind schnell \\(O(1)\\). Einfügen und Entfernen am Ende der Liste ebenfalls. Die Datenstruktur ist leichtgewichtig und der gelegentliche Aufwand für das Umkopieren in ein neues Array wird amortisiert.

**Verlinkte Listen** können Elemente einfügen oder entfernen ohne alle anderen Elemente im Speicher zu verschieben. Müssen oft Elemente am Anfang oder – während eines Durchlaufs mit einem Iterator – mitten in der Liste eingefügt oder entfernt werden, solltest Du eine `LinkedList` verwenden. Allerdings sind damit die Index-Zugriffe (`get`, `set`) teurer (\\(O(n)\\)) als bei `ArrayList` (ausser an Anfang oder Ende der Liste).

Der **Trade-Off** zwischen `ArrayList` und `LinkedList` ist nicht immer offensichtlich. Auch hier spielt allerdings der Effekt eine Rolle, dass die asymptotische Komplexitätsklasse von einzelnen Operationen nur etwas für lange Listen, also eine grosse Anzahl von Elementen, aussagt. Für Listen mit nur wenigen Elementen ist eine `ArrayList` praktisch immer schnell genug und spart den Aufwand für die Organisation der Listen-Knoten-Objekte.

#### 4.2. Das Josephus-Problem

Nach [Flavius Josephus](https://de.wikipedia.org/wiki/Flavius_Josephus) wurde folgende Aufgabe als [Josephus-Problem](https://de.wikipedia.org/wiki/Josephus-Problem) benannt:

Stelle Dir aufsteigend in einem Ring angeordnete Zahlen \\(1\\) bis \\(n\\) vor. Nach \\(n\\) folgt wieder die \\(1\\). Für eine feste Schrittweite \\(k\\) wird nun jede \\(k\\)-te Zahl entfernt. D.h., es werden immer \\(k-1\\) Zahlen übersprungen, und dann wieder eine gestrichen.



Abbildung 8. **Josephus-Problem für \\(n=12\\) und \\(k=3\\). Links erste "Runde", restlicher Ablauf rechts.**

Da die Zahlen ringförmig angeordnet sind, wird, bei der letzten Zahl angekommen, vom Anfang weg weitergezählt. [Abbildung 8](#josephus_problem_12_3) zeigt diesen Ablauf für \\(n=12\\) Werte mit Schrittweite \\(k=3\\), bis nur noch die beiden Elemente \\(5\\) und \\(10\\) übrig bleiben.

**Aufgabe**

Programmiere zum Vergleich je mit `ArrayList` und `LinkedList` eine Simulation, die das *Josephus-Problem* löst. Nutze die verschiedenen Zugriffsmöglichkeiten auf die Listen geeignet aus.

Teste mit den Zahlen \\(1\\) bis (einschliesslich) \\(41\\) und Schrittweite \\(k=3\\). Lasse die Simulation laufen, bis nur noch 2 Zahlen übrig sind. Wenn Du keinen Fehler gemacht hast, sollten das \\(16\\) und \\(31\\) sein.

  - Wie beurteilst Du die Laufzeit dieser beiden Varianten?

  - Schätze die asymptotische Komplexität der beiden Varianten ab.

  - Teste beide Varianten mit \\(1'000'000\\) anstelle von \\(41\\) Elementen. Das Ergebnis sollten jetzt die Zahlen \\(265'157\\) und \\(637'798\\) sein. Was stellst Du fest?

**Lösung**

Bei der `ArrayList` lässt sich die Position der nächsten zu entfernenden Zahl direkt als Index berechnen. Bei der `LinkedList` läuft dagegen ein Iterator im Kreis und entfernt jedes \\(k\\)-te Element.

``` rouge highlight nowrap
ArrayList<Integer> josephusWithArrayList(int n, int k) {
    ArrayList<Integer> list = new ArrayList<>();
    for (int i = 1; i <= n; i++) {
        list.add(i);
    }
    int pos = 0;
    while (list.size() > 2) {
        pos = (pos + k - 1) % list.size();
        list.remove(pos);
    }
    return list;
}

LinkedList<Integer> josephusWithLinkedList(int n, int k) {
    LinkedList<Integer> list = new LinkedList<>();
    for (int i = 1; i <= n; i++) {
        list.add(i);
    }
    var it = list.iterator();
    while (list.size() > 2) {
        for (int i = 0; i < k; i++) {
            if (!it.hasNext()) {
                it = list.iterator();  // end of ring reached: start again
            }
            it.next();
        }
        it.remove();
    }
    return list;
}
```

  - Mit \\(41\\) Zahlen sind beide Varianten praktisch sofort fertig.

  - Die `ArrayList`-Variante entfernt \\(n-2\\) Elemente mit je bis zu \\(O(n)\\) Verschiebeaufwand, insgesamt also \\(O(n^2)\\). Die `LinkedList`-Variante macht pro entferntem Element \\(k\\) Iterator-Schritte und ein `remove` in \\(O(1)\\), insgesamt also \\(O(k \\cdot n)\\), d.h. \\(O(n)\\) für festes \\(k\\).

  - Mit \\(1'000'000\\) Zahlen wird der Unterschied deutlich: Die `LinkedList`-Variante braucht Sekundenbruchteile, die `ArrayList`-Variante dagegen deutlich länger (auf einem typischen Laptop eher Dutzende Sekunden).

---

# W08-Collections-Iteratoren – Basisaufgaben

## [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w08-collections-iteratoren/basisaufgaben.html)

[**](basisaufgaben.pdf)

### 1\. Iteratoren benutzen – aber richtig

Was ist an folgenden Programmen falsch? Wie würdest Du sie korrigieren?

a.

``` rouge highlight nowrap
int sumOfAll (HashSet<Integer> set) {
    int sum = 0;
    while (set.iterator().hasNext()) {
        sum = sum + set.iterator().next();
    }
    return sum;
}
```

b.

``` rouge highlight nowrap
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

**Lösungen**

1.  Statt einen einzigen Iterator zu verwenden, der Schritt für Schritt die Elemente zurückgibt, wird jedes Mal ein neuer Iterator erzeugt, der dann immer wieder am Anfang der Menge steht. Bei einer nicht-leeren Menge entsteht so eine Endlosschleife.  
    Anstelle von `set.iterator()` sollte also jeweils eine am Anfang einmal initialisierte Variable stehen.

2.  Im Test, ob ein Wert positiv ist, wird ein neues Element aus dem Iterator gelesen und bei der Berechnung der Summe bereits das Nächste. Für Vergleich und Addition werden so zwei verschiedene Elemente verwendet. Ausserdem kann der zweite `next()`-Aufruf eine `NoSuchElementException` auslösen, wenn der erste bereits das letzte Element geliefert hat.  
    Innerhalb der Schleife sollte `it.next()` nur einmal aufgerufen werden. Verwende eine lokale Variable, um das Resultat des `next()`-Aufrufs mehrmals (Test und Addition zur Summe) verwenden zu können.

### 2\. Liste mit Strings analysieren

Nimm an, ein altes Messsystem sendet alle paar Stunden eine einfache Textliste. Diese Liste hat folgenden Aufbau:

``` rouge highlight nowrap
Messreihe 17
Sensor A
Sensor B
Sensor C

15
18
42
17
55
13
16
77

Alle Geräte ok
Status: 84
```

Die Struktur der Liste ist:

1.  Zuerst steht ein Kopfabschnitt mit Metadaten (Namen von Sensoren etc.).

2.  Danach eine leere Zeile zur Abtrennung des nächsten Abschnitts.

3.  Anschliessend folgen die Messwerte (Strings, die ganze Zahlen enthalten).

4.  Danach eine leere Zeile zur Abtrennung des nächsten Abschnitts.

5.  Schliesslich eine oder mehrere Zeilen mit Status-Meldungen.

Programmiere eine Methode, die eine solche Liste verarbeitet und dazu:

1.  Die Kopfzeilen mit den Metadaten ignoriert (überliest).

2.  Die ganzzahligen Messwerte aufsummiert und die erhaltene Summe auf die Konsole schreibt.

3.  Alle Status-Meldungen im letzten Teil der Liste auf die Konsole schreibt.

Verwende zum Lesen der Liste *keine* Index-Zugriffe, sondern einen *Iterator*.

Gehe davon aus, dass die Liste und die Strings immer die korrekte Form haben.

Um eine `int`-Zahl aus einem `String` zu lesen, kannst Du die Methode `int Integer.parseInt(String s)` der Wrapper-Klasse für `int` verwenden.

Teste Deine Lösung mit dieser Klasse:

``` rouge highlight nowrap
import java.util.ArrayList;

class MeasurementData {

    void main() {
        ArrayList<String> list = new ArrayList<>();
        list.add("Messreihe 17");
        list.add("Sensor A");
        list.add("Sensor B");
        list.add("Sensor C");
        list.add("");
        list.add("15");
        list.add("18");
        list.add("42");
        list.add("17");
        list.add("55");
        list.add("13");
        list.add("16");
        list.add("77");
        list.add("");
        list.add("Alle Geräte ok");
        list.add("Status: 84");
        processList(list);
    }

    void processList(ArrayList<String> list) {
        // TODO: Your solution
    }
}
```

Erwartete Ausgabe mit den Testdaten:

``` rouge highlight nowrap
Sum = 253
Alle Geräte ok
Status: 84
```

**Lösung**

``` rouge highlight nowrap
void processList(ArrayList<String> list) {
    var it = list.iterator();
    String current = it.next();
    while (!current.isEmpty()) {
        current = it.next();
    }
    current = it.next();
    int sum = 0;
    while (!current.isEmpty()) {
        sum += Integer.parseInt(current);
        current = it.next();
    }
    IO.println("Sum = " + sum);
    while (it.hasNext()) {
        IO.println(it.next());
    }
}
```

---

# W08-Collections-Iteratoren – Vertiefungsaufgaben

## [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w08-collections-iteratoren/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

### 1\. Text-Analyse

Programmiere eine Klasse `WordCounter` entsprechend dem nachfolgenden Muster.

Objekte dieser Klasse sollen benutzt werden können, um das am häufigsten auftretende Wort in einem (grösseren) Text zu ermitteln. Mit der Methode `add` können nach und nach die Wörter eines Textes zu diesen Objekten hinzugefügt werden.

Die `WordCounter`-Objekte müssen eine geeignete interne Datenstruktur unterhalten, um die relevante Information zu sammeln. Überlege, welche der Dir inzwischen bekannten *Collection*-Typen sich für die Aufgabe eignen.

Die Methode `topWord` soll dann das am häufigsten vorkommende Wort zurückgeben. Bei gleicher Häufigkeit mehrerer Wörter einfach eines davon.

Überlege dabei auch, was für Dich als "gleiches Wort" zählt: Sind z.B. "The" und "the" dasselbe Wort?

``` rouge highlight nowrap
public class WordCounter {

    public void add(String word) {
        // TODO: add `word` to your data structure
    }

    public String topWord() {
        // TODO: return the word most frequently occurring in your data structure
        return "";
    }
}
```

Du kannst Deine Lösung beispielsweise mit dem [Gesamtwerk von William Shakespeare](https://www.gutenberg.org/ebooks/100.txt.utf-8) bei *Project Gutenberg* testen. Diesen Text sowie ein Testprogramm findest Du in der aktuellen Code-Vorlage.

*Falls Du eine zusätzliche Herausforderung suchst:*  
Programmiere eine zusätzliche Methode `String topWordK(int k)` für den `WordCounter`, die das am `k`-häufigsten vorkommende Wort zurückgibt. Alternativ kannst Du eine Methode `String[] topWords(int k)` programmieren, die ein Array mit den `k` häufigsten Wörtern zurückgibt.

### 2\. Lotterie

Implementiere eine Lotterie, welche zuerst Lose verkauft, dann 6 Gewinnzahlen zieht und schliesslich Gewinne ausbezahlt. Verwende dabei *Collections* aus dem *Java Collection Framework*.

Die Lotterie besteht aus zwei Klassen, `Lottery` und `Ticket`. Die beiden Klassen arbeiten eng zusammen und können folgendermassen verwendet werden:

``` rouge highlight nowrap
Lottery lottery = new Lottery(42); // Zahlen 1 bis 42

// wähle 6 Zahlen und kaufe ein Los:
Ticket tic = lottery.buyTicket(new Integer[]{1, 42, 23, 8, 12, 37});

// jetzt wird gezogen:
lottery.draw();
IO.println("Gewinnzahlen: " + lottery.getWinningNumbers());

// Los "kennt" jetzt die korrekten Zahlen und berechnet den Gewinn:
IO.println("Los " + tic.getId() + ":");
IO.println("Richtige: " + Arrays.toString(tic.getCorrectNumbers()));
IO.println(tic.getPrize() + " CHF gewonnen!");
```

Eine Besonderheit ist, dass der Client-Code selbst nicht direkt `Ticket`-Objekte erstellen kann – nur die `Lottery` kann das, da der Konstruktor von `Ticket` nicht `public` ist, sondern die Default-Sichtbarkeit "package-private" hat (und sich `Ticket` und `Lottery` im selben Package befinden). Zudem hat jedes `Ticket`-Objekt eine Referenz zur `Lottery`, welche das `Ticket` ausgestellt hat; dadurch kann ein `Ticket` die Gewinnzahlen der Lotterie abfragen und so die korrekten Zahlen und den Gewinn bestimmen.

1.  Die Code-Vorlage enthält bereits Teile der Klassen `Lottery` und `Ticket` und zudem ein fertiges Programm `LotteryApp`, mit dem man Lose kaufen und den Gewinn berechnen kann. Mache Dich mit dem vorhandenen Code vertraut.
    
    Implementiere dann die Methode `buyTicket` in `Lottery`. Diese erstellt ein `Ticket` mit einer neuen ID und den gegebenen Zahlen und gibt das Ticket zurück. Das erste Ticket bekommt die ID 1, das zweite die ID 2, usw. Die Methode muss zudem prüfen, dass die gegebenen Zahlen für das Ticket gültig sind, d. h. genau 6 Zahlen vorhanden sind, alle zwischen 1 und der Höchstzahl liegen, und auch 6 *verschiedene* gewählt wurden. Die ersten zwei Tests in `LotteryTest` prüfen dieses Verhalten.

2.  Implementiere die Methode `Lottery.draw`, welche die Ziehung durchführt, d. h. 6 zufällige, *verschiedene* Gewinnzahlen auswählt und speichert. Diese können anschliessend mit `getWinningNumbers` abgefragt werden. Die nächsten drei Unit-Tests sollten damit durchlaufen.

3.  Die Lotterie hat zwei Zustände: "vor der Ziehung" und "nach der Ziehung". Viele Methoden dürfen nur in einem der beiden Zustände aufgerufen werden. Zum Beispiel darf `getWinningNumbers` erst nach der Ziehung aufgerufen werden; vorher wird eine `IllegalStateException` geworfen (*state* = Zustand). Umgekehrt darf `draw` nach der Ziehung nicht noch einmal aufgerufen werden. Ähnliches gilt für `buyTicket`\! Ergänze wo nötig die Methoden so, dass die nächsten drei Unit-Tests durchlaufen.

4.  Zum Schluss musst Du noch den Konstruktor und drei Methoden in `Ticket` implementieren. Entscheide Dich für eine Datenstruktur, in der die zum `Ticket` gehörigen Zahlen in einer Instanzvariablen gespeichert werden sollen und ergänze eine solche Variable.
    
    Implementiere dann `getNumbers` so, dass alle Zahlen des Tickets zurückgegeben werden. `getCorrectNumbers` soll ein Array mit den korrekten Zahlen auf dem Los zurückgeben, also jene, welche zu den gezogenen Gewinnzahlen gehören.
    
    Aufgrund der Anzahl korrekter Zahlen soll `getPrize` schliesslich den Gewinn für dieses Los berechnen. Bei 0 korrekten Zahlen ist der Gewinn 0 Franken, bei einer einzigen Zahl 5 Franken. Für jede weitere korrekte Zahl verzwanzigfacht sich der Gewinn; bei einem "Sechser" kommt man somit auf 16'000'000 Franken.

Führe zum Schluss die `LotteryApp` aus und versuche Dein Glück\! 🍀
