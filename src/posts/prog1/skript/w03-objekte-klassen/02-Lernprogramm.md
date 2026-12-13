# [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w03-objekte-klassen/lernprogramm.html)

[**](lernprogramm.pdf)

## 1\. Motivation

So wie wir bisher programmiert haben, waren Code und Daten immer klar getrennt: Wenn Du Dir z. B. ein Programm zum Verwalten Deiner Module und Noten im Studium vorstellst, könnte darin folgende Methode vorkommen:

``` rouge highlight nowrap
void print(String name, int credits,
                  double grade1, double grade2) {
    double average = (grade1 + grade2) / 2;
    double finalGrade = Math.round(average * 10) / 10.0;
    IO.println(name + "(" + credits + "): " + finalGrade);
}
```

Diese Methode könnte so verwendet werden:

``` rouge highlight nowrap
String[] names = {"prog1", "insy", "mgli"};
int[] credits = {6, 6, 3};
double[] grades1 = {4.2, 5.1, 4.5};
double[] grades2 = {5.5, 4.7, 5.0};

for (int i = 0; i < names.length; i++) {
    print(names[i], credits[i], grades1[i], grades2[i]);
}
```

Die Trennung zwischen Code und Daten siehst Du daran, dass beim Aufruf von `print` alle Daten als Argumente übergeben werden müssen; ohne diese Argumente hätte `print` keine Möglichkeit, auf die benötigten Daten zuzugreifen.

Zusätzlich zur Trennung zwischen Code und Daten gibt es auch eine missliche Trennung zwischen Eigenschaften, die eigentlich zusammengehören: Name, Credits und die Noten eines Moduls sind auf vier verschiedene Arrays verteilt und nur indirekt über einen gemeinsamen Index `i` verbunden:

![getrennte daten](../_original/w03-objekte-klassen/resources/getrennte-daten.png)

