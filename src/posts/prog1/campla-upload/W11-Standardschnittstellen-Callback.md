# W11-Standardschnittstellen-Callback – Uebersicht

## [Woche 11: Standardschnittstellen & Callback](https://prog1.pages.fhnw.ch/2026hs/docs/w11-standardschnittstellen-und-callback/)

[**](index.pdf)

In dieser Woche vertiefst Du das Thema Schnittstellen und schaltest verschiedenste Features der Standardbibliothek für Deine eigenen Objekte frei, indem Du *Standardschnittstellen* wie `equals` implementierst. Zudem lernst Du ein paar Konzepte und Hilfsmittel, um klarer über die Interaktionen zwischen Deinem Programm und den verwendeten Bibliotheken nachzudenken.

### Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ situationsgerecht zwischen *Identität* und *Gleichwertigkeit* (*Äquivalenz*) von Objekten unterscheiden und daraus abgeleitet die richtigen Vergleichsoperationen verwenden.

  - …​ für eigene Objekte bei Bedarf Gleichwertigkeit entsprechend der Anwendung definieren und in einer `equals`-Methode programmieren.

  - …​ die Rolle des Typs `Object` sowie die der Methoden `equals`, `toString` und `hashCode` in Java verstehen.

  - …​ wo nötig den `instanceof`-Operator (mit oder ohne *Pattern-Variable*) einsetzen und dabei darauf achten, Polymorphie nicht unnötig zu stören.

  - …​ vorhandene Programme mit *Callbacks* mit Sequenzdiagrammen analysieren und verstehen.

  - …​ in eigenen Lösungen *Callbacks* situationsgerecht mithilfe von Sequenzdiagrammen planen, erläutern und in Java programmieren.

  - …​ die Methode `compareTo` aus dem Interface `Comparable` sinnvoll implementieren und in eigenen Aufrufen nutzen können.

  - …​ die speziellen Eigenschaften der Datenstrukturen `TreeSet` und `TreeMap` kennen und in vorhandenen Programmen deren Nutzen verstehen, sowie diese Datenstrukturen wo sinnvoll selbst einsetzen.

### Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

