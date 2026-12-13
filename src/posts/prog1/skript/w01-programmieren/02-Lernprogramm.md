# [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w01-programmieren/lernprogramm.html)

[**](lernprogramm.pdf)

## 1\. Ziel des Moduls Programmieren 1

Im Modul *Programmieren 1* vertiefst Du Dich in verschiedene Denkweisen, die dem Programmieren zugrunde liegen.

**Computational Thinking**  
Dazu gehört, zu lösende Aufgaben in einzelne Teilaufgaben zu zerlegen (*Dekomposition*) und Muster in Teilaufgaben zu erkennen und Lösungen für solche Aufgaben routiniert und einheitlich anzuwenden (*Muster-Erkennung*). Dazu kommen *Abstraktion* bei der Erklärung von Lösungsansätzen und das Kennenlernen grundlegenden *Algorithmen*. Bisweilen werden diese vier Denkweisen auch als *Computational Thinking* bezeichnet.

**Engineering**  
In letzter Konsequenz dient *Programmierung* dazu, Maschinen herzustellen, die zuverlässig und unter Einhaltung von Sicherheitsanforderungen die Aufgaben mit angemessenem Aufwand lösen, für die sie gedacht sind. Das Spektrum solcher Aufgaben reicht von der Unterhaltungsindustrie (Spiele, etc.), über Handel (z.B. Web Shops, Ticketing-Systeme), Vermögensverwaltung (Banken-Systeme, Kontoführung) bis zu Maschinen, deren Fehlfunktion Leben gefährten kann (Medizingeräte, Fahr- und Flugzeuge).

Wenn Du an der Herstellung von Maschinen arbeitest, gehst Du einer *Ingenieurs-Tätigkeit* nach, d.h. Du betreibst *Engineering*. Dazu gehören zwei grundsätzliche sich ergänzende Elemente: *erklärbare Lösungsansätze* und die Diskussion mit anderen Menschen darüber, sowie das systematische *Überprüfen* (*Testen*) der Produkte. Beides brauchst Du, um die *Verantwortung* für die Resultate Deiner Arbeit übernehmen zu können: Du musst andere Personen von Deinen Überlegungen und deren Umsetzung *überzeugen* können.

## 2\. Voraussetzungen

Wir gehen davon aus, dass Du schon *ein wenig programmiert* hast und die Grundelemente der imperativen bzw. prozeduralen Programmierung kennst. Dazu gehören *Zuweisungen*, *Expressions*, *Sequenzen*, *Fallunterscheidungen*, *Wiederholungsanweisungen* sowie *Funktionen* bzw. *Methoden*.

Wie schätzt Du Deine eigene bisherige Erfahrung im *Programmieren* ein?

  - ** nur theoretische Kenntnisse

  - ** Erfahrungen nur mit Übungsaufgaben

  - ** gelegentliche Mitarbeit an produktiver Software oder Programmieren als Hobby

  - ** regelmässige Mitarbeit an produktiver Software

Um Programme eindeutig formulieren und die Intention dahinter exakt mitteilen zu können, brauchen wir eine *gemeinsame Sprache*. In unserem Modul *Programmieren 1* ist das *Java*. Wenn Du bisher nur andere Programmiersprachen verwendet hast, solltest Du etwas zusätzliche Zeit einplanen, um schrittweise die Sprachelemente von Java kennenzulernen.

Welche Programmiersprachen hast Du bisher benutzt?

-----

-----

-----

## 3\. Programmieren – was ist das eigentlich?

Wie kommt man von einer zu lösenden Aufgabe zu einem Programm, das einen Lösungsweg so beschreibt, dass eine Maschine — ein Computer — es ausführen kann, das aber auch von Menschen später wieder verstanden und ggf. weiterentwickelt werden kann?

Kannst Du beschreiben, wie Du in so einem Fall vorgehst, welche Überlegungen Du genau machst?

Kannst Du zwei bis fünf Stichworte dazu notieren?

-----

-----

-----

-----

-----

Vielleicht fällt es Dir etwas leichter, anhand eines konkreten Aufgabenbeispiels zu notieren, welche Fragen Du auf dem Weg zum fertigen Programm beantworten musst.

Hier ist so ein Beispiel. Es geht jetzt nicht darum, diese Aufgabe tatsächlich zu lösen. Es ist auch ok, wenn Du das jetzt noch gar nicht kannst. In einigen Wochen wird sich das ändern. Für jetzt: Notiere, welche *Fragen* Dir bei einer solchen Aufgabenstellung durch den Kopf gehen:

**Beispielaufgabe**:

Gesucht ist ein Programm mit zwei Parametern, einer Zahl `x` und einem Pfad `p` zu einer Textdatei. Die Datei enthält in jeder Zeile eine ganze Zahl. Das Programm soll die Frage beantworten, ob die Summe von irgendwelchen zwei dieser Zahlen den Wert `x` gibt.

Welche Fragen fallen Dir ein, wenn Du diese Aufgabe siehst?

-----

-----

-----

-----

-----

-----

-----

Wenn Du ein paar Minuten überlegt oder einige Fragen notiert hast, kannst Du hier anschauen, was uns dazu eingefallen ist.

**Mögliche Lösung**

1.  Wie kann die Textdatei gelesen werden?

2.  Wie werden aus je einer Zeile der Textdatei Zahlen?

