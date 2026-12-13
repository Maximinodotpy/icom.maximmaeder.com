# W03-Objekte-Klassen – Uebersicht

## [Woche 3: Objekte & Klassen](https://prog1.pages.fhnw.ch/2026hs/docs/w03-objekte-klassen/)

[**](index.pdf)

[Programme bestehen aus Algorithmen und Daten](https://en.wikipedia.org/wiki/Algorithms_%2B_Data_Structures_%3D_Programs). In den letzten beiden Wochen ging es hauptsächlich um Algorithmen, in den nächsten beiden fokussieren wir auf die Daten. Als Erstes lernst Du, wie Du *Objekte* verwenden kannst, um Daten und dazugehörige Operationen zu strukturieren. In Java werden Objekte immer durch *Klassen* erstellt, also musst Du erstmal wissen, wie Du eigene Klassen definierst und verwendest. Du wirst sehen, dass Du mit dieser *objektorientierten Programmierung* (OOP) viele Probleme auf eine natürliche Weise lösen kannst.

Diese Woche dient als Einführung in OOP; wenn Du Dich in Java bereits gut damit auskennst, kannst Du direkt zu den [Vertiefungsaufgaben](vertiefungsaufgaben.html) springen. Und wenn Dir diese ebenfalls zu einfach sind, gibt es noch eine witzige [Challenge-Aufgabe](challenge-aufgaben.html). Nächste Woche kommen dann fortgeschrittene Konzepte wie *Komposition*, *Aliasing* und *uuKlasseninvarianten*, bei denen Du sicherlich wieder etwas Neues lernst.

### Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ verstehen und erläutern können, was *Objekte* auszeichnet in der echten Welt wie in Software.

  - …​ Eigenschaften und Operationen von konkreten Objekten sowie die Beziehungen untereinander mit einfachen Diagrammen darstellen und kommunizieren.

  - …​ einfache Anwendungsfälle wo sinnvoll mit Objekten modellieren.

  - …​ zwischen *Objekten* und *Klassen* klar unterscheiden.

  - …​ *Klassen* samt *Attributen*, *Methoden* und *Konstruktoren* in der Programmiersprache Java lesen und selbst programmieren können.

  - …​ *Overloading* in der Programmiersprache Java verstehen und anwenden können.

  - …​ den Unterschied verstehen zwischen Methoden und Attributen, die zu Objekten gehören und solchen, die zu Klassen gehören.

  - …​ Objekte sinnvoll einsetzen, um in Programmen inhaltlich zusammengehörige Daten zu gruppieren.

### Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Kurze Rekapitulation zur [Merge-Methode aus Woche 2](../w02-dekomposition_und_invarianten/vertiefungsaufgaben.html#merge-methode)

3.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

4.  Gemeinsame Diskussion von Lösungsansätzen zur [Vertiefungsaufgabe 1 "Von prozedural zu objektorientiert"](vertiefungsaufgaben.html#_von_prozedural_zu_objektorientiert)

### Zusätzliches Material

[Java-Projekt *Objects and Classes* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/34edd8ba-1163-4827-9c5b-b8512132a961/accept)

---

# W03-Objekte-Klassen – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w03-objekte-klassen/lernprogramm.html)

[**](lernprogramm.pdf)

### 1\. Motivation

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



Das ist weniger fehleranfällig und führt tendenziell zu Code, der näher an der Art und Weise ist, wie wir über das Problem und die Lösung nachdenken.

Wenn man Daten und Code so zu Objekten zusammenfasst, spricht man von *objektorientierter Programmierung* (OOP). Fast alle modernen Programmiersprachen unterstützen diese Art der Programmierung (oder sind wie Java sogar ausdrücklich dafür ausgelegt).

### 2\. Objekte in der echten Welt und in Software

Dinge in der echten Welt nennt man manchmal auch Objekte. Für viele davon kann man sich vorstellen, dass sie aus *Eigenschaften* und *Verhalten* bestehen:



Die Eigenschaften dieses altmodischen Radios beinhalten die Abmessungen, das Gewicht, usw. aber auch seinen aktuellen Zustand, d. h. der gerade eingestellte Modus, die Frequenz, usw. Zum Verhalten gehört, dass das Radio einen Ton produziert, dass man die Lautstärke ändern kann, usw.

Die Vorstellung, dass Objekte aus Eigenschaften und Verhalten bestehen, ist für Dinge in der echten Welt ganz natürlich. Genauso können wir uns vorstellen, dass *Software* aus Objekten besteht, die Eigenschaften haben und miteinander interagieren.

Zum Beispiel könnten in einem Webshop (unter anderem) folgende Objekte vorkommen:

  - **Produkte:** Bestehen aus einem Namen, einer Beschreibung und einem Preis.

  - **Kunden:** Bestehen aus einem Username, einem (gehashten) Passwort und einer E-Mail-Adresse. Man kann den Username ändern, das Passwort zurücksetzen oder den Kunden deaktivieren.

  - **Warenkörbe:** Bestehen aus einer Liste von Produkten und gehören jeweils zu einem Kunden. Man kann Produkte hinzufügen oder entfernen oder den Inhalt des Warenkorbs kaufen.

Die gerade aktiven Objekte im laufenden Webshop-Programm kann man grafisch `darstellen`. Ein Teil davon könnte so aussehen:



Jedes Objekt wird als kleine Tabelle dargestellt, welche die Eigenschaften des Objekts enthält. Auf der linken Seite stehen die Namen der Eigenschaften, z. B. «Preis» und auf der rechten der Wert, der für dieses Objekt gilt, z. B. «140.00». Werte können einfache Typen wie Zahlen oder Strings sein, aber auch Verweise auf andere Objekte. Diese sogenannten *Referenzen* werden als Pfeile dargestellt. Zur Orientierung steht bei jedem Objekt noch dabei, von welcher Art es ist, z. B. «Produkt». Das Verhalten der Objekte wird hier nicht dargestellt.

Das kleine Objekt in der Mitte hat keine Eigenschaften mit Namen; es könnte sich um ein Array handeln.

#### Übung: Modellierung als Objekte

Damit Du Dich an die objektorientierte Denkweise gewöhnst, überlege Dir anhand von folgenden zwei Beispielen, welche Eigenschaften zu den Objekten gehören und, im zweiten Beispiel, wie die Objekte miteinander verbunden sind:

1.  Kommentare auf [www.20min.ch](https://www.20min.ch)

2.  Serien, Staffeln und Folgen auf einem Streaming-Dienst wie Netflix.

Zeichne jeweils ein paar Beispielobjekte auf. Die Zeichnung muss nicht hübsch sein, wichtig ist, dass die wesentlichen Informationen klar erkennbar sind. Für das [Webshop-Beispiel](#webshop) oben könnte ein handgezeichnetes Diagramm so aussehen:



**Mögliche Lösungen**

1.  

2.  

### 3\. Objekte und Klassen

Oft verwenden Programme mehrere Objekte der gleichen Art. Es kann zwar sein, dass von einer bestimmten Art von Objekt nur ein einziges gebraucht wird; zum Beispiel wird in einer Streaming-App wie YouTube immer nur ein Player-Objekt gebraucht. Viele Arten von Objekten, wie Videos, Kanäle, Playlists, usw. kommen aber mehrmals vor.

Mehrere Objekte der gleichen Art haben das gleiche Verhalten und die gleichen Eigenschaften, aber jedes hat seine eigenen Werte dafür. Im Webshop-Beispiel oben haben alle Produkt-Objekte einen Namen (ein String), eine Beschreibung (ebenfalls ein String) und einen Preis (eine Zahl). Man könnte auch sagen, alle Produkt-Objekte haben die gleiche *Struktur*, aber unterschiedliche *Inhalte*.

Um die Struktur von Objekten der gleichen Art nicht mehrmals beschreiben zu müssen, verwendet man in Java und in vielen anderen Programmiersprachen sogenannte *Klassen*, welche eine Art Vorlage für Objekte sind. Klassen definieren einerseits das Verhalten und andererseits die Namen und Typen der Eigenschaften der dazugehörigen Objekte, *aber nicht die konkreten Werte*.

Man kann sich Klassen als Baupläne für Objekte vorstellen. Mit dem gleichen Bauplan können beliebig viele Exemplare hergestellt werden:



Alle Exemplare, die mit demselben Bauplan erstellt wurden, haben grundsätzlich den gleichen Aufbau und die gleiche Funktionalität, aber sie können sich in der Ausgestaltung unterscheiden, z. B. in Farbe oder Grösse.

Die Unterscheidung zwischen einem Objekt und einer Klasse ist grundlegend. Kein Mensch, der ein Smartphone kaufen möchte, wäre mit einem Bauplan für ein Smartphone zufrieden. Und die [Schlacht von Hoth](https://www.youtube.com/watch?v=hyg_v54iphY) wäre anders verlaufen, wenn das Imperium statt fertigen Maschinen nur Baupläne in den Krieg geschickt hätte.

In Java braucht es zum Erstellen eines Objekts *immer* einen Bauplan. Als Nächstes lernst Du deshalb, wie Du Klassen schreibst und Objekte davon erstellen kannst.

### 4\. Attribute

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

#### Übung: Attribute definieren und verwenden

Kopiere die beiden Klassen `Module` und `HelloModules` [von oben](#HelloModuleExample) in Deine Entwicklungsumgebung und erweitere sie so, dass der Programmzustand am Ende der `main`-Methode so aussieht:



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

### 5\. Methoden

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

#### 5.1. Objektmethoden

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



#### 5.2. Exkurs zu Klassenmethoden (`static`)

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

#### 5.3. Methoden rufen Methoden auf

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



Man nennt solchen Code, der Objekte einer Klasse verwendet, übrigens *Client-Code*. Du kannst Dir das so vorstellen, dass die Klasse `Module` «Dienstleistungen» zur Verfügung stellt, z. B. die Methode `print`, und der Client-Code ist der «Kunde», der eine dieser Dienstleistung in Anspruch nimmt.

#### Übung: Programm mit Objektmethoden lesen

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

#### Übung: Objektmethoden schreiben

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

### 6\. Konstruktoren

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

#### 6.1. `this`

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

#### Übung: Konstruktoren lesen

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

#### 6.2. Initialisierung von Attributen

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

#### 6.3. Default-Konstruktor und Overloading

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

### 7\. Zusammenfassung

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

---

# W03-Objekte-Klassen – Basisaufgaben

## [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w03-objekte-klassen/basisaufgaben.html)

[**](basisaufgaben.pdf)

### 1\. Klassen: Struktur & Syntax

Wähle aus folgenden Code-Zeilen die richtigen aus, um eine Klasse für E‑Books zusammenzustellen, mit Titel, Autor und Seitenzahl. Titel und Autor sollen via Konstruktor-Parameter initialisiert werden und die Seitenzahl mit 0; eine Methode `format` gibt einen String in der Form `<Autor>: <Titel>` zurück.

Bringe die Code-Zeilen in die richtige Reihenfolge (zuerst Attribute, dann Konstruktor, dann Methode) und achte auf korrekte Einrückung.

### 2\. Klassen und Client-Code

Gegeben sei folgende Klasse:

``` rouge highlight nowrap
public class Movie {
    String title;
    int year;
    int length;          // minutes
    int currentPlayTime; // minutes

    public Movie(String title, int year, int length) {
        this.title = title;
        this.year = year;
        this.length = length;
    }

    public void play(int minutes) {
        if (minutes >= 0) {
            currentPlayTime = Math.min(currentPlayTime + minutes, length);
        }
    }

    public int timeLeft() {
        return length - currentPlayTime;
    }
}
```

Welche der folgenden Codestücke stellen gültigen (kompilierbaren) Client-Code für die Klasse `Movie` dar? Falls ein Codestück gültig ist, welche Ausgabe erzeugt es?

1.  ``` rouge highlight nowrap
    Movie.length = 60;
    Movie.currentPlayTime = 30;
    IO.println(Movie.timeLeft());
    ```

2.  ``` rouge highlight nowrap
    Movie matrix = new Movie("The Matrix", 1999, 136);
    matrix.play(120);
    IO.println(matrix.timeLeft());
    ```

3.  ``` rouge highlight nowrap
    Movie movie = new Movie("Inception", 2010, 148);
    movie = "Interstellar";
    IO.println(movie);
    ```

4.  ``` rouge highlight nowrap
    Movie darkKnight = new Movie("The Dark Knight", 2008, 152);
    darkKnight.play = 120;
    IO.println(darkKnight.timeLeft);
    ```

5.  ``` rouge highlight nowrap
    Movie m = new Movie("Back to the Future", 1985, 116);
    m = new Movie("Back to the Future II", 1989, 108);
    m = new Movie("Back to the Future III", 1990, 118);
    IO.println(m.title);
    ```

6.  ``` rouge highlight nowrap
    Movie oceans = new Movie();
    oceans.title = "Ocean’s Eleven";
    oceans.year = 2001;
    oceans.length = 116;
    IO.println(oceans.timeLeft());
    ```

7.  ``` rouge highlight nowrap
    Movie starWars = new Movie("Star Wars", 1977, -121);
    IO.println(starWars.timeLeft());
    ```

**Lösungen**

1.  **Ungültig:** Auf Attribute und Instanzmethoden kann man nicht über die Klasse zugreifen, sondern nur über ein bestimmtes Objekt.

2.  **Gültig.** Ausgabe: `16`.

3.  **Ungültig:** Die Variable `movie` hat den Typ `Movie`, deshalb kann man ihr auf der zweiten Zeile keinen String zuweisen.

4.  **Ungültig:** `play` ist eine Methode, kein Attribut, genauso `timeLeft`.

5.  **Gültig.** Ausgabe: `Back to the Future III`.

6.  **Ungültig:** Die Klasse `Movie` definiert einen Konstruktor mit drei Parametern, deshalb kann man mittels `new Movie()` kein Objekt erzeugen.

7.  **Gültig.** Die Klasse `Movie` gibt nicht vor, welche Werte für `length` legal sind. Wie das geht, wirst Du später im Semester sehen. Ausgabe: `-121`.

### 3\. Objektmethode schreiben

Schreibe auf Papier oder in einem einfachen Texteditor eine `format`-Methode für die Klasse `Movie` oben, sodass folgender Client-Code kompiliert:

``` rouge highlight nowrap
Movie empire = new Movie("The Empire Strikes Back", 1980, 124);
empire.play(118);
IO.println(empire.format());
```

und die Ausgabe wie folgt aussieht:

``` nowrap
The Empire Strikes Back (1980): 6 minutes left
```

Kopiere die `Movie`-Klasse und Deine `format`-Methode anschliessend in Deine IDE, füge eine `main`-Methode hinzu und überprüfe, ob alles wie gewünscht funktioniert.

**Lösung**

``` rouge highlight nowrap
public String format() {
    return title + " (" + year + "): " + timeLeft() + " minutes left";
}
```

Beachte den Aufruf `timeLeft()`, der eine weitere Methode desselben Objekts aufruft (also auf `this`).

### 4\. Overloading

Gegeben seien folgende Methoden. (Diese sind `static`, d. h. sie gehören zu keinem Objekt, sondern funktionieren für sich alleine.)

``` rouge highlight nowrap
public static void foo(int a) {
    IO.println(a);
}

public static void foo(double a, double b) {
    IO.println(a + "," + b);
}

public static void foo() {
    IO.println("foo");
}
```

Bestimme für folgende Aufrufe, ob sie gültig sind und welche Ausgabe sie erzeugen.

1.  `foo(23);`

2.  `foo(2.5,-0.5);`

3.  `foo(4,10);`

4.  `foo(1,2,3);`

5.  `foo();`

6.  `foo(12.0);`

7.  `foo(3.5,0);`

8.  `foo("foo");`

**Lösungen**

1.  `23`

2.  `2.5,-0.5`

3.  `4.0,10.0`

4.  ungültig: keine Version der Methode `foo` mit drei Parametern vorhanden

5.  `foo`

6.  ungültig: keine Version der Methode `foo` mit einem einzelnen `double`-Parameter vorhanden

7.  `3.5,0.0`

8.  ungültig: keine Version der Methode `foo` mit einem einzelnen `String`-Parameter vorhanden

### 5\. Objekte und Referenzen

Gegeben sei wieder die `Movie`-Klasse oben und folgender Client-Code:

``` rouge highlight nowrap
Movie m1 = new Movie("Toy Story", 1995, 81);
Movie m2 = new Movie("Up", 2009, 96);
Movie m3 = m2;

m1.play(30);
m2.play(30);
m3.play(30);

IO.println(m1.timeLeft());
IO.println(m2.timeLeft());
IO.println(m3.timeLeft());
```

1.  Zeichne ein Diagramm, das alle Variablen, Werte, Objekte und Referenzen zeigt, nachdem die ersten drei Codezeilen ausgeführt wurde. Stelle die Elemente wie im [Lernprogramm](lernprogramm.html#object-diagram-hand-drawn) gezeigt dar. (Strings kannst Du als einfache Werte darstellen.)

2.  Welche Ausgabe erzeugt der obige Code?

**Lösungen**

1.  
    
    Entscheidend ist der Zusammenhang der Variablen `m2` und `m3`: Diese zeigen nicht auf zwei verschiedene Objekte, sondern enthalten Referenzen, die auf dasselbe Objekt zeigen. Man sieht leicht, wie viele verschiedene `Movie`-Objekte es in diesem Programm gibt, indem man die Aufrufe zu `new Movie(…​)` zählt: nur zwei.

2.  ``` nowrap
    51
    36
    36
    ```

Da `m2` und `m3` zwei gleiche Referenzen enthalten, wird die Methode `play` zweimal auf dasselbe Objekt aufgerufen. Und anschliessend auch die Methode `timeLeft`.

### 6\. Objekt- und Klassenmethoden

Das folgende Programm lässt sich nicht kompilieren. Erkläre, was das Problem ist.

Es gibt drei verschiedene Möglichkeiten, mit jeweils einer kleinen lokalen Änderung das Programm lauffähig zu machen. Findest Du alle drei?

``` rouge highlight nowrap
class Mystery {
    static void main() {
        reveal();
    }

    void reveal() {
        int r = 10_000;
        int count = 0;
        for (int x = -r; x <= r; x++) {
            for (int y = -r; y <= r; y++) {
                if (x * x + y * y <= r * r) {
                    count++;
                }
            }
        }
        IO.println((double) count / (r * r));
    }
}
```

**Lösung**

Die *statische* Methode `main` wird ausgeführt, ohne dass dafür ein `Hello`-Objekt erzeugt wird. Deswegen kann die *Objektmethode* `reveal` nicht einfach aufgerufen werden. Es fehlt das Objekt, auf dem diese Methode ausgeführt werden könnte.

Auf folgende drei Arten lässt sich das reparieren:

1.  `static void reveal() {`  
    macht `reveal` ebenfalls zur Klassenmethode.

2.  `void main() {`  
    macht `main` zur Objektmethode, die dann auf einem implizit erzeugten Objekt ausgeführt wird, mit `reveal` als Objektmethode.

3.  `Mystery m = new Mystery(); m.reveal();`  
    Die `main`-Methode erzeugt ein eigenes `Mystery`-Objekt.

---

# W03-Objekte-Klassen – Vertiefungsaufgaben

## [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w03-objekte-klassen/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

### 1\. Von prozedural zu objektorientiert

Im Package `….stepstats` in der Code-Vorlage für diese Woche (siehe [Index-Seite](index.html)) findest Du ein fertiges Programm, das Schrittdaten vom User einliest und auswertet. Bisher ist das Programm \_prozedural geschrieben, d. h. es werden keine Objekte (von eigenen Klassen) erstellt. Deine Aufgabe ist es, dieses Programm *objektorientiert* umzuschreiben.

1.  Führe das Programm einmal aus und lies den Code in den beiden Klassen `StepTracker` und `StepStatistics` durch. Beantworte folgende Fragen:
    
    1.  Weshalb gibt `computeStatistics` wohl ein `double`-Array zurück? (Gehe davon aus, dass die Autorin oder der Autor des Programms nicht wusste, wie man objektorientiert programmiert.)
    
    2.  Weshalb ist es problematisch, die Resultate von `computeStatistics` als `double`-Array zurückzugeben? Überlege aus der Sicht vom Client-Code; es gibt mindestens zwei Gründe.
    
    **Lösungen**
    
    1.  Die Methode produziert vier Resultate, aber Methoden können nur einen einzigen Rückgabewert haben. Diese Einschränkung wird hier mit einem Array umgangen. Die vier Resultate haben unterschiedliche Typen, `int` und `double`; da man `int`-Werte ohne Verlust in `double`-Werte umwandeln kann, aber nicht umgekehrt, werden alle Resultate als `double` zurückgegeben.
    
    2.  Die Verwendung von einem Array ist aus zwei Gründen problematisch: Erstens ist beim Lesen bzw. Schreiben vom Client-Code nicht klar, was die einzelnen Elemente im Array bedeuten (und wie viele Elemente überhaupt vorhanden sind). Und zweitens müssen gewisse Werte, die eigentlich `int`s sind, aber als `double`s zurückgegeben werden, vom Client-Code wieder zu `int`s gecastet werden. Das ist fehleranfällig und kompliziert.

2.  Schreibe die Klasse `StepStatistics` um, sodass sie objektorientiert ist und die Probleme oben gelöst werden. Sie soll folgendermassen verwendet werden können:
    
    ``` rouge highlight nowrap
    StepStatistics stats = new StepStatistics(steps, goal);
    int successDays = stats.successDays;
    double avgSteps = stats.averageSteps;
    int min = stats.minSteps;
    int max = stats.maxSteps;
    ```
    
    Die Berechnungen werden also im Konstruktor von `StepStatistics` durchgeführt und anschliessend kann man über die Attribute auf die Resultate zugreifen.

3.  Passe den Client-Code in `StepTracker` an, sodass er mit der neuen Version von `StepStatistics` funktioniert. Überprüfe, dass das Programm wieder gleich funktioniert wie zuvor.

### 2\. Energy Meter

Um das Programmieren von Objektmethoden zu üben, implementierst Du in dieser Aufgabe eine kleine Komponente, die in einem Adventure-Spiel verwendet werden könnte: einen *Energy-Meter*, der einen Player-Zustand wie Leben, Magie oder Ausdauer verwaltet. Ein bekanntes Beispiel ist der Magic-Meter in verschiedenen Zelda-Spielen:



Es bietet sich an, den Zustand des Meters (Kapazität und aktueller Füllstand) zusammen mit Zugriffsmethoden wie `fill` und `consume` in ein Objekt zu packen. So kann man an *einem* Ort im Programm definieren, wie der Energy-Meter funktioniert, z. B. in einer `EnergyMeter`-Klasse, und die verschiedenen Teile des Programms, die den Energy-Meter verwenden, können sich auf die Implementation dieser Klasse verlassen.

Um die Aufgabe überschaubar zu halten, implementierst Du nur die `EnergyMeter`-Klasse selbst, nicht ein komplettes Adventure-Spiel.😉 Der einzige Client-Code der Klasse sind die vorgegebenen Unit-Tests.

1.  Ergänze die `EnergyMeter`-Klasse im Package `….energymeter` um folgende Elemente. Den Konstruktor und die Methoden kannst Du vorerst noch leer lassen (bzw. mit einem Dummy-`return`).
    
    <table>
    <thead>
    <tr class="header">
    <th>Element</th>
    <th>Art</th>
    <th>Parameter</th>
    <th>Rückgabetyp</th>
    </tr>
    </thead>
    <tbody>
    <tr class="odd">
    <td><p><code>capacity</code></p></td>
    <td><p>Attribut</p></td>
    <td><p>—</p></td>
    <td><p>—</p></td>
    </tr>
    <tr class="even">
    <td><p><code>level</code></p></td>
    <td><p>Attribut</p></td>
    <td><p>—</p></td>
    <td><p>—</p></td>
    </tr>
    <tr class="odd">
    <td><p><code>EnergyMeter</code></p></td>
    <td><p>Konstruktor</p></td>
    <td><p>Kapazität (<code>double</code>)</p></td>
    <td><p>—</p></td>
    </tr>
    <tr class="even">
    <td><p><code>fill</code></p></td>
    <td><p>Methode</p></td>
    <td><p>Energie (<code>double</code>)</p></td>
    <td><p><code>void</code></p></td>
    </tr>
    <tr class="odd">
    <td><p><code>consume</code></p></td>
    <td><p>Methode</p></td>
    <td><p>Intensität (<code>double</code>),<br />
    Dauer (<code>double</code>)</p></td>
    <td><p><code>void</code></p></td>
    </tr>
    <tr class="even">
    <td><p><code>percentFull</code></p></td>
    <td><p>Methode</p></td>
    <td><p>keine</p></td>
    <td><p><code>double</code></p></td>
    </tr>
    </tbody>
    </table>

2.  Die vorgegebenen Unit-Tests in `EnergyMeterTest` sind zu Beginn auskommentiert; da die `EnergyMeter`-Klasse leer war, hättest Du sonst lautet Compile-Fehler im Projekt gehabt. Kommentiere die Tests ein und überprüfe, dass sie nun kompilieren. Wenn nicht, behebe die Probleme, indem Du die `EnergyMeter`-Klasse anpasst.

3.  Studiere die Tests und notiere Dir das erwartete Verhalten für den Konstruktor und die Methoden von `EnergyMeter`. Implementiere anschliessend alles so, dass die Tests erfolgreich sind.
    
    Die Tests prüfen zum Teil, dass eine Methode eine *Exception* wirft, wenn sie mit ungültigen Parametern aufgerufen wird (siehe Tests mit `assertThrows`). Eine Exception ist ein Fehler-Objekt, das die normale Programmausführung abbricht und eine Fehlermeldung liefert - nützlich, wenn eine Methode mit Werten aufgerufen wird, die sie nicht sinnvoll verarbeiten kann. Verwendet um eine `IllegalArgumentException` zu werfen folgendes Code-Snippet:
    
    ``` rouge highlight nowrap
    if (/* ungültiger Parameter */) {
        throw new IllegalArgumentException(/* Fehlermeldung */);
    }
    ```

### 3\. To-do-App

In dieser Aufgabe programmierst Du eine Konsolen-Applikation, welche es Dir erlaubt, To-dos zu notieren, aufzulisten und als erledigt zu markieren. Die To-dos modellierst Du als Objekte einer Klasse `Task`. Die Applikation soll am Ende so funktionieren:



Entwerfe das Programm so, dass z. B. nach folgenden vier Eingaben:

``` nowrap
add Waschen
add Lernen
add Einkaufen
mark done 0
```

folgende Objekte vorhanden sind:



Das Grundgerüst, welches die Befehle vom User einliest und parst, ist im Package `….todo` bereits vorhanden. Deine Aufgabe ist es, die `Task`-Klasse zu implementieren, in `ToDoApp` ein Array für `Task`-Objekte zu erstellen und drei vorgegebene Methoden zu implementieren. Folge dazu den `// TODO`s im Programm und beachte die Methodenkommentare, welche Dir Hinweise darauf geben, was die Methoden tun sollen.

---

# W03-Objekte-Klassen – challenge-aufgaben

## [Challenge-Aufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w03-objekte-klassen/challenge-aufgaben.html)

[**](challenge-aufgaben.pdf)

### 1\. Pong

In dieser Aufgabe baust Du den Klassiker [Pong](https://de.wikipedia.org/wiki/Pong) von 1972 nach:



Das Spiel besteht aus Bällen (zu Beginn nur aus einem) und aus zwei Playern, welche je einen vertikalen Balken kontrollieren und versuchen, den Ball im Spiel zu halten. Wenn der Ball das Spiel seitlich verlässt, erhält der gegenüberliegende Player einen Punkt. Wenn der Ball hingegen die Wände oben und unten oder einen Player-Balken berührt, prallt er ab. Um den Spielzustand zu verwalten, bietet es sich an, Bälle und Player(‑Balken) als *Objekte* zu modellieren.

Für das User-Interface kommt eine einfache [GUI-Bibliothek](https://github.com/rolve/gui) zum Zug, welche eine Reihe von Methoden bietet, um Grafiken in ein Fenster zu zeichnen und um Input von Maus und Tastatur aufzunehmen. Dieselbe Code-Vorlage, die Du für die Vertiefungsaufgaben verwendet hast, enthält im Package `….pong` bereits etwas Code, der ein Fenster öffnet und eine einfache Spielschleife implementiert.

**Dokumentation der GUI-Bibliothek**

Die Dokumentation für die GUI-Bibliothek findest Du hier: [Interface Gui](https://gui.pages.fhnw.ch/gui/apidocs/ch/trick17/gui/Gui.html). Du kannst diese auch direkt in Deine IDE einbinden, indem Du die Sources und/oder Dokumentation vom Maven-Repository herunterlädst. In IntelliJ verwendest Du dazu folgendes Menü im Maven-Bereich rechts oben:



Wenn Du nun mit der Maus auf einen GUI-Typ oder eine GUI-Methode hoverst oder kbd:\[Ctrl+Q\] drückst, wird die Dokumentation angezeigt:



1.  Lies kurz den vorhandenen Code in der Klasse `PongGame` durch und prüfe, dass das Programm läuft. Es sollte ein Fenster mit einem Rechteck und einem Kreis erscheinen.
    
    Erstelle zwei Klassen `Player` und `Ball`. Ein Player hat eine \\((p\_x, p\_y)\\)-Position (in Pixel), eine Balkenlänge und einen Punktestand. Ein Ball hat ebenfalls eine Position und zusätzlich eine \\((v\_x, v\_y)\\)-Geschwindigkeit (in Pixel pro Spielschritt).
    
    Ergänze dann den Code in `PongGame`, dass er zwei `Player`-Objekte und ein `Ball`-Objekt erstellt, diese sinnvoll initialisiert und in Variablen speichert. Der Ball soll zu Beginn des Spiels in der Mitte starten und eine zufällige Geschwindigkeit haben. Beachte, dass (bei ausreichender Rechenleistung) ungefähr 50 Spielschritte pro Sekunde ausgeführt werden (50 FPS).

2.  Ergänze den Code unten in der Spielschleife in `PongGame` so, dass Ball und Balken angezeigt werden. Die Dinge bewegen sich zwar noch nicht, aber Du solltest sehen, ob die Startpositionen und Grössen stimmen.

3.  Ergänze den Code oben in der Spielschleife, sodass sich die Balken entsprechend den Tastatureingaben bewegen und auch der Ball sich entsprechend seiner Geschwindigkeit bewegt (noch ohne Kollisionen). Starte das Programm und überprüfe, ob sich Balken und Ball wie erwartet bewegen.

4.  Fange jetzt die Kollisionen des Balls und der Balken mit den Wänden oben und unten ab. Für den Ball gilt «Einfallswinkel = Ausfallswinkel»; da die Wände genau horizontal sind, ändert sich hier nur die \\(y\\)-Komponente der Geschwindigkeit. Bei den Player-Balken soll einfach sichergestellt werden, dass sie das Spielfeld nicht verlassen können.

5.  Stelle die Grundversion des Spiels fertig, indem Du auch Kollisionen zwischen Ball und Balken abfängst. Wenn der Ball eine Seitenwand berührt, gibt es einen Punkt für den gegenüberliegenden Player und der Ball startet von Neuem in der Mitte des Feldes. Um den Punktestand zu zeichnen, kannst Du die `drawString`- oder `drawStringCentered`-Methode von `Gui` verwenden.

6.  Erweitere das Spiel zum Schluss so, dass mehrere Bälle gleichzeitig im Spiel sind. Immer nach einer bis zwei Sekunden soll ein neuer Ball hinzukommen; entfernt wird er, sobald er das Spielfeld verlässt. Verwende dafür ein `Ball`-Array, welches eine maximale Anzahl Bälle speichert. Überlege Dir, wie Du die Bälle im Array am besten verwaltest, sodass das Hinzufügen und Entfernen von Bällen effizient funktioniert. Findest Du eine nützliche Invariante, welche Du während des Spiels aufrechterhalten kannst?