In den letzten Wochen hast Du gelernt, dass eine [Programmiersprache ein *Kommunikationsmittel* ist](../w01-programmieren/lernprogramm.html#programming-as-communication), d. h. dass die Struktur von Deinem Code möglichst genau mit den Ideen und Lösungswegen in Deinem Kopf übereinstimmen sollte. Heute lernst Du, wie Du diesen Grundsatz auf die *Daten* in Deinen Programmen anwendest, indem Du *Objekte* definierst und verwendest.

Objekte erlauben es Dir, Code und Daten zusammenzubringen und auf intuitive Weise zu verwenden. Zum Beispiel so:

``` rouge highlight nowrap
Module[] modules = {
        new Module("prog1", 6, 4.2, 5.5),
        new Module("insy",  6, 5.1, 4.7),
        new Module("mgli",  3, 4.5, 5.0)};

for (int i = 0; i < modules.length; i++) {
    modules[i].print();
}
```

Zuerst werden drei Objekte von einem neuen Typ `Module` mit den dazugehörigen Eigenschaften erstellt und dann wird jedes Modul angewiesen, «sich selbst zu printen». Jedes Modul-Objekt speichert seine eigenen Daten und den Code für die Methode `print` gleich mit dazu. Wenn die Methode aufgerufen wird, muss man keine Daten mitgeben, denn Objektmethoden können direkt auf die Eigenschaften des Objekts zugreifen:

![module 0](../_original/w03-objekte-klassen/resources/module-0.png)

Das ist weniger fehleranfällig und führt tendenziell zu Code, der näher an der Art und Weise ist, wie wir über das Problem und die Lösung nachdenken.

Wenn man Daten und Code so zu Objekten zusammenfasst, spricht man von *objektorientierter Programmierung* (OOP). Fast alle modernen Programmiersprachen unterstützen diese Art der Programmierung (oder sind wie Java sogar ausdrücklich dafür ausgelegt).

## 2\. Objekte in der echten Welt und in Software

Dinge in der echten Welt nennt man manchmal auch Objekte. Für viele davon kann man sich vorstellen, dass sie aus *Eigenschaften* und *Verhalten* bestehen:

![radio](../_original/w03-objekte-klassen/resources/radio.png)

Die Eigenschaften dieses altmodischen Radios beinhalten die Abmessungen, das Gewicht, usw. aber auch seinen aktuellen Zustand, d. h. der gerade eingestellte Modus, die Frequenz, usw. Zum Verhalten gehört, dass das Radio einen Ton produziert, dass man die Lautstärke ändern kann, usw.

Die Vorstellung, dass Objekte aus Eigenschaften und Verhalten bestehen, ist für Dinge in der echten Welt ganz natürlich. Genauso können wir uns vorstellen, dass *Software* aus Objekten besteht, die Eigenschaften haben und miteinander interagieren.

Zum Beispiel könnten in einem Webshop (unter anderem) folgende Objekte vorkommen:

  - **Produkte:** Bestehen aus einem Namen, einer Beschreibung und einem Preis.

  - **Kunden:** Bestehen aus einem Username, einem (gehashten) Passwort und einer E-Mail-Adresse. Man kann den Username ändern, das Passwort zurücksetzen oder den Kunden deaktivieren.

  - **Warenkörbe:** Bestehen aus einer Liste von Produkten und gehören jeweils zu einem Kunden. Man kann Produkte hinzufügen oder entfernen oder den Inhalt des Warenkorbs kaufen.

Die gerade aktiven Objekte im laufenden Webshop-Programm kann man grafisch `darstellen`. Ein Teil davon könnte so aussehen:

![webshop](../_original/w03-objekte-klassen/resources/webshop.png)

Jedes Objekt wird als kleine Tabelle dargestellt, welche die Eigenschaften des Objekts enthält. Auf der linken Seite stehen die Namen der Eigenschaften, z. B. «Preis» und auf der rechten der Wert, der für dieses Objekt gilt, z. B. «140.00». Werte können einfache Typen wie Zahlen oder Strings sein, aber auch Verweise auf andere Objekte. Diese sogenannten *Referenzen* werden als Pfeile dargestellt. Zur Orientierung steht bei jedem Objekt noch dabei, von welcher Art es ist, z. B. «Produkt». Das Verhalten der Objekte wird hier nicht dargestellt.

Das kleine Objekt in der Mitte hat keine Eigenschaften mit Namen; es könnte sich um ein Array handeln.

### Übung: Modellierung als Objekte

Damit Du Dich an die objektorientierte Denkweise gewöhnst, überlege Dir anhand von folgenden zwei Beispielen, welche Eigenschaften zu den Objekten gehören und, im zweiten Beispiel, wie die Objekte miteinander verbunden sind:

1.  Kommentare auf [www.20min.ch](https://www.20min.ch)

2.  Serien, Staffeln und Folgen auf einem Streaming-Dienst wie Netflix.

Zeichne jeweils ein paar Beispielobjekte auf. Die Zeichnung muss nicht hübsch sein, wichtig ist, dass die wesentlichen Informationen klar erkennbar sind. Für das [Webshop-Beispiel](#webshop) oben könnte ein handgezeichnetes Diagramm so aussehen:

![webshop hand drawn](../_original/w03-objekte-klassen/resources/webshop-hand-drawn.jpg)

**Mögliche Lösungen**

1.  ![20 min solution](../_original/w03-objekte-klassen/resources/20-min-solution.jpg)

2.  ![tv shows solution](../_original/w03-objekte-klassen/resources/tv-shows-solution.jpg)

## 3\. Objekte und Klassen

Oft verwenden Programme mehrere Objekte der gleichen Art. Es kann zwar sein, dass von einer bestimmten Art von Objekt nur ein einziges gebraucht wird; zum Beispiel wird in einer Streaming-App wie YouTube immer nur ein Player-Objekt gebraucht. Viele Arten von Objekten, wie Videos, Kanäle, Playlists, usw. kommen aber mehrmals vor.

Mehrere Objekte der gleichen Art haben das gleiche Verhalten und die gleichen Eigenschaften, aber jedes hat seine eigenen Werte dafür. Im Webshop-Beispiel oben haben alle Produkt-Objekte einen Namen (ein String), eine Beschreibung (ebenfalls ein String) und einen Preis (eine Zahl). Man könnte auch sagen, alle Produkt-Objekte haben die gleiche *Struktur*, aber unterschiedliche *Inhalte*.

Um die Struktur von Objekten der gleichen Art nicht mehrmals beschreiben zu müssen, verwendet man in Java und in vielen anderen Programmiersprachen sogenannte *Klassen*, welche eine Art Vorlage für Objekte sind. Klassen definieren einerseits das Verhalten und andererseits die Namen und Typen der Eigenschaften der dazugehörigen Objekte, *aber nicht die konkreten Werte*.

Man kann sich Klassen als Baupläne für Objekte vorstellen. Mit dem gleichen Bauplan können beliebig viele Exemplare hergestellt werden:

![objekte klassen](../_original/w03-objekte-klassen/resources/objekte-klassen.png)

Alle Exemplare, die mit demselben Bauplan erstellt wurden, haben grundsätzlich den gleichen Aufbau und die gleiche Funktionalität, aber sie können sich in der Ausgestaltung unterscheiden, z. B. in Farbe oder Grösse.

Die Unterscheidung zwischen einem Objekt und einer Klasse ist grundlegend. Kein Mensch, der ein Smartphone kaufen möchte, wäre mit einem Bauplan für ein Smartphone zufrieden. Und die [Schlacht von Hoth](https://www.youtube.com/watch?v=hyg_v54iphY) wäre anders verlaufen, wenn das Imperium statt fertigen Maschinen nur Baupläne in den Krieg geschickt hätte.

In Java braucht es zum Erstellen eines Objekts *immer* einen Bauplan. Als Nächstes lernst Du deshalb, wie Du Klassen schreibst und Objekte davon erstellen kannst.

## 4\. Attribute

Im Folgenden entwickelst Du Schritt für Schritt eine Klasse für Module, die man am Ende so verwenden kann, wie im [Code-Beispiel ganz oben](#module-client-code) gezeigt.

Eine Klasse enthält drei Arten von Elementen: *Attribute*, *Methoden* und *Konstruktoren*. Attribute entsprechen den Eigenschaften der daraus erstellten Objekte, Methoden bestimmen ihr Verhalten und Konstruktoren definieren, wie ein Objekt initialisiert wird.

|    |                                                                                                                                                                                                                                      |
| -- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| ** | Dir wird auffallen, dass Klassen und Methoden in den Beispielen mit `public` markiert sind, Attribute aber nicht. Dieser Aspekt — die *Sichtbarkeit* von Elementen — wird in der nächsten Woche behandelt, wenn wir Objekte kapseln. |

Du beginnst mit Attributen. Die einfachste Version einer Klasse für Module könnte so aussehen:

``` rouge highlight nowrap
public class Module {
    String name;
    int credits;
}
```

Diese Klasse muss in einer eigenen Datei «Module.java» stehen und enthält zwei Attribute. In einer anderen Datei (z.B. `HelloModules.java`) kannst Du die Klasse `Module` nun verwenden:

``` rouge highlight nowrap
void main() {
    Module insy = new Module();
    insy.name = "insy";
    insy.credits = 6;

    Module mgli = new Module();
    mgli.name = "mgli";
    mgli.credits = 3;

    IO.println(insy.name + " (" + insy.credits + ")");
    IO.println(mgli.name + " (" + mgli.credits + ")");
}
```

Dieses Programm produziert folgende Ausgabe:

``` nowrap
insy (6)
mgli (3)
```

Du siehst, dass jedes Objekt eigene Werte für seine Attribute speichert. Man kann den Zustand des Programms am Ende der `main`-Methode wie folgt darstellen:

![module 1](../_original/w03-objekte-klassen/resources/module-1.png)

|    |                                                                                                                                                                                                                                                                |
| -- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| ** | Den Zustand eines laufenden Java-Programms kannst Du auch interaktiv mit dem [Java Visualizer](https://pythontutor.com/java.html) erkunden. Er zeigt Dir Schritt für Schritt, wie Variablen und Objekte im Speicher aussehen — ähnlich wie die Diagramme hier. |

Beachte folgende Details im Programm oben:

  - Objekte werden erzeugt, indem man `new`, den Klassennamen und `()` schreibt. (Beispiel: `new Module();`)

  - Ein Objekt der Klasse `Module` speichert man in einer Variable vom Typ `Module`. (Beispiel: `Module = new Module();`) Eine Klasse definiert also nicht nur einen Bauplan, sondern auch einen eigenen Datentyp\! Überall, wo bisher vordefinierte Typen `int`, `double` oder `String` vorgekommen sind, können auch eigene Typen wie `Module` verwendet werden, z. B. als Methodenparameter oder Rückgabetyp.

  - Um auf die Eigenschaften eines Objekts zuzugreifen, schreibt man den Namen der Variable, in der das Objekt gespeichert ist, einen `.` («dot») und den Namen des Attributs. Man spricht auch von «Dot-Notation».

  - Bei einem Attributzugriff wie `mgli.credits` prüft bereits der Java-Compiler, dass das Objekt in `mgli` ein Attribut namens `credits` hat. Das bedeutet, dass ein Programm, das auf nicht-existierende Attribute zugreift, gar nicht erst kompiliert und ausgeführt werden kann.

Der Compiler führt folgende Schritte durch:

1.  Finde den Typ der Variable `mgli`. → `Module`

2.  Finde die Klasse, die diesem Typ entspricht. → `public class Module { …​ }`

3.  Prüfe, ob die Klasse ein Attribut namens `credits` enthält. → ✅

Wenn Du mal unsicher bist, ob ein Attributzugriff gültig ist, kannst Du das ebenfalls so prüfen.

### Übung: Attribute definieren und verwenden

Kopiere die beiden Klassen `Module` und `HelloModules` [von oben](#HelloModuleExample) in Deine Entwicklungsumgebung und erweitere sie so, dass der Programmzustand am Ende der `main`-Methode so aussieht:

![module 2](../_original/w03-objekte-klassen/resources/module-2.png)

Das Programm soll zudem folgende Ausgabe erzeugen:

``` nowrap
prog1 (6): 4.2, 5.5
insy (6): 5.1, 4.7
mgli (3): 4.5, 5.0
```

**Lösung**

``` rouge highlight nowrap
public class Module {
    String name;
    int credits;
    double grade1;
    double grade2;
}
```

``` rouge highlight nowrap
void main() {
    Module prog1 = new Module();
    prog1.name = "prog1";
    prog1.credits = 6;
    prog1.grade1 = 4.2;
    prog1.grade2 = 5.5;

    Module insy = new Module();
    insy.name = "insy";
    insy.credits = 6;
    insy.grade1 = 5.1;
    insy.grade2 = 4.7;

    Module mgli = new Module();
    mgli.name = "mgli";
    mgli.credits = 3;
    mgli.grade1 = 4.5;
    mgli.grade2 = 5.0;

    IO.println(prog1.name + " (" + prog1.credits + "): " +
            prog1.grade1 + ", " + prog1.grade2);
    IO.println(insy.name + " (" + insy.credits + "): " +
            insy.grade1 + ", " + insy.grade2);
    IO.println(mgli.name + " (" + mgli.credits + "): " +
            mgli.grade1 + ", " + mgli.grade2);
}
```

## 5\. Methoden

Die Lösung für die obige Aufgabe ist nicht ganz zufriedenstellend; die drei letzten Anweisungen enthalten einiges an dupliziertem und fehleranfälligen Code.

Hier nochmals die gleichen drei Anweisungen mit einem kleinen Fehler. Findest Du ihn?

``` rouge highlight nowrap
IO.println(prog1.name + " (" + prog1.credits + "): " +
        prog1.grade1 + ", " + prog2.grade2);
IO.println(insy.name + " (" + insy.credits + "): " +
        insy.grade1 + ", " + insy.grade2);
IO.println(mgli.name + " (" + mgli.credits + "): " +
        insy.grade1 + ", " + mgli.grade2);
```

Wenn man bereits weiss, dass ein Fehler da ist, ist es nicht allzu schwierig, ihn zu finden. Aber meistens ist das nicht der Fall. Tatsächlich ist oben noch ein zweiter Fehler vorhanden. Hast Du ihn sofort gesehen oder erst jetzt?😉

### 5.1. Objektmethoden

Diese Probleme kann man lösen, indem man solchen Code direkt zu den Objekten dazu packt, zu denen er gehört. Das geht mit sogenannten *Objektmethoden* (oder *Instanzmethoden*), die man zur entsprechenden Klasse hinzufügt:

``` rouge highlight nowrap
public class Module {
    String name;
    int credits;
    double grade1;
    double grade2;

    public void print() {
        IO.println(name + " (" + credits + "): " +
                grade1 + ", " + grade2);
    }
}
```

Mit dieser Version von `Module` lautet der Code in der `main`-Methode neu:

``` rouge highlight nowrap
void main() {
    Module prog1 = new Module();
    prog1.name = "prog1";
    prog1.credits = 6;
    prog1.grade1 = 4.2;
    prog1.grade2 = 5.5;

    // <Definition der anderen Module, wie oben>

    prog1.print();
    insy.print();
    mgli.print();
}
```

Dieses Programm produziert wieder die gleiche Ausgabe wie die vorherige Version.

Jetzt siehst Du die Vorteile davon, wenn man Eigenschaften und Verhalten zusammen in Objekte packt: Man muss nur einmal definieren, welche Werte jedes Modul hat, und danach kann es keine Verwechslung zwischen den Eigenschaften der verschiedenen Module mehr geben.

Beachte folgende Details im Programm oben:

  - Eine Objektmethode wird immer «auf» einem bestimmten Objekt aufgerufen, wieder mit der Dot-Notation: `prog1.print()`. Wie bei Attributen prüft bereits der Compiler, ob die entsprechende Methode in der Klasse des Objekts existiert.

  - Der Code in einer Objektmethode kann direkt auf die Attribute des Objekts zugreifen, auf das die Methode aufgerufen wurde: In `print` steht einfach nur `name`, `credits`, usw., ohne dass Du angeben musst, welches Objekt gemeint ist.

Der letzte Punkt ist zentral und entspricht der Vorstellung von Objekten in der echten Welt: Wenn Du bei Deinem Smartphone eine Lautstärketaste drückst, ist klar, dass die Lautstärke von *Deinem* Smartphone geändert wird (und nicht die eines anderen Smartphones). Genauso verhält es sich mit Objektmethoden: Wenn Du `print` auf das `prog1`-Objekt aufrufst, werden die Eigenschaften von `prog1` verwendet; wenn Du `print` auf ein anderes Objekt aufrufst, kommen dessen Eigenschaften zum Zug.

Du kannst Dir das auch so vorstellen, dass jedes `Modul`-Objekt eine *Kopie* der Methode `print` hat, die mit den Eigenschaften dieses Objekts arbeitet:

![object methods](../_original/w03-objekte-klassen/resources/object-methods.png)

### 5.2. Exkurs zu Klassenmethoden (`static`)

Für die grundlegenden Konzepte der objektorientierten Programmierung sind Objektmethoden und Attribute (Instanzvariablen) zentral. Die meisten Programmiersprachen (Java natürlich auch) bieten darüber hinaus auch *Klassenmethoden* und an die Klasse gebundene Variablen an.

Objektmethoden sind ein wichtiges neues Konzept, aber tatsächlich hast Du solche seit der ersten Woche eingesetzt\! Auch die `void main()`-Methode ist eine Objektmethode. Sie wird auf ein vordefiniertes, sozusagen unsichtbares Objekt aufgerufen, das zu Beginn des Programms im Hintergrund erzeugt wird und typischerweise keine interessanten Eigenschaften hat.

Wenn Du selbst eine Klasse programmierst, kannst Du darin neben Objektmethoden auch *Klassenmethoden* und sogar *Klassenattribute* programmieren. Diese Methoden und Attribute existieren dann nicht für jedes Objekt separat, sondern nur genau einmal. Klassenmethoden haben deswegen auch keinen Zugriff auf die Attribute einzelner Objekte.

Möchtest Du, dass eine Methode oder ein Attribut nicht *dynamisch* einzelnen Objekten zugeordnet wird, sondern *statisch* einer ganzen Klasse, dann deklarierst Du das in Java mit dem Schlüsselwort `static`.

Man könnte das Problem mit der fehleranfälligen Duplikation von `print`-Anweisungen auch mit einer *Klassenmethode* oder *statischen Methode* lösen:

``` rouge highlight nowrap
static void print(Module m) {
    IO.println(m.name + " (" + m.credits + "): " +
            m.grade1 + ", " + m.grade2);
}
```

Der Aufruf wäre dann `print(prog1)` statt `prog1.print()`. Technisch gesehen löst das die Duplikation genauso. Der Unterschied ist konzeptueller Natur: Bei `prog1.print()` ist klar, *wem* das Verhalten gehört — dem Objekt `prog1`. Das Drucken ist Teil von dem, was ein `Module`-Objekt kann; es gehört zum Objekt, nicht zu einem Hilfsprogramm daneben.

Statische Methoden (wie `IO.println` oder `Math.round`) gehören zur *Klasse*, nicht zu einem bestimmten Objekt. Deshalb gibst Du beim Aufruf auch den Namen einer *Klasse* an.

Umgekehrt ist es möglich, die `main`-Methode `static` zu definieren, um auszudrücken, dass sie auf keinen Objekt-spezifischen Zustand zugreift:

``` rouge highlight nowrap
class Hello {
    static void main() {
        IO.println("Hello World");
    }
}
```

Wenn im gleichen Programm aber weitere Methoden definiert sind, müssen diese ebenfalls `static` sein, damit sie ohne Weiteres von der `main`-Methode direkt aufgerufen werden können:

``` rouge highlight nowrap
class Hello {
    static String name() {
        return "Hello World";
    }
    static void main() {
        IO.println(name());
    }
}
```

``` rouge highlight nowrap
class Hello {
    String name() {
        return "Hello World";
    }
    static void main() {
        Hello hello = new Hello();
        IO.println(hello.name());
    }
}
```

Du wirst in der Praxis alle diese Varianten antreffen. Wenn Du selbst programmierst, solltest jeweils die wählen, die am besten zu dem passt, was die Objekte modellieren.

Von Klassenattributen sehen alle Objekte der Klasse denselben Wert. Wenn ein Objekt diesen Wert ändert, ist diese Änderung in allen Objekten sichtbar. Das steht etwas im Widerspruch zum Grundgedanken der objektorientierten Programmierung. Du solltest das deswegen nur in speziellen Fällen verwenden. So ein Fall ist die Definition fixer, unveränderlicher Werte. Sie werden oft auch *Konstanten* genannt.

Beispiele dafür sind:

``` rouge highlight nowrap
static final int WINDOW_WIDTH = 1280;
static final String WELCOME_MESSAGE = "Hello User";
```

Das Java-Schlüsselwort `final` sagt aus, dass diese Werte nicht verändert werden dürfen. Der Compiler lässt dann keine Zuweisung an diese Attribute mehr zu. In Java ist es üblich, die Namen solcher Attribute nur mit Grossbuchstaben und `_` als Trennsymbol zwischen Wörtern zu schreiben.

### 5.3. Methoden rufen Methoden auf

Wenn Du mehrere Objektmethoden in einer Klasse definierst, können sich diese gegenseitig aufrufen. Ebenfalls, ohne anzugeben, auf welches Objekt. Als Beispiel wurde die Klasse `Module` nochmals erweitert; die Methode `print` ruft nun `finalGrade()` auf, welche oberhalb definiert ist:

``` rouge highlight nowrap
public class Module {
    String name;
    int credits;
    double grade1;
    double grade2;

    public double finalGrade() {
        double average = (grade1 + grade2) / 2;
        return Math.round(average * 10) / 10.0;
    }

    public void print() {
        IO.println(name + "(" + credits + "): " + finalGrade());
    }
}
```

Wenn Du z. B. folgenden Code hast, der ein `Module`-Objekt verwendet:

``` rouge highlight nowrap
Module prog1 = new Module();
prog1.name = "prog1";
prog1.credits = 6;
prog1.grade1 = 4.2;
prog1.grade2 = 5.5;

prog1.print();
```

kannst Du Dir das Programmverhalten so vorstellen:

![method calls method](../_original/w03-objekte-klassen/resources/method-calls-method.png)

Man nennt solchen Code, der Objekte einer Klasse verwendet, übrigens *Client-Code*. Du kannst Dir das so vorstellen, dass die Klasse `Module` «Dienstleistungen» zur Verfügung stellt, z. B. die Methode `print`, und der Client-Code ist der «Kunde», der eine dieser Dienstleistung in Anspruch nimmt.

### Übung: Programm mit Objektmethoden lesen

Überprüfe Dein Verständnis von Attributen und Objektmethoden anhand von folgendem Programm, das aus der Klasse `Product` und dem Client-Code unten besteht:

``` rouge highlight nowrap
public class Product {
    String name;
    double price;
    double reduction;

    public double finalPrice() {
        return price * (1 - reduction / 100);
    }

    public String display() {
        return name + ": " + finalPrice() + " CHF";
    }
}
```

``` rouge highlight nowrap
Product cheese = new Product();
cheese.name = "Cheese";
cheese.price = 3.50;
cheese.reduction = 0;

Product butter = new Product();
butter.name = "Butter";
butter.price = 2.00;
butter.reduction = 20;

IO.println(cheese.display());
IO.println(butter.display());
```

Welche Ausgabe produziert das Programm?

**Lösung**

``` nowrap
Cheese: 3.5 CHF
Butter: 1.6 CHF
```

### Übung: Objektmethoden schreiben

Kopiere die [letzte Version](#module-final-grade) der Klasse `Module` in Deine IDE und erweitere sie um eine Methode `passed`, welche `true` oder `false` zurückgibt, je nachdem, ob das Modul bestanden ist. An der Hochschule für Informatik ist ein Modul bestanden, wenn die Endnote grösser oder gleich 3.8 ist.

Verwende folgenden Client-Code um zu überprüfen, ob Deine Methode funktioniert:

``` rouge highlight nowrap
Module prog1 = new Module();
prog1.name = "prog1";
prog1.credits = 6;
prog1.grade1 = 4.2;
prog1.grade2 = 5.5;

Module insy = new Module();
insy.name = "insy";
insy.credits = 6;
insy.grade1 = 3.5;
insy.grade2 = 3.9;

Module mgli = new Module();
mgli.name = "mgli";
mgli.credits = 3;
mgli.grade1 = 5.1;
mgli.grade2 = 4.7;

IO.println(prog1.name + " passed: " + prog1.passed());
IO.println(insy.name + " passed:  " + insy.passed());
IO.println(mgli.name + " passed:  " + mgli.passed());
```

Das Programm soll folgende Ausgabe produzieren:

``` nowrap
prog1 passed: true
insy passed:  false
mgli passed:  true
```

**Lösung**

``` rouge highlight nowrap
public class Module {
    String name;
    int credits;
    double grade1;
    double grade2;

    public double finalGrade() {
        double average = (grade1 + grade2) / 2;
        return Math.round(average * 10) / 10.0;
    }

    public boolean passed() {
        return finalGrade() >= 3.8;
    }

    public void print() {
        IO.println(name + "(" + credits + "): " + finalGrade());
    }
}
```

## 6\. Konstruktoren

Das Initialisieren von `Module`-Objekten ist bisher umständlich:

``` rouge highlight nowrap
Module prog1 = new Module();
prog1.name = "prog1";
prog1.credits = 6;
prog1.grade1 = 4.2;
prog1.grade2 = 5.5;
```

Jedes Attribut einzeln zu initialisieren macht es auch einfach, etwas zu vergessen. Besser ist, die Werte für die Attribute gleich alle beim Erstellen des Objekts anzugeben (oder zumindest einen Teil davon):

``` rouge highlight nowrap
Module prog1 = new Module("prog1", 6, 4.2, 5.5);
```

Dafür braucht es einen *Konstruktor* in der `Module`-Klasse, der so aussehen könnte:

``` rouge highlight nowrap
public class Module {
    String name;
    int credits;
    double grade1;
    double grade2;

    public Module(String initialName, int initialCredits,
                  double initialGrade1, double initialGrade2) {
        name = initialName;
        credits = initialCredits;
        grade1 = initialGrade1;
        grade2 = initialGrade2;
    }
}
```

Ein Konstruktor sieht aus wie eine Methode, es gibt aber zwei Unterschiede:

  - Es fehlt ein Rückgabetyp. Ein Konstruktor gibt kein Resultat zurück, sondern initialisiert ein frisch erstelltes Objekt.

  - Statt eines Methodennamens steht zwischen `public` und `(…​)` nochmals der Name der Klasse.

Wenn Du nun z. B. mit `new Module("prog1", 6, 4.2, 5.5)` ein `Modul`-Objekt erstellst, geschehen bei der Ausführung folgende Dinge:

1.  Das Java-Laufzeitsystem reserviert Speicher für ein neues `Module`-Objekt, mit genügend Platz für alle Attribute.

2.  Der Konstruktor wird aufgerufen, mit den in den Klammern angegebenen Argumenten. Der Konstruktor initialisiert die Attribute des Objekts so, wie Du es definiert hast: Jedem Attribut wird das entsprechende Argument zugewiesen.

3.  Es wird eine Referenz auf das frisch erstellte Objekt zurückgegeben. Diese kann dann z. B. in einer Variable gespeichert werden, wie oben gezeigt.

### 6.1. `this`

Die [letzte Version](#awkward-constructor) der `Modul`-Klasse verwendet unterschiedliche Namen für die Attribute und die Konstruktor-Parameter, z. B. `name` und `initialName`. Der Grund ist einfach: Wenn Du den Konstruktor so schreiben würdest:

``` rouge highlight nowrap
public Module(String name, int credits,
              double grade1, double grade2) {
    name = name;
    credits = credits;
    grade1 = grade1;
    grade2 = grade2;
}
```

würde der Compiler das so interpretieren, dass Du dem Parameter `name` seinen eigenen Wert zuweist, und ebenso für `credits`, usw. Das ist ein Programmierfehler — allerdings aus Sicht vom Compiler kein Fehler; so funktionieren Variablen in Java (und in vielen anderen Sprachen) nun mal. Man sagt, dass die Parameter die Attribute *überschatten* oder *shadowen*; d. h. innerhalb des Konstruktors sind nur die Parameter sichtbar, nicht die Attribute.

Andere (längere) Namen für die Parameter zu verwenden, ist aber umständlich. Praktischerweise gibt es eine Möglichkeit, auf Attribute zuzugreifen, auch wenn sie von Parametern (oder sonstigen lokalen Variablen) geshadowt werden. Dazu gibt es in Java das Schlüsselwort `this`:

``` rouge highlight nowrap
public Module(String name, int credits,
              double grade1, double grade2) {
    this.name = name;
    this.credits = credits;
    this.grade1 = grade1;
    this.grade2 = grade2;
}
```

Du kannst Dir `this` wie eine Variable vorstellen, die immer auf das Objekt zeigt, das gerade initialisiert wird. `this` kann übrigens auch in Objektmethoden verwendet werden, um auf das aktuelle Objekt zuzugreifen:

``` rouge highlight nowrap
public void print() {
    IO.println(this.name + ": " + this.finalGrade());
}
```

Auch hier bezeichnet `this` das Objekt, auf dem die Methode aufgerufen wurde. In diesem Beispiel gibt es allerdings kein Shadowing, deshalb kann `this` weggelassen werden:

``` rouge highlight nowrap
public void print() {
    IO.println(name + ": " + finalGrade());
}
```

Das Konzept, mittels einer speziellen Variable auf das «aktuelle» Objekt zugreifen zu können, gibt es in den meisten objektorientierten Programmiersprachen. Zum Teil wird ein anderer Name verwendet, z. B. `self` in *Python* oder *Rust*, aber die Idee ist die gleiche. Du wirst in den kommenden Wochen weitere Beispiele sehen, wo `this` nützlich oder sogar notwendig ist.

Es gibt viele Orte in Programmen, an denen `this` stehen kann aber nicht muss. Das ist bei jeder Verwendung eines Attributs und oder Aufruf einer Methode des eigenen Objekts der Fall, solange der entsprechende Name nicht überschattet wird. Möchtest Du das rasche Verstehen Deiner Programme erleichtern, solltest Du *einheitlich* an solchen Stellen entweder immer oder nie `this` schreiben. Uneinheitliche Verwendung kann irritieren. Es ist übrigens einfacher, in diesen Fällen `this` nie zu verwenden, als es immer hinzuschreiben. Ein vergessenes `this` bleibt schnell unentdeckt.

### Übung: Konstruktoren lesen

Einige der folgenden Klassen enthalten Fehler. Manche davon erkennt der Compiler, manche nicht. Finde und erkläre sie:

1.  ``` rouge highlight nowrap
    public class Land {
        String name;
        int einwohner;
    
        public Land(String name, int einw) {
            this.name = name;
            einwohner = einw;
        }
    }
    ```

2.  ``` rouge highlight nowrap
    public class Color {
        int red;
        int blue;
        int green;
    
        public Color(int r, int g, int b) {
            r = red;
            b = blue;
            g = green;
        }
    }
    ```

3.  ``` rouge highlight nowrap
    public class Point2D {
        int x;
        int y;
    
        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
    ```

4.  ``` rouge highlight nowrap
    public class Line {
        Point2D start;
        Point2D end;
    
        public void Line(Point2D start, Point2D end) {
            this.start = start;
            this.end = end;
        }
    }
    ```

**Lösungen**

1.  Fehlerfrei (aber mit inkonsistenter Verwendung von `this`, was verwirrend ist).

2.  Fehler im Konstruktor: Statt `r = red` sollte es `red = r` heissen, usw. Ähnlich wie beim Shadowing-Problem weiter oben erkennt der Compiler diesen Fehler nicht, aber die Initialisierung funktioniert nicht wie gewollt.

3.  Der Compiler erkennt diesen Fehler: Falscher Name für den Konstruktor; es sollte `Point2D` nicht `Point` heissen, da der Name mit dem Klassennamen übereinstimmen muss.

4.  Fehler: `public void Line(…​)` sieht aus wie ein Konstruktor, ist aber eine Methode, da ein Rückgabetyp (`void`) da steht. Das heisst, folgender Code würde nicht kompilieren:
    
    ``` rouge highlight nowrap
    Line line = new Line(start, end);
    ```
    
    dafür dieser hier:
    
    ``` rouge highlight nowrap
    Line line = new Line();
    line.Line(start, end);
    ```
    
    was aber höchst verwirrend wäre.

### 6.2. Initialisierung von Attributen

Welche Werte haben die Attribute eines frisch erstellten Objekts eigentlich, wenn *kein* Konstruktor definiert ist oder die Attribute im Konstruktor nicht initialisiert werden? Finde es heraus, indem Du folgende beiden Klassen in Deine IDE kopierst und das Programm ausführst:

``` rouge highlight nowrap
public class Product {
    String name;
    double price;
    boolean expired;
}
```

``` rouge highlight nowrap
void main() {
    Product cheese = new Product();
    IO.println(cheese.name);
    IO.println(cheese.price);
    IO.println(cheese.expired);
}
```

Jeder Typ in Java hat einen Default-Wert, der verwendet wird, wenn ein Attribut dieses Typs nicht explizit initialisiert wird. Die Default-Werte je nach Typ:

  - Ganzzahlige Typen (`int`, `long`, usw.): `0`

  - Gleitkommazahlen (`double`, `float`): `0.0`

  - `char`: das Zeichen mit dem Code `0` (nicht die Ziffer `'0'`)

  - `boolean`: `false` — in Java ist das *kein* numerischer Wert, anders als z. B. in C oder Python

  - Objekttypen (wie `String`): `null`

Die genaue Definition ist in der *Java Language Specification* ([4.12.5. Initial Values of Variables](https://docs.oracle.com/javase/specs/jls/se25/html/jls-4.html#jls-4.12.5)) zu finden. (Attribute werden dort \_instance variables genannt.)

In Java braucht es übrigens nicht unbedingt einen Konstruktor, um Attribute zu initialisieren; es ist auch möglich, sie direkt bei der Deklaration zu setzen:

``` rouge highlight nowrap
public class Gutschein {
    double betrag = 100.0;
    double verwendet = 0.0;
}
```

Das funktioniert direkt bei der Deklaration, solange kein Konstruktor-Parameter benötigt wird — der Ausdruck rechts kann auch dynamisch sein, z. B. `new Random().nextInt()`. (Das `= 0.0` könnte man hier übrigens auch weglassen, da der Default-Wert für `double` sowieso `0.0` ist.)

### 6.3. Default-Konstruktor und Overloading

Beachte folgende Stolperfalle: Wenn Du in einer Klasse einen Konstruktor mit Parametern definierst, so wie in [der letzten Version](#nice-constructor) der `Module`-Klasse, dann können Objekte dieser Klasse nur noch durch diesen Konstruktor erstellt werden; folgendes wäre nicht mehr möglich:

``` rouge highlight nowrap
Module prog1 = new Module(); // nicht mehr erlaubt
```

Das ist in vielen Fällen auch sinnvoll, denn damit wird verhindert, dass ein Objekt verwendet wird, bevor es vollständig initialisiert wurde.

Wenn Du aber trotzdem eine Klasse willst, von der man sowohl mit als auch ohne Parameter Objekte erstellen kann, dann musst Du beide Konstruktoren explizit definieren. Für die `Module`-Klasse macht das wenig Sinn, aber für die `Gutschein`-Klasse vielleicht schon:

``` rouge highlight nowrap
public class Gutschein {
    double betrag;
    double verwendet = 0.0;

    public Gutschein() {
        betrag = 100.0;
    }

    public Gutschein(double betrag) {
        this.betrag = betrag;
    }
}
```

Wenn Du nun `new Gutschein()` oder `new Gutschein(50.0)` schreibst, findet der Compiler automatisch den passenden Konstruktor, aufgrund der Anzahl der Argumente. Bei Bedarf kann der Compiler sogar die *Typen* der Argumente berücksichtigen, um den richtigen Konstruktor zu finden. Das nennt man *Überladen* oder *Overloading* und funktioniert auch bei Methoden mit dem gleichen Namen. Ein Beispiel für eine überladene Methode ist `println`:

``` rouge highlight nowrap
IO.println();        // leere Zeile
IO.println(42);      // gibt int aus
IO.println(3.1415);  // gibt double aus
IO.println("prog1"); // gibt String aus
```

## 7\. Zusammenfassung

  - Objekte packen Daten (Eigenschaften) und Code (Verhalten) zusammen in eine natürliche Einheit.

  - Um in Java Objekte zu erstellen, braucht es immer eine Klasse, die als Bauplan für alle Objekte einer Art dient. Die Objekte einer Klasse haben die gleiche Struktur, aber können unterschiedliche Inhalte haben.

  - Klassen enthalten Attribute, welche die Eigenschaften der Objekte beschreiben, und Methoden, welche das Verhalten der Objekte definieren.

  - Konstruktoren dienen dazu, Objekte kompakt und sicher zu initialisieren.

Die vollständige `Module`-Klasse, die Du in diesem Lernprogramm entwickelt hast, sieht so aus:

``` rouge highlight nowrap
public class Module {
    String name;
    int credits;
    double grade1;
    double grade2;

    public Module(String name, int credits,
                  double grade1, double grade2) {
        this.name = name;
        this.credits = credits;
        this.grade1 = grade1;
        this.grade2 = grade2;
    }

    public double finalGrade() {
        double average = (grade1 + grade2) / 2;
        return Math.round(average * 10) / 10.0;
    }

    public boolean passed() {
        return finalGrade() >= 3.8;
    }

    public void print() {
        IO.println(name + " (" + credits + "): " + finalGrade());
    }
}
```