3.  Wie können die bereits aus der Datei gelesenen Zahlen gespeichert werden? (Organisation im Speicher / Datenstruktur)

4.  Wie kann unter den Zahlen ein Paar gefunden werden, dessen Summe gerade der Wert von `x` ist?

5.  Wie lässt sich der genaue Ablauf des Programms beschreiben?

6.  Wie bringe ich das Programm konkret zum Laufen?

7.  Wie kann ich überprüfen, ob das Programm in allen Fällen korrekt funktioniert?

…​

Schau Dir nun [Abbildung 1](#fuenf_saeulen) an. Die zeigt Dir verschiedene Teil-Disziplinen, in denen man beim Programmieren denken muss. Kannst Du Deine gefundenen Fragen diesen Bereichen zuordnen?

![säulen des programmierens](../_original/w01-programmieren/resources/säulen_des_programmierens.png)

Abbildung 1. Fünf Säulen des Programmierens

**Mögliche Lösung**

![säulen des programmierens lösung](../_original/w01-programmieren/resources/säulen_des_programmierens_lösung.png)

Abbildung 2. Fünf Säulen des Programmierens mit zugeordneten Fragestellungen

1.  Wie kann die Text-Datei gelesen werden?

2.  Wie werden aus je einer Zeile der Text-Datei Zahlen?

3.  Wie können die bereits aus der Datei gelesenen Zahlen gespeichert werden? (Organisation im Speicher / Datenstruktur)

4.  Wie kann unter den Zahlen ein Paar gefunden, dessen Summe gerade der Wert von `x` ist?

5.  Wie lässt sich der genaue Ablauf des Programms beschreiben?

6.  Wie bringe ich das Programm konkret zum Laufen?

7.  Wie kann ich überprüfen, ob das Programm in allen Fällen korrekt funktioniert?

*Bemerkung*: Diese Zuordnung ist nicht unbedingt die einzige mögliche. Es geht hier auch nicht um Spitzfindigkeiten, sondern einfach um die Erkenntnis, dass *Programmieren* eben doch viel mehr ist, als *Code* zu schreiben.

Zu allen diesen fünf Säulen solltest Du bereits ein paar Grundlagen mitbringen und diese im Modul *Programmieren 1* in Richtung Professionalität weiterentwickeln.

Die Einteilung von Themen in diese fünf Bereiche soll Dir helfen, zu lösende Aufgaben, offene Fragen, etc. gezielter zu beantworten. Wenn Du eine Idee brauchst, wie ein Lösungsweg zu einer Aufgabe grundsätzlich aussehen könnte, brauchst Du nicht über Sprachsyntax nachzudenken. Wenn Du überlegen musst, wie Du Verantwortung sinnvoll auf mehrere Objekte aufteilen kannst, brauchst Du nicht Programmbibliotheken zu durchkämmen.

Die Erfahrung zeigt, dass, wenn Du nicht weiterkommst oder eine Entscheidung treffen musst, ein wertvoller erster Schritt ist Dir darüber klar zu werden, zu welcher der *Säulen des Programmierens* Deine momentane Herausforderung gehört.

|    |                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| ** | In den Materialien unseres Moduls findest Du immer wieder farbig hinterlegte Boxen. Die Farben sollen Dir einen Hinweis geben, zu welcher der [fünf Säulen des Programmierens](#fuenf_saeulen) das Thema gerade gehört. Der Inhalt der Boxen sind Wissensbausteine, deren Kenntnis Dir helfen soll, Aufgaben methodisch zu lösen. Dieses Wissen musst Du beispielsweise in den Vertiefungsaufgaben (und später den Prüfungsaufgaben) *anwenden*. |

## 4\. Das macht doch in Zukunft alles die KI …​

Lohnt es sich überhaupt noch, programmieren zu lernen? — Diese Frage hast Du Dir vermutlich in der letzten Zeit auch schon gestellt, angesichts der Entwicklung der *grossen Sprachmodelle* (LLMs) wie *ChatGPT*, *Claude* und wie sie alle heissen. Diese Frage beschäftigt auch uns und wird in vielen Firmen diskutiert.

Hast Du selbst schon KI benutzt?

  - ** Nein, davon habe ich keine Ahnung

  - ** Habe es nur ein paarmal ausprobiert

  - ** Benutze ich regelmässig

  - ** Wüsste nicht mehr, wie es ohne gehen sollte

Wofür benutzt Du KI (allgemein, nicht nur beim Programmieren)?

-----

-----

-----

-----

Wie würdest Du die Resultate, die Du mit KI erzielt hast, mit ein paar Stichworten charakterisieren?

-----

-----

**Was wir beobachten:**

  - KI liefert immer wieder erstaunlich gute Resultate.

  - KI liefert immer wieder erstaunlich unbrauchbare Resultate.

  - KI kann helfen Routine-Aufgaben schneller zu lösen ("Tipp-Hilfe").

  - KI ist der perfekte *Bullshiter* (s. [Michael Townsen Hicks](https://dx.doi.org/10.1007/s10676-024-09775-5): die statistisch Wörter aneinanderreihenden Sprachmodelle haben keinen Begriff von "Wahrheit").

  - KI ist beim Programmieren eine Echo-Kammer der Mittelmässigkeit. (Die Trainingsdaten aus öffentlich zugänglichen Repositories enthalten anteilsmässig nur wenig hochprofessionelle Programme, aber viele Hobby-Projekte.)

  - Es ist unklar, wie viel und wie schnell sich KI weiterentwickeln wird. Die aktuellen *Methoden* des Programmierens und des Software-Engineerings sind erprobt und funktionieren (auch weiterhin).

  - KI übernimmt keine Verantwortung für die Resultate, und wird es auch in Zukunft nicht können.

*Konsequenzen:*

  - KI ist ein *Werkzeug*, *kein Ersatz* für verantwortungsvolle Ingenieurinnen und Ingenieure.

  - Der Umgang mit KI setzt kritisches Denken, Hinterfragen, Nachvollziehen und Überprüfen der Resultate voraus.

  - Professionelles Programmieren wird als Tätigkeit eher anspruchsvoller, Argumentieren, Begründen, klare Darstellung von Ideen und Überlegungen werden wichtiger.

  - Der Arbeitsmarkt bietet *weniger Junior-* und *mehr Senior-Positionen*. Die *Aufgabe von Seniors* ist es, Juniors und zukünftig eben auch KI anzuleiten und zu unterstützen. Sie sind auch deren Vorbilder. Mit ihrer Erfahrung müssen sie Schwerpunkte setzen und wesentliches von unwesentlichem unterscheiden.

  - Mit dem HSI-Bachelor strebst Du eine Senior-Position an.

  - Ziel der Programmiermodule: Du lernst selbst zielgerichtet und reflektiert zu programmieren, Programme anderer zu analysieren, Dich rasch in grösseren Programmen zu orientieren und begründete Verbesserungsvorschläge zu machen.

![noSlop](../_original/w01-programmieren/resources/noSlop.png)

**KI beim Programmieren-Lernen nutzen?**

Im Modul *Programmieren 1* wirst Du Aufgaben antreffen, die auch die KI lösen kann. Oft könntest Du übrigens sogar eine Lösung mit einer Internet-Suche finden. **Löse die Aufgaben trotzdem selbst.**

Sinn unserer Aufgaben ist es, dass Du etwas über die Überlegungen lernst, die Dich zu einer eigenen Lösung führen. **Der Weg zur Lösung ist wichtiger als die Lösung selbst.** → [This is Learning](resources/Sousanis-Ai-Standalone.pdf). Nur wenn Du Dir Deinen eigenen Weg suchst und die dabei auftauchenden Fragen beantwortest, lernst Du die wesentlichen Überlegungen kennen, die Dir erlauben, später auch ähnliche Aufgaben zu lösen. **Eine fertige Lösung auswendig zu lernen, genügt dafür nicht.**

Du darfst Dir aber selbstverständlich mit Deinen Fragen Unterstützung bei uns Dozierenden, den Tutoren und Tutorinnen oder Mitstudierenden in Deiner Lerngruppe holen.

## 5\. Prozedurale Programmierung mit Java

### 5.1. Die Programmiersprache als Kommunikationsmittel

Programme steuern Maschinen. Durch die Ausführung der Programme werden innerhalb oder ausserhalb der Maschine gespeicherte Daten verändert oder an andere Maschinen übertragen. In manchen Fällen werden damit auch physische Maschinen gesteuert, wie Roboter, Fahrzeuge usw.

So gesehen ist Programmierung vergleichbar mit dem Aufbau einer mechanischen Maschine, z.B. eines Roboters, oder der Verdrahtung in der Elektrotechnik. Man beeinflusst durch den sogenannten *Code* mehr oder weniger kleinteilig das Verhalten der Maschinen.

Man kann sich fragen, ob diese *Maschinensteuerung* bald vollständig von grossen Sprachmodellen übernommen werden kann, die wir einfach in natürlicher Sprache instruieren. Eine formale Programmiersprache zu erlernen und Programme damit zu notieren wäre dann überflüssig.

Programmieren ohne formale Sprache — wie gut wird das gehen?

  - ** Das ist die Zukunft\! Formale Sprachen sind nur noch für wenige Spezialisten.

  - ** Die KI wird Programme schreiben, aber Menschen müssen sie lesen und verstehen.

  - ** Für einfache Dinge, die weit verbreiteten Mustern folgen, kann das funktionieren. Aber nur dafür.

  - ** Das wird nie funktionieren. Formale Sprachen sind beim Programmieren unverzichtbar.

**Ein Denkanstoss dazu**

Wie wäre der Text *x ist eine Zahl zwischen 4 und 26* zu interpretieren?

  - ** Es gilt \\(x \> 4\\) und \\(x \< 26\\)

  - ** Es gilt \\(x \\geq 4\\) und \\(x \< 26\\)

  - ** Es gilt \\(x \> 4\\) und \\(x \\leq 26\\)

  - ** Es gilt \\(x \\geq 4\\) und \\(x \\leq 26\\)

Im Modul *Programmieren 1* wollen wir über die mechanistische Perspektive des *Codens* hinausgehen.

Dazu zunächst ein paar Überlegungen:

**Programme müssen zuverlässig korrekt funktionieren**

Die programmierten Maschinen werden später ihre Programme einfach abarbeiten. Die Randbedingungen, wie Daten, die dem Programm mitgegeben werden, können stark variieren. Dennoch soll das programmgesteuerte Verhalten vorhersehbar sein. Die gewünschten Effekte sollen zuverlässig erzielt werden, die unerwünschten sollen ebenso zuverlässig ausgeschlossen werden können.

**Beispiel: Bank-Überweisung**

Wenn Du Geld von einem Konto von Dir auf das Konto von jemandem anderen überweist, soll das Programm, das dann ausgeführt wird, genau den von Dir angegebenen Geldbetrag von Deinem Konto abbuchen und auf das Konto des von Dir angegebenen Empfängers gutschreiben. Das wäre der erwünschte Effekt.

Wenn das Empfänger-Konto nicht existiert (vielleicht, weil Du Dich bei der Angabe der Kontonummer vertippt hast), soll aber Dein Konto nicht belastet werden. Würde das trotzdem passieren, wäre das ein unerwünschter Effekt.

Gleichzeitig möchte die Bank sicherstellen, dass dem Empfänger nur etwas gutgeschrieben wird, wenn Dein Konto auch einen genügend hohen Saldo aufweist. Sonst müsste die Bank für die Differenz aufkommen. Das wäre ebenfalls ein unerwünschter Effekt.

Bei auch nur wenig komplexen Programmen ist es bereits schwierig mit Testen alleine, also mit ausprobieren, nachzuweisen, dass sich eine programmierte Maschine unter allen möglichen Randbedingungen wie gewünscht verhalten wird. Tests haben durchaus einen Platz im Engineering, genauso wichtig ist aber, dass hinter den Programmen erklärbare Lösungsansätze stehen. Diese Dinge gehören zusammen.

Engineering heisst:

1.  Du kannst erklären, warum eine programmierte Maschine tun wird, was sie soll.

2.  Du zeigst experimentell (d.h. durch *Tests*), dass die Maschine sich unter relevanten Randbedingungen so verhält, wie Du es geplant hast.

**Programmierte Maschinen sollen nicht mehr Ressourcen beanspruchen als nötig**

Alle Maschinen brauchen externe Ressourcen. Grundsätzlich gehört dazu irgendeine Form von Energie. Bei Computern ist das elektrische Energie. Deren Menge steigt zunächst einmal mit der Rechenzeit. Schnell ablaufende Programme sind — nicht nur deswegen — zu bevorzugen.

Weiterhin muss die programmierte Maschine genügend leistungsfähig sein, um ein Programm auszuführen. Beispielsweise muss genügend Speicher vorhanden sein, um die während der Programmausführung benötigten Daten darin abzulegen. Datenübertragung zu anderen Maschinen braucht Bandbreite eines Daten-Netzwerks.

Beim Software-Engineering sollte man auch den Betriebsaufwand der konstruierten Lösung berücksichtigen. Programme sollten so gestaltet werden, dass die erwähnten Ressourcen möglichst sparsam genutzt werden. Allerdings wird man dabei oft auch eine Ressource gegen eine andere ausspielen müssen, z.B. Laufzeit gegen Speicher.

Im Modul *Programmieren 1* werden wir sehen, dass oft der grundsätzliche Lösungsansatz den grössten Einfluss darauf hat, wie lange es dauert, ein Programm abzuarbeiten oder wie viel Speicher bereitgestellt werden muss. Tricks und Kniffe beim *Coding* wie die Verwendung spezieller Sprachfeatures, machen dagegen oft deutlich weniger Unterschied.

Engineering heisst:

1.  Du suchst eine Lösungsstrategie, die sich mit vernünftigem Ressourcenaufwand abarbeiten lässt.

2.  Du beschreibst diese Lösungsstrategie als konkretes Programm möglichst gut verständlich.

**Programme werden öfter gelesen als geschrieben**

Programme, die etwas Sinnvolles tun, werden über längere Zeit betrieben. Oft werden sie sogar unverzichtbar, beispielsweise weil wichtige Geschäftsprozesse davon abhängen. Stelle Dir vor, die SBB Ticket App wäre plötzlich nicht mehr verfügbar oder Deine Bank könnte keine Überweisungen mehr ausführen.

Im Laufe der Zeit ändern sich jedoch immer wieder Anforderungen an ein Programm. Die Konditionen für SBB-Sparbillette, die Preise und Tarifstrukturen der Verkehrsverbünde ändern sich, wie auch die Anforderungen der Bankenaufsicht.

Wenn immer sich Anforderungen an Programme ändern, können die bestehenden Programme nicht einfach weiterverwendet werden. Sie müssen an die neuen Anforderungen angepasst werden. In den allermeisten Fällen ist das jedenfalls bedeutend günstiger, als einfach ein ganz neues Programm zu entwickeln.

Solches Nachführen der Programme an sich ändernde Anforderungen wird oft auch als *Programm-Wartung* bezeichnet. Das hat zwar nichts mit Wartungsarbeiten an einer mechanischen Maschine zu tun, bei der Verschleissteile ersetzt werden müssen, aber sie ist eben doch nötig, um den Nutzen und damit den Wert von Software längerfristig zu erhalten.

Wie oft musst Du fremde Programme lesen und verstehen?

  - ** Bisher noch nie

  - ** Ab und zu

  - ** Mehr und öfter als ich neue Programme schreibe

**Das sagt Robert C. Martin (in *Clean Code: A Handbook of Agile Software Craftsmanship*)**

*Indeed, the ratio of time spent reading versus writing is well over 10 to 1. We are constantly reading old code as part of the effort to write new code. …​\[Therefore,\] making it easy to read makes it easier to write.*

**Zusammengefasst**

Programmieren heisst vor allen Dingen, zu einer gegebenen Aufgabe einen *zuverlässig korrekt funktionierenden Lösungsweg mit angemessenem Ressourcenverbrauch* zu finden und so *beschreiben*, dass er für andere (oder für Dich selbst später) verständlich ist.

*Programmiersprachen* sind also vor allem *präzise Kommunikationsmittel von Lösungen*.

Im Modul *Programmieren 1* wirst Du sowohl bewährte Lösungen für wiederkehrende Arten von Aufgaben kennenlernen als auch Denkweisen, die Dir helfen Programme besser zu verstehen und verständlich auszudrücken.

### 5.2. Fallunterscheidungen und logische Ausdrücke

Programmierte Abläufe müssen auf unterschiedliche Situationen unterschiedlich reagieren können. Dafür braucht es oft *Fallunterscheidungen* anhand des momentanen *Programm-Zustands*, d.h. anhand der Werte einzelner Variablen. Müssen dazu die Werte mehrerer Variablen verknüpft werden, kann man dies entweder Schritt für Schritt als *Ablauf* programmieren, oder mit *logischen Verknüpfungen*.

So wie Du je nach für den Tag vorhergesagter Temperatur entscheidest, mit oder ohne Pullover, mit kurzer oder langer Hose, aus dem Haus zu gehen, muss auch ein Computer-Programm auf verschiedene Datenwerte reagieren können.

Diese Entscheidungen könntest Du in Java so notieren (und in anderen Programmiersprachen sehr ähnlich):

**Variante 1:**

``` rouge highlight nowrap
if (temperature < 20) {
    sweater();
    trousers("long");
}
if (temperature >= 20 && temperature < 25) {
    trousers("long");
}
if (temperature >= 25) {
    trousers("short");
}
```

**Variante 2:**

``` rouge highlight nowrap
if (temperature < 20) {
    sweater();
    trousers("long");
} else if (temperature < 25) {
    trousers("long");
} else {
    trousers("short");
}
```

**Variante 3:**

``` rouge highlight nowrap
if (temperature < 20) {
    sweater();
}
if (temperature < 25) {
    trousers("long");
} else {
    trousers("short");
}
```

Welche der drei Varianten scheint Dir am klarsten?

  - ** Variante 1

  - ** Variante 2

  - ** Variante 3

**Nachdem Du geantwortet hast**

*Variante 1:*

  - Das Programm besteht aus einer *Sequenz von bedingten Anweisungen*. Sie werden alle der Reihe nach ausgeführt und beschreiben jeweils eine Aktion und die zugehörige Voraussetzung dafür.

  - Mehrere Bedingungen sind voneinander abhängig (*temperature \< 20* und *temperature ≥ 20*) bzw. beziehen sich eigentlich auf dieselbe Entscheidung.

  - Manche Bedingungen werden zur Laufzeit des Programms mehrfach berechnet.

*Variante 2*:

  - Das Programm unterscheidet drei sich gegenseitig ausschliessende Situationen und beschreibt für jede davon die nötigen Schritte.

  - `else` signalisiert gegenseitigen Ausschluss. Es wird *genau einer* der Anweisungsblöcke ausgeführt.

  - In den Bedingungen der `else`-Fälle sind implizit (ohne, dass das aufgeschrieben werden muss) die zuvor geprüften Bedingungen *negiert* enthalten.

  - `else` zusammen mit der Blockstruktur (Einrückung) macht diese Tatsache *unmittelbar auf einen Blick* sichtbar.

*Variante 3*:

  - Programm ist gegliedert nach den verschiedenen zu entscheidenden Themen (erst über Pullover entscheiden, dann Hose auswählen).

  - Kriterien der zu fällenden Entscheidungen können unabhängig voneinander beschrieben werden.

Es handelt sich um drei Programme, die dasselbe tun, aber verschiedene Aspekte in den Vordergrund rücken:

  - die Voraussetzungen für einzelne Anweisungen, oder

  - verschiedene sich gegenseitig ausschliessende Fälle, oder

  - verschiedene, voneinander unabhängig zu treffende Entscheidungen.

**Aufgabe 1**

Wie würdest Du folgende Aufgabe lösen? (Quelle: [CodingBat](https://codingbat.com/prob/p138990))

Given three ints, a b c, return true if one of b or c is "close" (differing from a by at most 1), while the other is "far", differing from both other values by 2 or more. Note: Math.abs(num) computes the absolute value of a number.

closeFar(1, 2, 10) → true

closeFar(1, 2, 3) → false

closeFar(4, 1, 3) → true

``` rouge highlight nowrap
public boolean closeFar(int a, int b, int c) {
...
}
```

**Lösungsmöglichkeit 1**

Entscheidungsbaum programmiert:

``` rouge highlight nowrap
public boolean closeFar(int a, int b, int c) {
    boolean closeAB = Math.abs(a - b) <= 1;
    boolean closeAC = Math.abs(a - c) <= 1;
    boolean closeBC = Math.abs(b - c) <= 1;
    if (closeBC) {          // never write 'closeBC == true'
        return false;
    } else if (closeAB) {
        return !closeAC;    // prefer over 'if (closeAC) return false; else return true;'
    } else {
        return closeAC;
    }
}
```

**Lösungsmöglichkeit 2**

Bedingungen als logische Formel ausformuliert:

``` rouge highlight nowrap
public boolean closeFar(int a, int b, int c) {
    boolean closeAB = Math.abs(a - b) <= 1;
    boolean closeAC = Math.abs(a - c) <= 1;
    boolean closeBC = Math.abs(b - c) <= 1;
    if (closeAB && !closeAC && !closeBC) {
        return true;
    } else if (!closeAB && closeAC && !closeBC) {
        return true;
    } else {
        return false;
    }
}
```

**Lösungsmöglichkeit 3**

Bedingung für Resultat `true` in einer einzigen logischen Formel zusammengefasst — Alternative zu Fallunterscheidungen\!

``` rouge highlight nowrap
public boolean closeFar(int a, int b, int c) {
    boolean closeAB = Math.abs(a - b) <= 1;
    boolean closeAC = Math.abs(a - c) <= 1;
    boolean closeBC = Math.abs(b - c) <= 1;
    return (closeAB && !closeAC && !closeBC) || (!closeAB && closeAC && !closeBC);
}
```

**Lösungsmöglichkeit 4**

Logische Formeln lassen sich bisweilen zusammenfassen (s. Mathematik, mgli)

``` rouge highlight nowrap
public boolean closeFar(int a, int b, int c) {
    boolean closeAB = Math.abs(a - b) <= 1;
    boolean closeAC = Math.abs(a - c) <= 1;
    boolean closeBC = Math.abs(b - c) <= 1;
    return closeAB != closeAC && !closeBC;
}
```

**Lösungsmöglichkeit 5**

Kompakte Alternative zu Lösungsmöglichkeit 4

``` rouge highlight nowrap
public boolean closeFar(int a, int b, int c) {
    return (Math.abs(a - b) <= 1)  != (Math.abs(a - c) <= 1) && !(Math.abs(b - c) <= 1);
}
```

Die verschiedenen Lösungsvarianten illustrieren das Wechselspiel zwischen Fallunterscheidungen und logischen Expressions. Die logischen Werte des Datentyps `boolean` werden für die Ablaufsteuerung von Programmen benötigt, denn sie sind die Parameter in Fallunterscheidungen und Wiederholungsanweisungen. Natürlich kann man logische Werte auch ganz normal an Variablen vom Typ `boolean` zuweisen und damit rechnen.

Die Berechnung von logischen Werten kann man sich entweder als sequenziellen Schritt-für-Schritt-Prozess vorstellen, oder als Auswertung *logischer Ausdrücke* (*Expressions*) auf dem aktuellen *Programmzustand*. Letzteres führt meist zu strukturell klareren Programmen, weil sie nicht mit Fallunterscheidungen überfrachtet sind.

**Konkret:**

Anstelle von

``` rouge highlight nowrap
if (x < y) {
    if (y < z) {
        IO.print("x, y, z sind geordnet");
    }
}
```

schreibe

``` rouge highlight nowrap
if (x < y && y < z) {
    IO.print("x, y, z sind geordnet");
}
```

Und anstelle von

``` rouge highlight nowrap
if (x < y) {
    return true;
} else {
    return false;
}
```

schreibe

``` rouge highlight nowrap
return x < y;
```

**Kriterium Lesbarkeit — was ist leichter zu lesen?**

Kommen Dir etwas längere logische Ausdrücke schwerer zu lesen vor, als kaskadierte Fallunterscheidungen? Dann solltest Du Dir bewusst machen, dass das gern bemühte Kriterium der ***Lesbarkeit* sehr stark *subjektiv*** geprägt ist. Jede und jeder findet vor allem das besonders *lesbar*, was den eigenen **Gewohnheiten** entspricht. Die kann man aber **ändern**\!

Dafür muss man allerdings manchmal die Komfortzone verlassen. Aber dazu bist Du ja hier, oder?

Im Laufe Deines Berufslebens wirst Du ziemlich sicher auch **Programme lesen, von Personen — oder von KI — die anderen Schreibweisen und Konventionen folgen**, als jenen, die Du gewöhnt bist. Es lohnt also ein Training auch mit zunächst ungewohnten Formulierungen.

Subjektive Kriterien eignen sich schlecht für objektive Beurteilungen. Anstelle einfach von *besser lesbar* zu sprechen, solltest Du **mit *konkreten Eigenschaften* argumentieren**, wie beispielsweise, dass die *Struktur des Programmtexts derjenigen der Lösungsidee entspricht*, wie im ersten Beispiel oben, oder *konziser* (also auf das wesentliche reduziert) ist, wie im zweiten Beispiel.

**Logische Operatoren in Java**

Die logischen Operatoren in Java werden mit Symbolen geschrieben:

|          |                                |
| -------- | ------------------------------ |
| **Java** | **Bedeutung**                  |
| \!       | not                            |
| &, &&    | and                            |
| |, ||    | or                             |
| \!=      | ungleich, exor, (exclusive or) |

**logische Operatoren im Detail**

|           |       |
| --------- | ----- |
| **\!**    |       |
| **true**  | false |
| **false** | true  |

|           |          |           |
| --------- | -------- | --------- |
| **&, &&** | **true** | **false** |
| **true**  | true     | false     |
| **false** | false    | false     |

|           |          |           |
| --------- | -------- | --------- |
| **|, ||** | **true** | **false** |
| **true**  | true     | true      |
| **false** | true     | false     |

|           |          |           |
| --------- | -------- | --------- |
| **\!=**   | **true** | **false** |
| **true**  | false    | true      |
| **false** | true     | false     |

**exclusive or genau betrachtet**

Umgangssprachlich kann *oder* auf zwei Arten verstanden werden:

  - Im Sinne von *A oder auch B* meint es, dass *mindestens* eines von *A* oder *B* wahr ist, vielleicht aber auch beide. Diese Interpretation wird als *inklusives oder* bezeichnet.

  - Im Sinne von *entweder A oder B* meint es, dass *genau eines* von *A* oder *B* wahr ist, aber nicht beide. Diese Interpretation wird als *exklusives oder* bezeichnet.

Eigentlich sagt aber *exklusiv oder* nichts anderes, als dass die Werte verschieden sein müssen, also *ungleich*. Deswegen verwendet man in Java auch den *ungleich-Operator* für das exklusive oder.

**Unbedingte und bedingte Operatoren**

In der Tabelle oben sind für die Operationen *and* und *or* jeweils zwei Java-Operatoren angegeben. Diese unterscheiden sich nicht im logischen Wert des Resultats. Aus der Perspektive der Mathematik wäre es also egal, welchen man verwendet.

Der Unterschied ist, dass mit den Operatoren mit zwei Zeichen (also `&&` und `||` ) der rechte Teil des Ausdrucks nur ausgewertet wird, wenn das Resultat nicht bereits nach Berechnung des linken Teils feststeht.

Beispiel:

Es soll `x < y && y < z` berechnet werden. Wenn `x < y` nicht wahr ist, ist klar, dass das Resultat `false` sein muss. Ob `y < z` gilt, spielt für das Resultat keine Rolle und braucht deswegen auch nicht ausgewertet zu werden.

Da — im Gegensatz zur Mathematik — Berechnungen in der Informatik Zeit kosten, ist es sinnvoll, wenn möglich solche *Abkürzungen* zu nehmen. Operatoren, die das tun, werden deswegen auch als *short circuit boolean operators* bezeichnet. Eine andere Bezeichnung ist *conditional operator*, weil der rechte Teil der Expression ja nur bedingt berechnet wird.

Es gibt jedoch noch einen zweiten — oft sogar wichtigeren — Grund für die Verwendung der *conditional operators*. Betrachte dieses Beispiel:

``` rouge highlight nowrap
char isBlank (char[] arr, int index) {
    return index >= 0 && index < arr.length && arr[index] == ' ';
}
```

**Aufgabe 2**

Für welche Fälle ist in diesem Beispiel die Verwendung des *conditional and* wichtig? Könnten die einzelnen Teile der Expression auch in einer anderen Reihenfolge geschrieben werden?

**Lösung**

  - `arr[index]` führt zu einer `IndexOutOfBoundsException`, falls `index` kein gültiger Index in das Array ist. Ob der Zugriff mit `index` möglich ist, wird aber gerade durch die ersten beiden Teile der Expression geprüft. Wenn diese Prüfung bereits \`false \` ergibt, wird der Array-Zugriff gar nicht mehr versucht. Durch das *conditional and* ist also die Vorbedingung dafür gesichert, dass der Zeichenvergleich tatsächlich möglich ist.

  - Die Reihenfolge der ersten beiden Bedingungen ist egal, aber die dritte Bedingung muss als letzte stehen.

**Aufgabe 3**

Was ist die Ausgabe eines Aufrufs der folgenden Methode `main`?

``` rouge highlight nowrap
void main() {
    IO.println(!m("a") | m("b") || m("c") | !m("d"));
}

boolean m(String s) {
    IO.println(s);
    return false;
}
```

**Lösung**

``` rouge highlight nowrap
a
b
true
```

Die Expression wird von links nach recht evaluiert. Die ersten beiden Aufrufe von `m` sind mit einem *unbedingten oder* verbunden und werden ausgeführt. Das Resultat ist `true`. Deswegen wird beim *conditional or* die Auswertung beendet.

**Kriterium Laufzeit — in Java kein Unterschied**

Die drei Programme

``` rouge highlight nowrap
if (x < y) {
    if (y < z) {
        IO.println("ordered");
    }
}
```

``` rouge highlight nowrap
if (x < y && y < z) {
    IO.println("ordered");
}
```

und auch

``` rouge highlight nowrap
if (x < y ? y < z : false) {
    IO.println("ordered");
}
```

liefern nicht nur **alle dasselbe Resultat**. Sie laufen alle **exakt gleich schnell** ab, denn der Compiler übersetzt alle drei Programme exakt gleich.

### 5.3. Wiederholungsanweisungen (Schleifen)

Eines der wichtigsten Mittel beim Programmieren ist, einmal programmierte Programmstücke mehrfach hintereinander ausführen zu lassen. Dafür gibt es in der prozeduralen Programmierung *Wiederholungsanweisungen*, auch *Schleifen* genannt.

Es gibt zwei Grundtypen von Aufgaben mit Wiederholungsanweisungen und die meisten prozeduralen Programmiersprachen — so auch Java — bieten dafür je eine eigene Formulierung an:

1.  Tue etwas *für alle* …​
    
      - …​ Zahlen in einem angegebenen Intervall,
    
      - …​ Elemente eines Arrays,
    
      - …​ Zeichen eines Strings,
    
      - …​ etc.

2.  Wiederhole Programm-Schritte, solange ein angestrebter *Zustand noch nicht erreicht ist*, also z.B. …​
    
      - …​ das nächste Zeichen in einem String keine Ziffer mehr darstellt,
    
      - …​ eine Berechnung noch nicht genau genug ist,
    
      - …​ ein Konsolen-Kommando nicht *exit* ist,
    
      - …​ etc.

Für die Aufgaben der ersten Gruppe eignet sich die `for`-Anweisung ("für alle"), für jene der zweiten Gruppe die `while`-Anweisung ("solange").

**for**

Die `for`-Anweisung eignet sich, um den Lesenden zu signalisieren, dass ein Programmblock für *alle* Elemente einer klar umrissenen Menge ausgeführt wird.

Beispiele mit Java

Summiere die Zahlen von 0 bis N (ausschliesslich):

``` rouge highlight nowrap
int sum = 0;
for (int i = 0; i < N; i++) {
    sum = sum + i;
}
```

Summiere alle Werte eines Arrays von `int`-Zahlen:

``` rouge highlight nowrap
int sum = 0;
for (int i = 0; i < arr.length; i++) {
    sum = sum + arr[i];
}
```

Für dieses zweite Beispiel gibt es in Java noch eine andere Schreibweise, die auch als *for each* bezeichnet wird:

``` rouge highlight nowrap
int sum = 0;
for (int x : arr) {
    sum = sum + x;
}
```

**while**

Die `while`-Anweisung eignet sich, um Lesenden zu signalisieren, was nach Beendigung der Wiederholungen gilt (das Gegenteil der Schleifen-Bedingung).

Beispiele mit Java

Wie viele der Zahlen ab 1 muss man der Reihe nach addieren, bis die Summe mindestens 100 ist?

``` rouge highlight nowrap
int i = 1;
int sum = 0;
while (sum < 100) {
    sum = sum + i;
    i++;
}
// sum >= 100
```

Wo in einem Array von Zeichen steht eine Ziffer?

``` rouge highlight nowrap
int i = 0;
while (i < arr.length && !Character.isDigit(arr[i])) {
    i++;
}
// i == arr.length || Character.isDigit(arr[i])
```

Verarbeite Konsolen-Eingaben bis zur Eingabe "exit":

``` rouge highlight nowrap
String cmd = reader.readLine();
while (!cmd.equals("exit")) {
    // process command in cmd
    String cmd = reader.readLine(); // read next command
}
// cmd.equals("exit")
```

Wenn eine `while`-Schleife beendet wird, gilt die hinter dem Schlüsselwort `while` angegebene Bedingung nicht mehr, d.h. sie evaluiert zu `false`. Das muss ja so sein, denn sonst wäre die Schleife ein weiteres Mal ausgeführt worden …​

Man weiss also, dass nach der Wiederholungsanweisung das Gegenteil der Schleifenbedingung wahr ist. Betrachten wir das schematisch, wobei `bed`, `bed1` und `bed2` für logische Ausdrücke stehen:

``` rouge highlight nowrap
while (bed) { ... }
// !bed
```

``` rouge highlight nowrap
while (bed1 && bed2) { ... }
// !(bed1 && bed2) bzw. !bed1 || !bed2
```

``` rouge highlight nowrap
while (bed1 || bed2) { ... }
// !(bed1 || bed2) bzw. !bed1 && !bed2
```

**Die Regel von de Morgan**

Beim Negieren logischer Formeln braucht man oft die Regel von *de Morgan*, die besagt, dass man eine Negation "ausklammern" kann, wenn man gleichzeitig die *und* und *oder* Operationen gegenseitig vertauscht. In den Kommentaren der Beispiele oben siehst Du die Anwendung dieser Regel. Du kannst Dich von der Richtigkeit überzeugen, wenn Du je eine Wahrheitstabelle ausfüllst.

**Genau genommen**

In der Sprache Java ist die `while`-Anweisung elementar und die `for`-Anweisungen sind durch äquivalente `while`-Programme spezifiziert und sie werden vom Compiler auch genauso übersetzt.

Es gilt also, dass

``` rouge highlight nowrap
for (int i = 0; i < n; i++) {
    // some program here
}
```

äquivalent ist zu:

``` rouge highlight nowrap
{
    int i = 0;
    while (i < n) {
        // some program here
        i++;
    }
}
```

Wird, wie im Beispiel, im ersten Teil der `for`-Anweisung eine Variable *deklariert*, so ist deren *Scope* (*Gültigkeitsbereich*) auf den Block in der `for`-Anweisung begrenzt. Das ist an sich gut, denn solches Scoping hilft unerwünschte Seiteneffekte zu vermeiden und erleichtert das Verständnis des Programms, weil man beim Lesen nicht überlegen muss, wo die Variable sonst noch vorkommt.

Um diesen begrenzten Scope auch für das Äquivalent mit der `while`-Anweisung zu erhalten, muss man aus dem Programm einen separaten Block machen, was durch die umgebenden geschweiften Klammern erreicht wird.
