# W04-Objekte-verbinden-kapseln – Uebersicht

## [Woche 4: Objekte verbinden & kapseln](https://prog1.pages.fhnw.ch/2026hs/docs/w04-objekte-verbinden-kapseln/)

[**](index.pdf)

Diese Woche lernst Du, Objekte zu grösseren Strukturen zu verbinden. Das ist eine mächtige Technik, aber sie kann schnell zu komplexen Programmen führen. Um diese Komplexität zu beherrschen, wendest Du das bekannte Konzept von Invarianten an, aber dieses Mal auf Daten statt auf Schleifen. Indem Du Deine Objekte *kapselst*, das heisst Verhaltens- und Zugriffsregeln definierst, kannst Du Invarianten unmissverständlich im Klassen-Code ausdrücken, und Objekte zuversichtlich kombinieren.

### Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ ein Programm, dass mehrere verknüpfte Objekte verschiedener Klassen erzeugt, lesen und die entstandenen Objekte samt ihren Verknüpfungen in einem Objektdiagramm zeichnen können.

  - …​ das Verhalten eines Programms, das auf verknüpften Objekten arbeitet, mithilfe eines Objektdiagramms nachvollziehen und die erzeugten Resultate angeben können.

  - …​ ein Programm in Java notieren können, das in einem Objektdiagramm dargestellte Objekte und deren Verknüpfung im Speicher erzeugt.

  - …​ selbst zu einfachen konkreten Aufgaben objektorientierte Entwürfe machen und Entwürfe anderer analysieren können.

  - …​ verstehen, was der Begriff *Komposition* speziell im Zusammenhang mit verknüpften Objekten meint und Komposition situationsgerecht in eigenen Entwürfen einsetzen.

  - …​ verstehen, was der Begriff *Aliasing* meint und zu welchen Problemen Aliasing führen kann, sowie Programme auf negative Effekte von Aliasing überprüfen und *Defensive Copying* oder *Immutability* als Strategien zur Vermeidung situationsgerecht anwenden.

  - …​ *Klasseninvarianten*, *Pre-* und *Postconditions* nutzen, um über das Verhalten von Objekten und mögliche Fehlerquellen zu argumentieren, sowie Fehlerquellen zu reduzieren.

  - …​ Datenkapselung als Mittel nutzen, um Klasseninvarianten durchzusetzen bzw. zu schützen und dabei die in Java wichtigen Sichtbarkeitsmodifikatoren `private` und `public` verwenden.

  - …​ wo vorteilhaft Objekte als unveränderlich entwerfen und programmieren.

  - …​ Grundzüge der Dokumentation mit *Javadoc* kennen, die Dokumentation von Bibliotheken nutzen und wo sinnvoll Deine eigenen Programme dokumentieren.

### Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

