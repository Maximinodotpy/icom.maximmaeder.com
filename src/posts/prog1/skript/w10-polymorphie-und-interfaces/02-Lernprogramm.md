# [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w10-polymorphie-und-interfaces/lernprogramm.html)

[**](lernprogramm.pdf)

## 1\. Motivation

In dieser Woche starten wir mit dem dritten und letzten Bogen des Moduls: *gemeinsam Lösungen programmieren*. Betrachte dazu folgendes Bild, das die Grössen der Softwaresysteme visualisiert, welche involviert sind, wenn Du diesen Text auf der Unterrichtsseite liest:

![software size](../_original/w10-polymorphie-und-interfaces/resources/software-size.png)

**🤓 Genau genommen …**

Die konkreten Zahlen aus der Grafik oben:

| Software                           | Code-Umfang                                                                            |
| ---------------------------------- | -------------------------------------------------------------------------------------- |
| Jekyll                             | [21'000 Zeilen](https://openhub.net/p/jekyll/analyses/latest/languages_summary)        |
| GitLab                             | [4.6 Millionen Zeilen](https://openhub.net/p/gitlab/analyses/latest/languages_summary) |
| Browser, z. B. Firefox             | [33 Millionen Zeilen](https://openhub.net/p/firefox/analyses/latest/languages_summary) |
| Betriebssystem, z. B. Android      | [11 Millionen Zeilen](https://openhub.net/p/android/analyses/latest/languages_summary) |
| Betriebssystem-Kernel, z. B. Linux | [37 Millionen Zeilen](https://openhub.net/p/linux/analyses/latest/languages_summary)   |
| CPU-Firmware, z. B. von Intel      | [1.5 Millionen Zeilen](https://news.ycombinator.com/item?id=15580345)                  |

Während man sich über Zahlen immer streiten kann, ist die Grössenordnung klar: Ein Softwaresystem mit mehreren Millionen Zeilen Code kann unmöglich von einer einzigen Person alleine entwickelt werden (zumindest nicht in nützlicher Zeit). Die Arbeit muss aufgeteilt werden – auf verschiedene Personen, Teams oder sogar Organisationen. In unserem letzten Bogen lernst Du einige grundlegende Denkweisen, Konzepte und Techniken kennen, die das ermöglichen.

### Diskussion: Softwaregrösse für Menschen & KI

Machen wir kurz einen Schritt zurück: Wäre es in der heutigen Zeit nicht vielleicht doch möglich, dass eine einzige Person – mit modernen Hilfsmitteln – einen kompletten Browser oder ein ganzes Betriebssystem wie Android entwickelt? KI-Agenten generieren doch Code um ein Vielfaches schneller als Menschen?

Mach Dir dazu kurz Gedanken oder (wenn verfügbar) diskutiere mit Deinen Mitstudierenden.

### 1.1. Komplexität & Information Hiding

Vielleicht bist Du auf folgenden Gedanken gestossen: Der einschränkende Faktor beim Entwickeln eines grossen Softwaresystems ist nicht per se die Geschwindigkeit, mit der Code geschrieben oder generiert wird, sondern das *Verständnis* des Systems. Oder anders gesagt: Das Problem ist nicht der Umfang der Software, sondern die *Komplexität* (die aber natürlich vom Umfang abhängt). Wenn die Komplexität das Verständnis übersteigt, dann können keine sinnvollen Änderungen oder Erweiterungen mehr vorgenommen werden, egal wie schnell man «tippen» kann.

Kein Mensch kann beliebig viele Details aufs Mal im Kopf haben. Und bei generativer KI ist es genau das Gleiche: KI-Modelle haben ein sogenanntes [*Kontextfenster*](https://www.ibm.com/think/topics/context-window), also eine maximale Menge an Information, die sie gleichzeitig berücksichtigen können. Die Grösse des Kontextfensters ist zwar in den letzten Jahren stark gewachsen und beträgt mittlerweile mehrere Zehntausend, Hunderttausend oder sogar Millionen *Tokens* (Worte oder Wortteile). Aber der Kontext ist begrenzt und grössere Kontextfenster sind mit höheren Kosten und [niedrigerer Genauigkeit](https://arxiv.org/abs/2307.03172) verbunden.

Das bedeutet: Ob mit oder ohne KI, die Aufteilung eines Softwaresystems muss so gemacht werden, dass die Arbeit in einem Teil des Systems *nicht das Verständnis des ganzen Rests* voraussetzt. Stattdessen müssen die verschiedenen Teile so gestaltet werden, dass sie möglichst viel Komplexität verbergen und von aussen gesehen nur eine relativ kleine «Oberfläche» haben, die man verstehen muss, um damit interagieren zu können. Dieses Prinzip heisst *Information Hiding*.

Eine Art von Information Hiding kennst Du schon: Datenkapselung. Du erinnerst Dich vielleicht an folgende Analogie aus [Woche 4](../w04-objekte-verbinden-kapseln/lernprogramm.html#encapsulation):

![encapsulation radio](../_original/w04-objekte-verbinden-kapseln/resources/encapsulation-radio.png)

Der interne Aufbau einer Klasse (des Radios) ist `private`, nur eine ausgewählte Menge von Methoden (Knöpfe, Schalter, etc.) sind `public`. Als «Client» der Klasse (des Radios) musst Du nur das von aussen sichtbare Verhalten der `public`-Methoden verstehen, um mit dem Objekt interagieren zu können, die restliche Komplexität braucht Dich nicht zu kümmern.

### 1.2. Arbeitsteilung mittels Schnittstellen

Der Schlüssel zum Bauen von komplexen Softwaresystemen ist also die Aufteilung in verschiedene *Komponenten* und die Trennung der «Oberfläche» und dem «Inhalt» einer Komponente. Oder in Fachbegriffen: Die Trennung von *Schnittstelle* und *Implementation*. Die Schnittstelle definiert, welche Interaktionsmöglichkeiten eine Komponente bietet, die Implementation definiert, wie die (eine Seite der) Interaktion umgesetzt wird.

Der Begriff «Schnittstelle» ist treffend: An einer solchen Stelle wird das System in zwei Teile «geschnitten». Wenn der Schnitt sauber gemacht ist, entstehen dadurch *zwei* Oberflächen, die aufeinander passen:

![cut object](../_original/w10-polymorphie-und-interfaces/resources/cut-object.png)

Und wie beim Schneiden eines physischen Objekts entstehen je nach Schnitt grössere oder kleinere Oberflächen. Beim Schneiden von Softwaresystemen möchte man grundsätzlich möglichst kleine Oberflächen, denn damit minimiert man die Komplexität, welche die andere Seite verstehen muss:

![small cut large cut](../_original/w10-polymorphie-und-interfaces/resources/small-cut-large-cut.png)

Die Analogie mit dem Schneiden von physischen Objekten hat aber einen Haken: Beim arbeitsteiligen Entwickeln von Software muss der Schnitt gemacht werden, *bevor das System fertig ist*, ansonsten wäre die Arbeit ja schon erledigt (zumindest zum Teil). Bei der Softwareentwicklung ist es also nicht so, dass man ein fertiges «Ding» schneiden kann und dadurch *automatisch* zwei Teile erhält, die aufeinander passen. Stattdessen beginnt man oft auf zwei Seiten zu bauen und *muss darauf hinarbeiten*, dass die beiden fertigen Teile am Schluss aufeinander passen:

![interface construction](../_original/w10-polymorphie-und-interfaces/resources/interface-construction.png)

Das ist ähnlich wie beim Bau eines Tunnels: Man beginnt von beiden Seiten zu bohren und die Ingenieurinnen und Ingenieure sind dafür verantwortlich, dass man sich in der Mitte trifft.

Arbeitsteilung in der Softwareentwicklung bringt (unter anderem) folgende Herausforderungen mit sich:

1.  Verschiedene Parteien müssen sich auf Schnittstellen einigen.

2.  Schnittstellen müssen präzise definiert sein, damit beide Parteien sie gleich verstehen. Die höchstmögliche Präzision wird durch *formale* Definitionen erreicht, aber solche sind nicht immer möglich oder praktikabel.

3.  Je nach Arbeitsteilung wird zuerst an der einen oder der anderen Seite von einer Schnittstelle oder an beiden Seiten gleichzeitig gearbeitet.

Betrachte als konkretes Beispiel die Übung mit der [SortDemo](../w02-dekomposition_und_invarianten/vertiefungsaufgaben.html#sort-demo) aus Woche 2. Dort haben die Dozierenden ein Programm zur Visualisierung von Sortieralgorithmen entwickelt, und Du hast verschiedene Sortieralgorithmen implementiert. Das ist auch eine Art von Arbeitsteilung, wenn auch mit anderer Motivation. Die beiden Komponenten interagieren über eine Schnittstelle, die sich wie folgt illustrieren lässt:

![interface sortdemo](../_original/w10-polymorphie-und-interfaces/resources/interface-sortdemo.png)

Ein wichtiger Teil einer Schnittstelle sind die Operationen, die auf beiden Seiten der Schnittstelle zur Verfügung stehen; in diesem Fall können wir das als Sammlung von Methodensignaturen darstellen. Zur Schnittstelle gehören aber nicht nur Signaturen, d. h. Namen und Typinformationen, sondern auch Beschreibungen vom *Verhalten* der Methoden. Zum Beispiel musstest Du beim Schreiben der Sortieralgorithmen wissen, was gültige Argumente für `less` und `swap` sind (`0` bis `size() - 1`).

Um den Überblick über verschiedene Aufrufe zu bekommen, hilft es oft ein einfaches Sequenzdiagramm aufzuzeichnen. Für das SortDemo könnte das so aussehen:

![interface sortdemo sequence diagram](../_original/w10-polymorphie-und-interfaces/resources/interface-sortdemo-sequence-diagram.png)

Du kannst Dir Softwareschnittstellen ziemlich genau so vorstellen wie physische Schnittstellen wie USB oder HDMI:

![interface hdmi](../_original/w10-polymorphie-und-interfaces/resources/interface-hdmi.png)

Verschiedene Gerätehersteller einigen sich auf einen Standard, zum Beispiel den [HDMI-Standard](https://de.wikipedia.org/wiki/High_Definition_Multimedia_Interface#Geschichte). Anschliessend (nachher\!) können sie Geräte bauen, die miteinander kompatibel sind, ohne dass sie wissen müssen, wie die Geräte der anderen Hersteller intern funktionieren. Sie müssen diesen anderen Hersteller nicht einmal kennen.

Dieses Thema wird uns für den Rest des Semesters beschäftigen. Heute lernst Du in einem ersten Schritt, wie Du die Trennung von Schnittstelle und Implementation im Kleinen umsetzt. Insbesondere lernst Du, wie Du mittels Java-*Interfaces* eine Komponente so programmierst, dass sie mit Objekten von unterschiedlichsten Klassen arbeiten kann. Eine solche «Mehrfachverwendung» wird häufig benötigt, so auch bei der SortDemo-Übung, wo die Visualisierung mit beliebigen Sortieralgorithmen funktioniert, die sich alleine mit Vergleichen und Vertauschen zweier Elemente formulieren lassen.

## 2\. Über Schnittstellen nachdenken

Um die Denkweise hinter Schnittstellen zu üben, betrachte als Erstes zwei Programmierprobleme, die in zwei durch eine Schnittstelle getrennte Komponenten aufgeteilt werden sollen.

### Übung: Maps-Applikation

In einer *Google-Maps*-ähnlichen Applikation sollen verschiedene *Features* auf einer Karte angezeigt werden. Features sind zum Beispiel Städte, Seen oder Berge. Wenn man mit der Maus über ein Feature fährt, sollen zusätzliche Informationen angezeigt werden (z. B. Name, Höhe, Einwohnerzahl, etc.) und die Darstellung kann sich ändern:

![map](../_original/w10-polymorphie-und-interfaces/resources/map.png)

Die Applikation soll zum einen aus einer GUI-Bibliothek bestehen, welche grundlegende Zeichenbefehle bereitstellt und sich um das Handling von Input-Events kümmert. Zum andern soll die konkrete Darstellung und das genaue Verhalten der verschiedenen Features aber getrennt von der GUI-Bibliothek implementiert werden. Insbesondere sollen neue Feature-Typen hinzugefügt werden können, ohne dass die GUI-Bibliothek geändert werden muss:

![interface map features](../_original/w10-polymorphie-und-interfaces/resources/interface-map-features.png)

Entwerfe eine Schnittstelle zwischen der GUI-Bibliothek und den Feature-Objekten. Überlege konkret auf der Ebene von Methoden: Welche Methoden muss die GUI-Bibliothek auf den Feature-Objekten aufrufen können und umgekehrt? Welche Parameter und Rückgabetypen haben diese Methoden und gibt es spezielle [Pre- oder Postconditions](../w04-objekte-verbinden-kapseln/lernprogramm.html#pre-postconditions), die beachtet werden müssen?

Du erkennst hier wiederkehrende Elemente beim Software-Entwurf:

1.  Überlege, aus welchen Bestandteilen Dein Programm bestehen soll oder in welche es sich zerlegen lässt. Oft geben Anwendungsszenarien oder eine Aufteilung auf ganz verschiedene Entwicklungsorganisationen hier Hinweise.

2.  Überlege und beschreibe, wofür die einzelnen Bestandteile zuständig oder verantwortlich sein sollen.

3.  Überlege, wie die Bestandteile zusammenarbeiten müssen, um *gemeinsam* die Aufgabe des Programms zu erfüllen. Welche Bestandteile müssen wann, welche anderen aktivieren? Welche Informationen müssen sie dabei mitgeben? Welche Resultate müssen dabei herauskommen?
    
    Notiere dafür geeignete Methoden-Aufrufe.

### Übung: Parking-System

In einer Software für Parkhäuser sollen verschiedene Typen von Parkkarten abgebildet werden. Die verschiedenen Parkkartentypen entsprechen unterschiedlichen Preismodellen. Zum Beispiel gibt es Einzelkarten, mit welchen man einfach einen bestimmten Tarif pro Minute bezahlt. Bei Gruppenkarten, die von mehreren Personen geteilt werden können, wird auch pro Minute bezahlt, aber der Tarif ist höher, abhängig von der Anzahl Personen. Abos erlauben unbegrenztes Parkieren für einen fixen Monatsbetrag.

Die Software soll aus einer Klasse `ParkingSystem` bestehen, welche die Verwaltung der Parkkarten übernimmt und immer am Ende eines Monats den Gesamtumsatz berechnet. Die Preisberechnung der verschiedenen Parkkartentypen soll aber getrennt von `ParkingSystem` implementiert werden, sodass neue Parkkartentypen hinzugefügt werden können, ohne dass `ParkingSystem` geändert werden muss:

![interface parking](../_original/w10-polymorphie-und-interfaces/resources/interface-parking.png)

Entwerfe auch für diese Software eine Schnittstelle zwischen `ParkingSystem` und den Parkkarten-Objekten.

## 3\. Polymorphie & Interfaces

### 3.1. Trennung von Schnittstelle und Implementation programmieren?

Wenn einmal klar ist, wie eine Schnittstelle zwischen zwei Komponenten aussehen soll, wie setzt Du «den Schnitt» auf der Programmierebene um? Damit eine Arbeitsteilung möglich ist, muss die Umsetzung es erlauben, dass zwei Parteien möglichst unabhängig voneinander auf beiden Seiten der Schnittstelle arbeiten können.

In bestimmten Fällen ist das ganz einfach. Du könntest zum Beispiel die Schnittstelle als «Klassenskelett» formulieren, also als Klasse mit leeren `public`-Methoden (und z. B. präzis formulierten Pre- und Postconditions). Die eine Partei kann dann Code schreiben, der diese Klasse verwendet, während die andere Partei die Methoden der Klasse «ausfüllt» (und evtl. durch weitere `private`-Elemente ergänzt). Solange nichts an den Signaturen der `public`-Methoden geändert wird, und die Pre- und Postconditions eingehalten werden, passen die beiden fertigen Teile am Schluss zusammen.

Genau so haben wir das zum Beispiel in der Übung [Text-Analyse](../w08-collections-iteratoren/vertiefungsaufgaben.html#text-analysis) aus Woche 8 gemacht: Die Dozierenden haben die Klasse `TextAnalyzer` und das Klassenskelett für `WordCounter` vorgegeben, und Du hast die Methoden ausgefüllt:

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

Dieser Ansatz funktioniert allerdings nur eingeschränkt. In diesem Beispiel gibt es eine 1:1-Beziehung zwischen der Schnittstelle von `WordCounter` und der Implementation. In den beiden Beispielen aus der [Übung: Maps-Applikation](#maps-app-exercise) und der [Übung: Parking-System](#parking-system-exercise) ist das hingegen nicht der Fall: Es gibt *eine Schnittstelle* zwischen dem GUI und den Feature-Objekten, aber *mehrere Typen von Features*. Und es gibt eine Schnittstelle zwischen `ParkingSystem` und den Parkkarten-Objekten, aber mehrere Typen von Parkkarten. Auch beim SortDemo war es so: Es gab eine Schnittstelle zwischen Visualisierung und Sortieralgorithmen, aber Du hast mehrere Sortieralgorithmen implementiert:

![interface sortdemo implementations](../_original/w10-polymorphie-und-interfaces/resources/interface-sortdemo-implementations.png)

Betrachte als konkretes Beispiel das Parking-System. Ein Skelett für Parkkarten-Objekte könnte so aussehen:

``` rouge highlight nowrap
public class ParkingCard {
    // record parking time for every visit
    public void park(int minutes) {
        // TODO
    }

    // cost accumulated since last reset
    public double cost() {
        // TODO
        return 0.0;
    }

    // reset accumulation of parking time (called at end of month)
    public void reset() {
        // TODO
    }
}
```

Und ein Ausschnitt aus `ParkingSystem` so:

``` rouge highlight nowrap
public class ParkingSystem {
    private final HashMap<Integer, ParkingCard> cards = new HashMap<>();

    // ...

    public double calculateRevenueAndReset() {
        double revenue = 0.0;
        for (ParkingCard card : cards.values()) {
            revenue += card.cost();
            card.reset();
        }
        return revenue;
    }
}
```

Damit ist das Problem offensichtlich: Es gibt nur *eine* Klasse `ParkingCard`, die von `ParkingSystem` verwendet wird, d. h. alle Parkkarten-Objekte müssen von dieser Klasse sein. Mehrere (voneinander unabhängige\!) Parkkarten-Typen sind damit nicht umsetzbar.

### 3.2. Duck-Typing

Beachte, dass wir es hier mit einem Problem zu tun haben, das nicht für alle Programmiersprachen gilt. In *statisch typisierten* Sprachen wie Java (und C++, C\#, Go, Rust, etc.) hat jede Variable einen festen Typ, der zur Compile-Zeit bekannt sein muss. In *dynamisch typisierten* Sprachen wie JavaScript oder Python ist das nicht der Fall; in Python könnte man zum Beispiel so etwas schreiben:

``` rouge highlight nowrap
class ParkingSystem:
    def __init__(self):
        self.cards = {}

    # ...

    def calculate_revenue_and_reset(self):
        revenue = 0.0
        for card in self.cards.values():
            revenue += card.cost()
            card.reset()
        return revenue
```

Die Python-Version von `ParkingSystem` definiert nirgends, welchen Typ die Objekte in `self.cards` haben müssen. Stattdessen wird einfach davon ausgegangen, dass alle Objekte zwei Methoden namens `cost` und `reset` haben (ohne Parameter und im Fall von `cost` mit einer Zahl als Rückgabewert). Solange das so ist, funktioniert das Programm; andernfalls crasht es. Dieser Programmierstil heisst [*Duck-Typing*](https://docs.python.org/3/glossary.html#term-duck-typing): «If it looks like a duck and quacks like a duck, it must be a duck.» Schnittstellen werden in solchen Sprachen also *implizit* definiert, durch die Methoden, die aufgerufen werden.

In statisch typisierten Sprachen wie Java muss man hingegen alle Typen – also auch Schnittstellen – *explizit* definieren. Die Typen, die Du bisher in diesem Modul kennengelernt hast – primitive Typen wie `int` & `boolean`, Arrays und Klassen – sind allerdings zum Beschreiben von Schnittstellen ungeeignet, da sie nicht nur definieren, welche Operationen erlaubt sind (z. B. welche Methoden vorhanden sind), sondern auch, wie sich diese Operationen im Detail verhalten.

### 3.3. Objekte, Klassen, Typen & Mengen

Du kannst das Problem auch aus folgender Perspektive betrachten: Ein Typ definiert eine *Menge* von möglichen Werten oder Objekten. Als Menge betrachtet enthält der Typ `int` zum Beispiel alle ganzen Zahlen im Bereich von -2'147'483'648 bis und mit 2'147'483'647. Der Typ `boolean` beinhaltet genau zwei Werte: `true` und `false`. Die Klasse `String` definiert eine unendliche Menge von Objekten, die Zeichenketten repräsentieren:

![types as sets](../_original/w10-polymorphie-und-interfaces/resources/types-as-sets.png)

Auch wenn Du selbst eine Klasse programmierst, z. B. `ParkingCard`, definierst Du damit eine Menge von möglichen Objekten, die den Typ `ParkingCard` haben, nämlich alle Objekte, die mit `new ParkingCard(…)` erzeugt werden:

![parking card set homogenous](../_original/w10-polymorphie-und-interfaces/resources/parking-card-set-homogenous.png)

Das Problem ist nun, dass alle diese Typen *disjunkte* Mengen von Objekten definieren; wir kennen keinen Typ, der Objekte von verschiedenen Klassen (also mit unterschiedlichem Verhalten) umfasst. Aber genau das bräuchten wir, um verschiedene Implementationen mit derselben Schnittstelle verwenden zu können. Zum Beispiel müsste der Typ `ParkingCard` Objekte von verschiedenen Parkkarten-Klassen umfassen können, z. B. `IndividualCard`, `GroupCard` und `FlatRateCard`:

![parking card set heterogenous](../_original/w10-polymorphie-und-interfaces/resources/parking-card-set-heterogenous.png)

Wenn ein Typ verschiedene Objekte mit unterschiedlichem Verhalten umfasst, bzw. wenn eine Variable wie `ParkingCard card` verschiedene solche Objekte speichert, spricht man von *Polymorphie* (griechisch für *Vielgestaltigkeit*).

### 3.4. Interfaces definieren & implementieren

Wenn Du in Java eine Schnittstelle definieren möchtest, welche verschiedene Implementationen erlaubt, dann definierst Du dazu – passenderweise – ein *Interface*.

**🤓 Genau genommen …**

Der Begriff «Interface» ist ja einfach die englische Bezeichnung für «Schnittstelle»; die beiden Begriffe sind also austauschbar. Pass aber auf, dass Du deswegen die Konzepte nicht durcheinanderbringst: Eine Schnittstelle oder ein Interface im allgemeinen Sinn ist eine Beschreibung oder eine Vorstellung davon, wie zwei Komponenten interagieren (sollen). Ein Interface auf der Java-Programmierebene ist hingegen ein Sprachkonstrukt, welches Dir hilft, eine solche Interaktion umzusetzen und Teile davon formal zu beschreiben.

In diesem Lernprogramm verwenden wir «Schnittstelle» für das allgemeine Konzept und «Interface» für das Java-Sprachkonstrukt.

Ein Interface ist eine Sammlung von Methodensignaturen ohne Implementation. Es definiert, welche Operationen Objekte von diesem Typ unterstützen müssen, aber nicht, wie sich diese Operationen genau verhalten.

**🤓 Genau genommen …**

Seit Java 8 können Interfaces auch Methoden *mit* Körper enthalten: `static`-Methoden, die – wie bei Klassen – auf dem Interface selbst aufgerufen werden, und sogenannte `default`-Methoden, die eine Standard-Implementation vorgeben, welche implementierende Klassen übernehmen oder ersetzen können. Seit Java 9 sind ausserdem `private`-Methoden erlaubt, die nur als Hilfsmethoden innerhalb des Interfaces dienen; damit sind auch nicht mehr *alle* Methoden eines Interfaces `public`. Ein Beispiel für eine `static`-Methode in einem Interface lernst Du im Abschnitt [Grenzen von Interfaces](#_grenzen_von_interfaces) kennen: `List.of(…)`.

Diese Erweiterungen wurden vor allem aus pragmatischen Gründen eingeführt, z. B. damit bestehende Interfaces der Java-Bibliothek um neue Methoden ergänzt werden konnten, ohne dass alle existierenden Implementationen angepasst werden mussten. Sie verwischen aber genau die Trennung von Schnittstelle und Implementation, um die es in diesem Kapitel geht. Ein Interface, das nur aus Methodensignaturen (und deren Beschreibungen) besteht, ist ein reiner «Vertrag» und führt zu klareren Strukturen: Was eine Komponente anbietet, steht im Interface; wie sie es umsetzt, steht ausschliesslich in den implementierenden Klassen. In diesem Modul verwendest Du deshalb nur Interface-Methoden ohne Körper.

Ein Interface für Parkkarten könnte zum Beispiel so aussehen:

``` rouge highlight nowrap
public interface ParkingCard {
    void park(int minutes);
    double cost();
    void reset();
}
```

Diesen Code speicherst Du in einer eigenen Datei namens `ParkingCard.java`, genau wie bei Klassen. Beachte folgende Details:

  - Das Schlüsselwort `interface` wird anstelle von `class` verwendet.

  - Methoden in einem Interface haben keinen Körper (also keine geschweiften Klammern mit Code darin), sondern enden mit einem Semikolon.

  - Methoden in einem Interface sind implizit alle `public`. Du kannst `public` auch hinschreiben, aber es bedeutet das Gleiche, wie wenn Du es weglässt.

Um ein Interface zu implementieren, definierst Du eine Klasse mit einem `implements`-Teil in der Klassendeklaration.

Zum Beispiel könnte eine Klasse für Einzelparkkarten so aussehen:

``` rouge highlight nowrap
public class IndividualCard implements ParkingCard {
    private static final double HOURLY_RATE = 1.50;

    // accumulated parking time since last reset
    private int totalTime = 0; // minutes

    // record parking time for every visit
    public void park(int minutes) {
        totalTime += minutes;
    }

    // cost accumulated since last reset
    public double cost() {
        return totalTime / 60.0 * HOURLY_RATE;
    }

    // reset accumulation of parking time (called at end of month)
    public void reset() {
        totalTime = 0;
    }
}
```

Mit der `implements ParkingCard`-Deklaration «verspricht» die Klasse, dass sie alle Methoden des `ParkingCard`-Interfaces mit den korrekten Signaturen bereitstellt. Und, im erweiterten Sinn, dass sie sich auch so verhält, wie es das Interface definiert (z. B. sich an Pre- und Postconditions hält).

Du kannst nun beliebig viele verschiedene Parkkarten-Klassen implementieren. Zum Beispiel eine Klasse für Parkabos:

``` rouge highlight nowrap
public class FlatRateCard implements ParkingCard {
    // ...

    // record parking time for every visit
    public void park(int minutes) {
        // ...
    }

    // cost accumulated since last reset
    public double cost() {
        // ...
    }

    // reset accumulation of parking time (called at end of month)
    public void reset() {
        // ...
    }
}
```

Wenn Du jetzt eine Variable vom Typ `ParkingCard` definierst, dann kann diese Variable sowohl `IndividualCard`-Objekte als auch `FlatRateCard`-Objekte enthalten:

``` rouge highlight nowrap
ParkingCard card = new IndividualCard();
// ...
card = new FlatRateCard();
```

Damit hast Du nun einen Typ, der Objekte von verschiedenen Klassen umfasst. Als Mengen von Objekten betrachtet, entspricht der Interface-Typ `ParkingCard` der *Vereinigung* der Mengen aller Klassen, die das Interface implementieren:

![types subsets](../_original/w10-polymorphie-und-interfaces/resources/types-subsets.png)

Und noch wichtiger: Du hast jetzt eine explizite Trennung zwischen der Parkkarten-Schnittstelle (dem `ParkingCard`-Interface) und den verschiedenen Parkkarten-Implementationen (den Klassen `IndividualCard`, `FlatRateCard`, etc.). Die Klasse `ParkingSystem` kann programmiert werden, ohne dass die konkreten Parkkarten-Implementationen bekannt sein müssen. Und Parkkarten-Implementationen können programmiert werden, ohne dass die `ParkingSystem`-Klasse bekannt sein muss:

![parking card interface](../_original/w10-polymorphie-und-interfaces/resources/parking-card-interface.png)

Damit sind wir genau bei der Situation angekommen, die auch für Hardware-Schnittstellen wie HDMI gilt: Verschiedene Parteien brauchen nur die Schnittstelle zu kennen, um kompatible Implementationen zu bauen. Und natürlich spielt es keine Rolle, wie viele verschiedene Implementationen es gibt: An einen Beamer oder einen Bildschirm mit HDMI-Anschluss kannst Du sowohl einen Laptop, eine Spielekonsole oder sonstige HDMI-Geräte anschliessen:

![multiple hdmi devices](../_original/w10-polymorphie-und-interfaces/resources/multiple-hdmi-devices.png)

Eine saubere Trennung von Schnittstelle und Implementation hängt also eng mit Polymorphie zusammen.

**🤓 Genau genommen …**

Da HDMI-Kabel auf beiden Seiten den gleichen Stecker haben, könntest Du auf die Idee kommen, dass es sich um eine symmetrische Schnittstelle handelt. Oder sogar, dass Schnittstellen allgemein symmetrisch sind.

Das ist natürlich nicht der Fall: Wenn Du nochmals die Illustration der SortDemo-Schnittstelle anschaust, dann ist sofort klar, dass die beiden Seiten unterschiedliche Operationen bieten:

![interface sortdemo](../_original/w10-polymorphie-und-interfaces/resources/interface-sortdemo.png)

Bei genauerer Betrachtung gilt das auch für HDMI: Die eine Seite (z. B. der Laptop) stellt Signale zur Verfügung, die andere Seite (z. B. der Bildschirm) empfängt diese Signale und stellt sie dar. Dass HDMI-Kabel symmetrisch sind, ist einfach eine praktische Eigenschaft, die den Anschluss erleichtert; es ändert aber nichts daran, dass es sinnlos ist, zwei Laptops über HDMI zu verbinden.

### Übung: Parking-System implementieren

Im Repository mit den Code-Vorlagen für diese Woche (siehe [Index-Seite](index.html)) ist eine Implementation des Parking-Systems vorhanden, welche nur Einzelparkkarten unterstützt und noch kein Interface verwendet. Baue das System so um, dass `ParkingCard` wie oben gezeigt als Interface definiert ist und implementiere folgende Parkkarten-Klassen:

  - `IndividualCard`: Einzelparkkarten; bereits implementiert.

  - `GroupCard`: Gruppenkarten, bei welchen der Tarif abhängig von der Anzahl Personen ist (durch einen Konstruktor-Parameter definiert):
    
    | Anzahl Personen | Tarif pro Stunde |
    | --------------- | ---------------- |
    | bis 5           | 1.60 CHF         |
    | 6 – 10          | 1.80 CHF         |
    | 11 – 20         | 2.00 CHF         |
    | mehr als 20     | *nicht erlaubt*  |
    

    Die Anzahl Personen muss zwischen 1 und 20 liegen (Precondition des Konstruktors).

  - `FlatRateCard`: Abos mit fixen Monatskosten von 150 CHF.

Ändere den Beispielcode in `ParkingSystemExample` so, dass alle drei Parkkarten-Typen verwendet werden:

``` rouge highlight nowrap
int card1 = system.registerCard(new IndividualCard());
int card2 = system.registerCard(new GroupCard(15));
int card3 = system.registerCard(new FlatRateCard());
```

Das Programm sollte kompilieren und beim Ausführen einen Gesamtumsatz von 156.75 CHF anzeigen.

### 3.5. Duck-Typing vs. Interfaces

Nachdem Du gesehen hast, wie einfach die Lösung mit Duck-Typing in Python aussehen könnte, fragst Du Dich vielleicht, weshalb Du Dir den Aufwand mit Interfaces in Java machen solltest.

Auf der einen Seite macht Duck-Typing es tatsächlich denkbar einfach, Methoden und Klassen zu programmieren, die mit Objekten von verschiedensten Typen arbeiten können. Das scheint in Bezug auf Arbeitsteilung erstmal zielführend. Auf der anderen Seite gibt es in dynamisch typisierten Sprachen aber auch keinen Compiler, der Dir dabei hilft, Schnittstellen korrekt zu implementieren und zu verwenden.

Auf der konzeptionellen Ebene brauchst Du Schnittstellen ja so oder so: Egal ob Du mit Python oder Java arbeitest, musst Du wissen, wie zwei Komponenten miteinander interagieren sollen. In Python schreibst Du diese Information zum Beispiel in Dokumentationskommentare:

``` rouge highlight nowrap
class ParkingSystem:
    # ...

    def register_card(self, card):
        """
        Registers a parking card.

        :param card: An object that implements the following methods:
                     - park(minutes: int) -> None
                     - cost() -> float
                     - reset() -> None
        :return: An integer ID for the registered card.
        """
        self.last_id += 1
        self.cards[self.last_id] = card
        return self.last_id
```

Solche Kommentare haben aber einen begrenzten Nutzen. Wenn Du die `register_card`-Methode aus Versehen doch mal mit einem Objekt aufrufst, das die erwarteten Methoden nicht hat, dann merkst Du das im Allgemeinen erst zur Laufzeit, wenn das Programm crasht.

In einer statisch typisierten Sprache wie Java bemerkst Du gewisse Fehler hingegen schon zur Compile-Zeit. Der Compiler überprüft nämlich ein Stück weit, dass Interfaces korrekt verwendet werden, und zwar auf beiden Seiten der Schnittstelle:

  - Wenn Du eine Klasse definierst, die ein Interface implementiert, überprüft der Compiler, dass alle Methoden des Interfaces mit den korrekten Signaturen vorhanden sind.

  - Wenn Du einer Variable mit einem Interface-Typ ein Objekt *zuweist*, überprüft der Compiler, dass das Objekt garantiert eine Instanz einer Klasse ist, welche das Interface implementiert. Dazu betrachtet er nur den Typ des zugewiesenen Ausdrucks, nicht das Objekt selbst, denn dieses existiert erst zur Laufzeit.

  - Und wenn Du eine Variable mit einem Interface-Typ *verwendest*, überprüft der Compiler, dass nur Methoden aufgerufen werden, die im Interface definiert sind.

Natürlich deckt das nicht alle möglichen Fehler ab. Zum Beispiel prüft der Java-Compiler nicht, ob die Implementation einer Methode sich auch an die Pre- und Postconditions hält, die das Interface definiert.

Auf der Seite von Duck-Typing wird deshalb argumentiert, dass man zum Abdecken solcher Fehler sowieso intensiv testen muss, und deshalb Typdeklarationen im Programm wenig zusätzlichen Nutzen bringen. Auf der Seite von statisch typisierten Sprachen ist man hingegen der Meinung, dass Typdeklarationen und Interface-Definitionen wesentlich dazu beitragen, dass ein Programm die dahinterstehenden Lösungsabsichten unmissverständlich und korrekt [kommuniziert](../w01-programmieren/lernprogramm.html#programming-as-communication).

### Übung: Umgang mit Interfaces

Versuche Dich mal als Compiler und entscheide, welche der folgenden Programmsegmente kompilieren sollten.

Kopiere die Segmente anschliessend in Deine Java-IDE und vergleiche Deine Einschätzung mit dem echten Compiler. Gibt es Unterschiede? Falls ja, versuche zu verstehen, weshalb.

(Die ersten drei Segmente müssen in einer eigenen Datei mit passendem Namen gespeichert werden, die restlichen drei kannst Du einzeln, z. B. in eine `main`-Methode kopieren.)

1.  ``` rouge highlight nowrap
    public interface Essbar {
        int kcal();
    }
    ```

2.  ``` rouge highlight nowrap
    public class Apfel implements Essbar {
        private String sorte;
    
        public Apfel(String sorte) {
            this.sorte = sorte;
        }
    
        public String getSorte() {
            return sorte;
        }
        public int kcal(){
            return 92;
        }
    }
    ```

3.  ``` rouge highlight nowrap
    public class Brot implements Essbar {
        private int gewicht; // g
    
        public Brot(int gewicht) {
            this.gewicht = gewicht;
        }
    
        public double kcal(){
            return gewicht * 2.4;
        }
    }
    ```

4.  ``` rouge highlight nowrap
    Essbar e = new Apfel("Gala");
    IO.println(e.kcal());
    ```

5.  ``` rouge highlight nowrap
    Essbar e = new Essbar();
    IO.println(e.kcal());
    ```

6.  ``` rouge highlight nowrap
    Essbar e = new Apfel("Elstar");
    Apfel a = e;
    IO.println(e.getSorte());
    ```

**Lösungen**

1.  Sollte ok sein und ist es auch.

2.  Sollte ok sein und ist es auch.

3.  Nicht ok: Methode `kcal()` hat den Rückgabetyp `double` statt `int` und erfüllt damit nicht die Signatur aus dem `Essbar`-Interface. Der Compiler findet das auch.

4.  Sollte ok sein und ist es auch.

5.  Nicht ok: Von einem Interface sollte man keine Objekte erzeugen können, da das Interface ja nur die Schnittstelle definiert, aber keine Implementation. Der Compiler findet das auch.

6.  Als Ganzes betrachtet im Prinzip ok; es wird ein Apfel-Objekt erzeugt und zuerst einer Variable vom Typ `Essbar` zugewiesen. Das ist ok; da `Apfel` die `Essbar`-Schnittstelle erfüllt, sollte das erlaubt sein. Als Nächstes wird das `Apfel`-Objekt in `e` einer `Apfel`-Variable zugewiesen, das sollte ebenfalls ok sein. Dann wird noch die Methode `getSorte` aufgerufen, was für `Apfel`-Objekte auch ok sein sollte.
    
    Dem Compiler gefällt das aber nicht, da er die Anweisungen einzeln betrachtet: Bei der Zuweisung `Apfel a = e;` sieht der Compiler nur, dass `e` den Interface-Typ `Essbar` hat. Da ein Interface aber von verschiedenen Klassen implementiert werden kann, weiss der Compiler nicht, ob `e` tatsächlich ein `Apfel`-Objekt enthält und lässt die Zuweisung nicht zu. Ähnlich beim Methodenaufruf `e.getSorte()`: Der Compiler sieht den Interface-Typ `Essbar`, welcher keine Methode `getSorte` definiert; deshalb lässt er den Aufruf nicht zu.

### 3.6. Typ-Hierarchien & Polymorphie

Die letzte Übung hat gezeigt, dass die Idee von Interfaces als Schnittstellen zwar prinzipiell einfach ist, aber dass sie im Rahmen eines rigorosen Typsystems einige Konsequenzen hat, die nicht gerade offensichtlich sind. Als Nächstes betrachtest Du deshalb die Beziehung zwischen Interfaces und den Klassen, welche diese Interfaces implementieren, aus einer etwas abstrakteren Perspektive.

Ein Interface und die implementierenden Klassen bilden zusammen eine sogenannte *Typ-Hierarchie*. In einer solchen Hierarchie gibt es *Subtypen* und *Supertypen*. Eine Klasse, die ein Interface implementiert, ist ein *Subtyp* des Interfaces, und das Interface ist ein *Supertyp* der Klasse:

![type hierarchy](../_original/w10-polymorphie-und-interfaces/resources/type-hierarchy.png)

Wenn die Typen in der Hierarchie Dinge aus der realen Welt repräsentieren, dann entspricht die Subtyp-Beziehung einer sogenannten [*«Ist-ein»-Beziehung*](https://en.wikipedia.org/wiki/Is-a). Du kannst zum Beispiel sagen, eine Einzelparkkarte *ist eine* Parkkarte. Und eine Gruppenparkkarte *ist (auch) eine* Parkkarte. Oder ein Apfel *ist ein* essbares Ding (oder kurz: Ein Apfel *ist* essbar).

Solche *«Ist-ein»-Beziehungen* sind in der realen Welt allgegenwärtig. Ein Beispiel aus dem Hochschulumfeld:😉

![is a relationship](../_original/w10-polymorphie-und-interfaces/resources/is-a-relationship.png)

Mit diesem Verständnis von Sub- und Supertypen verstehst Du vielleicht die Zuweisungsregeln in Java & Co. besser. Sie lassen sich vereinfacht in einem Satz zusammenfassen:

Eine Zuweisung zu einer Variable vom Typ X ist genau dann erlaubt, wenn der zugewiesene Ausdruck den Typ X oder einen Subtyp von X hat.

**🤓 Genau genommen …**

Je nach Definition gilt auch X selbst als Subtyp von X, dann ist der Satz noch einfacher: *Eine Zuweisung zu einer Variable vom Typ X ist genau dann erlaubt, wenn der zugewiesene Ausdruck einen Subtyp von X hat.*

Oder anders gesagt: Zuweisungen sind nur «von unten nach oben» in der Typ-Hierarchie erlaubt, nicht umgekehrt. Betrachte zum Beispiel nochmals das `Essbar`-Interface und die `Apfel`-Klasse aus der letzten Übung:

![type hierarchy edible apple](../_original/w10-polymorphie-und-interfaces/resources/type-hierarchy-edible-apple.png)

Jetzt sollte klar sein, weshalb in der letzten Übung die Zuweisung von `new Apfel(…)` zu einer Variable vom Typ `Essbar` erlaubt ist, aber die Zuweisung von einer Variable vom Typ `Essbar` zu einer Variable vom Typ `Apfel` nicht. Das entspricht auch der «Ist-ein»-Logik: Jeder Apfel *ist* essbar (sagen wir mal😜), aber nicht jedes essbare Ding *ist ein* Apfel; es könnte auch eine Birne, ein Brot, ein Birnenbrot (und damit ein Brot?) oder ein Sugus sein.

Typ-Hierarchien müssen übrigens auch in Java nicht nur zweistufig sein (Interface ← Klasse): Ein Interface kann ein anderes Interface *erweitern* und wird damit zu dessen Subtyp.

Ein Interface erweitert ein anderes Interface mit dem Schlüsselwort `extends`:

``` rouge highlight nowrap
public interface Digitalprodukt extends Produkt {
    String downloadLink();
}
```

`Digitalprodukt` umfasst damit alle Methoden von `Produkt` und zusätzlich die Methode `downloadLink`. Eine Klasse, die `Digitalprodukt` implementiert, muss deshalb die Methoden beider Interfaces bereitstellen und ist ein Subtyp von beiden.

### Übung: Erlaubte Zuweisungen

Überprüfe Dein Verständnis von Typ-Hierarchien kurz. Gegeben sei folgende Typ-Hierarchie:

![produkte](../_original/w10-polymorphie-und-interfaces/resources/produkte.png)

Welche der folgenden Programmsegmente kompilieren? Nimm an, dass in sämtlichen Klassen ein Konstruktor ohne Parameter vorhanden ist.

1.  ``` rouge highlight nowrap
    Gutschein g = new Gutschein();
    Digitalprodukt d = g;
    Produkt p = d;
    ```

2.  ``` rouge highlight nowrap
    Produkt p = new Gutschein();
    ```

3.  ``` rouge highlight nowrap
    Produkt p = new PhysischesProdukt();
    Digitalprodukt d = p;
    ```

4.  ``` rouge highlight nowrap
    Produkt p = new Medium();
    Digitalprodukt d = p;
    ```

5.  ``` rouge highlight nowrap
    Produkt p = new Gutschein();
    Gutschein g = p;
    ```

6.  ``` rouge highlight nowrap
    Produkt p = new PhysischesProdukt();
    p = new Gutschein();
    p = new Medium();
    ```

**Lösungen**

1.  **Kompiliert:** Weil `Gutschein` das `Digitalprodukt`-Interface implementiert, gilt `Gutschein` als Subtyp von `Digitalprodukt`. Deshalb ist die Zuweisung von `g` zu `d` erlaubt. Und `Digitalprodukt` ist ein Subtyp von `Produkt`, deshalb ist die Zuweisung von `d` zu `p` erlaubt. Beide Zuweisungen gehen in der Typ-Hierarchie «von unten nach oben».

2.  **Kompiliert:** `Gutschein` ist ein Subtyp von `Digitalprodukt` und `Digitalprodukt` ist ein Subtyp von `Produkt`. Damit gilt `Gutschein` auch als Subtyp von `Produkt`, womit die Zuweisung erlaubt ist.

3.  **Kompiliert nicht:** Die Anweisung auf der zweiten Zeile ist nicht erlaubt. Die Variable `p` hat den Typ `Produkt` und `d` hat den Typ `Digitalprodukt`. `Produkt` ist kein Subtyp von `Digitalprodukt` (sondern umgekehrt). Es handelt sich um eine Zuweisung «von oben nach unten» in der Typ-Hierarchie, was nie erlaubt ist.

4.  **Kompiliert nicht:** Die Anweisung auf der zweiten Zeile ist nicht erlaubt, aus dem gleichen Grund wie in der vorherigen Teilaufgabe. Hier ist das etwas verwirrend, weil in der Variable `p` ein `Medium` gespeichert wird, und `Medium` ist ein Subtyp von `Digitalprodukt`. Aber der Compiler prüft jede Zeile einzeln und sieht nur den deklarierten Typ der Variable `p`, und nicht, was sich darin befindet.

5.  **Kompiliert nicht:** Die Anweisung auf der zweiten Zeile ist nicht erlaubt, wieder aus dem gleichen Grund wie vorher. Der Compiler «sieht» nur, dass ein Ausdruck vom Typ `Produkt` in eine Variable vom Typ `Gutschein` gespeichert werden soll, was nicht erlaubt ist.

6.  **Kompiliert.** Eine Variable vom Typ `Produkt` kann im Laufe des Programms auf Objekte von verschiedenen Typen zeigen, solange es sich immer um Subtypen von `Produkt` handelt.

### 3.7. Polymorphie & dynamische Bindung

Mit Deinem Verständnis von Typ-Hierarchien und der Zuweisungsregel wird hoffentlich auch das ominöse Konzept von Polymorphie klarer: Wenn eine Variable vom Typ X Objekte von verschiedenen Subtypen von X speichern kann, dann kann sich das Programmsegment mit dieser Variable unterschiedlich verhalten, je nachdem, welcher Typ von Objekt gerade darin gespeichert ist.

Betrachte dazu folgendes einfache Beispiel:

``` rouge highlight nowrap
ParkingCard card;
if (/* ... */) {
    card = new IndividualCard();
} else {
    card = new FlatRateCard();
}
// ...
IO.println(card.cost());
```

Die unterste Zeile ruft die `cost`-Methode auf der `card`-Variable auf. `card` könnte ein `IndividualCard`-Objekt oder ein `FlatRateCard`-Objekt enthalten und abhängig davon wird eine andere Implementation von `cost` aufgerufen. Das ist Polymorphie in a nutshell.

Und damit kannst Du gleich noch ein Geheimnis lüften, das Dich vielleicht schon beschäftigt hat: Weshalb heisst `static` eigentlich `static`? (Vielleicht hat Dich das bisher auch gar nicht beschäftigt, aber Du lüftest das Geheimnis jetzt trotzdem.😉)

Betrachte dazu nochmals das Beispiel oben. Beim Aufruf von `card.cost()` kann man (im Allgemeinen) erst während der Ausführung wissen, welche Implementation von `cost` aufgerufen wird. Aus Sicht des Compilers bedeutet das, dass der Zielort des Methodenaufrufs nicht *statisch*, d. h. zur Compile-Zeit, bekannt ist und deshalb der Aufruf im Maschinencode nicht fest an dem Zielort «gebunden» werden kann. Stattdessen muss der Zielort *dynamisch*, d. h. zur Laufzeit, bestimmt werden. Das nennt man *dynamische Bindung*.

![dynamic binding](../_original/w10-polymorphie-und-interfaces/resources/dynamic-binding.png)

Wenn der Zielort eines Methodenaufrufs hingegen schon zur Compile-Zeit bekannt ist, dann spricht man von *statischer Bindung*. Das ist (unter anderem) der Fall, wenn eine Methode auf eine Klasse und *nicht auf ein Objekt aufgerufen* wird. Beispiele dafür sind Hilfsmethoden wie `Math.sin(…)` oder `Integer.parseInt(…)`. Bei diesen Methoden ist der Zielort schon zur Compile-Zeit bekannt; schliesslich gibt es nur eine Implementation, eben die in der entsprechenden Klasse.

Methoden, die auf ein Objekt aufgerufen werden (auch wenn der Typ des Ausdrucks kein Interface ist), werden in Java grundsätzlich dynamisch gebunden. Dynamische Bindung ist also quasi der Normalfall, und deshalb musst Du das (eigentlich ziemlich technische) Wort `static` für Methoden verwenden, die auf eine Klasse aufgerufen werden. Bei Attributen wie `HOURLY_RATE` bedeutet `static` übrigens etwas leicht anderes: Das Attribut gehört zur Klasse statt zu einem einzelnen Objekt. Gemeinsam ist beiden Fällen, dass schon zur Compile-Zeit feststeht, worauf zugegriffen wird.

## 4\. Collection-Interfaces

Zum Schluss lernst Du noch einige wichtige Interfaces kennen, welche mit den Collection-Klassen zusammenhängen, die Du in [Woche 6](../w06-listen-sets-maps/lernprogramm.html) und [8](../w08-collections-iteratoren/lernprogramm.html#linked-list) kennengelernt hast. Diese dienen einerseits als weitere Illustration der Konzepte, die Du heute gelernt hast; andererseits werden diese Interfaces so häufig verwendet, dass Du sie auch einfach kennen solltest.

### 4.1. `List`, `Set` & `Map`

Du kennst bereits die Klassen `ArrayList` und `LinkedList`. Wenn Du die Dokumentation der [beiden](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ArrayList.html) [Klassen](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/LinkedList.html) anschaust, wirst Du feststellen, dass sie viele gleiche Methoden haben, z. B. `add`, `get`, `remove`, `size`, etc. Das ist kein Zufall: Beide Klassen implementieren das gleiche Interface namens `List`, welches diese Methoden vorgibt:

![list doc](../_original/w10-polymorphie-und-interfaces/resources/list-doc.png)

Das macht es möglich, Methoden oder Klassen zu programmieren, die sowohl mit `ArrayList`- als auch mit `LinkedList`-Objekten arbeiten können, bzw. die mit *beliebigen* «Listen» arbeiten können (solange diese das `List`-Interface implementieren). Die Java-Standardbibliothek stellt zum Beispiel die `Collections`-Klasse bereit, welche verschiedene statische Hilfsmethoden für Listen definiert. Ein paar Beispiele:

  - `sort(list)`: Sortiert die Liste.

  - `replaceAll(list, oldVal, newVal)`: Ersetzt alle Vorkommen von `oldVal` durch `newVal`.

  - `shuffle(list)`: Mischt die Elemente der Liste zufällig durcheinander.

All diese Methoden definieren als Parameter den Typ `List`. Du kannst auch selbst solche Methoden programmieren, zum Beispiel:

``` rouge highlight nowrap
static String findLongest(List<String> list) {
    String longest = "";
    for (int i = 0; i < list.size(); i++) {
        String s = list.get(i);
        if (s.length() > longest.length()) {
            longest = s;
        }
    }
    return longest;
}
```

Diese Methode könntest Du folgendermassen aufrufen:

``` rouge highlight nowrap
List<String> arrayList = new ArrayList<>();
arrayList.add("Hallo");
arrayList.add("Welt");
IO.println(findLongest(arrayList));

List<String> linkedList = new LinkedList<>();
linkedList.add("Java");
linkedList.add("Interfaces");
IO.println(findLongest(linkedList));
```

In diesem Programmsegment siehst Du übrigens auch ein häufig verwendetes Muster in Java: Die Variablen haben den Interface-Typ `List`, nicht den konkreten Klassen-Typ `ArrayList` oder `LinkedList`. Für solche lokalen Variablen spielt das keine grosse Rolle, aber für Methodenparameter, Rückgabetypen und Attribute ist es eine gute Praxis, da es eben die Möglichkeit eröffnet, verschiedene `List`-Implementationen zu verwenden.

Auch für Sets und Maps gibt es entsprechende Interfaces, welche treffenderweise `Set` und `Map` heissen. Die bereits bekannten Klassen `HashSet` und `HashMap` implementieren diese Interfaces und es gibt weitere Implementationen, z. B. `TreeSet` und `TreeMap`.

### 4.2. Grenzen von Interfaces

Interfaces ermöglichen Arbeitsteilung und Polymorphie, aber sie können nicht alles festhalten, was zu einer Schnittstelle gehört. Zwei Beispiele dafür lernst Du in diesem Abschnitt kennen.

### Übung: Langsam wegen Interface?

Betrachte nochmals die Methode [`findLongest`](#find-longest) von oben. Sie funktioniert sowohl mit `ArrayList`- als auch mit `LinkedList`-Objekten – aber funktioniert sie mit beiden auch gleich *gut*?

Überlege Dir anhand dessen, was Du in [Woche 8](../w08-collections-iteratoren/lernprogramm.html#linked-list) über verkettete Listen gelernt hast, wie sich die Laufzeit entwickelt, wenn die Liste z. B. 100'000 Elemente enthält. Wie könntest Du die Methode so umschreiben, dass sie für alle `List`-Implementationen effizient ist?

**Lösung**

Bei einer `ArrayList` ist `get(i)` schnell, da direkt auf das i-te Element des internen Arrays zugegriffen wird. Bei einer `LinkedList` muss `get(i)` hingegen jedes Mal die Knoten vom Anfang der Liste bis zur Position i durchlaufen. Da `findLongest` das für jedes i tut, wächst die Laufzeit quadratisch mit der Länge der Liste.

Das Problem: `findLongest` kennt nur das Interface `List`, nicht die konkrete Klasse. Der Programmcode kann deshalb nicht auf die Stärken einer bestimmten Implementation ausgerichtet werden – was für eine `ArrayList` gut ist, kann für eine `LinkedList` schlecht sein. Die `List`-Dokumentation weist übrigens genau darauf hin: Indexbasierte Zugriffe können bei manchen Implementationen Zeit proportional zum Index benötigen, und wenn die Implementation nicht bekannt ist, ist Iterieren dem Indexieren vorzuziehen.

Abhilfe schafft ein Iterator, den jede `List`-Implementation passend zu ihrer internen Struktur bereitstellt. Am einfachsten geht das mit der for-each-Schleife, die intern einen Iterator verwendet:

``` rouge highlight nowrap
static String findLongest(List<String> list) {
    String longest = "";
    for (String s : list) {
        if (s.length() > longest.length()) {
            longest = s;
        }
    }
    return longest;
}
```

Damit ist die Laufzeit für alle `List`-Implementationen linear.

### Übung: Crash trotz Interface

Interessanterweise gibt es auch Implementationen von `List`, `Set` und `Map` von unbekannten Klassen. Zum Beispiel kannst Du mit der (statischen\!) Hilfsmethode `List.of(…)` einfach eine Liste mit einigen vorgegebenen Elementen erzeugen:

``` rouge highlight nowrap
List<String> colors = List.of("Red", "Green", "Blue");
IO.println(colors.size()); // 3
```

Von welcher Klasse das `colors`-Objekt ist, weiss man (ohne weiteres) nicht, da der Rückgabetyp von `List.of(…)` einfach `List` ist. Analoges gilt für Sets und Maps mit den entsprechenden `Set.of(…)`- und `Map.of(…)`-Methoden.

Das gleiche Prinzip kennst Du bereits von den Iteratoren aus [Woche 8](../w08-collections-iteratoren/lernprogramm.html): Der Aufruf `list.iterator()` liefert ein Objekt vom Interface-Typ `Iterator`, aber von welcher Klasse dieses Objekt ist, bleibt verborgen. Jede Collection-Klasse stellt ihre eigene `Iterator`-Implementation bereit, passend zu ihrer internen Struktur – als Client brauchst Du nur das Interface zu kennen.

Noch interessanter ist allerdings, was passiert, wenn Du folgendes Programmsegment ausführst:

``` rouge highlight nowrap
List<String> colors = List.of("Red", "Green", "Blue");
colors.add("Yellow");
IO.println(colors.size());
```

Probiere es aus\!

Was ist passiert, und wo liegt der Fehler? Auf der Seite der `List`-Implementierung oder auf der Seite vom Client-Code, der die Liste verwendet? Oder beim Interface selbst?

Versuche anhand der `List`-Dokumentation Antworten auf diese Fragen zu finden und (wenn verfügbar) bespreche Deine Antworten mit Deinen Mitstudierenden.

**Lösung**

Das Programm crasht beim Aufruf von `add` mit einer `UnsupportedOperationException`.🤯

Die Listen, die mit `List.of(…)` erzeugt werden, sind (bewusst) [*unveränderlich*](../w04-objekte-verbinden-kapseln/lernprogramm.html#immutable-objects). Das bedeutet, dass Operationen, welche die Liste verändern würden (wie z. B. `add`, `remove`, etc.) nicht «unterstützt» werden. Weil diese Methoden aber im `List`-Interface definiert sind, muss die konkrete `List`-Implementierung eine Version dieser Methoden bereitstellen und tut dies, indem sie jeweils eine `UnsupportedOperationException` wirft.

Man könnte also sagen, dass der Fehler auf der Seite der `List`-Implementierung liegt, da sie nicht alle Operationen des `List`-Interfaces unterstützt. Dagegen spricht allerdings die `List`-Dokumentation: Dort sind `add`, `remove` und die anderen verändernden Methoden als *optional operation* gekennzeichnet, mit dem Hinweis, dass eine `UnsupportedOperationException` geworfen wird, wenn die Liste die Operation nicht unterstützt. Die Implementierung hält sich also an die Schnittstelle.

Somit liegt der Fehler eher auf der Seite vom Client-Code, da dieser eine Operation auf der Liste ausführt, die gemäss Dokumentation von `List.of` nicht unterstützt ist. Man könnte aber auch sagen, dass es ein Fehler ist, überhaupt das `List`-Interface für diese unveränderlichen Listen zu verwenden, und dass man stattdessen ein separates Interface für unveränderliche Listen hätte definieren sollen.

So oder so demonstriert das Beispiel, dass Interfaces, bzw. das Java-Typsystem als Teil vom Compiler, alleine nicht garantieren können, dass die zwei Komponenten auf den zwei Seiten einer Schnittstelle «zusammenpassen». Der Compiler hat hier keinen Fehler gemeldet und doch ist das Programm abgestürzt.

(Dieses spezifische Problem liesse sich zwar auch durch ein präziseres Interface ohne `add`, `remove` etc. lösen. Aber auch dann gibt es die Möglichkeit, dass eine Partei die Schnittstelle (im konzeptionellen Sinn) verletzt oder die Schnittstelle unvollständig definiert ist.)

Das Typsystem kann also einen Teil dazu beitragen, dass Arbeitsteilung funktioniert, aber zu einer präzisen Schnittstellen-Definition gehören auch Verhaltensbeschreibungen, welche z. B. mittels Pre- und Postconditions oder in sonstiger Form dokumentiert (und gelesen\!) werden müssen.