3.  Diskussion von Lösungsansätzen zur [Vertiefungsaufgabe «Labyrinthe mit Schlaufen»](vertiefungsaufgaben.html#labyrinthe_mit_schlaufen)

### Zusätzliches Material

[Java-Projekt *Standard Interfaces and Callback* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/e38c47c5-1a39-4284-bf3f-e782ae5e702c/accept)

---

# W11-Standardschnittstellen-Callback – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w11-standardschnittstellen-und-callback/lernprogramm.html)

[**](lernprogramm.pdf)

### 1\. Motivation

Letzte Woche hast Du gelernt, wie klar definierte [Schnittstellen](../w10-polymorphie-und-interfaces/lernprogramm.html#interface-cutting) bei der Arbeitsteilung helfen. Innerhalb einer Organisation können Aufgaben so z. B. auf verschiedene Personen oder Teams verteilt werden, welche *gleichzeitig* an diesen Aufgaben arbeiten können.

Eine etwas andere, äusserst verbreitete Form von Arbeitsteilung ist die Verwendung von bereits existierender Software, welche andere Personen, Teams oder Organisationen entwickelt haben. Das kann in Form von Programmen geschehen, welche Du zusätzlich zum eigenen Programm betreibst (z. B. eine Datenbank oder ein Webserver), von [Diensten](https://en.wikipedia.org/wiki/Web_service), die Du über das Internet nutzt (z. B. über REST-APIs), oder – der Fokus von heute – von *Bibliotheken* (*Libraries*), die Du in Dein eigenes Programm einbindest und dort aufrufst. Letzteres hast Du in diesem Modul schon mehrfach gemacht, z. B. durch die Verwendung von [JUnit](https://junit.org/) oder der [GUI-Library](https://github.com/rolve/gui).



In all diesen Fällen ist eine Arbeitsteilung gegeben, aber die Arbeit geschieht nur bedingt gleichzeitig: Wenn Du Dich zum Beispiel für die Verwendung einer bestimmten Bibliothek entscheidest, ist diese typischerweise bereits fertiggestellt (in einer bestimmten Version). Das bedeutet, dass die Schnittstelle bereits fest vorgegeben ist und Deine eigene Software sich daran halten muss. Und weil Du Dich mit den Personen, welche die Bibliothek entwickelt haben, typischerweise nicht so leicht austauschen kannst wie mit einem Teammitglied, musst Du Dich hauptsächlich auf die *Dokumentation* der Bibliothek abstützen.

Je nach Programmiersprache gibt es tausende von Bibliotheken, viele davon kostenlos oder sogar Open Source. Die am häufigsten verwendete Plattform für Java-Bibliotheken ist das [Maven Central Repository](https://central.sonatype.org/pages/about/), welches über [900'000 Bibliotheken](https://central.sonatype.com/search) mit insgesamt mehreren Millionen Versionen umfasst. Es gibt jedoch eine spezielle Bibliothek, die Du (ein Stück weit) gut kennen solltest: die *Standardbibliothek* der jeweiligen Programmiersprache, welche mit den Entwicklungswerkzeugen der Sprache mitgeliefert wird und für alle Programme automatisch zur Verfügung steht.

Wie viele andere Bibliotheken definiert die Standardbibliothek einige grundlegende Schnittstellen, welche Du oft nur *verwenden* musst. Wenn Du in Java zum Beispiel etwas auf der Konsole ausgibst, verwendest Du die Schnittstellen der `IO`-Klasse, indem Du auf die `println`-Methode zugreifst. In manchen Fällen verwendest Du die Standardbibliothek über [Interface-Typen](../w10-polymorphie-und-interfaces/lernprogramm.html#defining-java-interfaces), z. B. `List`, `Set` oder `Map`; oft verwendest Du direkt die Schnittstelle von konkreten Klassen, z. B. bei `IO`, `Math` oder `String`.



In bestimmten Situationen reicht es jedoch nicht aus, Schnittstellen nur zu *verwenden*, d. h. nur Methoden aufzurufen (oder auf Konstruktoren oder Attribute zuzugreifen). Stattdessen kommt es manchmal vor, dass die Bibliothek Methoden *auf Deinen Objekten* aufrufen muss, und Deine Klassen dafür eine bestimmte Schnittstelle *implementieren* müssen. Ein Beispiel waren die Interfaces `Drawable`, `Hoverable`, etc. der GUI-Bibliothek, die Du [letzte Woche](../w10-polymorphie-und-interfaces/vertiefungsaufgaben.html#swiss-map) implementieren musstest:



Heute erfährst Du mehr über diese Art von Interaktion, die *Callback* heisst, und lernst einige wichtige Schnittstellen der Java-Standardbibliothek kennen, die eine problemlose Zusammenarbeit zwischen Deinen eigenen Klassen und bestimmten Collections ermöglichen. Einige dieser Collections [kennst](../w06-listen-sets-maps/lernprogramm.html) Du bereits, ein paar weitere kommen heute neu dazu.

### 2\. Gleichwertigkeit von Objekten

#### Übung: Problem mit Listen

Betrachte als Einstieg folgendes Programmsegment:

``` rouge highlight nowrap
List<Integer> numbers = List.of(42, 7, 13, -1);

IO.println(numbers.contains(13)); // true
IO.println(numbers.indexOf(7));   // 1
```

Listen bieten mit `contains` und `indexOf` also zwei nützliche Methoden, um Elemente zu suchen. Funktionieren sie mit allen möglichen Typen von Objekten? Probiere es aus, indem Du die folgenden beiden Klassen auf Deinen Computer kopierst und `ListTest` ausführst:

``` rouge highlight nowrap
import java.awt.Point;
import java.util.List;

public class ListTest {
    void main() {
        IO.println("List of ints:");
        var numbers = List.of(42, 7, 13, -1);
        IO.println(numbers.contains(13));
        IO.println(numbers.indexOf(7));
        IO.println();

        IO.println("List of strings:");
        var words = List.of("apple", "banana", "cherry", "pear");
        IO.println(words.contains("cherry"));
        IO.println(words.indexOf("banana"));
        IO.println();

        IO.println("List of points:");
        var points = List.of(new Point(1, 2), new Point(3, 4),
                            new Point(5, 6), new Point(7, 8));
        IO.println(points.contains(new Point(5, 6)));
        IO.println(points.indexOf(new Point(3, 4)));
        IO.println();

        IO.println("List of colors:");
        var colors = List.of(new Color(255, 0, 0), new Color(0, 255, 0),
                             new Color(0, 0, 255), new Color(255, 255, 255));
        IO.println(colors.contains(new Color(0, 0, 255)));
        IO.println(colors.indexOf(new Color(0, 255, 0)));
    }
}
```

``` rouge highlight nowrap
public class Color {
    public final int r, g, b;

    public Color(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }
}
```

Was stellst Du fest und wie erklärst Du Dir das Verhalten?

**Lösung (zum Teil)**

Die Ausgabe lautet für die drei ersten Listen wie erwartet `true` und `1`. Für die Liste mit `Color`-Objekten ist das Ergebnis jedoch `false` und `-1`.

Liegt es daran, dass bei der Liste mit `Color`-Objekten explizit neue Objekte mit `new` erstellt werden? Dafür spricht, dass bei folgender Änderung des Programms die Ausgabe wie erwartet funktioniert:

``` rouge highlight nowrap
var red = new Color(255, 0, 0);
var green = new Color(0, 255, 0);
var blue = new Color(0, 0, 255);
var white = new Color(255, 255, 255);
var colors = List.of(red, green, blue, white);
IO.println(colors.contains(blue));
IO.println(colors.indexOf(green));
```

Aber im Fall von `Point` werden ebenfalls neue Objekte erstellt, und dort funktionieren die Methoden trotzdem wie erwartet. Und auch wenn man das String-Beispiel ändern würde, sodass ausdrücklich neue `String`-Objekte erstellt werden, würden `contains` und `indexOf` wie gewünscht funktionieren.

Hat es stattdessen damit zu tun, dass `Point` eine Klasse aus der Standardbibliothek ist, während `Color` eine selbst definierte Klasse ist? Gibt es etwa eine Zwei-*Klassen*-Gesellschaft in Java?

#### 2.1. Identität vs. Gleichwertigkeit

Beide Erklärungsversuche haben einen wahren Kern, aber können das Rätsel nicht vollständig lösen. Dazu brauchst Du die Konzepte von *Identität* und *Gleichwertigkeit* (oder *Äquivalenz*).

  - Ein Objekt *A* und ein Objekt *B* sind *identisch* (haben die gleiche *Identität*), wenn *A* und *B* dasselbe Objekt sind.

  - Ein Objekt *A* und ein Objekt *B* sind *gleichwertig*, wenn sie aufgrund ihrer Eigenschaften als beliebig austauschbar betrachtet werden können.

Als Analogie kannst Du Dir Banknoten vorstellen: Wenn Du gestern in der Migros mit einer 20-Franken-Note bezahlt hast und heute als Wechselgeld eine 20-Franken-Note zurückbekommst, dann könnte es sich um *diejenige* Note handeln, mit der Du gestern bezahlt hast (die *identische*). Aber es könnte sich auch um eine andere Note handeln, und im Allgemeinen ist Dir das wohl egal – da sie *gleichwertig* ist.

In Java wird die Identität von Objekten mit dem `==`-Operator geprüft. Das ist eine einfache und effiziente Operation: Denke daran, dass Objekte in Java immer über Referenzen verarbeitet werden (siehe [Woche 4](../w04-objekte-verbinden-kapseln/lernprogramm.html#useful-aliasing)); wenn Du zum Beispiel zwei Variablen `a` und `b` hast, beide mit einem Objekttyp, dann sind in `a` und `b` *Referenzen* gespeichert, nicht die Objekte selbst. Referenzen werden typischerweise als Speicheradressen realisiert; der `==`-Operator vergleicht also einfach, ob die beiden Adressen gleich sind. Wenn ja, dann zeigen beide Variablen auf dasselbe Objekt im Speicher, und die Objekte sind identisch:

<table>
<tbody>
<tr class="odd">
<td><div class="content">
<div class="listingblock">
<div class="content">
<pre class="rouge highlight nowrap"><code>Color c1 = new Color(255, 0, 0);
Color c2 = c1;
IO.println(c1 == c2); // true</code></pre>
</div>
</div>
</div></td>
</tr>
</tbody>
</table>



Gleichwertigkeit ist hingegen komplizierter. Einerseits technisch: Um zum Beispiel zu prüfen, ob zwei `Color`-Objekte gleichwertig sind, müssen deren `r`-, `g`- und `b`-Attribute verglichen werden (und dazu erstmal aus dem Speicher geladen werden):



Andererseits konzeptionell: Wie ist Gleichwertigkeit für bestimmte Typen von Objekten überhaupt definiert? Bei Banknoten ist der Fall relativ klar, wobei auch da gibt es Spezialfälle (spezielle Sammlerausgaben, o. ä.). Im Fall von `Point`- oder `Color`-Objekten gibt es wohl ebenfalls wenig Diskussionsbedarf: Zwei `Point`-Objekte sind gleichwertig, wenn sie die gleichen `x`- und `y`-Koordinaten haben; zwei `Color`-Objekte sind gleichwertig, wenn sie die gleichen `r`-, `g`- und `b`-Werte haben.

Für andere Typen von Objekten ist der Fall weniger klar:

  - Sind die zwei Dateipfade `/home/anna/notes.txt` und `/home/anna/docs/../notes.txt` gleichwertig? Und was, wenn `/home/karl` ein [Symlink](https://en.wikipedia.org/wiki/Symbolic_link) auf `/home/anna` ist, gilt dann `/home/karl/notes.txt` ebenfalls als gleichwertig?

  - Sind die beiden Zeitangaben «29. März 2026, 02:00» und «29. März 2026, 03:00» gleichwertig? Auf den ersten Blick kaum, aber da an diesem Tag die Sommerzeit beginnt und die Uhren um 02:00 auf 03:00 vorgestellt werden, vielleicht doch?

  - Wann gelten in einem Kundensystem zwei `Customer`-Objekte als gleichwertig? Vor- und Nachname alleine reichen kaum, also sollte man das Geburtsdatum oder die Adresse berücksichtigen? Oder besser eine eindeutige Kundennummer verwenden? Oder sollte es gar nie zwei verschiedene `Customer`-Objekte geben, die denselben Kunden repräsentieren, dann wäre Gleichwertigkeit dasselbe wie Identität?

Es gibt also keine allgemeingültige Definition von Gleichwertigkeit. Gleichzeitig ist Gleichwertigkeit aber in vielen Situationen nützlicher als Identität: Wenn Du in einer Liste z. B. nach einem bestimmten String suchst, geht es Dir wohl nicht darum, ob *genau dieses* String-Objekt in der Liste vorhanden ist, sondern ob irgendein String-Objekt, das die gleiche Zeichenfolge repräsentiert, vorkommt:

``` rouge highlight nowrap
List<String> commands = List.of("start", "stop", "pause");
String input = IO.readln(); // liefert neues String-Objekt
boolean valid = commands.contains(input);
```

Deshalb basieren die meisten Collection-Methoden auf Gleichwertigkeit, so auch `contains` und `indexOf` in Listen.

Damit solltest Du das [Problem mit Listen](#list-problem) nun verstehen, zumindest auf konzeptioneller Ebene: Die Methoden `contains` und `indexOf` verwenden grundsätzlich Gleichwertigkeit, um Elemente zu suchen. Vordefinierte Klassen wie `Integer`, `String` und `Point` enthalten eine Definition von Gleichwertigkeit, weshalb die Listenmethoden wie erwartet funktionieren. Bei einer Klasse wie `Color`, die Du selbst schreibst, kann Java hingegen nicht wissen, was Du unter Gleichwertigkeit verstehst – und deshalb fallen die Listenmethoden auf einen Identitätsvergleich zurück.

#### 2.2. Eine Schnittstelle für Gleichwertigkeit

Zum Definieren von Gleichwertigkeit gibt es eine Standardschnittstelle in Java. Interessanterweise funktioniert diese Schnittstelle nicht über einen Interface-Typ – Du erfährst später, weshalb – sondern über eine spezielle Methode namens `equals`, die Du zu Deiner Klasse hinzufügen kannst. Diese funktioniert grundsätzlich so, dass sie ein anderes Objekt als Argument bekommt und `true` bzw. `false` zurückgibt, je nachdem, ob das aktuelle Objekt (`this`) und das Argument-Objekt gleichwertig sind.

Du könntest also auf die Idee kommen, die `Color`-Klasse wie folgt zu erweitern:

``` rouge highlight nowrap
public class Color {
    public final int r, g, b;

    public Color(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }

    public boolean equals(Color other) { // (TODO: siehe später)
        if (r == other.r && g == other.g && b == other.b) {
            return true;
        } else {
            return false;
        }
    }
}
```

Oder besser [kürzer](../w01-programmieren/lernprogramm.html#boolean-expressions-vs-if-else):

``` rouge highlight nowrap
    public boolean equals(Color other) { // (TODO: siehe später)
        return r == other.r && g == other.g && b == other.b;
    }
```

Von der Idee her ist das richtig, allerdings gibt es bei der `equals`-Methode noch etwas zu beachten; deshalb die `TODO`-Kommentare oben, die Du aber vorerst ignorieren kannst.

  - Wenn Du in Java einen *Identitätsvergleich* programmieren möchtest, also einen Test, ob eine Referenzvariable `a` auf *dasselbe Objekt* verweist, wie eine Referenzvariable `b`, benutzt Du den Operator `==`. Also: `a == b`.

  - Wenn Du in Java einen *Äquivalenzvergleich* programmieren möchtest, also einen Test, ob eine Referenzvariable `a` auf ein *gleichwertiges* aber nicht notwendigerweise dasselbe Objekt verweist, wie eine Referenzvariable `b`, schreibst Du einen Aufruf der `equals`-Methode. Also: `a.equals(b)`.

**🤓 Allgemein betrachtet …**

In diesem Modul lernst Du allgemein verbreitete Konzepte anhand der Programmiersprache *Java* kennen. Die Idee hinter der `equals`-Funktion und der Unterscheidung zwischen *Identität* und *Gleichwertigkeit* ist aber ein allgemein gültiges grundlegendes Konzept.

Während Du in *Java* einen Aufruf der `equals`-Methode explizit in Deinem Programm hinschreibst, geht z. B. *Python* noch einen Schritt weiter: Wenn Du dort in einem Programm `a == b` schreibst, wird das interpretiert als ein Methodenaufruf `a.__eq__(b)`. Dabei entspricht die `__eq__`-Methode der `equals`-Methode in Java und kann für jede Klasse spezifisch implementiert werden.

Wenn Du in *Python* einen *Identitätsvergleich* programmieren möchtest, musst Du anstelle von `a == b` schreiben `a is b`.

Die Schreibweise (Syntax) für Identitäts- und Äquivalenzvergleich ist unterschiedlich in *Java* und *Python*, das Konzept dahinter ist aber dasselbe, um nicht zu sagen: *identisch*😉.

#### Übung: Sequenzielle Suche mit `equals`

Überprüfe kurz, dass Du die Idee der `equals`-Methode verstanden hast, indem Du selbst eine `contains`-Methode für Listen mit `Color`-Objekten implementierst:

``` rouge highlight nowrap
boolean contains(List<Color> colors, Color target) {
    // TODO
}
```

Kopiere dazu folgende beiden Klassen auf Deinen Computer und verwende das [Lösungsmuster für die sequenzielle Suche](../w01-programmieren/vertiefungsaufgaben.html#sequential-search-pattern).

``` rouge highlight nowrap
import java.util.List;

public class EqualsContains {
    void main() {
        var colors = List.of(new Color(255, 0, 0), new Color(0, 255, 0),
                             new Color(0, 0, 255), new Color(255, 255, 255));

        IO.println(contains(colors, new Color(0, 0, 255)));
        IO.println(contains(colors, new Color(0, 255, 0)));
        IO.println(contains(colors, new Color(255, 255, 255)));

        IO.println(contains(colors, new Color(0, 0, 0)));
        IO.println(contains(colors, new Color(128, 128, 128)));
        IO.println(contains(colors, new Color(91, 14, 230)));
    }

    boolean contains(List<Color> colors, Color target) {
        // TODO
    }
}
```

``` rouge highlight nowrap
public class Color {
    public final int r, g, b;

    public Color(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }

    public boolean equals(Color other) { // (TODO: siehe später)
        return r == other.r && g == other.g && b == other.b;
    }
}
```

**Lösung**

``` rouge highlight nowrap
boolean contains(List<Color> colors, Color target) {
    int i = 0;
    while (i < colors.size() && !colors.get(i).equals(target)) {
        i++;
    }
    return i < colors.size();
}
```

#### 2.3. Der `Object`-Typ, `instanceof` und Casts

Leider hat die `equals`-Methode von oben noch einen Haken: Von den vordefinierten Methoden `contains` und `indexOf` wird sie nicht verwendet\!

``` rouge highlight nowrap
var colors = List.of(new Color(255, 0, 0), new Color(0, 255, 0),
                     new Color(0, 0, 255), new Color(255, 255, 255));

IO.println(colors.contains(new Color(0, 0, 255))); // false!
IO.println(colors.indexOf(new Color(0, 255, 0)));  // -1!
```

Java gibt nämlich vor, dass die `equals`-Methode genau so deklariert werden muss:

``` rouge highlight nowrap
public boolean equals(Object other) {
    // ...
}
```

Als Parametertyp steht da `Object`\! Falls Du die [Duck-Typing-Challenge-Aufgabe](../w10-polymorphie-und-interfaces/challenge-aufgaben.html#duck-typing-in-java) letzte Woche gelöst hast, kennst Du diesen Typ schon ein bisschen, andernfalls lernst Du ihn heute kennen. Er hängt nämlich mit vielen Standardschnittstellen in Java zusammen.

`Object` ist ein spezieller Typ in Java, der als Supertyp von *allen anderen Typen* gilt:



Dadurch entsteht eine weitere Art von [Polymorphie](../w10-polymorphie-und-interfaces/lernprogramm.html#type-hierarchies-polymorphism):

``` rouge highlight nowrap
Object o = new Color(255, 0, 0);
o = new Point(1, 2);
o = "Hello, World!";
o = 4;
```

Insbesondere bedeutet das, dass die `equals`-Methode irgendein beliebiges Objekt als Argument erhalten kann. Auf den ersten Blick scheint das ziemlich fraglich zu sein, aber Du erfährst später noch einige Hintergründe dazu.

Vorerst stellt sich die Frage, wie Du in der `equals`-Methode überhaupt mit dem Argument-Objekt arbeiten kannst, wenn Du nicht weisst, welchen Typ es hat. Direkt auf Methoden oder Attribute zum Beispiel der `Color`-Klasse kannst Du nicht zugreifen, der Compiler verhindert das (aus gutem Grund):

``` rouge highlight nowrap
public boolean equals(Object other) {
    return r == other.r // Fehler: Attribut 'r' nicht definiert für Typ 'Object'
            && ...
}
```

Stattdessen brauchst Du zwei neue Sprachkonstrukte: den `instanceof`*-Operator* und *Casts*.

Der `instanceof`-Operator erlaubt es Dir, zu prüfen, ob *zur Laufzeit* eine Referenz auf ein Objekt eines bestimmten Typs zeigt. Zum Beispiel:

``` rouge highlight nowrap
Object s = "Hello, World!";
Object i = 42;
Object c = new Color(255, 0, 0);

IO.println(s instanceof Color); // false
IO.println(i instanceof Color); // false
IO.println(c instanceof Color); // true
```

Die Überprüfung alleine reicht aber nicht aus, um mit dem Objekt zu arbeiten. Du hast letzte Woche die [Zuweisungsregel](../w10-polymorphie-und-interfaces/lernprogramm.html#assignment-rule) kennengelernt, und diese setzt der Compiler unbeirrt durch. Betrachte folgendes (für sich genommen natürlich sinnloses) Programmsegment:

``` rouge highlight nowrap
Object o = new Color(255, 0, 0);
if (o instanceof Color) {
    Color c = o; // Fehler: 'Object' ist kein Subtyp von 'Color'
    IO.println(c.r);
}
```

Um trotz dieser Regel mit dem Objekt arbeiten zu können, brauchst Du einen *Cast*:

``` rouge highlight nowrap
Object o = new Color(255, 0, 0);
if (o instanceof Color) {
    Color c = (Color) o; // Cast von 'Object' zu 'Color'
    IO.println(c.r);
}
```

Ein Cast ist quasi ein Versprechen von Dir an den Compiler: «*Ich bin mir sicher, dass dieses Objekt den Typ `Color` hat, vertraue mir.*». Während das Programm dann läuft, wird überprüft, ob dieses Versprechen auch eingehalten ist. Wenn das nicht der Fall ist, wird eine `ClassCastException` geworfen.

In *Java* schreibst Du für einen *Cast* den Typ, auf den gecastet werden soll, in Klammern vor die Expression mit dem zu castenden Wert, wie oben gezeigt.

**🤓 Allgemein betrachtet …**

Typ-Tests gibt es auch in vielen anderen Programmiersprachen. In *Python* verwendest Du, um zu prüfen, ob ein Wert `a` vom Typ `Type` ist, die Funktion `isinstance(a, Type)`.

*Casts* brauchst Du hingegen nur in Sprachen mit einem statischen Typsystem. In Python beispielsweise mit seinem Duck Typing wird ja sowieso erst zur Laufzeit und bei Bedarf geprüft, ob ein Objekt eine benötigte Eigenschaft hat.

Denke aber daran: Die kleine Beschwerlichkeit, Typen und eben auch Casts notieren zu müssen, bringt den Vorteil mit sich, dass eine ganze Reihe von Schreib- und Denkfehlern schon beim Compilieren sichtbar werden und nicht erst, wenn der Computer bei der Ausführung des Programms «darüber stolpert».

Du kennst Casts wahrscheinlich schon von primitiven Typen, z. B. wenn Du einen `double`-Wert zu einem `int`-Wert castest:

``` rouge highlight nowrap
double x = 3.14;
int n = (int) x; // Cast von 'double' zu 'int'
```

Für primitive Typen haben Casts eine leicht andere Bedeutung: Sie funktionieren immer, aber können zu Informationsverlust führen (wie im obigen Beispiel, wo die Nachkommastellen abgeschnitten werden). Bei Objekttypen hingegen gehen bei einem Cast nie Informationen verloren (das Objekt bleibt dasselbe) – wenn das Objekt allerdings nicht den im Cast angegebenen Typ hat, d. h. wenn Dein Versprechen an den Compiler falsch ist, dann stürzt das Programm zur Laufzeit ab:

``` rouge highlight nowrap
Object o = new Color(255, 0, 0);
Point p = (Point) o; // Laufzeitfehler: ClassCastException
```

Auf die `equals`-Methode übertragen, kannst Du `instanceof` und Casts verwenden, um zu prüfen, ob das Argument-Objekt tatsächlich ein «vergleichbares» Objekt ist (normalerweise vom selben Typ wie das aktuelle Objekt), und um dann darauf zuzugreifen. Andernfalls soll die Methode einfach `false` zurückgeben.

#### Übung: `equals`-Methode für `Color`

Probiere die neuen Werkzeuge gleich selbst aus, indem Du die `equals`-Methode für die `Color`-Klasse vervollständigst:

``` rouge highlight nowrap
public class Color {
    public final int r, g, b;

    public Color(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }

    public boolean equals(Object obj) {
        // TODO
    }
}
```

Verwende folgenden Testcode, um Deine Lösung zu überprüfen. Du kannst ihn einfach in die `Color`-Klasse einfügen und das Programm ausführen:

``` rouge highlight nowrap
void main() {
    Color red1 = new Color(255, 0, 0);
    Color red2 = new Color(255, 0, 0);
    Color green = new Color(0, 255, 0);

    IO.println("Erwartet: true,  tatsächlich: " + red1.equals(red2));
    IO.println("Erwartet: true,  tatsächlich: " + red2.equals(red1));
    IO.println("Erwartet: true,  tatsächlich: " + green.equals(green));
    IO.println("Erwartet: false, tatsächlich: " + red1.equals(green));
    IO.println("Erwartet: false, tatsächlich: " + green.equals(red1));
    IO.println("Erwartet: false, tatsächlich: " + red1.equals("Not a color"));
    IO.println("Erwartet: false, tatsächlich: " + red1.equals(255));
}
```

Führe zum Schluss nochmals das `ListTest`-Programm vom Anfang aus, um zu überprüfen, dass Deine `equals`-Methode auch von den Listenmethoden `contains` und `indexOf` verwendet wird.

**Lösung**

``` rouge highlight nowrap
public boolean equals(Object obj) {
    if (obj instanceof Color) {
        Color other = (Color) obj;
        return r == other.r && g == other.g && b == other.b;
    } else {
        return false;
    }
}
```

**`instanceof` mit Pattern-Variable**

Eine gute Java-IDE wird Dir in dieser Lösung übrigens eine Warnung anzeigen: «*Variable 'other' can be replaced with pattern variable*» oder ähnlich. Eine *Pattern-Variable* kombiniert `instanceof`-Check und Cast in einem Schritt:

Um Typtest und Cast zu kombinieren schreibst Du hinter dem Typ in der `instanceof`-Operation einfach noch einen neuen Variablennamen, d. h. den Namen einer Variablen, die in diesem Schritt gerade deklariert wird: `object instanceof Type variable` kombiniert also:

1.  einen Typtest («ist `object` zuweisungskompatibel mit `Type`?»),

2.  eine Variablendeklaration (`Type variable`) und

3.  eine Zuweisung (`variable = (Type) object`).

Dabei werden 1. immer, 2. und 3. nur bei positivem Ergebnis des Typtests ausgeführt.

Beispiel:

``` rouge highlight nowrap
public boolean equals(Object obj) {
    if (obj instanceof Color other) {
        return r == other.r && g == other.g && b == other.b;
    } else {
        return false;
    }
}
```

Der Vorteil dieser Schreibweise ist nicht einmal hauptsächlich die Kürze, sondern dass es kein «Versprechen» an den Compiler mehr braucht: Die Variable `other` ist nur dort definiert, wo der `instanceof`-Check erfolgreich war, in diesem Fall innerhalb des `if`-Blocks, aber nicht im `else`-Block. Es gibt also z. B. keine Möglichkeit, den Cast aus Versehen an der falschen Stelle zu machen, und eine `ClassCastException` ist ausgeschlossen.

Der Compiler ist diesbezüglich ziemlich «schlau» und versteht auch komplexere Fälle, z. B. wenn `instanceof` mit `&&` oder `||` kombiniert wird. Damit lässt sich die `equals`-Methode noch kompakter schreiben:

``` rouge highlight nowrap
public boolean equals(Object obj) {
    return obj instanceof Color other &&
            r == other.r && g == other.g && b == other.b;
}
```

Wenn Dir nicht klar ist, wie der Compiler in diesem Fall garantieren kann, dass kein Laufzeitfehler auftreten kann, dann schau Dir nochmals den Abschnitt über [bedingte Operatoren](../w01-programmieren/lernprogramm.html#conditional-vs-unconditional-operators) im Lernprogramm von Woche 1 an.😇

#### 2.4. Missbrauch von `instanceof`

Der `instanceof`-Operator und Casts hängen eng mit Polymorphie zusammen. Nur wenn in einer Variable Objekte von verschiedenen Typen gespeichert sein könnten, braucht es diese Werkzeuge. Dass Du sie erst eine Woche später kennenlernst, ist Absicht. Damit sollte nämlich klar sein, dass sie oft nicht gebraucht werden – Du hast sie schliesslich in keiner der [Übungen aus Woche 10](../w10-polymorphie-und-interfaces/vertiefungsaufgaben.html) verwendet. (Hoffentlich\!😉)

Im Gegenteil: Eine ausdrückliche Typunterscheidung mittels `instanceof` kann sogar schädlich sein. Ein Beispiel wäre, wenn Du das [Parkkartensystem](../w10-polymorphie-und-interfaces/lernprogramm.html#parking-system-class) aus Woche 10 so implementieren würdest:

``` rouge highlight nowrap
public double calculateRevenueAndReset() {
    double revenue = 0.0;
    for (ParkingCard card : cards.values()) {
        if (card instanceof IndividualCard) {
            IndividualCard ic = (IndividualCard) card;
            revenue += ic.totalTime() / 60.0 * IndividualCard.HOURLY_RATE;
            ic.setTotalTime(0);
        } else if (card instanceof GroupCard) {
            GroupCard gc = (GroupCard) card;
            revenue += gc.totalTime() / 60.0 * gc.hourlyRate();
            gc.setTotalTime(0);
        } else if (card instanceof FlatRateCard) {
            revenue += FlatRateCard.FLAT_RATE;
        }
    }
    return revenue;
}
```

Damit würdest Du praktisch sämtliche Vorteile von Polymorphie und Schnittstellen zunichtemachen:

  - Personen, die an `ParkingSystem` arbeiten, sind praktisch mit der vollen Komplexität aller Kartentypen konfrontiert. Das ist ein Beispiel, wie beim «Schneiden» eines Systems grosse statt kleine Oberflächen entstehen:
    
    

  - Das Hinzufügen neuer Kartentypen erfordert Änderungen in `ParkingSystem`.

  - Änderungen am Preismodell von bestehenden Kartentypen können ebenfalls Änderungen in `ParkingSystem` erfordern. Arbeitsteilung und gleichzeitige Entwicklung werden erschwert.

Der (übermässige) Einsatz von `instanceof` wird deshalb oft als [Code-Smell](https://de.wikipedia.org/wiki/Code-Smell) angesehen und Du solltest Dir bei jeder Verwendung gut überlegen, ob es nicht eine andere Lösung gibt, welche ohne ausdrückliche Typunterscheidung auskommt. Oft führt eine Lösung ohne `instanceof` zu kleineren Schnittstellen.

Übrigens: Betrachte nochmals die Interface-basierte Lösung für `ParkingSystem`:

``` rouge highlight nowrap
public double calculateRevenueAndReset() {
    double revenue = 0.0;
    for (ParkingCard card : cards.values()) {
        revenue += card.cost();
        card.reset();
    }
    return revenue;
}
```

Auf der Implementierungsebene findet natürlich auch hier noch eine Typunterscheidung statt, schliesslich muss je nach Kartentyp eine andere Implementierung von `cost` und `reset` aufgerufen werden. Aber diese Typunterscheidung geschieht *implizit* durch [dynamische Bindung](../w10-polymorphie-und-interfaces/lernprogramm.html#polymorphism-dynamic-binding), und da alle Implementierungen ja denselben «Schnittstellen-Vertrag» erfüllen (repräsentiert durch `interface ParkingCard`), ist es auf der Klientenseite auch egal, welcher genaue Typ das dann ist.

### 3\. Callback & Sequenzdiagramme

Mit der «richtigen» `equals`-Methode in `Color` funktioniert das Beispiel vom Anfang nun wie erwartet:

``` rouge highlight nowrap
var colors = List.of(new Color(255, 0, 0), new Color(0, 255, 0),
                     new Color(0, 0, 255), new Color(255, 255, 255));
IO.println(colors.contains(new Color(0, 0, 255))); // true
IO.println(colors.indexOf(new Color(0, 255, 0)));  // 1
```

Vielleicht findest Du es erstaunlich, wie viele Konzepte und Sprachkonstrukte Du brauchst, nur um Objekte in einer Liste zu finden. Letztere fallen in dynamisch typisierten Sprachen mit [Duck-Typing](../w10-polymorphie-und-interfaces/lernprogramm.html#duck-typing) natürlich wieder weg. Aber die grundlegenden Konzepte – hier Identität und Gleichwertigkeit – musst Du so oder so verstehen, unabhängig von der Programmiersprache.

Und noch ein grundlegendes Konzept: *Callback*.

Durch die `equals`-Methode in `Color` ist die Interaktion zwischen Deinem Programm und der Liste aus der Standardbibliothek relativ komplex geworden. Mach zum Vergleich kurz einen Schritt zurück und betrachte die einfachste mögliche Interaktion zwischen einem Programm und einer Bibliothek (Standardbibliothek oder sonstige): Das Programm ruft eine Methode der Bibliothek auf, und die Bibliothek liefert ein Ergebnis zurück.

Ein Beispiel dafür war das [erste Programm](#contains-indexof) oben mit der Liste von Zahlen und dem Aufruf von `contains` oder `indexOf`. Das lässt sich mit einem [*Sequenzdiagramm*](https://de.wikipedia.org/wiki/Sequenzdiagramm) veranschaulichen:

ProgrammStandardbibliothek

App

List

App

List

AppList

App

List

indexOfint

Mit einer Liste von `Color`-Objekten wird die Interaktion deutlich komplexer: Dein Programm ruft `indexOf` auf der Liste auf und während der Ausführung von `indexOf` ruft die Liste mehrfach die `equals`-Methode auf Deinen `Color`-Objekten auf, um Gleichwertigkeit zu prüfen. Das sieht im Sequenzdiagramm so aus:

ProgrammStandardbibliothek

App

App

Color-Objekte

Color-Objekte

List

List

App

App

Color-Objekte

Color-Objekte

List

List

AppColor-ObjekteList

App

App

Color-Objekte

Color-Objekte

List

List

indexOfequalsbooleanequalsbooleanweitere Aufrufe von equalsint

Du siehst, dass in diesem Diagramm die durchgezogenen Pfeile nicht nur von links (Programm) nach rechts (Bibliothek) zeigen, sondern auch von rechts nach links. Man nennt diese Art von Interaktion *Callback*: Das Programm ruft eine Methode der Bibliothek auf, und die Bibliothek ruft während der Ausführung dieser Methode «zurück».

Ein weiteres Beispiel für Callback hast Du letzte Woche in der [Swiss-Map-Aufgabe](../w10-polymorphie-und-interfaces/vertiefungsaufgaben.html#swiss-map) gesehen. Da übergibst Du mittels `addComponent` Deine `City`-, `Lake`- und `Mountain`-Objekte an die GUI-Bibliothek und rufst `runUntilClosed` auf. Während der Ausführung von `runUntilClosed` «ruft» die GUI-Bibliothek dann kontinuierlich «zurück», indem sie die Methoden `draw`, `getInteractiveArea`, `onMouseEnter` usw. Deiner Objekte aufruft:

ProgrammGUI-Bibliothek

App

App

City-, Lake-, Mountain-Objekte

City-, Lake-, Mountain-Objekte

City-, Lake-, Mountain-Objekte

GUI

GUI

GUI

App

App

City-, Lake-, Mountain-Objekte

City-, Lake-, Mountain-Objekte

GUI

GUI

AppCity-, Lake-, Mountain-ObjekteGUI

App

App

City-, Lake-, Mountain-Objekte

City-, Lake-, Mountain-Objekte

City-, Lake-, Mountain-Objekte

GUI

GUI

GUI

addComponentrunUntilCloseddrawgetInteractiveAreaShapeonMouseEnterweitere Aufrufe von draw, getInteractiveArea, onMouseEnter, etc.

**🤓 Genau genommen …**

Die Interaktion ist sogar nochmals eine Stufe komplexer, denn in Deinen `draw`-Methoden rufst Du wiederum Methoden der GUI-Bibliothek auf, z. B. `drawCircle` oder `drawString`. Es gibt quasi einen doppelten Callback:

ProgrammGUI-Bibliothek

App

App

City-, Lake-, Mountain-Objekte

GUI

GUI

GUI

GUI

App

App

City-, Lake-, Mountain-Objekte

City-, Lake-, Mountain-Objekte

GUI

GUI

AppCity-, Lake-, Mountain-ObjekteGUI

App

App

City-, Lake-, Mountain-Objekte

GUI

GUI

GUI

GUI

runUntilCloseddrawdrawCirclevoiddrawStringvoidvoidvoid

Das Konzept von Callbacks hängt eng mit unserem Oberthema der Schnittstellen und Arbeitsteilung zusammen. Wenn Du eine Bibliothek verwendest und nur Methoden der Bibliothek aufrufst, wie im ersten Beispiel mit `contains` und `indexOf` mit Zahlen, dann braucht es im Allgemeinen keine Interface-Typen. Zwar wird in diesem spezifischen Fall das `List`-Interface verwendet, aber das Beispiel würde genauso gut mit einer konkreten Klasse wie `ArrayList` funktionieren:

``` rouge highlight nowrap
ArrayList<Integer> numbers = new ArrayList<>(...);
IO.println(numbers.contains(13));
IO.println(numbers.indexOf(7));
```

Da die (Standard-)Bibliothek bereits fertig gebaut ist, wenn Du Dein Programm schreibst, spielt es für Dich keine Rolle, ob Du Methoden auf einem Interface-Typ oder auf einer konkreten Klasse aufrufst.

Wenn hingegen Callbacks involviert sind, wie im GUI-Beispiel, dann braucht es (normalerweise) zwingend Interfaces – gerade *weil* die Bibliothek geschrieben wird, bevor Dein Programm existiert (und weil die Bibliothek von vielen verschiedenen Programmen verwendet werden soll). Da die Personen, welche die Bibliothek entwickeln, also nicht wissen können, auf welche konkreten Klassen die Bibliothek später Methoden aufrufen wird, müssen sie stattdessen ein Interface definieren, und «gegen dieses Interface» programmieren. Die Client-Programme implementieren dann dieses Interface in ihren eigenen Klassen und machen so die Callbacks möglich:



Damit stellt sich allerdings die Frage, weshalb das bei der `equals`-Methode nicht der Fall ist\! Diese konntest Du ja einfach so zu Deiner Klasse hinzufügen, ohne dass Du «`implements` irgendwas» schreiben musstest.🤔

### 4\. Die Schnittstellen der `Object`-Klasse

#### 4.1. Die `toString`-Schnittstelle

Es handelt sich bei `equals` offenbar um eine spezielle Methode, welche alle möglichen Klassen ohne `implements` implementieren können. Und es ist nicht die einzige solche Methode: Du hast vielleicht schon ein paar mal eine `toString`-Methode gesehen oder sogar implementiert. Wozu braucht es diese?

Betrachte dazu folgendes Beispiel:

``` rouge highlight nowrap
IO.println(List.of(1, 2, 3));
IO.println(List.of("A", "B", "C"));
IO.println(List.of(new Point(1, 2), new Point(3, 4), new Point(5, 6)));
```

Die Ausgabe sieht so aus:

``` nowrap
[1, 2, 3]
[A, B, C]
[java.awt.Point[x=1,y=2], java.awt.Point[x=3,y=4], java.awt.Point[x=5,y=6]]
```

Auch wenn die letzte Zeile etwas unübersichtlich ist, werden alle Objekte verständlich dargestellt. Vergleiche das mit folgendem Programm, das wieder die `Color`-Klasse von vorher verwendet:

``` rouge highlight nowrap
void main() {
    IO.println(List.of(
            new Color(255, 0, 0),
            new Color(0, 255, 0),
            new Color(0, 0, 255)));
}
```

Welche Ausgabe erwartest Du? Aufgrund Deiner Erfahrung mit `equals` hast Du vielleicht schon eine Ahnung, in welcher Richtung es gehen könnte.

**Auflösung**

Die Ausgabe lautet ungefähr so:

``` nowrap
[Color@4783da3f, Color@378fd1ac, Color@49097b5d]
```

Also ziemlich nutzlos. Ähnlich wie bei `equals` kann die Java-Standardbibliothek nicht wissen, wie Objekte Deiner eigenen Klassen in eine String-Repräsentation umgewandelt werden sollen, und fällt auf eine Standardimplementation zurück. Diese gibt offenbar den Klassennamen und eine Art von Kennnummer aus.

Ebenfalls wie bei `equals` kannst Du das Verhalten ändern, indem Du eine spezielle Methode zu Deiner Klasse hinzufügst, eben die `toString`-Methode. Zum Beispiel:

``` rouge highlight nowrap
public class Color {
    public final int r, g, b;

    // ...

    public String toString() {
        return "Color(" + r + ", " + g + ", " + b + ")";
    }
}
```

Mit dieser `toString`-Methode sieht die Ausgabe des Programms dann so aus:

``` nowrap
[Color(255, 0, 0), Color(0, 255, 0), Color(0, 0, 255)]
```

Und genau wie bei `equals` steckt das Konzept von Callback dahinter:

ProgrammStandardbibliothek

App

App

Color-Objekte

Color-Objekte

IO

IO

List

List

App

App

Color-Objekte

Color-Objekte

IO

IO

List

List

AppColor-ObjekteIOList

App

App

Color-Objekte

Color-Objekte

IO

IO

List

List

printlntoStringtoStringStringtoStringStringweitere Aufrufe von toStringString

Die `toString`-Methode wird übrigens nicht nur verwendet, wenn Du Deine Objekte in eine Liste packst. Auch wenn Du einzelne Objekte mit `println` ausgibst oder den `+`-Operator verwendest, kommt sie zum Einsatz:

``` rouge highlight nowrap
Color c = new Color(128, 64, 32);
IO.println(c);                    // ruft c.toString() auf
String s = "Farbe: " + c;         // ruft c.toString() auf
```

#### 4.2. Die `Object`-Klasse & Vererbung

Nachdem Du schon zwei «spezielle» Methoden kennengelernt hast, die Du ohne `implements` zu Deinen Klassen hinzufügen kannst, fragst Du Dich vielleicht, ob es noch mehr gibt, und wie Du das herausfinden könntest. Vielleicht leuchtet Dir das Ganze auch nicht zu 100 % ein – wenn man Callbacks sauber mit Interfaces realisieren kann, wieso gibt es dann Methoden, die ohne Interface funktionieren?

Tatsächlich steckt mehr hinter diesen «speziellen» Methoden. Die Methoden selbst sind eigentlich gar nicht speziell. Vielmehr sind es ganz normale Methoden, aber sie gehören zu einer speziellen *Klasse*: der `Object`-Klasse.

Erinnere Dich nochmals an die `equals`-Methode mit dem Parametertyp `Object`. Dieser `Object`-Typ kommt nicht aus dem Nichts, sondern genau wie `Color`, `Point`, `String` usw. ist `Object` eine Klasse. Dass `Object` dennoch der Supertyp aller anderen Typen ist, hängt damit zusammen, dass eine Subtyp-Supertyp-Beziehung in Java nicht nur über Interfaces, sondern auch über *Vererbung* entstehen kann.

Du kannst zum Beispiel eine Klasse `ColorWithAlpha` definieren, welche die `Color`-Klasse um einen [Alphakanal](https://de.wikipedia.org/wiki/Alphakanal) erweitert:

``` rouge highlight nowrap
public class ColorWithAlpha extends Color {
    public final int a;

    // ...
}
```

Die `ColorWithAlpha`-Klasse *erbt* grundsätzlich alle Attribute und Methoden der `Color`-Klasse und gilt als Subtyp von `Color`. Es ist allerdings auch möglich, Methoden zu *überschreiben* (also neu zu definieren). Zum Beispiel könntest Du die `toString`-Methode überschreiben, um den Alphakanal mit auszugeben:

``` rouge highlight nowrap
public class ColorWithAlpha extends Color {
    public final int a;

    // ...

    public String toString() { // überschreibt toString aus Color
        return "ColorWithAlpha(" + r + ", " + g + ", " + b + ", " + a + ")";
    }
}
```

Dadurch entsteht wiederum Polymorphie: Eine Variable vom Typ `Color` kann nicht nur auf Objekte der Klasse `Color`, sondern auch auf Objekte der Klasse `ColorWithAlpha` zeigen. Und wenn eine Methode aufgerufen wird, die in `ColorWithAlpha` überschrieben wurde, dann wird mittels dynamischer Bindung die korrekte Implementierung aufgerufen:

``` rouge highlight nowrap
Color color = new ColorWithAlpha(255, 0, 0, 128);
IO.println(color); // ruft toString aus ColorWithAlpha auf
```

Wir werden in «Programmieren 1» nicht mehr gross auf Vererbung eingehen; während die Grundidee relativ einfach ist, gibt es viele haarige Details, Fallstricke und Einschränkungen. Insbesondere können (in Java) Klassen nur von einer einzigen Superklasse erben, während sie beliebig viele Interfaces implementieren können.

Vererbung hilft aber beim Verständnis, woher die Methoden `equals` und `toString` kommen, und weshalb sie ohne `implements` funktionieren: Die `Object`-Klasse gilt implizit als Superklasse *aller* Klassen in Java und enthält Default-Implementationen für die Methoden `equals`, `toString` und einige weitere. Das bedeutet:

  - Wenn Du eine Klasse ohne `equals` oder `toString` definierst, dann erbt sie die Default-Implementationen aus der `Object`-Klasse. Du kannst diese Methoden übrigens anschauen, der Source-Code der `Object`-Klasse ist wie der Rest der Java-Standardbibliothek [öffentlich verfügbar](https://github.com/openjdk/jdk25u/blob/master/src/java.base/share/classes/java/lang/Object.java):
    
    ``` rouge highlight nowrap
    public class Object {
        // ...
        public boolean equals(Object obj) {
            return (this == obj);
        }
        // ...
    }
    ```

  - Wenn Du eine Klasse mit einer eigenen `equals`- oder `toString`-Methode definierst, dann *überschreibst* Du die Default-Implementationen aus der `Object`-Klasse. Durch dynamische Bindung wird automatisch Deine Implementation aufgerufen, wenn die Methode auf einem Objekt Deiner Klasse aufgerufen wird.

Jetzt wird auch klar(er), weshalb die `equals`-Methode als Parametertyp unbedingt `Object` haben muss: Auf Ebene der `Object`-Klasse, wo die Methode definiert ist, macht kein anderer Typ Sinn. Und wenn Du die Methode in Deiner Klasse überschreiben willst, dann muss die Signatur gleich sein, wie das auch beim Implementieren von Interfaces der Fall ist.

**🤓 Genau genommen …**

Tatsächlich muss beim Überschreiben einer Methode nicht alles exakt gleich sein (z. B. beim Rückgabetyp gibt es einen gewissen Spielraum), aber die Methode muss *kompatibel* sein. Was das genau bedeutet, geht über «Programmieren 1» hinaus. Ein speziellerer Parametertyp, z. B. `Color` statt `Object`, ist aber auf jeden Fall nicht kompatibel. Das Tückische daran: Der Compiler meldet in diesem Fall keinen Fehler. Die Methode *überschreibt* dann einfach nicht die `equals`-Methode aus `Object`, sondern ist eine zusätzliche Methode mit demselben Namen (man nennt das *Überladen*). Genau das ist mit der ersten Version von `equals` in diesem Lernprogramm passiert – deshalb wurde sie von `contains` und `indexOf` nicht verwendet.

**Die `@Override`-Annotation**

Damit Dir ein solcher Fehler nicht unbemerkt passiert, kannst Du eine Methode, die eine Methode aus einer Superklasse oder einem Interface überschreiben bzw. implementieren soll, mit `@Override` markieren:

Die *Annotation* `@Override` schreibst Du direkt vor die Methodendeklaration:

``` rouge highlight nowrap
@Override
public boolean equals(Object obj) {
    // ...
}
```

Der Compiler prüft dann, ob die Methode tatsächlich eine Methode eines Supertyps überschreibt bzw. implementiert. Falls nicht, z. B. wegen eines falschen Parametertyps wie bei `equals(Color other)`, meldet er einen Kompilierfehler.

`@Override` ist optional, aber empfehlenswert. Viele IDEs fügen die Annotation automatisch hinzu, wenn sie eine Methode für Dich generieren.

#### Übung: Problem mit `HashMap`

Du kennst nun die Bedeutung der `equals`-Methode für Collections wie Listen. Für Sets und Maps ist sie umso wichtiger, schliesslich speichern diese Collections keine duplizierten Elemente (bzw. Schlüssel). Ob zwei Objekte als Duplikate gelten, ist wieder über Gleichwertigkeit, also `equals`, definiert.

In diesem Zusammenhang untersuchst Du in dieser Übung ein weiteres, verwandtes Problem. Im Repository mit der Vorlage für diese Woche (siehe [Index-Seite](index.html)) findest Du im Package `….imagestats` ein Programm, das die verschiedenen Farben in einem Bild zählt. Es verwendet dazu eine `HashMap<Color, Integer>`, in der die Farben als Schlüssel und die Anzahl Vorkommen als Wert gespeichert werden.

Leider gibt es ein Problem in diesem Programm. Führe es mit verschiedenen Bildern aus (es sind bereits einige Beispielbilder im `resources`-Ordner vorhanden) und versuche herauszufinden, was nicht stimmt. Wenn Du eine Hypothese hast, versuche, das Problem einzugrenzen und erstelle ein neues Programm mit einem [*Minimalbeispiel*](https://de.wikipedia.org/wiki/Minimalbeispiel), das das Problem reproduziert (*minimal reproducible example*). Du musst das Problem aber nicht lösen.

**Lösung**

Das Problem ist, dass die Bilder zum Teil Farben doppelt enthalten, aber das Programm die Duplikate nicht erkennt. Für das Bild «prog1.png» meldet das Programm zum Beispiel gegen die 250'000 verschiedene Farben – dabei kommen tatsächlich nur *drei* verschiedene Farben vor: Gelb, Schwarz und ein Zwischenton.

Ein Minimalbeispiel könnte so aussehen:

``` rouge highlight nowrap
void main() {
    var map = new HashMap<Color, Integer>();
    map.put(new Color(255, 0, 0), 1);
    map.put(new Color(255, 0, 0), 2);
    IO.println(map);
}
```

Die Ausgabe lautet:

``` nowrap
{Color(255, 0, 0)=1, Color(255, 0, 0)=2}
```

Oder vielleicht bist Du noch weiter gegangen und hast gemerkt, dass das Problem auch mit einem `HashSet` auftritt und es nicht einmal Schlüssel-Wert-Paare braucht:

``` rouge highlight nowrap
void main() {
    var set = new HashSet<Color>();
    set.add(new Color(255, 0, 0));
    set.add(new Color(255, 0, 0));
    IO.println(set.size()); // Erwartet: 1, tatsächlich: 2
}
```

Das Erstaunliche am Ganzen ist ja, dass das Problem trotz korrekt implementierter `equals`-Methode auftritt.🤔

#### 4.3. Funktionsweise von `HashSet` und `HashMap`

Um das Problem zu verstehen, musst Du die grundsätzliche Funktionsweise von `HashSet` und `HashMap` kennen.

In Woche 6 hast Du anhand eines [Experiments](../w06-listen-sets-maps/lernprogramm.html#hashset-experiment) festgestellt, dass die `contains`-Operation für `HashSet` extrem schnell ist, offenbar nahezu \\(O(1)\\), im Gegensatz zu \\(O(n)\\) bei Listen. Das Gleiche gilt für `add` und `remove` und bei `HashMap` für `containsKey`, `get`, `put` und `remove`:

| Klasse    | Methode                   | Laufzeit   |
| --------- | ------------------------- | ---------- |
| `HashSet` | `contains(Object o)`      | \\(O(1)\\) |
| `HashSet` | `add(E element)`          | \\(O(1)\\) |
| `HashSet` | `remove(Object o)`        | \\(O(1)\\) |
| `HashMap` | `containsKey(Object key)` | \\(O(1)\\) |
| `HashMap` | `get(Object key)`         | \\(O(1)\\) |
| `HashMap` | `put(K key, V value)`     | \\(O(1)\\) |
| `HashMap` | `remove(Object key)`      | \\(O(1)\\) |

Wie ist das möglich? Wie kann eine Collection mit (praktisch) unbegrenzt vielen Elementen in konstanter Zeit prüfen, ob ein Element enthalten ist?

Die Antwort liegt in einer Technik namens *Hashing* (daher auch die Namen `HashSet` und `HashMap`). Betrachte dazu folgendes Beispielprogramm:

``` rouge highlight nowrap
Set<String> avengers = new HashSet<>();
avengers.add("Iron Man");
avengers.add("Cap");
avengers.add("Thor");
avengers.add("Thor"); // schon vorhanden
```

Ein `HashSet` speichert die Elemente intern in einem Array, ähnlich wie eine `ArrayList`:



Wie Du siehst, werden die Elemente aber nicht in der Reihenfolge gespeichert, in der sie hinzugefügt wurden, sondern an einer Position, die durch eine sogenannte *Hash-Funktion* bestimmt wird. Vereinfacht passieren beim Einfügen (oder Suchen) eines Elements `element` folgende Schritte:

1.  Die Hash-Funktion wird auf das Element angewendet:
    
    ``` rouge highlight nowrap
    int hash = hash(element);
    ```

2.  Der Hash-Wert wird in einen gültigen Index für das interne Array umgewandelt (z. B. mittels Modulo-Operation):
    
    ``` rouge highlight nowrap
    int index = hash % table.length;
    ```

3.  Es wird geprüft, ob diese Position im Array noch leer ist:
    
    ``` rouge highlight nowrap
    if (table[index] == null) {
    ```

4.  Wenn ja, wird das Element dort gespeichert (beim Einfügen) oder es wird `false` zurückgegeben (beim Suchen):
    
    ``` rouge highlight nowrap
    table[index] = element;
    ```

5.  Wenn an dieser Position bereits ein Element gespeichert ist, wird es mit dem gesuchten Element mittels `equals` verglichen. Sind die beiden gleichwertig, dann ist das Element bereits vorhanden: Beim Einfügen passiert nichts, beim Suchen wird `true` zurückgegeben. (Und wenn sie nicht gleichwertig sind? Mehr dazu gleich in der Übung.)
    
    ``` rouge highlight nowrap
    } else if (table[index].equals(element)) {
    ```

Der Clou ist, dass die Hash-Funktion *schnell* berechnet werden kann – unabhängig von der Anzahl Elemente im Set, deshalb \\(O(1)\\) – und dass sie für gleichwertige Objekte (z. B. zweimal `"Thor"`) *immer* den gleichen Hash-Wert produziert. Wenn also zum ersten Mal `avengers.add("Thor")` aufgerufen wird, dann ist an der berechneten Position im Array noch kein Element gespeichert, und `"Thor"` wird dort abgelegt:



Beim zweiten Aufruf von `avengers.add("Thor")` wird die gleiche Position im Array berechnet, aber diesmal ist dort bereits `"Thor"` gespeichert. Der Vergleich mittels `equals` ergibt `true`, also wird `"Thor"` kein zweites Mal eingefügt.

Eine `HashMap` funktioniert genau gleich, nur dass anstatt eines einzelnen Elements ein Schlüssel-Wert-Paar im Array gespeichert wird. Die Hash-Funktion wird dabei nur auf den Schlüssel angewendet.

**🤓 Genau genommen …**

Tatsächlich verwendet `HashSet<E>` in Java intern einfach eine `HashMap<E, Object>`, bei der als Werte überall ein Dummy-Objekt verwendet wird. `add` ruft also intern `put` auf, `contains` ruft `containsKey` auf, usw. Das ist eine übliche Implementierungstechnik, um Code-Duplizierung zu vermeiden.

Deshalb auch der Name `table` für das interne Array in den obigen Beispielen – es handelt sich eigentlich um die interne Tabelle der `HashMap`.

#### Übung: `HashSet` genauer verstehen

Die Funktionsweise von `HashSet` wurde oben vereinfacht dargestellt. Überlege kurz, weshalb die beschriebene Vorgehensweise nicht die ganze Wahrheit sein kann. Es gibt eine ganze Reihe von Aspekten, die noch nicht berücksichtigt wurden.

(Für *Programmieren 1* reicht es, wenn Du die grundsätzliche Funktionsweise wie oben beschrieben verstehst, aber vielleicht findest Du es interessant, ein bisschen weiterzudenken. Im Detail lernst Du die Lösung zu den verschiedenen Aspekten kennen, wenn Du *Algorithmen und Datenstrukturen* eingehender studierst.)

Mach Dir insbesondere Gedanken zum Zusammenhang zwischen *Gleichwertigkeit* und der `hash(…)`-Funktion.

**Lösung**

  - Im ersten Schritt oben kann es passieren, dass verschiedene Objekte denselben Hash-Wert produzieren. Man nennt das eine *Hash-Kollision*, dazu später mehr.

  - Im zweiten Schritt wird der Hash-Wert mittels Modulo-Operation in einen Index umgewandelt. Auch hier kann es offensichtlich zu Kollisionen kommen. Ein `HashSet` muss also irgendwie mit Kollisionen umgehen können.

  - Wie gross soll das interne Array sein? Wenn es zu klein ist, gibt es tendenziell mehr Kollisionen, wenn es zu gross ist, wird Speicher verschwendet. Die Grösse sollte wohl dynamisch angepasst werden können, aber dann müssen die Elemente neu verteilt werden. Auch das muss irgendwie effizient gelöst werden.

  - Der Hash-Wert kann negativ sein, dann liefert auch die Modulo-Operation `%` einen negativen Wert – also keinen gültigen Index. Auch das muss bei der Umwandlung berücksichtigt werden.

  - **Wie kann eine `hash(…)`-Funktion mit beliebigen Objekten und entsprechend beliebigen Definitionen von Gleichwertigkeit umgehen?**

#### 4.4. Die `hashCode`-Schnittstelle

Die Antwort auf die letzte Frage der vorherigen Lösung ist auch der Schlüssel zum Verständnis des [Problems mit der `HashMap`](#hashmap-problem). Sie ist ganz einfach: *Es gibt keine* allgemeine `hash(…)`-Funktion, welche für beliebige Definitionen von Gleichwertigkeit funktioniert.

**🤓 Genau genommen …**

Du könntest vielleicht auf die Idee kommen, dass die `hash(…)`-Funktion irgendwie die `equals`-Methode verwenden könnte, aber damit gibt es zwei Probleme:

1.  Die `equals`-Methode vergleicht immer *zwei* Objekte, aber die `hash(…)`-Funktion muss für ein *einzelnes* Objekt funktionieren.

2.  Die `equals`-Methode gibt nur einen `boolean`-Wert zurück, also einen Wert mit dem kleinstmöglichen Informationsgehalt: 1 Bit. Die `hash(…)`-Funktion sollte hingegen einen Wert mit möglichst viel Informationsgehalt zurückgeben, um Kollisionen zu minimieren.

Alles weist darauf hin, dass eine weitere Schnittstelle gebraucht wird, mit welcher *Deine Objekte* der `HashSet`- und `HashMap`-Implementierungen mitteilen können, wie sie gehasht werden sollen.

Diese Schnittstelle heisst `hashCode` und ist eine weitere Methode der `Object`-Klasse. Die Signatur lautet:

``` rouge highlight nowrap
public int hashCode();
```

Du kannst also einfach eine `hashCode`-Methode zu Deiner Klasse hinzufügen, um zu definieren, wie Objekte dieser Klasse gehasht werden sollen. Zum Beispiel könnte eine mögliche Implementation für die `Color`-Klasse so aussehen:

``` rouge highlight nowrap
public int hashCode() {
    return 256 * 256 * r + 256 * g + b;
}
```

oder gleichwertig mit der Idee von [Woche 2 zum Lesen einer Zahl in einem String](../w02-dekomposition_und_invarianten/lernprogramm.html#number_parsing_invariant):

``` rouge highlight nowrap
public int hashCode() {
    return (r * 256 + g) * 256 + b;
}
```

Füge die oben gezeigte `hashCode`-Methode in die `Color`-Klasse in der [`HashMap`-Übung](#hashmap-problem) ein, und Dein Minimalbeispiel und das `ImageStats`-Programm sollten korrekt funktionieren\!

Und weshalb vorher nicht? Wenn eine Klasse `hashCode` *nicht* überschreibt, dann erbt sie die Default-Implementation aus `Object`, und diese gibt einen nicht kontrollierbaren Hash-Wert zurück, der für zwei Objekte unterschiedlich sein kann, auch wenn die Objekte laut `equals` gleichwertig sind. Dadurch können zwei gleichwertige Objekte an unterschiedlichen Positionen im internen Array einer `HashSet` oder `HashMap` landen, und die Duplikaterkennung funktioniert nicht\!

#### 4.5. `hashCode`-Vertrag

Damit `HashSet` und `HashMap` korrekt funktionieren, gibt die `hashCode`-Schnittstelle einen *Vertrag* vor, den alle Implementierungen von `hashCode` einhalten müssen. Dieser Vertrag ist in der [Dokumentation der `Object`-Klasse](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Object.html#hashCode\(\)) beschrieben und lautet wie folgt:

> The general contract of `hashCode` is:
> 
>   - Whenever it is invoked on the same object more than once \[…​\], the `hashCode` method must consistently return the same integer, provided no information used in `equals` comparisons on the object is modified. \[…​\].
> 
>   - If two objects are equal according to the `equals` method, then calling the `hashCode` method on each of the two objects must produce the same integer result.
> 
>   - It is **not** required that if two objects are unequal according to the `equals` method, then calling the `hashCode` method on each of the two objects must produce distinct integer results. However, the programmer should be aware that producing distinct integer results for unequal objects may improve the performance of hash tables.

Kurz zusammengefasst: Wenn `a.equals(b)` gilt, dann muss auch `a.hashCode() == b.hashCode()` gelten. Wenn `!a.equals(b)`, dann ist es von Vorteil, wenn `a.hashCode() != b.hashCode()`, aber das ist nicht zwingend erforderlich – und auch nicht immer möglich, wie Du gleich sehen wirst.

#### 4.6. `hashCode` implementieren

Bei der `Color`-Klasse liegt die spezielle Situation vor, dass eine `hashCode`-Methode ohne Hash-Kollisionen möglich ist, solange man nur 256 verschiedene Werte pro Kanal zulässt ([*True Color*](https://de.wikipedia.org/wiki/True_Color)); dann gibt es nur 256 × 256 × 256 = 2²⁴ = 16'777'216 mögliche Farben während der `int`-Rückgabewert der `hashCode`-Methode 2³² = 4'294'967'296 verschiedene Werte annehmen kann. Indem die R- und G-Komponenten mit 256 × 256 bzw. 256 multipliziert werden, wird sichergestellt, dass jede Farbe einen eindeutigen Hash-Wert erhält.

Im Allgemeinen ist es aber nicht möglich, eine `hashCode`-Methode ohne Kollisionen zu implementieren. Überlege Dir zum Beispiel, wie eine `hashCode`-Methode für Strings aussehen könnte. Es gibt im Prinzip unbegrenzt viele verschiedene Zeichenketten, entsprechend kann es keine Hash-Funktion ohne Kollisionen geben:



Deshalb schreibt der `hashCode`-Vertrag nur vor, dass gleichwertige Objekte denselben Hash-Wert haben müssen, aber nicht, dass ungleiche Objekte unterschiedliche Hash-Werte haben müssen – weil das eben nicht immer möglich ist.

Wie programmierst Du trotzdem eine sinnvolle `hashCode`-Methode? Der Standardansatz ist, die Hash-Werte der einzelnen Attribute best-effort-mässig zu kombinieren (oder im Fall von `int`-Attributen o. ä. die Werte selbst). Zum Beispiel könnte eine mögliche Implementation für eine `Address`-Klasse so aussehen:

``` rouge highlight nowrap
public class Address {
    private final String street;
    private final int number;
    private final String city;
    private final int zipCode;

    // ...

    public int hashCode() {
        int hash = 1;
        hash = 31 * hash + street.hashCode();
        hash = 31 * hash + number;
        hash = 31 * hash + city.hashCode();
        hash = 31 * hash + zipCode;
        return hash;
    }
}
```

Die Zahl 31 ist ein Stück weit willkürlich gewählt, aber sorgt zumindest dafür, dass die Hash-Werte für `Address`-Objekte etwas besser im `int`-Bereich verteilt werden, als wenn man die Hash-Werte der Attribute einfach nur addieren würde.

#### Übung: `hashCode`-Vertrag erfüllt?

Überprüfe kurz Dein Verständnis vom `hashCode`-Vertrag und entscheide für jede der folgenden Klassen, ob er eingehalten ist. Begründe Deine Antwort.

1.  ``` rouge highlight nowrap
    public class Coordinate {
        private final int x, y;
    
        // ...
    
        public boolean equals(Object o) {
            return o instanceof Coordinate &&
                    x == ((Coordinate) o).x &&
                    y == ((Coordinate) o).y;
        }
    
        public int hashCode() {
            return x + y;
        }
    }
    ```

2.  ``` rouge highlight nowrap
    public class DoubleString {
        private final String s1, s2;
    
        // ...
    
        public boolean equals(Object o) {
            if (o instanceof DoubleString) {
                DoubleString other = (DoubleString) o;
                return s1.equals(other.s1) && s2.equals(other.s2);
            } else {
                return false;
            }
        }
    
        public int hashCode() {
            return 31 * s1.hashCode() - s2.hashCode();
        }
    }
    ```

3.  ``` rouge highlight nowrap
    public class Person {
        private final String name;
        private final int age;
    
        // ...
    
        public boolean equals(Object o) {
            if (!(o instanceof Person)) {
                return false;
            }
            return name.equals(((Person) o).name);
        }
    
        public int hashCode() {
            return 31 * name.hashCode() + age;
        }
    }
    ```

4.  ``` rouge highlight nowrap
    public class Color {
        private final int r, g, b;
    
        // ...
    
        public boolean equals(Object o) {
            if (o instanceof Color) {
                Color other = (Color) o;
                return r == other.r && g == other.g && b == other.b;
            } else {
                return false;
            }
        }
    
        public int hashCode() {
            return 42;
        }
    }
    ```

**Lösungen**

1.  `Coordinate` erfüllt den Vertrag. Zwei Koordinaten sind laut `equals` genau dann gleichwertig, wenn sie dieselben `x`- und `y`-Koordinaten haben. Der `hashCode` ist die Summe der Koordinaten; wenn zwei Objekte dieselben `x`- und `y`-Werte haben, ist auch die Summe gleich.  
    Allerdings ist `hashCode` nicht ideal implementiert, denn zwei verschiedene `Coordinate`-Objekte bei denen einfach die Werte von `x` und `y` vertauscht sind, haben so denselben Hash-Wert.

2.  `DoubleString` erfüllt den Vertrag. Ähnlich wie bei `Coordinate` werden beide Attribute der Klasse in `equals` verglichen und in `hashCode` kombiniert. Entscheidend kommt hier aber noch hinzu, dass auch die `String`-Klasse den `hashCode`-Vertrag erfüllt. Damit ist garantiert, dass zwei `DoubleString`-Objekte mit gleichen Attributen auch den gleichen `hashCode` haben.

3.  `Person` erfüllt den Vertrag **nicht**. Zwei Personen sind laut `equals` gleich, wenn sie denselben Namen haben; das Alter spielt keine Rolle. Der Hash-Wert wird aber auch durch das Alter beeinflusst. Das bedeutet, dass zwei Personen mit gleichem Namen aber unterschiedlichem Alter unterschiedliche Hash-Werte haben können, obwohl sie laut `equals` gleichwertig sind.
    
    (Ob diese `equals`-Methode sinnvoll ist, ist eine andere Frage. Aber der `hashCode`-Vertrag gilt unabhängig davon.)

4.  `Color` erfüllt den Vertrag. Obwohl `hashCode` immer denselben Wert (42) zurückgibt, gilt trotzdem: Wenn zwei `Color`-Objekte laut `equals` gleichwertig sind, dann haben sie auch denselben Hash-Wert (nämlich 42😏). Dasselbe gilt zwar auch für ungleiche Objekte; das ist verheerend für die Effizienz von `HashSet` und `HashMap`, aber der Vertrag wird eingehalten und `HashSet` und `HashMap` funktionieren (abgesehen von der schlechten Effizienz) korrekt.

### 5\. `Comparable`-Schnittstelle

Eine interessante Art, über Schnittstellen wie `equals`, `toString` und `hashCode` nachzudenken, ist, dass sie Features der Standardbibliothek für Deine eigenen Objekte «freischalten». Je mehr solche Standardschnittstellen Du kennst, desto nützlicher wird die Standardbibliothek für Dich.

Zum Schluss lernst Du nochmals eine weitere Schnittstelle kennen, welche Dir vordefinierte Sortiermethoden freischaltet und als Bonus zusätzlich zwei fortgeschrittene Collections\!

#### 5.1. Beliebige Daten sortieren

Du hast in *Programmieren 1* schon viel über Sortieren nachgedacht, zuerst über das Problem selbst und [mögliche](../w02-dekomposition_und_invarianten/vertiefungsaufgaben.html#basic-sort-algorithms) [Lösungsansätze](../w09-rekursion-backtracking/vertiefungsaufgaben.html#mergesort), dann über eine [Trennung von Algorithmen und Visualisierung](../w10-polymorphie-und-interfaces/lernprogramm.html#sortdemo-interface-example). Jetzt kommt noch ein weiterer Aspekt hinzu: Wie kannst Du mit einer einzigen Implementation *unterschiedliche Typen* von Daten sortieren, z. B. Zahlen, Strings, oder selbst definierte Objekte?

Die Standardbibliotheken der meisten Programmiersprachen bieten natürlich fertige Implementationen von Sortieralgorithmen an. In Java gibt es zum Beispiel die Methoden `Arrays.sort(…)` und `Collections.sort(…)`, welche Arrays bzw. Listen sortieren können:

``` rouge highlight nowrap
int[] numbers = {5, 3, 8, 1, 2, 7};
Arrays.sort(numbers);
IO.println(Arrays.toString(numbers)); // [1, 2, 3, 5, 7, 8]

List<String> names = new ArrayList<>(List.of("Charlie", "Alice", "Bob", "Betty"));
Collections.sort(names);
IO.println(names); // [Alice, Betty, Bob, Charlie]
```

Nach all dem, was Du heute gesehen hast, erwartest Du natürlich, dass diese Methoden nicht nur mit eingebauten Typen wie `int` und `String`, sondern auch mit Deinen eigenen Objekten funktionieren. Und Du realisierst bereits, dass Java nicht wissen kann, wie Du Deine Objekte vergleichen willst, und bereitest Dich mental vor, eine weitere Schnittstelle zu implementieren, um das zu definieren. Und Du verstehst, dass das Ganze ein weiteres Beispiel von Callbacks ist. Ja, Du hast viel gelernt heute.🙂

Im Gegensatz zu den vorherigen Schnittstellen handelt es sich bei dieser Schnittstelle nicht um eine `Object`-Methode, sondern um ein gutes altes Interface, das Du implementieren musst. Dieses Interface heisst `Comparable` und sieht so aus (minus Dokumentation):

``` rouge highlight nowrap
public interface Comparable<T> {
    int compareTo(T o);
}
```

Was auffällt: Das Interface verwendet ein Sprachkonstrukt, das bisher nicht (oder nur am Rande als [Typparameter von Listen und Mengen](../w06-listen-sets-maps/lernprogramm.html#unterschiede_array_list)) vorgekommen ist: `<T>`. Ohne ins Detail zu gehen (das kommt in *Programmieren 2*), geht es darum, dass Du `T` jeweils durch einen konkreten Typ ersetzen musst, wenn Du das Interface implementierst. Typischerweise durch den Klassentyp selbst. Zum Beispiel:

``` rouge highlight nowrap
public class Address implements Comparable<Address> {
    private final String street;
    private final int number;
    private final String city;
    private final int zipCode;

    // ...

    public int compareTo(Address other) {
        // ...
    }
}
```

Ähnlich wie die `equals`-Methode vergleicht die `compareTo`-Methode zwei Objekte, `this` und `other`. Es gibt aber zwei Unterschiede:

  - Der Parametertyp ist nicht `Object`, sondern der konkrete Typ, der oben zwischen den spitzen Klammern `<…>` angegeben wurde, hier also `Address`. Das ist für Dich praktischer, weil Du damit keine `instanceof`-Checks und Casts machen musst.

  - Anstatt eines `boolean`-Werts liefert `compareTo` einen `int`-Wert zurück.

Überlege Dir kurz, weshalb `compareTo` wohl einen `int`-Wert zurückgibt und nicht einfach einen `boolean`-Wert, wie `equals`. Und, vielleicht, worin überhaupt der Unterschied zwischen `equals` und `compareTo` besteht.

**Auflösung**

First things first: `equals` alleine kann natürlich nicht zum Sortieren verwendet werden: Zu wissen, ob zwei Objekte gleichwertig sind, hilft nicht dabei, sie in eine Reihenfolge zu bringen.

Stattdessen muss man im Allgemeinen wissen, ob ein Objekt «kleiner» oder «grösser» als ein anderes ist – oder «gleich». Dafür braucht es drei mögliche Zustände, also kommt `boolean` nicht infrage. Man könnte sich natürlich noch viele andere Rückgabetypen vorstellen, z. B. `byte`, `short` oder auch `double` oder sogar `String`. In Java hat man sich für `int` entschieden.🤷🏼

Die Dokumentation der `compareTo`-Methode beschreibt, wie der Rückgabewert zu verstehen ist:

> Returns a negative integer, zero, or a positive integer as this object is less than, equal to, or greater than the specified object.

Das klingt auf den ersten Blick unnötig kompliziert; wieso nicht einfach konkrete Zahlen –1, 0 oder 1 zurückgeben? Das wäre sicher eine Möglichkeit, aber diese Definition gibt Implementationen von `Comparable` mehr Freiheit.

Für Aufrufe von `compareTo` gibt es übrigens eine einfache Merkregel, damit Du nicht immer über die Definition aus dem Vertrag im Detail nachdenken musst:

Wenn Du einen Vergleich `a op b` programmieren möchtest, wobei `op` ein beliebiger Vergleichsoperator ist (`<`, `<=`, `==`, `!=`, `>` oder `>=`), schreibst Du einfach `a.compareTo(b) op 0`. Wichtig ist, die Reihenfolge von `a` und `b` gleich zu behalten.

Du kannst diese Merkregel natürlich auch umgekehrt beim Lesen verwenden. Dann liest Du entsprechend `"hello".compareTo(s) >= 0` als `"hello" >= s`.

Betrachte zum Beispiel folgendes Programm, das `compareTo` auf Strings aufruft. Die `String`-Klasse implementiert `Comparable` und vergleicht basierend auf der [«lexikografischen Ordnung»](https://de.wikipedia.org/wiki/Lexikographische_Ordnung) von Zeichenketten, was im Wesentlichen der Reihenfolge entspricht, in die Strings in einem Wörterbuch erscheinen würden:

``` rouge highlight nowrap
IO.println("hello".compareTo("world"));
IO.println("world".compareTo("bye"));
IO.println("hello".compareTo("hello"));
```

Welche Ausgaben erwartest Du?

**Auflösung**

Die Ausgabe lautet:

``` nowrap
-15
21
0
```

Dass genau –15 und 21 zurückgegeben werden, konntest Du ohne weiteres natürlich nicht wissen. Aber Du konntest Dir denken, dass ein negativer Wert für den ersten Vergleich, ein positiver Wert für den zweiten Vergleich und 0 für den dritten Vergleich zurückgegeben wird.

Tatsächlich ist es so, dass die `String`-Klasse die erste Position sucht, an der sich die beiden Strings unterscheiden, und dann einfach die Differenz der Zahlen zurückgibt, die den jeweiligen Zeichen in der Unicode-Tabelle entsprechen. Für Kleinbuchstaben entspricht das der Differenz der Positionen im Alphabet: H ist der 8. Buchstabe, W der 23. Buchstabe, also 8 − 23 = –15. Entsprechend für den zweiten Vergleich: W ist der 23. Buchstabe, B der 2. Buchstabe, also 23 − 2 = 21.

#### Übung: `Comparable` implementieren

Schreibe eine `compareTo`-Methode für die oben gezeigte `Address`-Klasse. Adressen sollen zuerst nach Postleitzahl verglichen werden, dann alphabetisch nach Stadt und anschliessend Strasse und schliesslich nach Hausnummer.

**Mögliche Lösung**

``` rouge highlight nowrap
public int compareTo(Address other) {
    if (zipCode != other.zipCode) {
        return zipCode - other.zipCode;
    } else if (!city.equals(other.city)) {
        return city.compareTo(other.city);
    } else if (!street.equals(other.street)) {
        return street.compareTo(other.street);
    } else {
        return number - other.number;
    }
}
```

#### 5.2. Bonus: Ständig sortierte Collections

Die `Comparable`-Schnittstelle ermöglicht es Dir nicht nur, Arrays und Listen zu sortieren; es gibt eine Reihe von weiteren Methoden und Klassen, welche diese Schnittstelle verwenden.

Ein interessantes Beispiel ist eine Collection, die ihre Elemente *ständig sortiert* hält, und zwar effizient: Das Einfügen eines neuen Elements braucht nur \\(O(\\log(n))\\) Schritte bei bereits vorhandenen \\(n\\) Elementen. Wie könnte eine solche Collection funktionieren?

  - In einem sortierten Array kann mit binärer Suche die Einfügeposition in \\(O(\\log(n))\\) Schritten gefunden werden. Das Einfügen selbst braucht aber \\(O(n)\\) Schritte, weil alle nachfolgenden Elemente verschoben werden müssen.

  - In einer verketteten Liste kann das Einfügen selbst in \\(O(1)\\) Schritten durchgeführt werden, aber binäre Suche ist nicht möglich, da die Liste keinen effizienten Zugriff auf Elemente mittels Index erlaubt.

Oder kannst Du Dir doch eine Art von binärer Suche in einer verketteten Liste vorstellen? Was bräuchte es dazu?

**Auflösung**

Man könnte sich eine verkettete Liste vorstellen, bei der die Verkettung nicht von einem Element zum nächsten erfolgt, sondern in der Mitte der Liste beginnt und von dort aus nach links und rechts in die Mitte der jeweiligen Hälften geht. Von diesen Knoten aus könnte es weitere Referenzen geben, die wiederum in die Mitte der jeweiligen Hälften führen, und so weiter. Wenn man das zu Ende denkt, landet man bei einem [*Baum*](https://de.wikipedia.org/wiki/Bin%C3%A4rer_Suchbaum):

12356791011121415171820

Um in diesem Baum ein Element zu suchen, braucht es wie in der binären Suche nur \\(O(\\log(n))\\) Schritte. Und weil es sich um eine verkettete Struktur handelt, kann ein neues Element eingefügt werden, ohne dass (immer) andere Elemente verschoben werden müssen. Von Zeit zu Zeit muss der Baum zwar neu [«balanciert»](https://de.wikipedia.org/wiki/Balancierter_Baum) werden, aber mit einigen cleveren Tricks kann das ebenfalls in \\(O(\\log(n))\\) Schritten erledigt werden.

Auch das ist ein Thema, über das Du beim eingehenden Studium von «Algorithmen und Datenstrukturen» mehr lernen wirst.

Binäre Suchbäume sind die Grundlage für die `TreeSet`- und `TreeMap`-Klassen in der Java-Standardbibliothek. Sie implementieren das `Set`- bzw. das `Map`-Interface, aber halten ihre Elemente bzw. ihre Schlüssel stets sortiert.

Im Gegensatz zu `HashSet` und `HashMap` sind die Laufzeiten der Operationen bei `TreeSet` und `TreeMap` nicht konstant, sondern logarithmisch (was aber in der Praxis meist nur einen geringen Unterschied macht):

| Klasse    | Methode                   | Laufzeit          |
| --------- | ------------------------- | ----------------- |
| `TreeSet` | `contains(Object o)`      | \\(O(\\log(n))\\) |
| `TreeSet` | `add(E element)`          | \\(O(\\log(n))\\) |
| `TreeSet` | `remove(Object o)`        | \\(O(\\log(n))\\) |
| `TreeMap` | `containsKey(Object key)` | \\(O(\\log(n))\\) |
| `TreeMap` | `get(Object key)`         | \\(O(\\log(n))\\) |
| `TreeMap` | `put(K key, V value)`     | \\(O(\\log(n))\\) |
| `TreeMap` | `remove(Object key)`      | \\(O(\\log(n))\\) |

Betrachte als Beispiel folgendes Programm, das eine `TreeMap` zum Implementieren eines Telefonbuchs verwendet:

``` rouge highlight nowrap
var phoneBook = new TreeMap<String, String>();
phoneBook.put("Studienadministration", "+41 56 202 99 33");
phoneBook.put("Empfang", "+41 56 202 77 00");
phoneBook.put("Anlasskoordination", "+41 56 202 99 66");
phoneBook.put("Bibliothek", "+41 56 202 77 70");

for (var entry : phoneBook.entrySet()) {
    IO.println(entry.getKey() + ":\n  " + entry.getValue());
}
```

Die Ausgabe lautet:

``` nowrap
Anlasskoordination:
  +41 56 202 99 66
Bibliothek:
  +41 56 202 77 70
Empfang:
  +41 56 202 77 00
Studienadministration:
  +41 56 202 99 33
```

Wie Du siehst, sind die Einträge im Telefonbuch alphabetisch nach Namen sortiert, obwohl sie in einer beliebigen Reihenfolge hinzugefügt wurden. Durch die `Comparable`-Schnittstelle kannst Du auch eigene Objekte in `TreeSet`s oder `TreeMap`s speichern, und diese werden dann automatisch sortiert.😎

Beachte: `TreeSet` und `TreeMap` verwenden *ausschliesslich* `compareTo`, um Elemente bzw. Schlüssel einzuordnen – auch, um Duplikate zu erkennen. Liefert `a.compareTo(b)` den Wert 0, dann gelten `a` und `b` als Duplikate, unabhängig davon, was `equals` ergibt. Deine `compareTo`-Methode sollte deshalb genau dann 0 zurückgeben, wenn die beiden Objekte auch laut `equals` gleichwertig sind.

Objekte, deren Klasse `Comparable` nicht implementiert, kannst Du übrigens nicht in einem `TreeSet` speichern: Beim Einfügen wird eine `ClassCastException` geworfen.

---

# W11-Standardschnittstellen-Callback – Basisaufgaben

## [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w11-standardschnittstellen-und-callback/basisaufgaben.html)

[**](basisaufgaben.pdf)

### 1\. Einsatz von Interfaces

Erkläre in eigenen Worten: Wann solltest Du in Java ein *Interface* einsetzen und wann reicht es, eine Schnittstelle einfach durch `public`-Methoden einer Klasse auszudrücken? Es gibt mindestens zwei Aspekte zu beachten, welche in dieser und der [letzten Woche](../w10-polymorphie-und-interfaces/lernprogramm.html) thematisiert wurden.

**Lösung**

1.  Ein Grund für den Einsatz von einem Interface ist, wenn es *mehrere* unterschiedliche Implementationen einer Schnittstelle geben soll. In diesem Fall löst Du das am besten durch die Definition eines Interfaces und nutzt [Polymorphie](../w10-polymorphie-und-interfaces/lernprogramm.html#polymorphism-interfaces), um die verschiedenen Implementationen einheitlich zu verwenden.

2.  Einen weiteren Grund hast Du diese Woche kennengelernt: Wenn eine Komponente A eine andere Komponente B verwenden soll, die *vor* A entwickelt wurde, aber Methoden von A aufrufen soll. Zum Beispiel könnte B eine Bibliothek sein, die von einer Applikation A verwendet wird, aber auch [Callbacks](lernprogramm.html#callback) zu A machen soll. In diesem Fall kann die Bibliothek B ein Interface definieren, das von Klassen in A implementiert wird.

### 2\. `equals`-Methode schreiben

Ergänze folgende Klasse um eine `equals`-Methode, die Du ohne IDE-Unterstützung schreibst. Zwei `WebUrl`-Objekte gelten als gleichwertig, wenn die einzelnen Attribute gleichwertig sind:

``` rouge highlight nowrap
public class WebUrl {
    public final boolean secure;
    public final String host;
    public final int port;
    public final String path;

    public WebUrl(boolean secure, String host, String path) {
        this(secure, host, secure ? 443 : 80, path);
    }

    public WebUrl(boolean secure, String host, int port, String path) {
        if (host == null || host.isBlank() || port < 0 || port > 65535 || path == null) {
            throw new IllegalArgumentException();
        }
        this.secure = secure;
        this.host = host;
        this.port = port;
        this.path = path;
    }

    // TODO: equals-Methode ergänzen
}
```

Kopiere die Klasse anschliessend in Deine IDE und überprüfe Deine Implementation anhand folgender Tests. Der Test-Code setzt JUnit 5 voraus; Du kannst ihn z. B. in den «test»-Ordner im Projekt in der Übungsvorlage für diese Woche einfügen (siehe [Index-Seite](index.html)).

**Tests**

``` rouge highlight nowrap
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WebUrlTest {

    @Test
    void equals() {
        WebUrl url1 = new WebUrl(true, "example.com", 443, "/path");
        WebUrl url2 = new WebUrl(true, "example.com", 443, "/path");
        assertEquals(url1, url2);
        assertEquals(url2, url1);

        WebUrl url3 = new WebUrl(false, "example.com", 443, "/path");
        WebUrl url4 = new WebUrl(true, "example.org", 443, "/path");
        WebUrl url5 = new WebUrl(true, "example.com", 80, "/path");
        WebUrl url6 = new WebUrl(true, "example.com", 443, "/other");
        assertNotEquals(url1, url3);
        assertNotEquals(url1, url4);
        assertNotEquals(url1, url5);
        assertNotEquals(url1, url6);

        assertFalse(url1.equals(null));
        assertFalse(url1.equals("some string"));
        assertFalse(url1.equals(42));

        WebUrl url7 = new WebUrl(true, new String("example.com"), 443, "/path");
        WebUrl url8 = new WebUrl(true, "example.com", 443, new String("/path"));
        assertEquals(url1, url7);
        assertEquals(url1, url8);
    }
}
```

**Mögliche Lösung**

``` rouge highlight nowrap
public boolean equals(Object obj) {
    if (obj instanceof WebUrl) {
        WebUrl other = (WebUrl) obj;
        return secure == other.secure &&
                host.equals(other.host) &&
                port == other.port &&
                path.equals(other.path);
    } else {
        return false;
    }
}
```

Oder, mit *Pattern-Variable*-Syntax (siehe [«`instanceof` mit Pattern-Variable» im Lernprogramm](lernprogramm.html#pattern-variable)):

``` rouge highlight nowrap
public boolean equals(Object obj) {
    return obj instanceof WebUrl other &&
           secure == other.secure &&
           host.equals(other.host) &&
           port == other.port &&
           path.equals(other.path);
}
```

Wichtig ist, dass Du zum Vergleichen der Strings in `host` und `path` wiederum die `equals`-Methode verwendest und nicht den `==`-Operator. Die letzten beiden Tests überprüfen genau das.

### 3\. Up- und Down-Casts

Im Lernprogramm hast Du *Casts* kennengelernt. Trainiere Dein Verständnis davon, indem Du folgende «Trockenübungen» löst. Gegeben seien nochmals die gleichen Interfaces und Klassen wie in einer [Übung](../w10-polymorphie-und-interfaces/basisaufgaben.html#polymorphism) von letzter Woche:

``` rouge highlight nowrap
public interface Magical {
    String name();
    int power();
}
```

``` rouge highlight nowrap
public interface Wizard extends Magical {
    void printSlogan();
}
```

``` rouge highlight nowrap
public class Gandalf implements Wizard {
    public String name() {
        return "Gandalf the Grey";
    }
    public int power() {
        return 9001;
    }
    public void printSlogan() {
        IO.println("You shall not pass!");
    }
}
```

``` rouge highlight nowrap
public class Balrog implements Magical {
    public String name() {
        return "Durin's Bane";
    }
    public int power() {
        return 9000;
    }
    public void makeSound() {
        IO.println("GROAR!");
    }
}
```

Bestimme für jedes der folgenden Programmsegmente, in welche Kategorie es passt:

  - Fehlerfrei

  - Fehlerfrei, aber enthält einen unnötigen *Up-Cast*. Das bedeutet, dass ein Objekt zu einem seiner *Supertypen* gecastet wird (in der Typhierarchie aufwärts); das funktioniert immer, aber ist nicht nötig, da ein Objekt auch ohne Cast als Supertyp verwendet werden kann.

  - Erzeugt einen Kompilierfehler

  - Wirft bei der Ausführung eine `ClassCastException`

<!-- end list -->

1.  ``` rouge highlight nowrap
    Gandalf g = new Gandalf();
    Wizard w = g;
    ```

2.  ``` rouge highlight nowrap
    Balrog b = new Balrog();
    Wizard w = b;
    ```

3.  ``` rouge highlight nowrap
    Wizard w = new Gandalf();
    Magical m = (Magical) w;
    ```

4.  ``` rouge highlight nowrap
    Gandalf g = new Gandalf();
    Magical m = g;
    ```

5.  ``` rouge highlight nowrap
    Wizard w = new Gandalf();
    Gandalf g = w;
    ```

6.  ``` rouge highlight nowrap
    Wizard w = new Gandalf();
    Gandalf g = (Gandalf) w;
    ```

7.  ``` rouge highlight nowrap
    Balrog b = new Balrog();
    Magical m = b;
    ```

8.  ``` rouge highlight nowrap
    Magical m = new Balrog();
    Wizard w = (Wizard) m;
    ```

**Lösungen**

1.  Fehlerfrei

2.  Kompilierfehler: `b` vom Typ `Balrog` kann man nicht einer Variable vom Typ `Wizard` zuweisen, denn `Balrog` ist kein Subtyp von `Wizard`.

3.  Fehlerfrei, aber der Cast von `Wizard` zu `Magical` ist ein unnötiger Up-Cast, da `Wizard` ein Subtyp von `Magical` ist.

4.  Fehlerfrei

5.  Kompilierfehler: `w` vom Typ `Wizard` kann man nicht einer Variable vom Typ `Gandalf` zuweisen, denn `Wizard` ist kein Subtyp von `Gandalf`. Nochmals: Es spielt keine Rolle, dass `w` zur Laufzeit ein `Gandalf`-Objekt enthält; der Compiler schaut nur auf den Variablentyp.

6.  Fehlerfrei: Der Cast von `Wizard` zu `Gandalf` ist ein Down-Cast, der zur Laufzeit funktioniert, da `w` ein `Gandalf`-Objekt enthält.

7.  Fehlerfrei

8.  `ClassCastException`: `m` enthält ein `Balrog`-Objekt, das man nicht zum Typ `Wizard` casten kann. Mit dem Cast sagen wir dem Compiler im Prinzip: «Ich weiss, dass ich `m` nicht direkt als Typ `Wizard` verwenden kann, aber ich weiss, dass `m` zur Laufzeit ein Objekt enthält, das zu `Wizard` kompatibel ist.» In diesem Fall stimmt das halt nicht, deshalb gibt es eine Exception.

### 4\. Komplexe Typ-Hierarchie

Übe nochmals Deine Programmlesefähigkeit im Zusammenhang mit Interfaces und Klassen. Die Namen der folgenden Typen sind bewusst so gewählt, dass man nicht ohne weiteres bestimmen kann, wie die Typen miteinander verwandt sind:

``` rouge highlight nowrap
public interface Aleph {}
public class AlephImpl implements Aleph {}

public interface Beth extends Aleph {}
public class BethImpl implements Beth {}

public interface Gimel extends Aleph {}
public class GimelImpl implements Gimel {}

public interface Daleth extends Gimel {}
public class DalethImpl implements Daleth {}

public interface He extends Gimel {}
public class HeImpl implements He {}

public interface Taw {}
public class TawImpl implements Taw {}
```

Zeichne als Erstes die Typ-Hierarchie auf und bestimme dann wieder für jedes der folgenden Programmsegmente, in welche Kategorie es passt:

  - Fehlerfrei

  - Fehlerfrei, aber enthält einen unnötigen *Up-Cast*

  - Erzeugt einen Kompilierfehler

  - Wirft bei der Ausführung eine `ClassCastException`

<!-- end list -->

1.  ``` rouge highlight nowrap
    Aleph a = new AlephImpl();
    Beth b = a;
    ```

2.  ``` rouge highlight nowrap
    Gimel g = new GimelImpl();
    Aleph a = g;
    ```

3.  ``` rouge highlight nowrap
    Beth b = new BethImpl();
    Gimel g = b;
    ```

4.  ``` rouge highlight nowrap
    He h = new HeImpl();
    Aleph a = h;
    ```

5.  ``` rouge highlight nowrap
    Gimel g = new DalethImpl();
    Aleph a = g;
    Daleth d = (Daleth) a;
    ```

6.  ``` rouge highlight nowrap
    Taw t = new TawImpl();
    Aleph a = t;
    ```

7.  ``` rouge highlight nowrap
    Aleph a = new HeImpl();
    Gimel g = (Gimel) a;
    He h = (He) g;
    ```

8.  ``` rouge highlight nowrap
    Aleph a = (Aleph) new DalethImpl();
    a = (Aleph) new GimelImpl();
    a = (Aleph) new HeImpl();
    ```

9.  ``` rouge highlight nowrap
    Gimel g = (Gimel) new AlephImpl();
    Aleph a = g;
    ```

10. ``` rouge highlight nowrap
    Beth b = new BethImpl();
    Aleph a = b;
    b = (Beth) a;
    ```

**Lösungen**

AlephAlephImplBethBethImplGimelGimelImplDalethDalethImplHeHeImplTawTawImpl

1.  Kompilierfehler

2.  Fehlerfrei

3.  Kompilierfehler

4.  Fehlerfrei

5.  Fehlerfrei

6.  Kompilierfehler

7.  Fehlerfrei

8.  Unnötige Up-Casts

9.  `ClassCastException`

10. Fehlerfrei

### 5\. Sequenzdiagramme & Callbacks

Du hast gelernt, wie man die Interaktion zwischen Objekten oder sonstigen Komponenten mit Sequenzdiagrammen darstellen kann. Insbesondere hast Du gesehen, wie Callbacks in solchen Diagrammen aussehen. Zeichne (von Hand) ein Sequenzdiagramm für folgendes Programmsegment:

``` rouge highlight nowrap
Color black = new Color(0, 0, 0);
Color peach = new Color(255, 200, 150);
Color green = new Color(0, 200, 0);
Color brown = new Color(150, 75, 0);
List<Color> colors = List.of(black, peach, green, brown);

Color other = new Color(0, 200, 0);
IO.println(colors.indexOf(other));
```

Das Sequenzdiagramm soll folgende Objekte enthalten:

ProgrammStandardbibliothek

App

black

peach

green

brown

other

List

AppblackpeachgreenbrownotherList

Nimm an, dass sich das Programmsegment oben in der `App`-Klasse befindet und dass für `Color` eine `equals`-Methode ähnlich wie im Lernprogramm vorhanden ist. Triff Annahmen über die Details der `indexOf`-Methode, falls nötig.

**Lösung**

Die `indexOf`-Methode sucht sequenziell nach einem Element, das gemäss `equals` gleichwertig mit dem gesuchten Objekt ist. Die `equals`-Methode von `Color` wird also dreimal aufgerufen, einmal für `black` und `other`, einmal für `peach` und `other` und einmal für `green` und `other`; dann ist ein gleichwertiges Objekt gefunden. Je nachdem, ob `List` die Methode auf dem gesuchten Objekt oder auf den Listenelementen aufruft, sieht das Diagramm entweder so aus:

ProgrammStandardbibliothek

App

black

peach

green

List

App

black

peach

green

brown

other

List

AppblackpeachgreenbrownotherList

App

black

peach

green

List

indexOf(other)equals(other)falseequals(other)falseequals(other)true2

Oder so:

ProgrammStandardbibliothek

App

other

other

other

List

App

black

peach

green

brown

other

List

AppblackpeachgreenbrownotherList

App

other

other

other

List

indexOf(other)equals(black)falseequals(peach)falseequals(green)true2

### 6\. Vererbung und Polymorphie

Im Lernprogramm hast Du die Grundlagen von Vererbung kennengelernt. Auch wenn wir in «Programmieren 1» nicht erwarten, dass Du selbst Vererbung beim Programmieren einsetzt, ist es trotzdem nützlich, wenn Du Programme mit Vererbung lesen und verstehen kannst. Übe dies anhand der folgenden Klassen-Hierarchie:

``` rouge highlight nowrap
public class Monster {
    public void makeSound() {
        IO.println("Groar!");
    }
}
```

``` rouge highlight nowrap
public class Pokemon extends Monster {
    public String pokedexNum() {
        return "MISSINGNO.";
    }
}
```

``` rouge highlight nowrap
public class Bulbasaur extends Pokemon {
    public void makeSound() {
        IO.println("Bulbasaur!");
    }
    public String pokedexNum() {
        return "001";
    }
}
```

``` rouge highlight nowrap
public class Pikachu extends Pokemon {
    public void makeSound() {
        IO.println("Pika pika!");
    }
    public String pokedexNum() {
        return "025";
    }
}
```

Bestimme für jedes folgende Programmsegment, ob es fehlerfrei kompiliert, und, wenn ja, welche Ausgabe es produziert.

1.  ``` rouge highlight nowrap
    Pikachu p = new Pikachu();
    IO.print(p.pokedexNum() + ": ");
    p.makeSound();
    Monster m = p;
    IO.print("Monster: ");
    m.makeSound();
    ```

2.  ``` rouge highlight nowrap
    Pokemon p = new Bulbasaur();
    IO.print(p.pokedexNum() + ": ");
    p.makeSound();
    p = new Pikachu();
    IO.print(p.pokedexNum() + ": ");
    p.makeSound();
    ```

3.  ``` rouge highlight nowrap
    Pokemon p = new Pokemon();
    IO.print(p.pokedexNum() + ": ");
    p.makeSound();
    Monster m = new Monster();
    IO.print("Monster: ");
    m.makeSound();
    ```

4.  ``` rouge highlight nowrap
    Monster m = new Pokemon();
    IO.print(m.pokedexNum() + ": ");
    m.makeSound();
    m = new Pikachu();
    IO.print(m.pokedexNum() + ": ");
    m.makeSound();
    ```

**Lösungen**

1.  ``` nowrap
    025: Pika pika!
    Monster: Pika pika!
    ```

2.  ``` nowrap
    001: Bulbasaur!
    025: Pika pika!
    ```

3.  ``` nowrap
    MISSINGNO.: Groar!
    Monster: Groar!
    ```

4.  Fehler: Variable `m` hat den Typ `Monster`, deshalb kann man auf `m` die Methode `pokedexNum` nicht aufrufen (auch wenn ein Objekt der Klasse `Pokemon` in der Variable ist – *der Compiler schaut nur auf den Variablentyp*, siehe letzte Woche).

### 7\. Vertrag von `hashCode`

Formuliere in eigenen Worten den Vertrag von `hashCode` und erkläre, welche Bedeutung dieser Vertrag für die Verwendung von Objekten in `HashSet` hat.

**Lösung**

Der `hashCode`-Vertrag besagt, dass zwei Objekte, die gemäss `equals` gleichwertig sind, auch denselben `hashCode` haben müssen.

Eine entscheidende Funktionalität von `HashSet` ist ja, dass Duplikate eliminiert werden (gemäss `equals`). Um effizient zu entscheiden, ob ein Objekt bereits im `HashSet` vorhanden ist, werden alle Objekte intern in einem Array gespeichert, wobei die Position durch den `hashCode` bestimmt wird. Wenn nun zwei Objekte, die gemäss `equals` gleich sind, unterschiedliche `hashCode`-Werte hätten, würden sie (möglicherweise) an unterschiedlichen Positionen im Array gespeichert und das `HashSet` würde nicht erkennen, dass es sich um Duplikate handelt.

### 8\. `hashCode`-Vertrag erfüllt?

Trainiere nochmals Dein Verständnis vom `hashCode`-Vertrag und allgemein Deine Programmlesefähigkeit und entscheide für jede der folgenden Klassen, ob der Vertrag eingehalten ist. Begründe Deine Antwort.

(Beachte, dass die `equals`-Methoden die *Pattern-Variable*-Syntax verwenden – siehe [«`instanceof` mit Pattern-Variable» im Lernprogramm](lernprogramm.html#pattern-variable).)

1.  ``` rouge highlight nowrap
    public class Student {
        private final int matrikelnummer;
        private final String name;
    
        // ...
    
        public boolean equals(Object o) {
            return o instanceof Student other &&
                    matrikelnummer == other.matrikelnummer;
        }
    
        public int hashCode() {
            return matrikelnummer;
        }
    }
    ```

2.  ``` rouge highlight nowrap
    public class Module {
        private final String name;
        private final String kuerzel;
    
        // ...
    
        public boolean equals(Object o) {
            return o instanceof Module other &&
                    kuerzel.equals(other.kuerzel);
        }
    }
    ```

3.  ``` rouge highlight nowrap
    public class Book {
        private final String title;
        private final String author;
    
        // ...
    
        public int hashCode() {
            return title.hashCode() + 31 * author.hashCode();
        }
    }
    ```

4.  ``` rouge highlight nowrap
    public class Author {
        private final String firstName;
        private final char middleInitial;
        private final String lastName;
    
        // ...
    }
    ```

5.  ``` rouge highlight nowrap
    public class ModuleGroup {
        private final Module module1, module2;
    
        // ...
    
        public boolean equals(Object o) {
            return o instanceof ModuleGroup other &&
                    module1.equals(other.module1) &&
                    module2.equals(other.module2);
        }
    
        public int hashCode() {
            return module1.hashCode() + 31 * module2.hashCode();
        }
    }
    ```

**Lösungen**

1.  `Student` erfüllt den Vertrag. Zwei Studierende sind laut `equals` gleichwertig, wenn sie dieselbe Matrikelnummer haben. Der `hashCode` entspricht der Matrikelnummer, was bedeutet, dass zwei Studierende mit gleicher Matrikelnummer auch denselben `hashCode` haben.
    
    (Natürlich würde man erwarten, dass zwei Studierende mit gleicher Matrikelnummer auch denselben Namen haben. Dass `equals` und `hashCode` nur die Matrikelnummer berücksichtigen, kann aber z. B. aus Effizienzgründen sinnvoll sein.)

2.  `Module` erfüllt den Vertrag **nicht**. Zwei Module sind laut `equals` gleichwertig, wenn sie dasselbe Kürzel haben. Die `hashCode`-Methode ist nicht überschrieben, wodurch die Implementation von `Object` geerbt wird. Diese basiert auf der *Identität* des Objekts, d. h. zwei unterschiedliche `Module`-Instanzen haben immer unterschiedliche `hashCode`-Werte, egal welche Attribute sie haben.

3.  `Book` erfüllt den Vertrag. Da `equals` nicht überschrieben ist, wird die Implementation von `Object` geerbt, die auf der *Identität* des Objekts basiert. Das heisst, eine Instanz von `Book` ist nur gleichwertig mit sich selbst, auch wenn eine andere Instanz die gleichen Attribute enthält. `hashCode` gibt für die gleiche Instanz immer den gleichen Wert zurück, womit der Vertrag erfüllt ist.

4.  `Author` erfüllt den Vertrag. Da weder `equals` noch `hashCode` überschrieben sind, wird die Implementation von `Object` geerbt, die in beiden Fällen auf der *Identität* des Objekts basiert.

5.  `ModuleGroup` erfüllt den Vertrag **nicht**. Die Implementationen von `equals` und `hashCode` sind zwar für sich gesehen korrekt, aber sie gehen davon aus, dass die `Module`-Klasse den `equals`-`hashCode`-Vertrag erfüllt. Das ist aber nicht der Fall (siehe oben). Dadurch gelten zwei `ModuleGroup`-Objekte als gleichwertig, wenn die Module jeweils dieselben Kürzel haben, aber die `hashCode`-Werte können unterschiedlich sein.

### 9\. `hashCode`-Methode schreiben

Ergänze die `WebUrl`-Klasse von [oben](#equals-method) ohne IDE-Unterstützung um eine `hashCode`-Methode, die den `hashCode`-Vertrag erfüllt und eine relativ gute Verteilung der Hash-Werte gewährleistet.

**Mögliche Lösung**

``` rouge highlight nowrap
public int hashCode() {
    int result = secure ? 1 : 0;
    result = 31 * result + host.hashCode();
    result = 31 * result + port;
    result = 31 * result + path.hashCode();
    return result;
}
```

### 10\. Rätsel um `HashSet`

Studiere folgende Klasse und den Client-Code unten.

``` rouge highlight nowrap
public class Person {
    private String name;
    private int age;

    // ...

    public boolean equals(Object o) {
        return o instanceof Person other &&
                name.equals(other.name) &&
                age == other.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int hashCode() {
        return name.hashCode() + 31 * age;
    }
}
```

``` rouge highlight nowrap
var hans = new Person("Hans", 21);

var list = new ArrayList<>();
list.add(hans);
var set = new HashSet<>();
set.add(hans);

hans.setAge(22);

IO.println(list.contains(hans));
IO.println(set.contains(hans));
```

Der Client-Code produziert folgende Ausgabe:

``` nowrap
true
false
```

Formuliere eine Erklärung für dieses Verhalten.

**Lösung**

Das `HashSet` speichert die Objekte in einem internen Array, wobei die Position durch den Hash-Wert bestimmt wird. Durch die Änderung des Alters von `hans` wird indirekt auch der Hash-Wert von `hans` geändert, aber das `HashSet` merkt das nicht. (Wie auch?) Wenn `contains` aufgerufen wird, wird der Hash-Wert von `hans` neu berechnet und das `HashSet` schaut an der entsprechenden Position im Array nach, ob sich das Objekt dort befindet. Da `hans` aber an der Position gespeichert ist, die durch den alten Hash-Wert bestimmt wurde, wird er nicht gefunden.

In `ArrayList` ist `contains` hingegen mit einer sequenziellen Suche über alle vorhandenen Elemente mittels `equals` implementiert. Das `hans`-Objekt ist natürlich immer noch gleichwertig mit sich selbst, deshalb wird es gefunden.

Die Take-Home-Message ist, dass Objekte, die in einem `HashSet` gespeichert sind, nicht verändert werden sollten, zumindest nicht in einer Weise, die das Resultat von `hashCode` beeinflusst. Als Empfehlung gilt: Objekte, die in einem `HashSet` verwendet werden, sollten [unveränderlich](../w04-objekte-verbinden-kapseln/lernprogramm.html#immutable-objects) sein.

### 11\. Eigene Objekte sortieren

Repetiere Dein Wissen über die `Comparable`-Schnittstelle, indem Du folgende Klasse um eine Implementation von `Comparable` ergänzt:

``` rouge highlight nowrap
public class Hotel {
    private final String name;
    private final int stars;

    public Hotel(String name, int stars) {
        if (stars < 1 || stars > 5) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.stars = stars;
    }

    public String getName() {
        return name;
    }

    public int getStars() {
        return stars;
    }

    public String toString() {
        return "*".repeat(stars) + " " + name;
    }
}
```

Hotels sollen gemäss ihrer Sternebewertung sortiert werden (Hotels mit mehr Sternen sollen vor Hotels mit weniger Sternen einsortiert werden). Falls zwei Hotels dieselbe Sternebewertung haben, sollen sie gemäss ihres Namens in alphabetischer Reihenfolge sortiert werden.

Verwende folgenden Client-Code, um Deine Implementation zu testen:

``` rouge highlight nowrap
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Hotels {
    void main() {
        List<Hotel> hotels = new ArrayList<>(List.of(
                new Hotel("ibis Budget", 1),
                new Hotel("Radisson Blu", 4),
                new Hotel("Hyperion", 4),
                new Hotel("Motel One", 3),
                new Hotel("Hotel Rochat", 3),
                new Hotel("Rheinfelderhof", 2),
                new Hotel("Les Trois Rois", 5)));

        Collections.sort(hotels);

        for (Hotel h : hotels) {
            IO.println(h);
        }
    }
}
```

Erwartete Ausgabe:

``` nowrap
***** Les Trois Rois
**** Hyperion
**** Radisson Blu
*** Hotel Rochat
*** Motel One
** Rheinfelderhof
* ibis Budget
```

**Lösung**

``` rouge highlight nowrap
public class Hotel implements Comparable<Hotel> {
    private final String name;
    private final int stars;

    public Hotel(String name, int stars) {
        if (stars < 1 || stars > 5) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.stars = stars;
    }

    public String getName() {
        return name;
    }

    public int getStars() {
        return stars;
    }

    public String toString() {
        return "*".repeat(stars) + " " + name;
    }

    @Override
    public int compareTo(Hotel other) {
        if (this.stars != other.stars) {
            return other.stars - this.stars;
        } else {
            return this.name.compareTo(other.name);
        }
    }
}
```

---

# W11-Standardschnittstellen-Callback – Vertiefungsaufgaben

## [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w11-standardschnittstellen-und-callback/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

### 1\. Labyrinthe mit Schlaufen

Du denkst vielleicht, dass Dein `BacktrackingAlgorithm` für beliebige Labyrinthe funktioniert. Auch für folgende?

<table>
<tbody>
<tr class="odd">
<td><div class="content">
<div class="imageblock">
<div class="content">
<img src="../_original/w11-standardschnittstellen-und-callback/resources/labyrinth-loop-1.png" width="200" alt="labyrinth loop 1" />
</div>
</div>
</div></td>
<td><div class="content">
<div class="imageblock">
<div class="content">
<img src="../_original/w11-standardschnittstellen-und-callback/resources/labyrinth-loop-2.png" width="200" alt="labyrinth loop 2" />
</div>
</div>
</div></td>
<td><div class="content">
<div class="imageblock">
<div class="content">
<img src="../_original/w11-standardschnittstellen-und-callback/resources/labyrinth-loop-3.png" width="200" alt="labyrinth loop 3" />
</div>
</div>
</div></td>
</tr>
</tbody>
</table>

Probier es aus, indem Du die Level-Definitionen in der `LabyrinthApp`-Klasse durch folgende ersetzt (es hat noch zwei zusätzliche, einfachere dabei):

``` rouge highlight nowrap
public static final int[][][] MAPS = {{
        {1, 1, 0, 0},
        {1, 2, 1, 3},
}, {
        {3, 1, 0, 0},
        {0, 1, 2, 1},
        {0, 1, 0, 1},
        {0, 1, 1, 1},
}, {
        {0, 1, 1, 0},
        {3, 1, 2, 1},
        {0, 1, 0, 1},
        {0, 1, 1, 1},
}, {
        {0, 1, 1, 1, 1, 1},
        {0, 1, 0, 0, 0, 1},
        {2, 1, 0, 3, 1, 1},
        {0, 1, 0, 0, 0, 1},
        {0, 1, 1, 1, 1, 1},
}, {
        {1, 1, 1, 3, 1},
        {1, 1, 1, 1, 1},
        {1, 1, 1, 1, 1},
        {1, 2, 1, 1, 1},
        {1, 1, 1, 1, 1},
}};
```

Wenn Dein Algorithmus bereits funktioniert, Gratulation\!💪🏼 Andernfalls wendest Du in dieser Aufgabe Dein neues Wissen über Javas Standardschnittstellen an und übst nochmals Rekursion, Backtracking und den Einsatz von Collections.

1.  Studiere das Verhalten von Deinem Algorithmus in den neuen Labyrinthen. Wo und warum versagt er? Wie könntest Du ihn anpassen, damit er auch in diesen Labyrinthen funktioniert?
    
    **Lösung**
    
    Wenn Du Deinen Backtracking-Algorithmus so implementiert hast, wie wir das vorgesehen haben, dann wird er in Labyrinthen mit Wegschlaufen nicht zuverlässig funktionieren, da er in eine *Endlosrekursion* geraten kann.
    
    Um das zu verhindern, muss sich der Algorithmus merken, welche Positionen er bereits besucht hat. Sobald er auf eine bereits besuchte Position trifft, kann (muss\!) er die Suche in diese Richtung abbrechen und sofort backtracken. In einem physischen Labyrinth könnte man das mit einer Markierung der Kreuzung machen, hier braucht es eine geeignete Collection.

2.  Erstelle eine neue Klasse `BacktrackingAlgorithmWithMemory` und implementiere die benötigte Erweiterung. Welcher Collection-Typ bietet sich an, um die besuchten Positionen zu speichern? Implementiere zum Repräsentieren der Positionen im Labyrinth eine ([unveränderliche\!](../w04-objekte-verbinden-kapseln/lernprogramm.html#immutable-objects)) Klasse `Position` und implementiere die benötigten Standardschnittstellen, damit Deine `Position`-Objekte in der von Dir gewählten Collection verwendet werden können.

### 2\. Flood Fill

In dieser Aufgabe erweiterst Du eine einfache Mal-App um ein nützliches Feature namens *Flood Fill*, das Du wahrscheinlich aus Bildbearbeitungsprogrammen kennst und dort meistens ein Kübel-Symbol hat: 



1.  Probiere das vorhandene Programm im Package `….floodfill` aus und studiere anschliessend die Implementation.
    
    **Hinweise zur Nutzung**
    
      - Mit einem Linksklick auf die Zeichenfläche füllst Du einzelne Pixel.
    
      - Mit ← und → wechselst Du die Farbe.
    
      - Mit einem Rechtsklick füllst Du alle Pixel mit der gleichen Farbe wie das angeklickte Pixel.
    
    Die bisherige Füllfunktion ist kein Flood Fill, sondern eine einfache Farbersetzung, die nicht darauf achtet, welche Pixel miteinander verbunden sind. Du siehst den Unterschied im GIF oben: Das Herz wird einmal schwarz und einmal rot «geflutet», der weisse Hintergrund wird hingegen mit der Farbersetzung komplett gelb eingefärbt, inklusive der nicht verbundenen Bereiche in den Buchstaben ‹p›, ‹o› und ‹g›.

2.  Um die App um eine Flood-Fill-Funktion zu erweitern (ohne die Farbersetzung zu entfernen), musst Du erstmal ein paar Umbauarbeiten machen – und übst dabei nochmals den Umgang mit Interfaces\!
    
    Erstelle ein Interface `FillAlgorithm`, welches die Methode `fill` aus `ColorReplace` deklariert und ändere die Klasse `ColorReplace` so ab, dass sie dieses Interface implementiert. Man nennt das «*ein Interface aus einer Klasse extrahieren*». Füge dann eine weitere Klasse `RecursiveFloodFill` hinzu, welche das Interface ebenfalls implementiert, aber vorerst noch nichts macht:
    
    FillAlgorithmfill(img: Image, x: int, y: int, newColor: Color)ColorReplaceRecursiveFloodFill
    
    Ändere die `DrawingApp` so ab, dass sie je ein Objekt von `ColorReplace` und `RecursiveFloodFill` enthält und man mit ↑ und ↓ zwischen den beiden Algorithmen wechseln kann. Versuche das analog zur bereits vorhandenen Logik für die Farbauswahl zu lösen und nutze die `toString`-Schnittstelle zum Anzeigen des aktuell ausgewählten Algorithmus in der Statuszeile.

3.  Implementiere die `fill`-Methode in `RecursiveFloodFill`. Nutze die Gelegenheit, um nochmals die Technik der Rekursion zu üben und löse das Problem möglichst selbstständig\! Denke an die [Bestandteile einer rekursiven Lösung](../w09-rekursion-backtracking/lernprogramm.html#recursion-components).
    
    Falls Du nicht weiterkommst, dann kannst Du z. B. immer nach 15 Minuten den nächsten der folgenden Tipps aufklappen:
    
    **Tipp 1**
    
    Erstmal musst Du das zu lösende Problem genau verstehen: Beim Flood-Fill-Algorithmus geht es darum, alle Pixel einzufärben, die mit dem angeklickten Pixel über eine Kette von benachbarten Pixeln der gleichen Farbe verbunden sind. Die `fill`-Methode muss also alle Pixel finden, die vom angeklickten Pixel aus *ohne Farbwechsel erreichbar sind* (und diese einfärben). Es werden dabei jeweils nur die vier direkt benachbarten Pixel betrachtet, nicht die diagonalen Nachbarn:
    
    
    
    **Tipp 2**
    
    Wie könnte eine [rekursive Lösung](../w09-rekursion-backtracking/lernprogramm.html#recursive-solutions) für dieses Problem aussehen, bzw. wie kannst Du das Problem in kleinere *Teilprobleme* zerlegen?
    
    Zum Beispiel so: Wenn das Pixel mit den Koordinaten (*x*, *y*) die gesuchte Farbe hat, dann sind die erreichbaren Pixel von (*x*, *y*) aus das Pixel bei (*x*, *y*) selbst, plus die erreichbaren Pixel von den (bis zu) vier direkten Nachbarn (*x*, *y* − 1), (*x* + 1, *y*), (*x*, *y* + 1) und (*x* − 1, *y*):
    
    
    
    Allerdings musst Du sicherstellen, dass Du von einem Nachbarn aus nicht wieder zu (*x*, *y*) zurückkehrst, sonst wird das zu lösende Problem nicht verkleinert und es gibt keinen Fortschritt (sondern eine Endlosrekursion).
    
    **Tipp 3**
    
    Wann soll die Rekursion abbrechen, also wie lautet der *Basisfall*? Ganz einfach: Wenn das Pixel mit den Koordinaten (*x*, *y*) eine andere Farbe hat als das Startpixel – dann gibt es für diese Koordinaten nichts mehr zu tun.
    
    Das Problem der Endlosrekursion löst Du am einfachsten, indem Du das Pixel mit den Koordinaten (*x*, *y*) einfärbst, *bevor* Du zu den Nachbarn übergehst: Wenn die Rekursion zu einem bereits besuchten Pixel zurückkehrt, dann hat dieses Pixel bereits die neue Farbe und der Basisfall tritt ein. Dadurch wird auch jedes Pixel nur einmal eingefärbt und seine Nachbarn nur einmal weiterverfolgt, selbst wenn es von mehreren Nachbarn aus erreicht wird.
    
    Zusätzlich musst Du natürlich noch sicherstellen, dass die Rekursion nicht über den Bildbereich hinausläuft. Das kannst Du entweder als zusätzlichen Basisfall formulieren oder vor einem Rekursionsaufruf prüfen.
    
    **Tipp 4**
    
    Da man für den Basisfall prüfen muss, ob das Pixel die gleiche Farbe hat wie das angeklickte Pixel, muss die Farbe des angeklickten Pixels bei der Rekursion «mitgegeben» werden.
    
    Die vom Interface vorgegebene `fill`-Methode hat aber als Parameter nur das Bild, die Koordinaten und die *neue* Farbe. Du kannst das Problem lösen, indem Du die vorgegebene `fill`-Methode nur als *Fassade* verwendest, welche die Farbe des angeklickten Pixels ermittelt und dann eine private Hilfsmethode mit einem zusätzlichen Parameter `oldColor` aufruft, welche die eigentliche Rekursion implementiert.

### 3\. Flood Fill iterativ

|    |                                            |
| -- | ------------------------------------------ |
| ** | Diese Aufgabe baut auf der vorherigen auf. |

Deine bisherige Implementierung des Flood-Fill-Algorithmus hat ein Problem, das sie für die Praxis unbrauchbar macht. In dieser Aufgabe implementierst Du mehrere weitere Flood-Fill-Varianten und arbeitest nochmals mit verschiedenen Arten von Schnittstellen.

1.  Worin könnte das Problem der rekursiven Implementierung liegen und wann tritt es auf?
    
    Wenn Du keine Idee hast, dann versuche Folgendes: Ändere in `DrawingApp` die Bildgrösse, indem Du die Konstanten `IMG_WIDTH` und `IMG_HEIGHT` auf je 100 setzt (und ggf. die `SCALE`-Konstante reduzierst). Starte die App und «flute» das Bild mit einer neuen Farbe. (Evtl. musst Du die Bildgrösse weiter erhöhen, damit das Problem sichtbar wird.) Was stellst Du fest?
    
    **Lösung**
    
    Bei einer grossen zu füllenden Fläche kann die rekursive Implementierung einen *Stack-Overflow* erzeugen:
    
    
    
    Das Problem ist, dass die Rekursionstiefe im Worst Case gleich der Anzahl der zu füllenden Pixel ist, d. h. dass für *jedes Pixel* ein neues Frame auf den [Call-Stack](../w09-rekursion-backtracking/lernprogramm.html#call-stack) gelegt wird.
    
    Der Worst Case tritt ein, wenn die ganze Fläche quasi «in einem Rutsch» gefüllt werden kann. Im Gegensatz dazu kann es vorkommen, dass mehrere Teilflächen nacheinander gefüllt werden; dann ist die Rekursionstiefe kleiner, da verschiedene Teilflächen von verschiedenen Aufrufketten gefüllt werden:
    
    
    
    Die Details hängen von der genauen Implementierung ab, d. h. von der Reihenfolge, in der die Nachbarn besucht werden. Die in den GIFs gezeigte Implementierung besucht die Nachbarn im Uhrzeigersinn, beginnend mit dem Nachbarn oben.

2.  Implementiere in einer neuen Klasse `IterativeFloodFill` eine *iterative Variante* des Flood-Fill-Algorithmus. Diese Klasse soll ebenfalls das `FillAlgorithm`-Interface implementieren und in `DrawingApp` auswählbar sein.
    
    Im Gegensatz zur rekursiven Variante, die den Call-Stack nutzt, um sich zu merken, welche Pixel alle noch verarbeitet werden müssen, sollst Du für die iterative Variante eine eigene Datenstruktur, eine sogenannte *Worklist*, verwenden. In Pseudocode ausgedrückt funktioniert das so:
    
    ``` nowrap
    erstelle eine leere Worklist von Koordinaten
    füge die Koordinaten des angeklickten Pixels hinzu
    
    solange die Worklist nicht leer ist:
        hole und entferne ein Element der Worklist
        wenn das entsprechende Pixel die gesuchte Farbe hat:
            färbe das Pixel mit der neuen Farbe
            füge die (bis zu) vier Nachbarn zur Worklist hinzu
    ```
    
    Verwende in einer ersten Version eine `ArrayList` als Worklist und erstelle eine geeignete Klasse `Coord` zum Repräsentieren der Koordinaten. Implementiere die Logik so, dass die Elemente *am Ende der Liste* hinzugefügt und entfernt werden; damit verhält sich die Worklist wie ein Stack und die Reihenfolge der Pixelbesuche ist dieselbe wie bei der rekursiven Variante (wenn Du die Nachbarn in der richtigen Reihenfolge hinzufügst).
    
    Prüfe, dass die iterative Variante gleich wie die rekursive Variante funktioniert, aber ohne Stack-Overflow – auch bei grossen Bildern.

3.  Die iterative Variante ist nicht nur robuster als die rekursive, sondern auch flexibler: Statt die Elemente am Ende der Liste zu entfernen, kannst Du sie auch am Anfang entfernen. Oder Du kannst eine ganz andere Datenstruktur verwenden (bzw. *solltest* Du das auch tun, schliesslich ist eine `ArrayList` z. B. für das Entfernen von Elementen am Anfang der Liste [ungeeignet](../w06-listen-sets-maps/lernprogramm.html#arraylist-operations)). Dadurch ändert sich die Reihenfolge, in der die Pixel besucht werden, was zu unterschiedlichsten Füllmustern führt:
    
    
    
    Das Interessante ist, dass die Grundlogik des Algorithmus genau dieselbe bleibt; nur die Initialisierung der Worklist und der Zugriff darauf ändert sich. Das kannst Du ausnutzen, um ohne Code-Duplizierung mehrere Untervarianten des iterativen Flood-Fill-Algorithmus zu implementieren. Wie machst Du das? Natürlich wieder mit einem Interface:
    
    WorkListadd(coord: Coord)remove(): CoordisEmpty(): booleanWorkStackWorkQueueWorkHashSetWorkTreeSet
    
    Erstelle das Interface `WorkList` und baue `IterativeFloodFill` in einem ersten Schritt so um, dass sie statt einer `ArrayList` eine `WorkList` verwendet, die sie als Konstruktorparameter bekommt. Implementiere dann die Klasse `WorkStack`, welche eine `ArrayList` wie vorher verwendet.
    
    Implementiere anschliessend die weiteren Implementierungen von `WorkList` und sorge dafür, dass sie alle in `DrawingApp` auswählbar sind und sich ungefähr so verhalten wie im GIF oben. Hier ein paar Hinweise zu den verschiedenen Implementierungen:
    
    | Klasse        | Datenstruktur | Verhalten                                                                                                                                                                                                                            |
    | ------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
    | `WorkStack`   | `ArrayList`   | Elemente werden am Ende der Liste hinzugefügt und entfernt; die Worklist verhält sich wie ein [Stack](https://de.wikipedia.org/wiki/Stapelspeicher).                                                                                 |
    | `WorkQueue`   | `LinkedList`  | Elemente werden am Ende der Liste hinzugefügt und am Anfang entfernt; die Worklist verhält sich wie eine [Queue](https://de.wikipedia.org/wiki/Warteschlange_\(Datenstruktur\)).                                                     |
    | `WorkHashSet` | `HashSet`     | Elemente werden mittels `iterator()` entfernt, also in einer prinzipiell unbestimmten Reihenfolge (die aber de facto von der `hashCode`-Implementierung von `Coord` abhängt).                                                        |
    | `WorkTreeSet` | `TreeSet`     | Elemente werden in sortierter Reihenfolge entfernt, welche durch die `compareTo`-Implementierung von `Coord` bestimmt wird; die Worklist verhält sich wie eine [Priority Queue](https://de.wikipedia.org/wiki/Vorrangwarteschlange). |
    

### 4\. To-do-App mit Task-Prioritäten

In [Woche 3](../w03-objekte-klassen/vertiefungsaufgaben.html#to-do-app) hast Du eine einfache To-do-App implementiert. In der Zwischenzeit ist viel passiert: Du kennst mittlerweile Datenkapselung, Listen, Iteratoren und neu auch `Comparable` und zusätzliche Collections wie `TreeSet` – Zeit, die To-do-App zu überarbeiten\!

1.  Kopiere das Package `….todo` mit Deiner Lösung aus Woche 3 in das Repository mit der Vorlage für diese Woche (siehe [Index-Seite](index.html)). Als Erstes sollst Du ein [*Refactoring*](https://de.wikipedia.org/wiki/Refactoring) machen, d. h. den Code so umbauen, dass er besser strukturiert ist, ohne dass sich das sichtbare Verhalten ändert. Sorge dafür, dass die beiden Klassen sauber gekapselt sind, und ersetze das `Task`-Array durch eine `ArrayList`.

2.  Erweitere die App um einen `mark undone`- und einen `delete`-Befehl. Das Intro könnte nun so aussehen:
    
    ``` nowrap
    ---------
     ToDoApp
    ---------
    Available commands:
      list all           Prints all tasks
      list to do         Prints the tasks that are not done yet
      add <description>  Adds a new task with the given description
      mark done <id>     Marks the task with the given ID as done
      mark undone <id>   ... or undone
      delete <id>        Deletes the task with the given ID
      exit               Exits the app. Warning: Tasks will be lost!
    ```
    
    Der `delete`-Befehl erfordert einige Umbauarbeiten, da die Task-IDs nicht mehr den Indizes in der Liste entsprechen. Verwende eine `LinkedList` zum Speichern der Tasks, damit das Entfernen eines Tasks keine Verschiebung der nachfolgenden Elemente erfordert (das Suchen nach der ID braucht allerdings weiterhin \\(O(n)\\) Schritte). Behalte die [Effizienz der `LinkedList`-Operationen](../w08-collections-iteratoren/lernprogramm.html#tab_listoperations) im Hinterkopf, wenn Du die Zugriffe auf die Tasks implementierst, und denke insbesondere an Iteratoren.

3.  Erweitere die App abermals, sodass jeder Task eine *Priorität* von 1 bis 4 hat. Passe den `add`-Befehl so an, dass die Priorität als zusätzlicher Parameter übergeben wird:
    
    ``` nowrap
      add <prio> <description> Adds a new task with the given priority and
                               description. The priority must be an
                               integer between 1 (highest) and 4 (lowest).
    ```
    
    Wenn die Tasks mittels `list all` oder `list to do` angezeigt werden, sollen sie neu sortiert aufgelistet werden: Zuerst danach, ob sie erledigt sind (offene Tasks zuerst), dann nach Priorität (höchste Priorität zuerst), dann nach Beschreibung (alphabetisch) und – für den Fall, dass zwei Tasks die gleiche Beschreibung haben – nach ID (kleinste ID zuerst):
    
    ``` nowrap
    todo> list all
      [4] !!! Essen
      [1] !!  Lernen
      [0] !   Waschen
      [3]     Chillen
      [2]     Gamen
    ✓ [5] !!! Kochen
    ✓ [6] !!  Zahnarzttermin verschieben
    ```
    
    Ersetze dazu die `LinkedList<Task>` durch ein `TreeSet<Task>`, und sorge dafür, dass die `Task`-Objekte in der gewünschten Reihenfolge im `TreeSet` einsortiert werden.
    
    **Tipp**
    
    Beachte, dass `TreeSet`-Elemente *nicht* verändert werden dürfen, während sie im Set sind – das `TreeSet` hat keine Möglichkeit, über solche Änderungen informiert zu werden und kann daher Elemente nicht automatisch neu einsortieren. Das ist ein ähnliches Problem, wie Du in [einer der Basisaufgaben](basisaufgaben.html#hashset-puzzle) gesehen hast. Stattdessen musst Du ein Element jeweils *entfernen, ändern und wieder hinzufügen*.