3.  Gemeinsame Diskussion von Lösungsansätzen zu Teilen der [Vertiefungsaufgabe 1 "Smart Home"](vertiefungsaufgaben.html#_smart_home)

### Zusätzliches Material

[Java-Projekt *Linking and Encapsulation* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/c3274689-a16d-4c6b-bc46-10caba6cd73e/accept)

---

# W04-Objekte-verbinden-kapseln – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w04-objekte-verbinden-kapseln/lernprogramm.html)

[**](lernprogramm.pdf)

### 1\. Motivation

Systeme in der echten Welt bestehen oft aus mehreren Arten von Objekten, die zusammenhängen. Zum Beispiel gibt es im Studiengang Informatik nicht nur *Module* und *Noten*, sondern auch *Modulgruppen*. Jedes Modul gehört zu einer solchen Modulgruppe, und jede Modulgruppe hat einen Namen und eine Mindestanzahl an Credits, die Du im Studium erreichen musst.

Diesen Zusammenhang könntest Du als Java-Objekte abzubilden, indem Du die Klasse `Module` [von letzter Woche](../w03-objekte-klassen/lernprogramm.html#module-complete) um zwei Attribute erweiterst, den Namen und die Mindest-Credits der dazugehörigen Modulgruppe:

``` rouge highlight nowrap
public class Module {
    String name;
    int credits;
    double grade1;
    double grade2;

    String groupName;
    int groupCredits;

    // <Konstruktor & Methoden>
}
```

Das hätte aber einen gewichtigen Nachteil: Die Informationen zu einer bestimmten Modulgruppe wären über mehrere Objekte dupliziert:



Eine solche Duplizierung ist nicht nur ineffizient, sondern auch fehleranfällig: Wenn sich z. B. die Mindest-Credits einer Modulgruppe ändert, muss das Programm sicherstellen, dass alle Module dieser Gruppe aktualisiert werden.

Die bessere Lösung ist, Modulgruppen als eigene Objekte zu modellieren; damit kannst Du die Datenduplizierung vermeiden. Damit klar ist, zu welcher Modulgruppe ein Modul gehört, müssen die entsprechenden Objekte allerdings verknüpft werden:



Wenn Attribute mehrerer Objekte (was nicht heisst, *aller* Objekte einer Klasse) immer denselben Wert haben sollen, ist es eine gute Idee, diese Attribute in separate Objekte auszulagern und die ursprünglichen Objekte dann auf diese neuen Attribute verweisen lassen.

Während solche Verbindungen es erlauben, Daten sauber zu strukturieren, machen sie das Programm auch komplexer und können zu anderen Problemen führen. Um diese Komplexität zu beherrschen, lernst Du in dieser Woche, wie Du Regeln (*Invarianten*) für Deine Objekte festlegst und im Programm ausdrückst.

### 2\. Mit verknüpften Objekten arbeiten

Um eine Struktur von Objekten wie [oben](#object-structure) zu erstellen, brauchst Du erstmal eine Klasse `ModuleGroup`:

``` rouge highlight nowrap
public class ModuleGroup {
    String name;
    int minCredits;

    public ModuleGroup(String name, int minCredits) {
        this.name = name;
        this.minCredits = minCredits;
    }
}
```

Dann deklarierst Du in der Klasse `Module` ein Attribut vom Typ `ModuleGroup` und erweiterst den Konstruktor:

``` rouge highlight nowrap
public class Module {
    String name;
    int credits;
    ModuleGroup group;
    double grade1;
    double grade2;

    public Module(String name, int credits, ModuleGroup group,
                  double grade1, double grade2) {
        this.name = name;
        this.credits = credits;
        this.group = group;
        this.grade1 = grade1;
        this.grade2 = grade2;
    }

    // <Methoden>
}
```

Wenn Du jetzt ein Objekt der Klasse `Module` erstellen willst, brauchst Du zuerst ein `ModuleGroup`-Objekt, das Du dem Konstruktor von `Module` übergeben kannst\! Der Code, um die oben gezeigte Struktur zu erstellen, könnte so aussehen:

``` rouge highlight nowrap
ModuleGroup prog = new ModuleGroup("Programmieren", 18);
ModuleGroup math = new ModuleGroup("Mathematik", 18);

Module prog1 = new Module("prog1", 6, prog, 4.2, 5.5);
Module prog2 = new Module("prog2", 6, prog, 0.0, 0.0);
Module mgli  = new Module("mgli",  3, math, 4.5, 5.0);
```

Interessant ist nun, wie Du auf die Informationen in einer solchen Struktur zugreifen kannst. Angenommen, irgendwo im Programm willst Du ein Modul und die dazugehörige Modulgruppe ausgeben. Dann reicht es, wenn Du eine Referenz auf das Modul-Objekt hast:

``` rouge highlight nowrap
static void foo(Module m) {
    IO.println(m.name + " in der Gruppe " + m.group.name);
}
```

Wenn man an `foo` beispielsweise das Objekt `prog1` von oben übergäbe, würde die Ausgabe lauten: `prog1 in der Gruppe Programmieren`. Der Ausdruck `m.group.name` wird in drei Schritten ausgewertet:

1.  `m` lädt die Referenz auf das `Module`-Objekt aus der lokalen Variable (dem Methodenparameter).

2.  `m.group` lädt die Referenz auf das `ModuleGroup`-Objekt aus dem Attribut `group` im `Module`-Objekt.

3.  `m.group.name` lädt die Referenz auf den Namen aus dem Attribut `name` im `ModuleGroup`-Objekt.

Richtig, da steht «die Referenz auf den Namen»; Strings sind auch Objekte und damit werden sie auch mittels Referenzen gespeichert und verarbeitet. Das bedeutet, dass unsere bisherige Darstellung der Objektstruktur nicht ganz korrekt war. Etwas genauer (aber immer noch leicht vereinfacht) sieht die Struktur aus Sicht der Methode `foo` zum Beispiel so aus:



Wenn Du eine Serie von Zugriffen mittels `.` programmierst (Dot-Notation), «hangelt» sich das Programm quasi durch die Struktur von Referenzen und Objekten. Da Strings eben Objekte sind, kann man die Serie noch weiter treiben:

``` rouge highlight nowrap
IO.println(m.group.name.charAt(0));
```

Den Ausdruck `m.group.name.charAt(0)` könntest Du so auf Deutsch übersetzen: der erste Buchstabe des Namens der Modulgruppe des Moduls in `m`. Zu komplex? Wenn Du noch Mühe hast, solche Ausdrücke zu verstehen, dann kannst Du Sie auch in ihre Einzelteile zerlegen:

``` rouge highlight nowrap
ModuleGroup group = m.group;
String name = group.name;
char letter = name.charAt(0);
IO.println(letter);
```

So siehst Du auch besser, mit welchem Objekttyp Du es jeweils zu tun hast. Gewöhne Dich aber langsam an diese wiederholte Dot-Notation, die ist in objektorientierten Programmen sehr gebräuchlich.

### Übung: Mit verknüpften Objekten arbeiten

In dieser Übung trainierst Du Deine Vorstellungskraft und den Umgang mit verknüpften Objekten, indem Du kleine Codestücke in Bezug auf eine gegebene Objektstruktur von Hand auswertest.

Gegeben sei zusätzlich zu den Klassen `Module` und `ModuleGroup` folgende Klasse `Student`:

``` rouge highlight nowrap
public class Student {
    String name;
    Module[] modules;

    public Student(String name, Module[] modules) {
        this.name = name;
        this.modules = modules;
    }
}
```

1.  Zeichne als Erstes die Objektstruktur, die durch folgendes Codestück erstellt wird, auf einem Blatt Papier auf. Der Einfachheit halber wurden die Noten der Module weggelassen. Die Strings brauchst Du nicht als separate Objekte zu zeichnen.
    
    ``` rouge highlight nowrap
    ModuleGroup prog = new ModuleGroup("Programmieren", 18);
    ModuleGroup eng = new ModuleGroup("Englisch", 8);
    
    Module prog1 = new Module("prog1", 6, prog);
    Module fprog = new Module("fprog", 3, prog);
    Module ten1 = new Module("ten1", 2, eng);
    Module ten2 = new Module("ten2", 2, eng);
    
    Student anna = new Student("Anna", new Module[] {prog1, fprog, ten1});
    Student emma = new Student("Emma", new Module[] {fprog, ten1});
    Student hans = new Student("Hans", new Module[] {});
    ```

2.  Welche Ausgabe erzeugen folgende Codezeilen jeweils?
    
    ``` rouge highlight nowrap
    IO.println(anna.name.length());
    
    IO.println(hans.modules.length);
    
    IO.println(anna.modules[2].credits == ten2.credits);
    
    IO.println(emma.modules[1].group.minCredits);
    
    IO.println(emma.modules[1].group.name.toUpperCase().charAt(0));
    
    IO.println(hans.modules[0].name);
    ```

**Lösungen**

1.  

2.  ``` nowrap
    4
    
    0
    
    true
    
    8
    
    E
    
    Crash (unbehandelte ArrayIndexOutOfBoundsException)
    ```

### 3\. Komposition

Eine spezifische Anwendung von verknüpften Objekten ist *Komposition*: das Kombinieren von Objekten zu komplexeren Objekten. Stelle Dir eine Applikation wie PowerPoint oder Illustrator vor, in der man verschiedene Formen (Kreise, Rechtecke, Linien, etc.) zeichnen kann. Wie würdest Du eine Klasse `Line` im 2D-Raum implementieren?

Eine Möglichkeit wäre:

``` rouge highlight nowrap
public class Line {
    double x1; // Startpunkt
    double y1;
    double x2; // Endpunkt
    double y2;

    public Line(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    // ...
}
```

Ein Objekt der Klasse `Line` würde dann zum Beispiel so aussehen:



Als Alternative könntest Du eine Klasse `Point` definieren und diese in der Klasse `Line` verwenden. Eine einfache (aber problematische – mehr dazu später) Implementierung könnte so aussehen:

``` rouge highlight nowrap
public class Point {
    double x;
    double y;
    // ...
}

public class Line {
    Point start;
    Point end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    // ...
}
```

Wir können ein solches `Line`-Objekt wie im Bild unten visualisieren, wobei wir uns vorstellen, dass der Zustand des `Line`-Objekts nun aus all den Objekten im gestrichelten Rahmen besteht:



Der Ansatz mit Komposition führt zu weniger Code-Duplizierung, vor allem, wenn die Klasse `Point` auch für andere Zwecke (`Circle`, `Rectangle`, etc.) verwendet wird

*Komposition* als Entwurfsprinzip in der objektorientierten Programmierung meint, dass ein *logisches Objekt* (z. B. eine Linie) *technisch* tatsächlich aus mehreren Objekten (z. B. Punkte) mittels Verknüpfungen «zusammengesetzt» implementiert wird. Die Objekte, auf welche die Verknüpfungen verweisen, werden logisch gesehen als *Bestandteile* des Gesamtobjekts angesehen. Jedes solches Teil-Objekt gehört dabei zu genau einer Komposition.

Komposition ist eine mächtige Technik, um komplexe Objekte zu modellieren. Zum Beispiel könnte ein Objekt einer Klasse `Feature` (für Länder, Regionen, etc.) in einem Geoinformationssystem so aussehen:



Beachte, dass man nur von Komposition spricht, wenn ein Objekt *aus anderen Objekten besteht*. Beim [ersten Beispiel](#object-structure) im Lernprogramm, mit den Modulen und Modulgruppen, liegt keine Komposition vor: Eine Modulgruppe gehört nicht zu einem bestimmten Modul, sondern wird von mehreren Modulen geteilt. (Umgekehrt könnte man eine Modulgruppe als Komposition von Modulen modellieren, unter der Voraussetzung, dass jedes Modul nur zu *einer* Modulgruppe gehört. Das ist an der HSI aber nicht der Fall.)

#### Übung: `Line` & `Point`

Wenn man Komposition naiv (bzw. falsch) implementiert, kann das zu Problemen führen. Verfolge als Beispiel folgenden Client-Code, der die Klassen `Line` und `Point` von oben verwendet und bestimme die Ausgabe. (Nimm an, `Point` hat eine Methode `format`, welche eine String-Repräsentation des Punktes zurückgibt, z. B. `(1.0, 2.0)`.)

``` rouge highlight nowrap
Point origin = new Point(0, 0);
Line line1 = new Line(origin, new Point(1, 2));
Line line2 = new Line(origin, new Point(3, 4));

// move line1 by 10 units to the right
line1.start.x += 10;
line1.end.x += 10;

IO.println("line1: " + line1.start.format() +
        " → " + line1.end.format());
IO.println("line2: " + line2.start.format() +
        " → " + line2.end.format());
```

**Lösung**

``` nowrap
line1: (10.0, 0.0) → (11.0, 2.0)
line2: (10.0, 0.0) → (3.0, 4.0)
```

### 4\. Aliasing

Das Verhalten des letzten Code-Stücks ist bei genauer Betrachtung nicht überraschend: Objekte werden in Java nicht kopiert, wenn sie einer Variable zugewiesen oder als Argument einer Methode oder einem Konstruktor übergeben werden – nur die *Referenz* wird kopiert. Die beiden Linien teilen sich deshalb das gleiche `Point`-Objekt als Startpunkt:



Wenn die Koordinaten des Startpunkts von `line1` verändert werden, ändert sich damit auch der Startpunkt von `line2`, denn es handelt sich ja um *das gleiche Objekt*\! Ein ähnliches Problem kam schon letzte Woche in [einer Übung](../w03-objekte-klassen/basisaufgaben.html#objects-and-references) vor, in welcher zwei lokale Variablen auf dasselbe `Movie`-Objekt zeigten:



Das `Line`-`Point`-Beispiel ist aber noch etwas verzwickter, denn hier handelt es sich um zwei *verschiedene* `Line`-Objekte, bei denen sich die Zustände, so wie wir sie uns vorstellen, «überschneiden»:



**🤓 Genau genommen …**

Neben *Komposition* gibt es einen verwandten Begriff: *Aggregation*. Die beiden werden oft synonym verwendet, aber streng genommen unterscheiden sie sich (unter anderem) genau darin, dass es bei Komposition nicht möglich ist, dass sich die Zustände von zwei Objekten überschneiden; Komposition impliziert nämlich, dass das zusammengesetzte Objekt (z. B. `Line`) die anderen Objekte (z. B. `Point`) *besitzt*. Da ein Objekt immer nur zu *einem* Besitzer gehören kann, kann die oben gezeigte Situation bei (korrekt implementierter) Komposition per Definition nicht auftreten.

Wenn mehrere Variablen (inklusive Attribute, etc.) Referenzen auf dasselbe Objekt enthalten, spricht man von *Aliasing*. Du kennst das Wort «Alias» vielleicht von ausserhalb der Programmierung, wo es für einen Decknamen oder sonst einen weiteren Namen einer Person steht. Hier ist es ähnlich: Das `Point`-Objekt in der Mitte ist unter zwei verschiedenen «Namen» erreichbar, `line1.start` und `line2.start`:



Versehentliches Aliasing kann zu unerwartetem Verhalten und zu schwer auffindbaren Fehlern führen. Deshalb lernst Du heute zwei gängige Ansätze, um Probleme von ungewolltem Aliasing vermeiden. Die Ansätze sind allgemein anwendbar, nicht nur bei Komposition.

#### 4.1. Nützliches Aliasing

Aliasing ist nicht grundsätzlich schlecht. Genau genommen lässt es sich zu einem bestimmten Grad kaum vermeiden. Betrachte folgendes Beispielprogramm:

``` rouge highlight nowrap
void foo() {
    Point p = new Point(1, 2);
    bar(p);
}

void bar(Point point) {
    IO.println(point.format());
}
```

Während der Ausführung von `bar` gibt es zwei Referenzen auf dasselbe `Point`-Objekt: die lokale Variable `p` in `foo` und den Parameter `point` in `bar`:



Wie bereits erwähnt, wird beim Übergeben eines Objekts an eine Methode nur die *Referenz* auf das Objekt kopiert, nicht das Objekt selbst. Das gilt in Java immer und für alle Objekte (zumindest auf der Ebene des Programmiermodells; die Laufzeitumgebung kann Optimierungen vornehmen, solange diese das Verhalten des Programms nicht beeinflussen).

Manchmal möchte man auch beim Verknüpfen von Objekten bewusst Aliasing nutzen, um ein bestimmtes Verhalten zu erzielen. Zu [Beginn](#object-structure) des Lernprogramms wurde Aliasing zum Beispiel verwendet, um eine Duplizierung der Modulgruppeninformationen zu vermeiden. Aliasing kann also durchaus nützlich sein, wenn es *bewusst* eingesetzt wird. Probleme entstehen vor allem durch versehentliches Aliasing.

#### 4.2. Defensive copying

Der erste Ansatz um ungewolltes Aliasing zu vermeiden, liegt darin, an gut gewählten Orten im Programm Kopien von Objekten zu erstellen. Dieser Ansatz wird *defensive copying* genannt und ist eine der Möglichkeiten, Komposition richtig zu implementieren.

Im `Line`-Beispiel könnte das so aussehen:

``` rouge highlight nowrap
public class Line {
    Point start;
    Point end;

    public Line(Point start, Point end) {
        this.start = new Point(start.x, start.y);
        this.end = new Point(end.x, end.y);
    }
    // ...
}
```

Damit ist garantiert, dass sich die Zustände von zwei `Line`-Objekten nicht überschneiden (zumindest ein Stück weit; mehr dazu später). Derselbe Client-Code führt nun zu folgenden Bild:



**🤓 Genau genommen …**

Mit der Klasse `Point` ist so eine defensive Kopie leicht erzeugt. Stelle Dir aber einmal eine Klasse `LineFigure` als *Komposition* von mehreren Linien, also Objekten der Klasse `Line`, vor. Das vollständige Kopieren einer Linie setzt dann voraus, dass auch deren beide `Point`-Objekte kopiert werden. Dieses fortgesetzte Kopieren von referenzierten Objekten bezeichnet man als *deep copy*.

Die Ausgabe entspricht jetzt auch dem, was man erwarten würde, wenn man sich die beiden `Line`s als unabhängige Objekte vorstellt:

``` nowrap
line1: (10.0, 0.0) → (11.0, 2.0)
line2: (0.0, 0.0) → (3.0, 4.0)
```

Defensive copying ist eine einfache und effektive Technik, aber sie hat eine Reihe von Nachteilen. Unter anderem kann das Kopieren von Objekten aus Laufzeit- und Speichersicht ineffizient sein. Gegen Ende des Lernprogramms lernst Du den zweiten Ansatz zum Vermeiden von Aliasing-Problemen kennen, der gewisse Nachteile von defensive copying umgeht.

### 5\. Über Objektverhalten nachdenken

Nachdem Du gesehen hast, dass Programme mit vielschichtigen Daten komplex werden können, stellt sich die Frage, wie Du *allgemein* zu guten Objektstrukturen kommst und den Überblick behältst – auch, aber nicht nur, in Bezug auf Aliasing. Dazu schlagen wir einen Bogen zur [Woche 2](../w02-dekomposition_und_invarianten/lernprogramm.html), in der Du zwei Denkweisen gelernt hast, um zu guten Lösungen für algorithmische Probleme zu kommen: Dekomposition und Invarianten. Beide kommen auch zum Tragen, wenn Du die Daten in einem Programm als Objekte strukturierst und darüber nachdenkst, wie sich diese Objekte verhalten sollen.

*De*komposition haben wir bereits angewendet, sie ist natürlich eine Voraussetzung für *Kom*position: Um Objekte zu komplexeren Objekten oder zu einem Programm zu kombinieren, musst Du erstmal wissen, wie Du die Daten und die Funktionalität in sinnvolle Teile (Objekte) zerlegen kannst:



Zum Teil, so wie hier im [*Pong*](../w03-objekte-klassen/challenge-aufgaben.html#pong)-Beispiel, ist die grundsätzliche Zerlegung in Objekte recht offensichtlich. Bei grösseren Problemen mit komplexen Anforderungen gibt es hingegen oft verschiedene Möglichkeiten für die Zerlegung. Später im Semester lernst Du einige Prinzipien kennen, die Dir bei der Dekomposition helfen.

Wenn Du einmal eine grobe Vorstellung davon hast, wie Du Objekte oder ein ganzes Programm zusammensetzen möchtest, musst Du entscheiden, wie sich die Objekte genau verhalten und wie sie miteinander interagieren. Dabei hilft die zweite Denkweise aus Woche 2, Invarianten. Auf Objekte bezogen fragen wir uns: Welche Regeln gelten für den Zustand eines Objekts? Oder allgemeiner: Welche Regeln gelten für den Zustand von *allen* Objekten einer bestimmten Klasse? Für die `Line`-Klasse [mit defensive copying](#defensive-copying) wollten wir zum Beispiel folgende Regel realisieren: *Die Start- und Endpunkte eines `Line`-Objekts werden nie von Attributen anderer `Line`-Objekten referenziert.*

Ein zweites Beispiel, im Pong-Spiel, könnte sein, dass sich die Player-Balken in *y*-Richtung nie über den Rand des Spielfelds hinaus bewegen können (und in *x*-Richtung gar nicht).

#### 5.1. Klasseninvarianten

Regeln in Form von Aussagen über Objekte, die immer gelten sollen, solange das Objekt existiert, nennt man *Klasseninvarianten*. Diese müssen nicht zwingend mit Aliasing zu tun haben, sondern es können irgendwelche Bedingungen für den Zustand der Objekte einer Klasse sein.

Betrachte als weiteres Beispiel folgenden Teil einer Lösung für die [Energy-Meter-Aufgabe](../w03-objekte-klassen/vertiefungsaufgaben.html#energy-meter) von letzter Woche:

``` rouge highlight nowrap
public class EnergyMeter {
    double capacity;
    double level;

    public EnergyMeter(double capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity must be non-negative");
        }
        this.capacity = capacity;
    }

    public void fill(double energy) {
        if (energy < 0) {
            throw new IllegalArgumentException("Energy must be non-negative");
        }
        level += energy;
        if (level > capacity) {
            level = capacity;
        }
    }

    public void consume(double intensity, double duration) {
        if (intensity < 0 || duration < 0) {
            throw new IllegalArgumentException("Intensity and duration must be non-negative");
        }
        double energy = intensity * duration;
        level -= energy;
        if (level < 0) {
            level = 0;
        }
    }
}
```

Wenn wir den Konstruktor und die Methoden betrachten, scheint folgende Invariante zu gelten: Die Kapazität des Energy-Meters ist immer grösser oder gleich 0. Der Konstruktor stellt dies sicher, indem er eine Exception wirft, wenn eine negative Kapazität als Parameter übergeben wird. Wenn der Konstruktor eine Exception wirft (ohne, dass er `this` in irgendeine Variable gespeichert hat), ist garantiert, dass kein (erreichbares) `EnergyMeter`-Objekt mit negativer Kapazität initialisiert werden kann. Zudem wird die Kapazität in keiner Methode verändert.

**🤓 Genau genommen …**

Es ist so noch nicht ausgeschlossen, dass *Client-Code* Attribute verändert und damit potenziell eine Klasseninvariante zerstört. Wie Du das verhindern kannst, lernst Du später im Abschnitt über [Datenkapselung](#encapsulation).

Wir können die Invariante auch kurz als mathematischen Ausdruck schreiben:

`capacity` ≥ 0.

In solchen Invarianten zu denken, lässt Dich erst die volle Stärke der objektorientierten Programmierung ausschöpfen. An einer anderen Stelle im Programm, wo ein `EnergyMeter`-Objekt verwendet wird, kannst Du Dich auf seine Invarianten verlassen und Dich darauf konzentrieren, wie Du das Objekt verwenden willst, ohne Dir auch noch Gedanken über dessen interne Details machen zu müssen.

Wie bei Schleifeninvarianten ist es ok, wenn Klasseninvarianten temporär verletzt werden. Betrachte nochmals folgendes [Beispiel aus Woche 2](../w02-dekomposition_und_invarianten/lernprogramm.html#loop-invariant-sum). Für diese Schleife gilt die Invariante: *`sum` enthält die Summe der ersten `i` Elemente im Array*:



Die Invariante gilt *vor und nach* jedem Schleifendurchlauf, aber nicht unbedingt *während* eines Schleifendurchlaufs. Nach der Zeile `sum = sum + a[i]` gilt die Invariante gerade nicht, weil `i` noch nicht erhöht wurde.

Bei Klasseninvarianten ist es ähnlich: Die Invariante muss *am Anfang und am Ende* von jeder Ausführung einer Methode gelten, aber nicht unbedingt *während* der Ausführung. Als Beispiel gilt für die `EnergyMeter`-Klasse offenbar eine weitere Invariante:

`level` ≤ `capacity`.

Diese wird in der Methode `fill` temporär verletzt, nämlich nach der Zuweisung `level += energy`, bevor die `if`-Anweisung den Füllstand wieder auf `capacity` begrenzt:



#### Übung: Klasseninvarianten

1.  Betrachte nochmals die [Energy-Meter-Klasse](#energy-meter) von oben und erkläre *genau*, wie die Invariante `level` ≤ `capacity` durch den Konstruktor hergestellt und durch die Methoden aufrechterhalten wird. Betrachte dazu *jede* Zuweisung zu den Attributen in der Klasse.

2.  Welche weiteren Klasseninvarianten liegen für die Klasse `EnergyMeter` offenbar vor? Formuliere sie in Worten oder als mathematische Ausdrücke und erkläre sie wieder genau.

**Lösungen**

1.  Erklärung `level` ≤ `capacity`:
    
      - `level` wird mit `0.0` initialisiert und laut der ersten Invariante gilt: `capacity` ≥ 0.
    
      - `level` kann in `fill` nicht grösser als `capacity` werden, dafür sorgt die `if`-Anweisung am Ende der Methode.
    
      - `level` kann in `consume` durch `level ‑= energy` nicht grösser werden, da `energy` nicht negativ sein kann (da `intensity` und `duration` nicht negativ sein können).
    
      - `level` kann in `consume` durch `level = 0` nicht grösser als `capacity` werden, aufgrund der ersten Invariante `capacity` ≥ 0.

2.  Es liegen zwei weitere Invarianten vor:
    
    1.  `level` ≥ 0,
    
    2.  die `capacity` eines bestimmten `EnergyMeter`-Objekts bleibt immer gleich.
    
    Erklärung `level` ≥ 0:
    
      - `level` wird mit `0.0` initialisiert.
    
      - `level` kann in `fill` durch `level += energy` nicht kleiner werden, da `energy` nicht negativ sein kann.
    
      - `level` kann in `fill` durch `level = capacity` nicht negativ werden, aufgrund der ersten Invariante `capacity` ≥ 0.
    
      - `level` kann in `consume` nicht negativ werden, dafür sorgt die `if`-Anweisung am Ende der Methode.
    
    Erklärung dafür, dass `capacity` konstant bleibt: Es gibt keine Methode, die `capacity` verändert.

#### 5.2. Pre- & Postconditions

Ein Konzept, das eng mit Klasseninvarianten zusammenhängt, sind *Preconditions* und *Postconditions* (oder auf gut Deutsch *Vor- und Nachbedingungen*). Im Gegensatz zu Klasseninvarianten, welche vor und nach *jedem* Aufruf einer Methode gelten, beziehen sich Pre- und Postconditions auf einzelne Methoden (oder Konstruktoren).

Im [Energy-Meter-Beispiel](#energy-meter) oben gilt zum Beispiel für die Methode `fill` folgende Precondition:

`energy` ≥ 0.

Preconditions beziehen sich wie hier typischerweise auf die Parameter einer Methode, aber sie können sich auch auf den Zustand des Objekts selbst beziehen. Du kannst Dir zum Beispiel vorstellen, dass die Methode `consume` verlangt, dass der Füllstand des Energy-Meters genügend hoch ist, um den Energiebedarf gemäss Parameter zu decken:

`level` ≥ `intensity` × `duration`.

(Das ist hier aber nicht der Fall, stattdessen ist das Verhalten von `consume` so definiert, dass der Füllstand einfach so weit wie möglich reduziert wird.)

Postconditions sagen etwas über den Zustand des Objekts oder den Rückgabewert einer Methode *nach* dem Aufruf aus. Zum Beispiel gilt für die Methode `fill` folgende Postcondition:

`level` = min(old(`level`) + `energy`, `capacity`).

Mit «old(…)» wird der Wert des Ausdrucks *vor* dem Methodenaufruf bezeichnet und «min(…)» ist die mathematische Minimum-Funktion, welche den kleineren der beiden Parameter zurückgibt. Die Postcondition sagt also aus, dass der Füllstand nach dem Aufruf von `fill` gleich dem alten Füllstand plus der zugeführten Energie ist, aber höchstens gleich der Kapazität.

Der entscheidende Zusammenhang zwischen Pre- und Postconditions lautet: *Wenn alle Preconditions einer Methode vor dem Aufruf gelten, dann gelten die Postconditions nach dem Aufruf.* Es gibt also einen logischen Zusammenhang zwischen Pre- und Postconditions, im mathematischen Sinn der [Implikation](https://de.wikipedia.org/wiki/Implikation). So über die Methoden in Deinem Programm nachzudenken, hilft Dir, sie richtig zu implementieren und zu verwenden.

Klasseninvarianten sind nichts anderes als Pre- *und* Postconditions, die für *jede* Methode einer Klasse gelten (und zusätzlich als Postcondition für den Konstruktor). Preconditions und Klasseninvarianten hängen also eng zusammen: Wenn Du Dir überlegst, welche Klasseninvarianten für eine Klasse gelten sollen, dann musst Du gleichzeitig überlegen, welche Preconditions für die Methoden der Klasse gelten sollen.

In der `EnergyMeter`-Klasse oben ist die Klasseninvariante `level` ≥ 0 zum Beispiel abhängig von der Precondition `energy` ≥ 0 der Methode `fill`: Nur wenn `energy` nicht negativ ist, kann `level` durch `fill` nicht reduziert und potenziell negativ werden.

**🤓 Genau genommen …**

Wie Invarianten können Pre- und Postconditions nicht nur für Methoden, sondern für beliebige Programmsegmente bestimmt werden. Zum Beispiel werden sogenannte [*Hoare-Tripel*](https://de.wikipedia.org/wiki/Hoare-Kalk%C3%BCl#Hoare-Tripel) verwendet, um die Korrektheit von Programmen mathematisch zu beweisen (also nicht nur für bestimmte Eingaben zu testen). So weit gehen wir in diesem Modul nicht, aber die grundlegende Denkweise mit Invarianten, Pre- und Postconditions solltest Du verstehen und auf Klassen anwenden können.

### 6\. Dokumentation & Datenkapselung

[Programme sind ein Kommunikationsmittel](../w01-programmieren/lernprogramm.html#programming-as-communication), also solltest Du (zumindest) Klasseninvarianten und Preconditions nicht nur im Kopf haben, sondern im Programm ausdrücken. Verschiedene Programmiersprachen bieten dafür unterschiedlich viel Unterstützung. Die Programmiersprachen *D* und *Eiffel* haben zum Beispiel eine spezielle Syntax für solche Bedingungen, mit der man Checks definieren kann, die automatisch vor, bzw. nach jedem Aufruf einer Methode ausgeführt werden.

Java hat keine direkte Unterstützung für Klasseninvarianten oder Preconditions, aber ermöglicht das Durchsetzen durch den Klassen-Code mittels einer Kombination von verschiedenen Techniken, unter anderem durch Exceptions, wie [oben](#energy-meter) gezeigt. Wie das geht, lernst Du weiter unten in diesem Abschnitt.

In wieder anderen Sprachen wie *Python* sind Objekte so flexibel, dass es praktisch unmöglich ist, Invarianten im Klassen-Code durchzusetzen. In solchen Sprachen verlässt man sich typischerweise auf Dokumentation und Konventionen, z. B. indem man Attribute mit einem Unterstrich schreibt, wenn sie nicht direkt vom Client-Code verwendet werden dürfen (z. B. `_level` statt `level`).

#### 6.1. Objektverhalten dokumentieren

Auch in Java ist es üblich, das Objektverhalten zu dokumentieren, mittels spezieller Kommentare oberhalb von Klassen und Methoden. Die Methode `fill` von vorher könnte zum Beispiel so dokumentiert werden:

``` rouge highlight nowrap
/**
 * Increases the level of this energy meter by the given amount of
 * energy, up to the capacity of this meter. If the meter is already
 * full, this method has no effect.
 *
 * @param energy the amount of energy to add; must be non-negative
 * @throws IllegalArgumentException if energy is negative
 */
public void fill(double energy) {
    // ...
}
```

Kommentare, die mit `/**` beginnen, werden *Javadoc-Kommentare* genannt und werden von gewissen Werkzeugen und IDEs speziell behandelt. Wenn Du z. B. in IntelliJ mit der Maus über einen Methodenaufruf fährst, wird der Javadoc-Kommentar der Methode angezeigt, wenn die Dokumentation oder der Quellcode der Methode verfügbar ist:



Klasseninvarianten können ebenfalls in Javadoc-Kommentaren dokumentiert werden, zum Beispiel so:

``` rouge highlight nowrap
/**
 * An energy meter with a certain capacity and current level. The
 * capacity is non-negative and constant. The level is always
 * between 0 and the capacity, inclusive.
 */
public class EnergyMeter {
    // ...
}
```

Diese Dokumentation wird in IDEs angezeigt, wenn Du mit der Maus irgendwo im Code über den Klassennamen fährst.

Es ist auch möglich, die gesamte Dokumentation für eine Klasse automatisiert als HTML-Seite zu exportieren. Die Dokumentation der oben abgebildeten `Gui`-Klasse (genaugenommen des `Gui`-*Interfaces*) ist zum Beispiel hier verfügbar: [Interface Gui](https://gui.pages.fhnw.ch/gui/apidocs/ch/trick17/gui/Gui.html).

Wenn Deine IDE solche Dokumentation nicht anzeigt, kann es sein, dass Du sie zu einer importierten Library erst noch dazu laden musst. In IntelliJ kannst Du dafür einen Button im *Maven Tool Window* benutzen:



#### 6.2. Datenkapselung

Dokumentation ist ein guter erster Schritt, um Klasseninvarianten festzuhalten. Die meisten Programmiersprachen bieten aber zusätzliche Mittel, welche Vorteile gegenüber reiner Dokumentation bieten.

Das Hauptproblem von Dokumentation in Form von Kommentaren ist, dass sie missverstanden oder schlicht nicht beachtet werden kann. Wenn dann eine Klasseninvariante verletzt wird, könnte der Fehler irgendwo im Klassen- oder im Client-Code liegen. Deshalb ist es besser, wenn der Code einer Klasse die Invarianten gegenüber dem Client-Code auch *durchsetzt*.

Beachte als Beispiel folgenden Client-Code für die `EnergyMeter`-Klasse von vorher:

``` rouge highlight nowrap
EnergyMeter meter = new EnergyMeter(100);
meter.level = 120;
```

Die Invariante `level` ≤ `capacity` wurde damit ganz einfach verletzt\! Genauso könnte der Client-Code auch die anderen Invarianten verletzen, indem er das Attribut `capacity` verändert.

Damit Du maximal von Klasseninvarianten profitieren kannst, sollten sie nicht vom Client-Code verletzt werden können. Das verringert die Fehleranfälligkeit des Programms und vereinfacht etwaiges Debugging. Wenn zum Beispiel tatsächlich einmal eine Invariante verletzt wird, kannst Du die Fehlersuche auf die jeweilige Klasse beschränken.

In Java und in vielen anderen Programmiersprachen erreichst Du das, indem Du den direkten Zugriff auf die Attribute einer Klasse von ausserhalb der Klasse verbietest. Dazu deklarierst Du die Attribute mit einem *Sichtbarkeits-Modifier* als `private`:

``` rouge highlight nowrap
public class EnergyMeter {
    private double capacity;
    private double level;
    // ...
}
```

Damit ist jeglicher Zugriff auf die Attribute `capacity` und `level` von ausserhalb der Klasse `EnergyMeter` unterbunden. Der Client-Code von oben kompiliert so nicht mehr und die Invarianten können nun nicht mehr verletzt werden.

**🤓 Genau genommen …**

Tatsächlich gibt es Wege, den Schutz von `private` unter Umständen zu umgehen, z. B. mittels [*Reflection*](https://dev.java/learn/reflection/). Trotzdem ist `private` in Java ein hervorragendes Mittel zum Durchsetzen von Invarianten, denn erstens verhindert es Zugriffe aufgrund von Versehen oder Schlampigkeit und zweitens ist der Zugriff auf `private`-Attribute in neueren Versionen von Java auch über Reflection nicht mehr uneingeschränkt möglich.

Diese Idee, den internen Zustand eines Objekts auf den Klassen-Code einzuschränken, nennt man *Datenkapselung* (engl. *encapsulation*). Es handelt sich um ein zentrales Konzept der objektorientierten Programmierung und bringt neben dem Durchsetzen von Klasseninvarianten weitere Vorteile, die Du im Laufe des Semesters lernen wirst.

[Letzte Woche](../w03-objekte-klassen/lernprogramm.html#real-world-and-software-objects) haben wir ein altes Radio als Beispiel für ein Objekt mit Eigenschaften und Verhalten verwendet. Das Beispiel funktioniert auch für Datenkapselung:



Als «Client» des Radios hast Du nur Zugriff auf die Knöpfe, Schalter und Anzeigen aussen am Radio. Der interne Aufbau ist hingegen verborgen und kann nicht ohne Weiteres von aussen beeinflusst werden. Der Hersteller des Radios muss sich deshalb nicht darum sorgen, dass Du plötzlich irgendwo Strom anlegst oder einen Drehknopf weiterdrehst als vorgesehen.

#### 6.3. Sichtbarkeit & Packages

Zwischen `public` und `private` gibt es in Java noch zwei weitere Sichtbarkeitsstufen:

| Modifier        | Beschreibung                                                                                                                                    |
| --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `public`        | Das Element ist *von überall her* zugreifbar.                                                                                                   |
| `protected`     | Das Element ist von Klassen *im gleichen Package und in Subklassen* zugreifbar. Diese Sichtbarkeit werden wir bis auf Weiteres nicht verwenden. |
| (kein Modifier) | Das Element ist von Klassen im gleichen *Package* zugreifbar.                                                                                   |
| `private`       | Das Element ist *innerhalb der gleichen Klasse* zugreifbar.                                                                                     |

Sämtliche Sichtbarkeiten können für Attribute, Methoden und Konstruktoren verwendet werden. Methoden und Konstruktoren wurden bisher immer mit `public` deklariert, aber auch diese können beispielsweise `private` gemacht werden, wenn sie nicht Teil der öffentlichen Schnittstelle der Klasse sein sollen, sondern nur intern verwendet werden.

Die beiden mittleren Sichtbarkeitsstufen beziehen sich auf *Packages*. Du bist in den Übungen bereits mit Packages in Berührung gekommen und hast vielleicht angenommen, dass sie dazu dienen, zusammengehörige Klassen zu gruppieren. Das ist auch richtig, aber Packages haben eben auch eine Bedeutung für die Sichtbarkeit.

So ist es möglich, den Klassen im gleichen Package gezielt Zugriff auf bestimmte Elemente zu gewähren, ohne diese für alle Klassen im Programm zugänglich zu machen. Ohne gute Gründe ist das allerdings nicht empfehlenswert, da es die Verantwortung, Invarianten einzuhalten, auf mehrere Klassen verteilt.

Die `protected`-Sichtbarkeit, und was *Subklassen* sind, brauchst Du vorerst nicht zu verstehen.

#### 6.4. Zugriffsmethoden

Oft ist die vollständige Unterbindung des Zugriffs von ausserhalb der Klasse (oder des Packages) zu restriktiv. In der letzten Version von `EnergyMeter` kann der Client-Code den Füllstand oder die Kapazität nicht mal mehr *auslesen*\!

Um weiterhin lesenden Zugriff zu erlauben, definierst Du ganz einfach Methoden, die den jeweiligen Wert eines Attributs zurückgeben:

``` rouge highlight nowrap
public class EnergyMeter {
    private double capacity;
    private double level;
    // ...

    public double getCapacity() {
        return capacity;
    }

    public double getLevel() {
        return level;
    }
}
```

Der Client-Code zum Auslesen der Kapazität und des Füllstands könnte dann so aussehen:

``` rouge highlight nowrap
EnergyMeter meter = new EnergyMeter(100);
double cap = meter.getCapacity();
double lvl = meter.getLevel();
```

Solche Methoden, die den Wert eines Attributs zurückgeben, nennt man in Java *Getter-Methoden*, weil man sie traditionell mit `get` schreibt. Sie sind in Java sehr gebräuchlich und werden zum Teil automatisch von Entwicklungsumgebungen oder sogar vom Compiler generiert (im Fall von [*Records*](https://dev.java/learn/records/), wobei sie in diesem Fall aber nicht `getXxx()` sondern einfach `xxx()` heissen).

Es gibt auch das Gegenstück zu Getter-Methoden, sogenannte *Setter-Methoden*, die den Wert eines Attributs setzen. Das klingt auf den ersten Blick so, als wäre damit der Schutz durch `private` vollständig aufgehoben, aber das ist nicht der Fall: In einer Setter-Methode kannst Du beliebige Checks einbauen, um Klasseninvarianten aufrechtzuerhalten. Zum Beispiel könnte eine Setter-Methode für `level` in `EnergyMeter` so aussehen:

``` rouge highlight nowrap
public void setLevel(double level) {
    if (level < 0 || level > capacity) {
        throw new IllegalArgumentException("Level out of range");
    }
    this.level = level;
}
```

Andere Programmiersprachen lösen Datenkapselung zum Teil leicht anders, aber das grundlegende Prinzip ist immer dasselbe: Der direkte Zugriff auf den Zustand eines Objekts wird auf einen kleinen Bereich im Programm, typischerweise den Klassen-Code, beschränkt.

#### Übung: Gekapselte Klasse

Stelle aus folgenden Zeilen eine Klasse `Gutschein` zusammen, mit einem Attribut für den Gutscheinbetrag, welcher zu Beginn 100 CHF ist. Die Klasse soll korrekt gekapselt sein und folgende Klasseninvarianten durchsetzen:

1.  Der Betrag ist nie negativ.

2.  Der Betrag wird nie erhöht.

Verwende folgende Reihenfolge: Attribut, Getter, Setter.

#### 6.5. Datenkapselung und Aliasing

Richtig angewendet, kannst Du mittels Datenkapselung praktisch alle möglichen Invarianten im Klassen-Code durchsetzen. Allerdings musst Du wieder auf Aliasing aufpassen. Betrachte folgende Variante der `Line`-Klasse:

``` rouge highlight nowrap
public class Line {
    private Point start;
    private Point end;

    public Line(Point start, Point end) {
        if (start.x == end.x && start.y == end.y) {
            throw new IllegalArgumentException();
        }
        this.start = new Point(start.x, start.y);
        this.end = new Point(end.x, end.y);
    }

    public Point getStart() {
        return start;
    }

    public Point getEnd() {
        return end;
    }
}
```

Auf den ersten Blick scheint die Invariante zu gelten, dass eine `Line` nicht Länge 0 haben kann: Der Konstruktor prüft die Bedingung bei der Initialisierung, `start` und `end` sind `private` und es gibt keine Setter-Methoden um `start` oder `end` später zu ändern. Durch defensive copying im Konstruktor ist auch garantiert, dass in den Attributen keine bereits existierenden `Point`-Objekte gespeichert werden. Trotzdem kann der Client-Code den Zustand dieser aus drei Objekten bestehenden `Line` verändern. Siehst Du, wie?

**Auflösung**

Der Client-Code kann die Getter-Methoden verwenden, um Referenzen auf die `Point`-Objekte zu erhalten, und dann deren Attribute verändern (falls keine weiteren Restriktionen in `Point` bestehen):

``` rouge highlight nowrap
Line line = new Line(new Point(0, 0), new Point(0, 1));
Point start = line.getStart(); // Aliasing!
start.setY(1);                 // Invariante verletzt!
```

Das Objektdiagramm zu dieser Situation zeigt das Problem deutlich:



Damit wird der Startpunkt der Linie verändert, obwohl es keine Setter-Methoden in `Line` gibt und die Klasse somit den Anschein erweckt, unveränderlich zu sein.

Datenkapselung mittels `private` erstreckt sich also nur auf die jeweiligen Attribute, aber nicht auf die Objekte, auf die diese Attribute verweisen.

Um die Invariante in `Line` durchzusetzen (ohne `Point` zu verändern), müssten auch die Getter-Methoden defensive copying verwenden:

``` rouge highlight nowrap
public Point getStart() {
    return new Point(start.x, start.y);
}

public Point getEnd() {
    return new Point(end.x, end.y);
}
```

Nur so ist die `Line`-Klasse vollständig gekapselt, da keine Referenzen zu den `Point`-Objekten mehr die Klasse verlassen. Du siehst aber auch, dass diese Lösung je nach Client-Code ineffizient sein kann, da nun nicht mehr nur beim Initialisieren, sondern bei *jedem Zugriff* auf die Punkte Objekt-Kopien erstellt werden. Das kann einen substanziellen Einfluss auf die Laufzeit und den Speicherverbrauch des Programms haben.

**🤓 Genau genommen …**

Moderne Implementationen der Java-Laufzeitumgebung (JVM) können zum Teil [erkennen](https://docs.oracle.com/en/java/javase/25/vm/java-hotspot-virtual-machine-performance-enhancements.html#GUID-6BD8FCB5-995B-4AE9-BFAA-B2C7DE2BA5CD), wenn das Kopieren eines Objekts unnötig ist (unter anderem, wenn der Client-Code es nicht modifiziert) und optimieren dann die Kopieroperation weg. Die Bedingungen dafür sind aber komplex und Du solltest im Allgemeinen besser nicht davon ausgehen, dass Kopieroperationen wegoptimiert werden.

### 7\. Unveränderliche Objekte

Mit den möglichen Nachteilen von defensive copying im Hinterkopf, lernst Du zum Schluss noch einen zweiten Ansatz zum Vermeiden von Aliasing-Problemen und damit auch zum Durchsetzen von bestimmten Klasseninvarianten: *Unveränderlichkeit* (engl. *immutability*).

#### 7.1. Unveränderliche Objekte & Aliasing

Gehen wir nochmals zurück zur [ersten Version](#composition-naive) von `Line`, ohne defensive copying. Wir haben die dadurch vorhandenen Aliasing-Probleme bisher ausschliesslich aus der Perspektive der *Referenzen* betrachtet. Im [ersten Fall](#overlapping-state) war das Problem, dass zwei Objekte Referenzen auf das gleiche interne Objekt enthalten, im [zweiten Fall](#encapsulation-aliasing-problem), dass der *Client-Code* eine Referenz auf ein internes Objekt hat:



In beiden Fällen sind diese «gefährlichen» Referenzen aber nur ein Problem, weil sie es erlauben, die Objekte zu verändern, auf die sie verweisen. Als zweite Perspektive betrachten wir deshalb die *veränderbaren Elemente* der Objektzustände.

Ohne weitere Einschränkungen ist der gesamte Zustand von *allen* Objekten veränderbar:



Der zweite Lösungsansatz besteht nun darin, bestimmte Objekte *unveränderlich* zu machen. Betrachte dazu folgende Version der `Point`-Klasse:

``` rouge highlight nowrap
public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
```

In dieser Version gibt es keine Setter-Methoden und die Attribute sind `private`. Es gilt also die Invariante, dass die Koordinaten eines `Point`-Objekts nach der Initialisierung nie mehr verändert werden können. Mit dieser Version von `Point` sieht das Bild von vorher so aus (unveränderliche Objekte sind mit dem  -Symbol für «eingefroren» gekennzeichnet):



Der Zustand der `Line`-Objekte besteht weiterhin aus allen Objekten innerhalb der gestrichelten Linien, aber nur Attribute, welche sich direkt in den `Line`-Objekten selbst befinden, sind veränderbar. Es ist also nicht mehr möglich, ein `Line`-Objekt indirekt über die Modifikation eines `Point`-Objekts zu ändern. Stattdessen könnte der Client-Code neu so aussehen:

``` rouge highlight nowrap
Point origin = new Point(0, 0);
Line line1 = new Line(origin, new Point(1, 2));
Line line2 = new Line(origin, new Point(3, 4));

// move line1 by 10 units to the right
line1.start = new Point(line1.start.getX() + 10, line1.start.getY());
line1.end = new Point(line1.end.getX() + 10, line1.end.getY());
```

Es müssen also *neue* Objekte erstellt und in `line1` gespeichert werden, anders können `Line`s nicht mehr geändert werden. Nach diesem Programmsegment sieht das Objektdiagramm so aus:



Die vorherigen `Point`-Objekte von `line1` sind weiterhin da, aber `line1` enthält jetzt Referenzen auf zwei *neue* `Point`-Objekte. Dadurch wird `line2` nicht von der Änderung beeinflusst. Tatsächlich spielt es nun gar keine Rolle mehr, ob sich die Zustände von `line1` und `line2` überschneiden, *solange die Überschneidung nur unveränderliche Objekte betrifft*.

Genauso können unveränderliche Objekte das Problem von unvollständiger Kapselung durch direkte Referenzen auf interne Objekte lösen. Selbst wenn der Client-Code eine Referenz auf ein internes Objekt hat, kann er dessen Zustand nicht verändern. Klasseninvarianten können so auch ohne defensive copying durchgesetzt werden.

#### 7.2. Denken in unveränderlichen Objekten

Unveränderliche Objekte machen es Dir leichter, über den Programmzustand nachzudenken. Im `Line`-`Point`-Beispiel musst Du dank der Unveränderlichkeit von `Point` nur noch über den Zustand der `Line`-Objekte selbst nachdenken; die `Point`-Objekte kannst Du hingegen wie einfache *Werte* betrachten, ähnlich den primitiven Datentypen `int`, `double`, etc.:



Tatsächlich gibt es eine Menge von zusammengesetzten Daten, welche sich (die meisten) Menschen eher als Werte statt als veränderliche Objekte vorstellen, zum Beispiel:

  - Strings, z. B. *Programmieren 1*. Das ist auch der Grund, weshalb wir Strings bisher (mit [Ausnahmen](#strings-as-objects)) nicht als separate Objekte dargestellt haben.

  - Datumsangaben, z. B. *1. Januar 1970*

  - Uhrzeiten, z. B. *18:00 Uhr*

  - Pfade in Dateisystemen, z. B. *C:\\Users\\Alice\\Documents*

  - RGB-Farben, z. B. *(255, 0, 0)*

  - Geldbeträge inkl. Währung, z. B. *100 CHF*

  - Und eben geometrische Objekte, und zwar nicht nur Punkte, sondern tatsächlich auch Linien, Rechtecke, Kreise, etc. Je nachdem, wie `Line`-Objekte im `Line`-`Point`-Beispiel verwendet werden, könnte es also sinnvoll sein, auch `Line` unveränderlich zu machen.

In Java gibt es für viele von diesen Daten bereits vordefinierte Klassen, die tatsächlich unveränderlich sind: `String`, `LocalDate`, `LocalTime` und `Path`. Allerdings hat sich die Einsicht, solche Objekte besser unveränderlich zu machen, zum Teil erst im Laufe der Zeit durchgesetzt; Objekte von gewissen älteren Klassen wie `java.util.Date` und `Point` (ja, gibt es tatsächlich schon) sind beispielsweise veränderlich. Das wird mittlerweile als schwerer Designfehler angesehen und hat dazu geführt, dass diese Klassen praktisch nicht mehr verwendet werden (ausser aus Legacy-Gründen).

Später im Studium wirst Du die Möglichkeit haben, [*funktionale Programmierung*](https://www.fhnw.ch/de/studium/module/9114929) zu lernen. In diesen Programmiersprachen gilt Unveränderlichkeit als Standard, nicht mal lokale «Variablen» können verändert werden. So weit gehen wir in diesem Modul nicht, aber Du solltest die Denkweise der Unveränderlichkeit als Werkzeug in Deiner Programmier-Toolbox haben.

#### 7.3. Klassen für unveränderliche Objekte entwerfen

Um die Arbeit mit unveränderlichen Objekten zu verbessern, lernst Du zum Schluss noch zwei bewährte Vorgehensweisen beim Entwerfen von solchen Klassen.

##### Objekte ableiten

Betrachte nochmals den Client-Code zum Verschieben einer `Line` von vorher:

``` rouge highlight nowrap
Point origin = new Point(0, 0);
Line line1 = new Line(origin, new Point(1, 2));
Line line2 = new Line(origin, new Point(3, 4));

// move line1 by 10 units to the right
line1.start = new Point(line1.start.getX() + 10, line1.start.getY());
line1.end = new Point(line1.end.getX() + 10, line1.end.getY());
```

Das Erstellen von neuen `Point`-Objekten auf diese Art ist nicht nur umständlich, das Programm kommuniziert auch die Intention (Verschieben der beiden Linienpunkte) nicht mehr klar. Mit der originalen, veränderlichen Version von `Point` war das besser: `line1.start.x += 10;`.

Um das «Ableiten» neuer Objekte von bestehenden zu erleichtern und den Client-Code klarer zu machen, kannst Du in der `Point`-Klasse Hilfsmethoden definieren, z. B. eine Methode `move`:

``` rouge highlight nowrap
public class Point {
    private double x;
    private double y;

    // ...

    public Point move(double dx, double dy) {
        return new Point(x + dx, y + dy);
    }
}
```

Damit lässt sich der Client-Code zum Verschieben von `line1` so schreiben:

``` rouge highlight nowrap
line1.start = line1.start.move(10, 0);
line1.end = line1.end.move(10, 0);
```

Vielleicht findest Du eine Methode `move` auf einem unveränderlichen Objekt unintuitiv, weil sie suggeriert, das Objekt zu verändern. Solche Methoden, welche eine «Veränderung» durch das Erstellen und Zurückgeben eines neuen Objekts ausdrücken, sind aber enorm gebräuchlich. Denke nur an die `String`-Klasse in Java, welche zahlreiche solche Methoden hat, z. B. `toUpperCase`, `trim` oder `replace`.

##### Unveränderlichkeit ausdrücken

Durch Datenkapselung kannst Du den Zugriff auf Attribute auf den Klassen-Code beschränken. Das macht es relativ einfach, Unveränderlichkeit durchzusetzen; Du musst einfach darauf achten, die Attribute in den Methoden der Klasse nicht zu verändern.

Um die Absicht der Unveränderlichkeit allerdings klarer zu kommunizieren und versehentliche Veränderungen zu verhindern, bieten viele Programmiersprachen zusätzliche Sprachmittel an. In Java kannst Du Attribute mit dem Modifier `final` deklarieren:

``` rouge highlight nowrap
public class Point {
    private final double x;
    private final double y;
    // ...
}
```

Der Java-Compiler prüft für `final`-Attribute zwei Dinge:

1.  Ausserhalb von Konstruktoren dürfen keine Zuweisungen zu dem Attribut gemacht werden. (Initialisierungen bei der Deklaration sind erlaubt.)

2.  Das Attribut muss initialisiert werden, entweder direkt bei der Deklaration oder *genau einmal* im Konstruktor (sofern keine Exception geworfen wird). Der Compiler führt eine relativ komplexe Analyse der Konstruktoren durch und kann zum Beispiel folgende Fälle unterscheiden:
    
    ``` rouge highlight nowrap
    public Duration(double seconds) {
        if (seconds >= 0) {
            this.seconds = seconds;
        } else {
            this.seconds = -seconds;
        }
        // OK: this.seconds in jedem Fall initialisiert
    }
    
    public Duration(double seconds) {
        if (seconds >= 0) {
            this.seconds = seconds;
        }
        // Fehler: this.seconds evtl. nicht initialisiert
    }
    ```

Beachte, dass `final` sich nur auf das Attribut selbst bezieht; wenn das Attribut eine Referenz auf ein Objekt enthält, kann der Zustand *jenes Objekts* weiterhin verändert werden, sofern es nicht selbst unveränderlich ist.

---

# W04-Objekte-verbinden-kapseln – Basisaufgaben

## [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w04-objekte-verbinden-kapseln/basisaufgaben.html)

[**](basisaufgaben.pdf)

### 1\. Verknüpfte Objekte

Übe nochmals Deine Vorstellungskraft und den Umgang mit verknüpften Objekten, indem Du ein weiteres Programm in Bezug auf eine gegebene Objektstruktur von Hand auswertest. Gegeben seien folgende beiden Klassen:

``` rouge highlight nowrap
public class Module {
    private String name;
    private int credits;
    private Person lecturer;

    // Konstruktor, Getter und Setter
}

public class Person {
    private String name;
    private int age;

    // Konstruktor, Getter und Setter
}
```

Ausserdem gibt es folgenden Client-Code:

``` rouge highlight nowrap
Person mona = new Person("Mona", 38);
Person lisa = new Person("Lisa", 47);
Module prog1 = new Module("prog1", 6, mona);
Module prog2 = new Module("prog2", 6, mona);
Module mgli = new Module("mgli", 3, lisa);
```

1.  Zeichne das Objektdiagramm auf, das dem Programmzustand am Ende vom Client-Code entspricht. Achte darauf, dass alle relevanten Elemente enthalten sind (Variablen, Werte, Objekte und Referenzen). Strings kannst Du als einfache Werte darstellen.

2.  Welche Ausgabe erzeugt folgendes Codestück, wenn man es an den obigen Client-Code anhängt?
    
    ``` rouge highlight nowrap
    prog1.getLecturer().setAge(39);
    
    IO.println(prog1.getLecturer().getAge());
    IO.println(prog2.getLecturer().getAge());
    IO.println(mgli.getLecturer().getAge());
    ```

**Lösungen**

1.  

2.  ``` nowrap
    39
    39
    47
    ```

### 2\. Rekursive Objektstrukturen

Besonders komplex werden Objektstrukturen, wenn Objekte auf andere Objekte derselben Klasse verweisen können:

``` rouge highlight nowrap
public class Person {
    private String name;
    private Person bestFriend;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public Person getBestFriend() {
        return bestFriend;
    }
    public void setBestFriend(Person bestFriend) {
        this.bestFriend = bestFriend;
    }
}
```

Bestimme wieder von Hand die Ausgabe der folgenden Stücke von Client-Code (unabhängig voneinander). Versuche es mal im Kopf, aber zögere nicht, ein Objektdiagramm zu zeichnen, wenn es zu komplex wird.

1.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    IO.println(joe.getName());
    ```

2.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    IO.println(joe.getBestFriend());
    ```

3.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    Person ann = new Person("Ann");
    joe.setBestFriend(ann);
    ann.setBestFriend(moe);
    IO.println(joe.getBestFriend().getName());
    ```

4.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    Person ann = new Person("Ann");
    joe.setBestFriend(ann);
    ann.setBestFriend(moe);
    IO.println(joe.getBestFriend().getBestFriend().getName());
    ```

5.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    Person ann = new Person("Ann");
    joe.setBestFriend(ann);
    ann.setBestFriend(moe);
    joe.setBestFriend(null);
    IO.println(joe.getBestFriend().getBestFriend().getName());
    ```

6.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    Person ann = new Person("Ann");
    joe.setBestFriend(ann);
    ann.setBestFriend(moe);
    IO.println(joe.getBestFriend().getBestFriend()
            .getBestFriend().getName());
    ```

7.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    Person ann = new Person("Ann");
    joe.setBestFriend(moe);
    moe.setBestFriend(joe);
    IO.println(ann.getBestFriend().getName());
    ```

8.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    Person ann = new Person("Ann");
    joe.setBestFriend(moe);
    moe.setBestFriend(ann);
    ann.setBestFriend(joe);
    IO.println(joe.getBestFriend().getBestFriend()
            .getBestFriend().getName());
    ```

9.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    joe.setBestFriend(moe);
    moe.setBestFriend(joe);
    IO.println(joe.getBestFriend().getBestFriend()
            .getBestFriend().getName());
    ```

10. ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    joe.setBestFriend(moe);
    moe.setBestFriend(moe);
    IO.println(joe.getBestFriend().getBestFriend().getName());
    ```

**Lösungen**

1.  `Joe`

2.  `null`

3.  `Ann`

4.  `Moe`

5.  Fehler (`NullPointerException`)

6.  Fehler (`NullPointerException`)

7.  Fehler (`NullPointerException`)

8.  `Joe`

9.  `Moe`

10. `Moe`

### 3\. Datenkapselung und Getter-Methoden: Syntax

Gegeben sei folgender Client-Code einer Klasse `Film`. Zusätzlich gibt es eine Klasse `Person`, deren Definition hier nicht relevant ist.

``` rouge highlight nowrap
Person sam = ...
Film snakes = new Film("Snakes on a Plane", 2006, sam);
IO.println(snakes.getTitle());
IO.println(snakes.getYear());
IO.println(snakes.getMainActor());
```

Vervollständige die Klasse `Film`, indem Du die Platzhalter `____` so einfüllst, dass der oben stehende Client-Code funktioniert. Die Klasse soll korrekt gekapselt sein und keinen Schreibzugriff auf die Attribute zulassen.

``` rouge highlight nowrap
public class Film {
    __________________ title;
    __________________ year;
    __________________ mainActor;

    ___________________________________________________________ {
        ____________________ = title;
        ____________________ = year;
        ____________________ = mainActor;
    }

    ______________________ {
        return title;
    }

    ______________________ {
        return year;
    }

    __________________________________ {
        return mainActor;
    }
}
```

**Lösung**

``` rouge highlight nowrap
public class Film {
    private String title;
    private int year;
    private Person mainActor;

    public Film(String title, int year, Person mainActor) {
        this.title = title;
        this.year = year;
        this.mainActor = mainActor;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public Person getMainActor() {
        return mainActor;
    }
}
```

### 4\. Datenkapselung & Client-Code

Gegeben sei eine Klasse `Book`, welche drei Eigenschaften eines Buchs speichert: Titel (ein `String`), Autor (ein `String`) und Anzahl Seiten (ein `int`). Die Klasse enthält einen Konstruktor, welche diese drei Eigenschaften (in dieser Reihenfolge) als Argumente nimmt und das Objekt damit initialisiert. Sie enthält für jede Eigenschaft eine Getter-Methode: `getTitle`, `getAuthor` und `getPages` und analog je eine Setter-Methode. Die Klasse ist korrekt gekapselt und implementiert eine `format`-Methode, welche alle Eigenschaften komma-getrennt in einem String zurückgibt.

Vervollständige den Client-Code unten, sodass er folgende Ausgabe produziert:

``` nowrap
The Hobbit wurde von J. R. R. Tolkien geschrieben.
Es enthält 275 Seiten.

Building Java Programs, S. Reges & M. Stepp, 1204
```

Überlege wieder, was bei den Platzhaltern `____` stehen muss. Verwende die vorhandenen Daten im Programm wo möglich.

``` rouge highlight nowrap
____ hobbit = __________("The Hobbit", null, 0);
__________________ "J. R. R. Tolkien" ____
__________________ 275 ____
IO.println(________________ + " wurde von " + ________________ + " geschrieben.");
IO.println(_______________________________________________);
IO.println();
_____________________________________________________________________________;
IO.println(javaBook.format());
```

**Lösung**

``` rouge highlight nowrap
Book hobbit = new Book("The Hobbit", null, 0);
hobbit.setAuthor("J. R. R. Tolkien");
hobbit.setPages(275);
IO.println(hobbit.getTitle() + " wurde von " + hobbit.getAuthor() + " geschrieben.");
IO.println("Es enthält " + hobbit.getPages() + " Seiten.");
IO.println();
Book javaBook = new Book("Building Java Programs", "S. Reges & M. Stepp", 1204);
IO.println(javaBook.format());
```

---

# W04-Objekte-verbinden-kapseln – Vertiefungsaufgaben

## [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w04-objekte-verbinden-kapseln/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

### 1\. Smart Home

In dieser Übung arbeitest Du mit verknüpften Objekten in einer etwas grösseren GUI-Applikation, die ein SmartHome-System simuliert. Zudem übst Du nochmals die Denkweisen für algorithmische Probleme aus [Woche 2](../w02-dekomposition_und_invarianten/lernprogramm.html).



Im Package `….smarthome` in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation. Der Einstieg befindet sich in der Klasse `SmartHomeApp`. Diese Klasse kannst Du kurz anschauen, aber Du musst sie (im Gegensatz zu den anderen Klassen) nicht vollständig verstehen.

Die Klasse `Home` enthält eine Reihe von Methoden, welche Du implementieren wirst; diese werden aufgerufen, wenn die Buttons unten im GUI gedrückt werden. Zum Beispiel soll die Methode `turnAllOff` alle Lampen in allen Räumen im Haus ausschalten. Deine Lösungen sollen immer allgemein sein, das heisst mit beliebigen Zimmern und Lampen funktionieren. Du kannst sie mit dem GUI ausprobieren, aber es gibt zusätzlich Unit-Tests vorhanden, welche mit anderen Home-Konfigurationen arbeiten.

1.  Studiere die Klassen `Home`, `Room` und `Lamp` und zeichne ein passendes Objektdiagramm mit einem Beispiel-Home auf, z. B. Deinem eigenen Zuhause. (Gehe davon aus, dass alle Deine Lampen «smart» sind und erfinde gegebenenfalls ein paar Informationen.)

2.  Implementiere die Methode `turnAllOff` in der Klasse `Home`, welche alle Lampen in allen Räumen im Haus ausschaltet. Starte die `SmartHomeApp`, um das Resultat zu sehen, und führe die Unit-Tests in `HomeTest` aus, um Deine Lösung zu überprüfen. Die ersten beiden Tests sollten jetzt durchlaufen.

3.  Implementiere die restlichen Methoden in `Home`. Versuche jeweils, eine möglichst saubere [Blockstruktur](../w02-dekomposition_und_invarianten/lernprogramm.html#block-structures) für Deine Lösung zu finden und versuche, sämtliche Methoden ohne `break`, `continue` und *early return* zu schreiben. Hingegen könnte es nützlich sein, Hilfsmethoden zu definieren. Wenn Du es sinnvoll findest, kannst Du solche Methoden auch in den Klassen `Room` und `Lamp` programmieren. Für die letzte Methode, `nightMode`, sind sogar schon zwei Hilfsmethoden vorgegeben, die Du vorher implementieren und testen solltest.

### 2\. Gekapselte Adresse-Klasse

In dieser Übung schreibst Du eine sauber gekapselte Klasse `Address`, welche zum Beispiel in einem Webshop zum Speichern von Kundendaten eingesetzt werden könnte. Wie letzte Woche bei der `EnergyMeter`-Klasse gibt es (ausser den Unit-Tests) keinen Client-Code für diese Klasse. Für die Klasse sollen einige Invarianten gelten, z. B. dürfen keine negativen Hausnummern vorkommen.

Eine formatierte Adresse sieht zum Beispiel so aus:

``` nowrap
Bahnhofstrasse 6
5210 Windisch
```

Die einzelnen Informationen sind wie folgt definiert:

  - `street`  
    Typ `String`, ist nicht `null` und nicht leer (`isEmpty`).

  - `number`  
    Typ `int`, ist positiv.

  - `zipCode`  
    Typ `int`, ist positiv und vierstellig.

  - `city`  
    Typ `String`, ist nicht `null` und nicht leer.

<!-- end list -->

1.  Füge die benötigten Attribute zu `Address` im Package `….address` hinzu und zusätzlich einen Konstruktor mit Parametern für alle vier Informationen. Schreibe zusätzliche eine `format`-Methode, welche eine Adresse wie oben dargestellt formatiert (inklusive Zeilenumbruch). Wie letzte Woche beim `EnergyMeter` sind Unit-Tests vorhanden, die Du zuerst einkommentieren musst. Die ersten beiden Tests sollten jetzt kompilieren und durchlaufen.

2.  Ergänze Getter- und Setter-Methoden und stelle sicher, dass die oben genannten Invarianten eingehalten werden. Wenn der Konstruktor oder die Setter-Methoden mit ungültigen Argumenten aufgerufen werden, sollten sie eine `IllegalArgumentException` werfen. Teste mit den restlichen Unit-Tests.

### 3\. Invarianten & Preconditions für Zeitspannen

Im Package `….timespan` findest Du einen ersten Entwurf einer Klasse `TimeSpan` für Objekte, welche eine Zeitspanne in Stunden plus Minuten speichern.

1.  Ergänze die Klasse so, dass folgende Invarianten klar ausgedrückt und gegenüber Client-Code durchgesetzt werden:
    
      - `totalMinutes` ≥ 0, d. h. Zeitspannen sind nie negativ. Definiere entsprechend sinnvolle Preconditions für den Konstruktor und drücke sie mittels `IllegalArgumentException`s aus.
    
      - `totalMinutes` ≥ old(`totalMinutes`), d. h. Zeitspannen können nur verlängert werden, nicht verkürzt. Definiere entsprechend sinnvolle Preconditions für die `add`-Methode und verwende wieder `IllegalArgumentException`s.
    
      - 0 ≤ `getMinutes` ≤ 59. Diese Invariante soll ohne weitere Preconditions umgesetzt werden. Wenn z. B. 30 Minuten zu einer Zeitspanne von 1 Stunde und 50 Minuten hinzugefügt werden, soll das Ergebnis 2 Stunden und 20 Minuten sein.
    
    Die Invarianten sind bewusst aus Client-Code-Sicht formuliert, d. h. sie betreffen nur das öffentlich beobachtbare Verhalten, nicht den internen Zustand (deshalb z. B. `getMinutes` und nicht `minutes`). Du darfst also die internen Details der Klasse beliebig ändern, solange die Invarianten «von aussen gesehen» eingehalten werden.
    
    Wenn Du denkst, dass Du fertig bist, verwende die Unit-Tests in `TimeSpanTest`, um Deine Implementation zu überprüfen.
    
    **Mögliche Lösung**
    
    ``` rouge highlight nowrap
    public class TimeSpan {
        private int hours;
        private int minutes;
    
        public TimeSpan(int hours, int minutes) {
            // zero-initialization
            add(hours, minutes); // reuse check and conversions in add()
        }
    
        public void add(int hours, int minutes) {
            if (hours < 0 || minutes < 0) {
                throw new IllegalArgumentException("no negative values permitted");
            }
            this.hours += hours;
            this.minutes += minutes;
            this.hours += this.minutes / 60; // convert surplus minutes to hours
            this.minutes %= 60;              // keep only rest
        }
    
        public int getHours() {
            return hours;
        }
    
        public int getMinutes() {
            return minutes;
        }
    
        public int totalMinutes() {
            return hours * 60 + minutes;
        }
    
        public String toString() {
            return hours + "h " + minutes + "min";
        }
    }
    ```

2.  Deine bisherige Lösung hat (wie die Musterlösung oben) vermutlich unnötig starke Preconditions für den Konstruktor und die `add`-Methode. Oder erlaubt sie folgenden Client-Code, der ja keine der Invarianten verletzt?
    
    ``` rouge highlight nowrap
    TimeSpan t1 = new TimeSpan(-1, 70);
    IO.println(t1.totalMinutes()); // erwartet: 10
    
    TimeSpan t2 = new TimeSpan(0, 30);
    t2.add(1, -20);
    IO.println(t2.totalMinutes()); // erwartet: 70
    ```
    
    Wenn doch, bravo\!🙂 Andernfalls kopiere folgende zusätzlichen Unit-Tests in die Klasse `TimeSpanTest` und überarbeite Deine Lösung so, dass sie auch diese Tests besteht. Versuche eine Lösung zu finden, die möglichst einfach und elegant ist und scheue Dich nicht vor einer radikalen Änderung der internen Repräsentation.
    
    **Zusätzliche Unit-Tests**
    
    ``` rouge highlight nowrap
    @Test
    void constructorTotalNotNegative() {
        // negative Minutenwerte sind erlaubt, solange die
        // Gesamtzeit nicht negativ wird
        TimeSpan span = assertDoesNotThrow(() -> new TimeSpan(1, -60));
        assertEquals(0, span.totalMinutes());
    
        span = assertDoesNotThrow(() -> new TimeSpan(-1, 60));
        assertEquals(0, span.totalMinutes());
    
        span = assertDoesNotThrow(() -> new TimeSpan(2, -100));
        assertEquals(20, span.totalMinutes());
    
        span = assertDoesNotThrow(() -> new TimeSpan(-3, 190));
        assertEquals(10, span.totalMinutes());
    }
    
    @Test
    void addMinutesTotalNotNegative() {
        // negative Minutenwerte sind erlaubt, solange die
        // Zeit insgesamt nicht verringert wird
        TimeSpan span = new TimeSpan(2, 0);
        assertDoesNotThrow(() -> span.add(1, -30));
        assertEquals(2, span.getHours());
        assertEquals(30, span.getMinutes());
    
        assertDoesNotThrow(() -> span.add(2, -119));
        assertEquals(2, span.getHours());
        assertEquals(31, span.getMinutes());
    
        assertDoesNotThrow(() -> span.add(-1, 61));
        assertEquals(2, span.getHours());
        assertEquals(32, span.getMinutes());
    
        assertDoesNotThrow(() -> span.add(-2, 120));
        assertEquals(2, span.getHours());
        assertEquals(32, span.getMinutes());
    }
    ```
    
    **Mögliche Lösung**
    
    ``` rouge highlight nowrap
    public class TimeSpan {
        private int totalMinutes;
    
        public TimeSpan(int hours, int minutes) {
            // zero-initialization
            add(hours, minutes); // reuse check in add()
        }
    
        public void add(int hours, int minutes) {
            if (60 * hours + minutes < 0) {
                throw new IllegalArgumentException("no negative total permitted");
            }
            this.totalMinutes += 60 * hours + minutes;
        }
    
        public int getHours() {
            return totalMinutes / 60;
        }
    
        public int getMinutes() {
            return totalMinutes % 60;
        }
    
        public int totalMinutes() {
            return totalMinutes;
        }
    }
    ```

### 4\. Bosses

In dieser Übung übst Du nochmals die Verwendung von verknüpften Objekte, aber mit komplexeren Strukturen. Dabei brauchst Du wieder die Denkweisen für algorithmische Probleme aus [Woche 2](../w02-dekomposition_und_invarianten/lernprogramm.html), insbesondere Schleifeninvarianten, aber dieses Mal nicht auf Arrays, sondern auf Objekt-Ketten angewendet.

Wie in der [Basisaufgabe mit den Freunden](basisaufgaben.html#objects-recursive) ist wieder eine Klasse vorgegeben, die auf sich selbst verweist:

``` rouge highlight nowrap
public class Employee {
    private final String name;
    private Employee boss;
    // ...
}
```

Eine angestellte Person hat also einen Namen und eine Bossin oder einen Boss, also eine *direkt vorgesetzte Person*. Diese kann natürlich selbst wieder eine Boss-Person haben, usw. bis zum CEO, wo `boss` auf `null` gesetzt ist. In dieser Übung geht es nun darum, diese Hierarchie zu analysieren. Wir gehen davon aus, dass es keine *Zyklen* in der Boss-Hierarchie gibt, d. h. von jeder Person kommt man durch wiederholtes Dereferenzieren von `boss` irgendwann zum `null`-Wert.

1.  Ein Teil vom Client-Code für die `Employee`-Klasse könnte so aussehen:
    
    ``` rouge highlight nowrap
    Employee ceo = new Employee("CEO", null);
    Employee headOfSales = new Employee("Head of Sales", ceo);
    Employee headOfMarketing = new Employee("Head of Marketing", ceo);
    
    Employee webTeamLeader = new Employee("Web Team Leader", headOfMarketing);
    Employee walt = new Employee("Walt", webTeamLeader);
    Employee will = new Employee("Will", webTeamLeader);
    
    Employee sara = new Employee("Sara", headOfSales);
    ```
    
    Zeichne das Objektdiagramm auf, das dem Programmzustand am Ende vom obigen Client-Code entspricht. Dieses dient Dir als Hilfsmittel für die folgenden Teilaufgaben. Du kannst eine vereinfachte Darstellung verwenden, in der einfach die Namen und die Boss-Beziehungen zwischen den Objekten ersichtlich sind.
    
    **Lösung**
    
    

2.  In der Code-Vorlage im Package `….bosses` findest Du eine Vorlage für die Klasse `Employee`. Implementiere die Methode `isSuperiorOf(other)`, welche zurückgeben soll, ob die Person, auf welche die Methode aufgerufen wird (`this`), eine *vorgesetzte Person* von `other` ist – entweder als direkte Bossin / direkter Boss oder als Bossin / Boss von deren Bossin / Boss, usw. Für den obigen Client-Code gelten z. B. folgende Fälle:
    
    ``` rouge highlight nowrap
    headOfSales.isSuperiorOf(sara)     // true
    ceo.isSuperiorOf(sara)             // true
    headOfMarketing.isSuperiorOf(sara) // false
    ```
    
    Wir definieren übrigens, dass jede Person auch als Vorgesetzte von sich selbst gilt:
    
    ``` rouge highlight nowrap
    sara.isSuperiorOf(sara) // true
    ```
    
    Das Problem lässt sich als sequentielle Suche durch die Kette von `Employee`-Objekten lösen, die bei `other` beginnt und durch die `boss`-Referenzen zusammenhängt. Wende die Denkweise der Schleifeninvarianten an, um eine saubere Lösung zu finden, und nutze Deine Zeichnung als Hilfsmittel. Verwende zum Schluss die Unit-Tests in der Klasse `EmployeeTest`, um Deine Lösung zu überprüfen.

3.  Die Methode `findCommonSuperiorWith(other)` geht noch einen Schritt weiter und findet den *ersten gemeinsamen Vorgesetzten* von zwei Personen (`this` und `other`). Im obigen Client-Code gelten z. B. folgende Fälle:
    
    ``` rouge highlight nowrap
    walt.findCommonSuperiorWith(will)        // Web Team Leader
    walt.findCommonSuperiorWith(headOfSales) // CEO
    ```
    
    Da jede Person ihre eigene Vorgesetzte ist, gelten z. B. auch:
    
    ``` rouge highlight nowrap
    sara.findCommonSuperiorWith(headOfSales) // Head of Sales
    sara.findCommonSuperiorWith(sara)        // Sara
    ```
    
    Falls es keinen gemeinsamen Vorgesetzten gibt (z. B. wenn die beiden Personen in verschiedenen Firmen arbeiten), soll `null` zurückgegeben werden.
    
    Auch dieses Problem lässt sich elegant durch eine sequentielle Suche lösen. Überlege Dir dazu, welcher Zusammenhang zwischen dieser und der vorherigen Teilaufgabe besteht.
