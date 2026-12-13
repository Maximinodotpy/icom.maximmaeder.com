# W01-Strukturiertes-Programmieren – Uebersicht

## [Woche 1: Strukturiertes Programmieren mit Java](https://prog1.pages.fhnw.ch/2026hs/docs/w01-programmieren/)

[**](index.pdf)

### Motivation

Der Begriff *Programmieren* fasst viele Tätigkeiten zusammen — viel mehr als das populäre Wort *Coden*. Zunächst musst Du für eine gegebene Aufgabe überhaupt einen Lösungsweg finden. Meist wirst Du dazu zunächst die eigentliche Aufgabe in kleinere Teilaufgaben zerlegen, diese allenfalls wiederum in kleinere Teile, usw., bis Du für eine Teilaufgabe ein Dir bekanntes Verfahren programmieren oder eine bereits anderswo programmierte Operation aufrufen kannst.

Deine ersten Schritte im Programmieren waren vermutlich *Ablauf-orientiert*, d.h. Du beschreibst, was bei der Programmausführung der Reihe nach *passieren* muss. *Sequenzen*, *Fallunterscheidungen* und *Wiederholungen* bilden die grundlegenden Strukturen dabei. Wir wollen dem eine zweite Sichtweise hinzufügen: Die Programmabläufe verändern den *Zustand* von Variablen. Wenn Du *Zustands-orientiert* über Deine Programme nachdenkst, kannst Du leichter über grössere Programmstücke (Blöcke) nachdenken und argumentieren.

Die tatsächliche Lösung einer Aufgabe durch ein Programm musst Du unmissverständlich präzise formulieren. Natürlichsprachliche Sätze bleiben oft zu ungenau. Deswegen verwendet man *formale Sprachen* — *Programmiersprachen* — in unserem Fall *Java*.

### Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ verstehen, wie wir Modul *Programmieren 1* zusammenarbeiten wollen.

  - …​ verschiedene grundlegende Arten von Fragestellungen beim Programmieren unterscheiden können.

  - …​ erklären können, warum Programmieren vor allem auch heisst, einen Lösungsansatz nachvollziehbar darzustellen und warum dafür eine formale Sprache wichtig ist.

  - …​ die logischen bzw. Boolschen Operationen kennen und sinnvoll anwenden können.

  - …​ Bedingungen an den Programmzustand bzw. die Werte von Variablen mit Zeichnungen bzw. Skizzen visualisieren daraus exakte Programmschritte ableiten können.

  - …​ das Verfahren der sequenziellen Suche verstehen, es für verschiedene Muster von Fragestellungen angepasst anwenden und einem Muster folgend in Java formulieren können.

  - …​ das Verfahren der binären Suche verstehen, es auf spezifische Fragestellungen anwenden und mithilfe einer Skizze fehlerfrei in Java formulieren können.

### Plan für den Gruppenanlass

1.  Suchen in Kartenstapeln: Eine kurze Übung zum Einstieg mit Fokus auf das zustandsorientierte Denken

2.  Sequenzielles Suchen: Was lässt sich aus dem Zustand der Variablen ableiten? (gemeinsam / individuell erarbeiten)

3.  Binäre Suche: Wie kann man das korrekt programmieren? (gemeinsam / individuell erarbeiten)

4.  Start der Programmieraufgaben (individuelles Programmieren)

### Zusätzliches Material

[Java-Projekt *Search-Algorithms* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/9302911d-f2d2-404a-842e-042156ba9d2d/accept)

---

# W01-Strukturiertes-Programmieren – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w01-programmieren/lernprogramm.html)

[**](lernprogramm.pdf)

### 1\. Ziel des Moduls Programmieren 1

Im Modul *Programmieren 1* vertiefst Du Dich in verschiedene Denkweisen, die dem Programmieren zugrunde liegen.

**Computational Thinking**  
Dazu gehört, zu lösende Aufgaben in einzelne Teilaufgaben zu zerlegen (*Dekomposition*) und Muster in Teilaufgaben zu erkennen und Lösungen für solche Aufgaben routiniert und einheitlich anzuwenden (*Muster-Erkennung*). Dazu kommen *Abstraktion* bei der Erklärung von Lösungsansätzen und das Kennenlernen grundlegenden *Algorithmen*. Bisweilen werden diese vier Denkweisen auch als *Computational Thinking* bezeichnet.

**Engineering**  
In letzter Konsequenz dient *Programmierung* dazu, Maschinen herzustellen, die zuverlässig und unter Einhaltung von Sicherheitsanforderungen die Aufgaben mit angemessenem Aufwand lösen, für die sie gedacht sind. Das Spektrum solcher Aufgaben reicht von der Unterhaltungsindustrie (Spiele, etc.), über Handel (z.B. Web Shops, Ticketing-Systeme), Vermögensverwaltung (Banken-Systeme, Kontoführung) bis zu Maschinen, deren Fehlfunktion Leben gefährten kann (Medizingeräte, Fahr- und Flugzeuge).

Wenn Du an der Herstellung von Maschinen arbeitest, gehst Du einer *Ingenieurs-Tätigkeit* nach, d.h. Du betreibst *Engineering*. Dazu gehören zwei grundsätzliche sich ergänzende Elemente: *erklärbare Lösungsansätze* und die Diskussion mit anderen Menschen darüber, sowie das systematische *Überprüfen* (*Testen*) der Produkte. Beides brauchst Du, um die *Verantwortung* für die Resultate Deiner Arbeit übernehmen zu können: Du musst andere Personen von Deinen Überlegungen und deren Umsetzung *überzeugen* können.

### 2\. Voraussetzungen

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

### 3\. Programmieren – was ist das eigentlich?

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



Abbildung 1. Fünf Säulen des Programmierens

**Mögliche Lösung**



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

### 4\. Das macht doch in Zukunft alles die KI …​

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



**KI beim Programmieren-Lernen nutzen?**

Im Modul *Programmieren 1* wirst Du Aufgaben antreffen, die auch die KI lösen kann. Oft könntest Du übrigens sogar eine Lösung mit einer Internet-Suche finden. **Löse die Aufgaben trotzdem selbst.**

Sinn unserer Aufgaben ist es, dass Du etwas über die Überlegungen lernst, die Dich zu einer eigenen Lösung führen. **Der Weg zur Lösung ist wichtiger als die Lösung selbst.** → [This is Learning](resources/Sousanis-Ai-Standalone.pdf). Nur wenn Du Dir Deinen eigenen Weg suchst und die dabei auftauchenden Fragen beantwortest, lernst Du die wesentlichen Überlegungen kennen, die Dir erlauben, später auch ähnliche Aufgaben zu lösen. **Eine fertige Lösung auswendig zu lernen, genügt dafür nicht.**

Du darfst Dir aber selbstverständlich mit Deinen Fragen Unterstützung bei uns Dozierenden, den Tutoren und Tutorinnen oder Mitstudierenden in Deiner Lerngruppe holen.

### 5\. Prozedurale Programmierung mit Java

#### 5.1. Die Programmiersprache als Kommunikationsmittel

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

#### 5.2. Fallunterscheidungen und logische Ausdrücke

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

#### 5.3. Wiederholungsanweisungen (Schleifen)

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

---

# W01-Strukturiertes-Programmieren – Basisaufgaben

## [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w01-programmieren/basisaufgaben.html)

[**](basisaufgaben.pdf)

In folgenden Aufgaben kannst Du die Inhalte aus dem [Lernprogramm](lernprogramm.html) einüben und prüfen, ob Du alles verstanden hast. Es sind kleine Aufgaben, die Du am besten mit Stift und Papier löst, da es nicht viel zu schreiben, sondern vor allem zu denken gilt.

### 1\. Fallunterscheidungen und Logik

1.  Formuliere kürzer:
    
    ``` rouge highlight nowrap
    // int day has an arbitrary value
    if (day >= 1 && day <= 5) {
        IO.println("working day");
    }
    if (day == 6 || day == 7) {
        IO.println("weekend");
    }
    if (day <= 0 || day > 7) {
        IO.println("error");
    }
    ```
    
    **Lösung**
    
    ``` rouge highlight nowrap
    // int day has an arbitrary value
    if (day < 1 || day > 7) {
        IO.println("error");
    } else if (day < 6) {
        IO.println("working day");
    } else {
        IO.println("weekend");
    }
    ```

2.  Formuliere ohne Fallunterscheidung:
    
    ``` rouge highlight nowrap
    boolean b;
    if (Character.isDigit(ch)) {
        b = false;
    } else {
        b = true;
    }
    ```
    
    **Lösung**
    
    ``` rouge highlight nowrap
    boolean b = !Character.isDigit(ch);
    ```

3.  Formuliere ohne Fallunterscheidung:
    
    ``` rouge highlight nowrap
    if ("valid".equals(str)) {
        IO.println(true);
    } else {
        IO.println(false);
    }
    ```
    
    **Lösung**
    
    ``` rouge highlight nowrap
        IO.println("valid".equals(str));
    ```

4.  Für wie viele verschiedene Belegungen der Variablen `boolean a, b, c` ergibt die Java-Expression `a == b == c` den Wert `true`?
    
    **Lösung**
    
    `a == b == c` ergibt in genau den **4** Fällen `true`, in denen die Anzahl der Variablen `a`, `b` und `c` mit Wert `true` *ungerade* ist.

### 2\. Steuersatz

Die Gemeinde Exemplikon im Kanton Innerwald hat die Einkommenssteuer folgendermassen geregelt:

  - Bis zu einem Einkommen von 50'000 Fr. einschliesslich beträgt der Steuersatz 5%.

  - Ist das Einkommen höher, aber nicht mehr als 80'000 Fr., ist das gesamte Einkommen mit 6% zu versteuern.

  - Bei noch höheren Einkommen bis 100'000 Fr. gilt ein Steuersatz von 8%.

  - Wer ein noch höheres Einkommen hat, bezahlt 11%.

  - Bei verheirateten Personen wird der so ermittelte Steuersatz grundsätzlich um 3% reduziert.

Programmiere eine Fallunterscheidung, die anhand der Werte einer `int`-Variablen `income` und einer `boolean`-Variable `married` die zu bezahlende Steuer berechnet (`int`-Variable `tax`).

**Lösung**

``` rouge highlight nowrap
int rate;
if (income <= 50_000) {
    rate = 5;
} else if (income <= 80_000) {
    rate = 6;
} else if (income <= 100_000) {
    rate = 8;
} else {
    rate = 11;
}

if (married) {
    rate -= 3;
}

int tax = income * rate / 100;
```

### 3\. Lichtsignale und Geschwindigkeiten

Eisenbahnlichtsignale des [System L der Schweizer Eisenbahnen](https://gleis3a.de/threads/img/signalsystemschweiz/signalsystemschweiz01.svg?171066) arbeitet mit bis zu sechs Lampen (1 rote, 2 orange, 3 grüne), um erlaubte Geschwindigkeiten zu signalisieren. Dabei gelten folgende Regeln:

  - Leuchtet nur die rote Lampe: Halt (Geschwindigkeit 0)

  - Leuchtet genau eine grüne Lampe: Es gilt die jeweilige Streckengeschwindigkeit (ortsabhängig)

  - Leuchtet die orange und genau eine grüne Lampe: : 40 km/h erlaubt

  - Leuchten genau zwei orange Lampen: ebenfalls 40 km/h erlaubt

  - Leuchten genau zwei grüne Lampen: 60 km/h erlaubt

  - Leuchten genau drei grüne Lampen: 90 km/h erlaubt

In einem Programm seien drei `int`-Variablen (`red`, `orange`, `green`) deklariert, deren Inhalt die Anzahl leuchtender Lampen der entsprechenden Farbe angeben. Ausserdem enthält die `int`-Variable `vMax` die ortsabhängige Maximalgeschwindigkeit.

1.  Nimm an, dass die Variablen `red`, `orange`, `green` und `vMax` im Sinne obiger Regeln korrekt belegt sind, d.h. beispielsweise nicht ein rotes und ein grünes Licht zugleich leuchten können. Ausserdem soll das Signal keine Geschwindigkeit über der ortsabhängigen Höchstgeschwindigkeit zeigen.
    
    Programmiere eine Fallunterscheidung, die einer neuen `int`-Variablen die maximal erlaubte Geschwindigkeit zuweist.
    
    **Lösung**
    
    ``` rouge highlight nowrap
    int speed;
    if (red == 1) {
        speed = 0;
    } else if (green == 1 && orange == 0) {
        speed = vMax;
    } else if (orange != 0) {
        speed = 40;
    } else if (green == 2) {
        speed = 60;
    } else {
        speed = 90;
    }
    ```

2.  Programmiere eine zweite Fallunterscheidung, die ohne die Konsistenz-Annahme aus Teilaufgabe a. auskommt und die Geschwindigkeit `0` ergibt, falls das Signalbild ungültig ist. Das Resultat soll in keinem Fall den Wert von `vMax` überschreiten.
    
    **Lösung**
    
    ``` rouge highlight nowrap
    int speed = 0;
    if (red == 0) {
        if (orange == 0) { // red == 0 && orange == 0
            if (green == 1) {
                speed = vMax;
            } else if (green == 2) {
                speed = 60;
            } else if (green == 3) {
                speed = 90;
            }
        } else if (green == 1 && orange == 1 || green == 0 && orange == 2) {
            speed = 40;
        }
        if (speed > vMax) {
            speed = vMax;
        }
    }
    ```

### 4\. Anzahl negative Zahlen im Array

Gesucht ist ein Programm, das zählt, wie viele Elemente in einem Array von ganzen Zahlen (`int[]`) einen negativen Wert haben.

Vervollständige dazu:

``` rouge highlight nowrap
int[] nums; // assume this to be initialized

// write your program here

IO.println("There are " + n + " negative numbers.");
```

**Lösung**

``` rouge highlight nowrap
int[] nums; // assume this to be initialized
int n = 0;
for (int i = 0; i < nums.length; i++) {
    if (nums[i] < 0) {
        n++;
    }
}
IO.println("There are " + n + " negative numbers.");
```

### 5\. Grösster Zahlenwert im Array

Gesucht ist ein Programm, das den grössten Wert in einem Array von ganzen Zahlen (`int[]`) ermittelt.

Vervollständige dazu:

``` rouge highlight nowrap
int[] nums; // assume this to be initialized

// write your program here

IO.println("The maximum value is " + max);
```

**Lösung**

``` rouge highlight nowrap
int[] nums; // assume this to be initialized
int max = nums[0];
for (int i = 1; i < nums.length; i++) {
    if (nums[i] > max) {
        max = nums[i];
    }
}
IO.println("The maximum value is " + max);
```

### 6\. Schreibe ohne `break`

Schreibe folgendes Programm so um, dass es ohne `break` auskommt, aber immer noch dasselbe Resultat liefert.

**Tipp:** Überlege, unter welcher Bedingung die Schleife jeweils ein weiteres Mal durchläuft.

``` rouge highlight nowrap
char[] text; // assume this to be initialized
int i;
for (i = 0; i < text.length; i++) {
    if (text[i] == ' ') {
        break;
    }
}
if (i < text.length) {
    IO.println("blank at pos. " + i);
} else {
    IO.println("no blank");
}
```

**Lösung**

``` rouge highlight nowrap
char[] text; // assume this to be initialized
int i = 0;
while (i < text.length && text[i] != ' ') {
    i++;
}
if (i < text.length) {
    IO.println("blank at pos. " + i);
} else {
    IO.println("no blank");
}
```

---

# W01-Strukturiertes-Programmieren – Vertiefungsaufgaben

## [Vertiefungsaufgaben: Suchen in Sequenzen](https://prog1.pages.fhnw.ch/2026hs/docs/w01-programmieren/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

Im [Lernprogramm](lernprogramm.html), bzw. im Unterricht am Montag hast Du die Grundlagen vom strukturierten Programmieren in Java kennengelernt (oder aufgefrischt) und diese vielleicht in den [Basisaufgaben](basisaufgaben.html) bereits etwas geübt. Anhand der folgenden Aufgaben lernst Du nun, wie Du für einige bestimmte Arten von Problemen *systematisch* gute Lösungen programmieren kannst. Dazu wirst Du zuerst eine Reihe von Überlegungen «auf Papier» entwickeln, aber diese in einem zweiten Schritt auch auf konkrete Programmierprobleme anwenden.

|    |                                                              |
| -- | ------------------------------------------------------------ |
| ** | Folgende Aufgaben bearbeiten wir im Gruppenanlass gemeinsam. |

### 1\. Suchen in Kartenstapeln

Das folgende kleine "Zirkeltraining" soll eine frische Sicht auf eine grundlegende Art von Programmen geben. Versuche nicht "in Programm Code" zu denken, sondern in "Kommunikation".

<table>
<colgroup>
<col style="width: 50%" />
<col style="width: 50%" />
</colgroup>
<tbody>
<tr class="odd">
<td><em></em></td>
<td><div class="paragraph">
<p>Bei allen diesen Aufgaben:</p>
</div>
<div class="paragraph">
<p><strong>Bitte verändert die Karten nicht. Nicht beschriften, nicht knicken, nichts abschneiden …; wir wollen die Karten gerne noch öfter verwenden!</strong></p>
</div></td>
</tr>
</tbody>
</table>

Auf einigen Tischen sind Stapel mit (verdeckten) Karten und je Tisch einer anderen Aufgabe vorbereitet. Jede Karte zeigt (auf der verdeckten Seite) eine Zahl.

1.  Verteilt Euch in etwa gleich grossen Gruppen an diese Tische. Lest die Aufgabe an Eurem Tisch und diskutiert kurz (≤ 2 min.), wie Ihr die Aufgabe als Menschen lösen würdet.
    
    Stellt Euch dann vor, die Zahlen seien im Computerspeicher in einem Array abgelegt. Überlegt kurz (≤ 2 min.), welchen Einschränkungen ein Computer unterliegt, die Ihr als Menschen nicht habt.

2.  Als Nächstes sollt Ihr *beginnen* die an diesem Tisch gestellte Aufgabe zu lösen. Dazu dürft Ihr insgesamt *drei bis vier Karten* (einzeln) umdrehen und die Zahl darauf anschauen. (Wenn Ihr versehentlich zusätzliche Kartenwerte seht, ignoriert dieses Wissen bitte.)

3.  Im nächsten Schritt sollt Ihr als Gruppe nun an einen anderen Tisch wechseln und eine andere Gruppe wird an Euren Tisch kommen.
    
    Überlegt, welche Information Ihr den "Nachfolgenden" geben müsst, damit sie an der Lösung der Aufgabe *weiterarbeiten* können.
    
    Hinterlasst diese Information schriftlich auf einem Zettel. Ihr dürft dabei aber *nicht* einfach alle gesehenen Zahlen aufschreiben\! Welche Information genügt, damit die Nachfolgenden die Aufgabe fortsetzen können?

4.  Wechselt nun an einen anderen Tisch, schaut Euch dort die Aufgabe und die dazu hinterlassene Information an. Was könnt Ihr daraus schliessen? Wie könnt Ihr diese Information erweitern, indem Ihr ebenfalls drei bis vier Karten anschaut?
    
    Hinterlasst ein entsprechendes *Update* und wechselt anschliessend an einen dritten Tisch.

5.  Wenn Ihr reihum alle Tische besucht habt, überlegt, was die verschiedenen Aufgaben gemeinsam haben und was sie unterscheidet. Beantwortet diese Fragen jeweils mit ein paar Stichworten:
    
      - Woraus besteht die Information, die schrittweise aufgebaut wird?
    
      - Wie sieht jeweils ein nächster Schritt aus, um dieses Wissen zu erweitern?
    
      - Wie lange muss dieser Prozess fortgesetzt werden, in welchen Situationen kann er beendet werden?

**Aufgaben für diesen Zirkel**

1.  Wie viele durch 4 teilbare Zahlen enthält der Kartenstapel?

2.  Welche ist die grösste Zahl im Kartenstapel?

3.  Enthält der Stapel eine Zahl grösser als 90?

4.  Sind alle Zahlen im Kartenstapel zweistellig (≥ 10, \< 100)?

### 2\. Sequenzielles Suchen

Übertrage nun die Beobachtungen aus dem Suchen in Kartenstapeln auf Computer-Programme.

Eine sequenzielle Suche, z.B. in den Elementen eines Arrays, besteht *immer* aus einzelnen Schritten, in denen *jeweils ein weiteres Element* der Sequenz betrachtet wird. Implizit wird so *Schritt für Schritt Wissen über einen Teil der Sequenz gesammelt*. Bei jedem Schritt wird die Teil-Sequenz, über deren Elemente etwas bekannt ist, um ein Element länger.

Was dieses Wissen genau ist, hängt von der zu lösenden Aufgabe ab. Beispiele können sein:

In den bisher betrachteten Elementen …​

  - …​ gibt es genau drei durch vier teilbare Zahlen.

  - …​ ist 42 die grösste Zahl.

  - …​ gibt es keinen Wert grösser als 90.

  - …​ sind alle Werte zweistellig.

Die grundlegende Struktur eines solchen Programms sieht also so aus:

``` rouge highlight nowrap
// assuming the relevant sequence starts at the first array element
int i = 0;
some type of loop here {
    consider element with index i and update knowledge
    i++;
}
evaluate result of the search
```

#### 2.1. Beispiel: Ermittle Anzahl der durch 4 teilbaren Zahlen

Zeichnet man so ein Array auf, kann man sich vorstellen, eine solche Schleife wäre eine Weile gelaufen und würde dann quasi mit einer Pausentaste angehalten, gerade wenn ein Durchlauf zu Ende ist, bevor der nächste beginnt (s. [Abbildung 1](#array_schema_with_i)).



Abbildung 1. **Schematische Darstellung eines Arrays mit markierten Elementen**

In [Abbildung 1](#array_schema_with_i) sind diejenigen Elemente farbig markiert, über die ein Programm nach obigem Muster Informationen angesammelt hat.

Wie diese *Informationen* repräsentiert werden, hängt natürlich von der zu lösenden Aufgabe ab. Betrachten wir das Beispiel, dass die Anzahl der durch 4 teilbaren Zahlen gesucht ist. Dann muss im Programm die Information repräsentiert sein, wie viele solche Elemente im bereits "abgesuchten Bereich" enthalten sind.

Information zu repräsentieren heisst im Allgemeinen, eine Programmvariable zu unterhalten. Nennen wir diese Variable hier kurz `n4` (die Anzahl von Vielfachen von 4 — der Gültigkeitsbereich dieser Variablen ist ja eher klein, es genügt also ein kurzer Name).

In der gefärbten Zeichnung in [Abbildung 1](#array_schema_with_i) kannst Du ablesen, wie sich der Wert von `n4` entwickeln muss, wenn `i` um eine Position nach rechts geschoben werden soll. Bei diesem Beispiel braucht es eine Fallunterscheidung:

-----

-----

Damit hast Du den Kern einer Lösung bereits programmiert. Was übrig bleibt, ist eine Wiederholungsanweisung, die diesen Kern umgibt und genügend oft ausführt.

**Aufgabe:** Markiere in [Abbildung 2](#array_schema) alle Elemente farbig, über die `n4` Information enthalten soll, *wenn das Programm fertig ist*. Leite daraus ab, welchen Wert die Variable `i` dann haben muss und trage sie in der Zeichnung am entsprechenden Ort ein.



Abbildung 2. Schematische Darstellung eines Arrays

Nun musst Du nur noch überlegen, wie der Programmzustand am Anfang des Programms sein muss. Denke nochmal an die Kartenstapel: Welches Wissen hattet Ihr, *bevor* die allererste Karte umgedreht worden war? Welche Anfangswerte ergeben sich daher für `i` und `n4`?

**Aufgabe:** Setze die bis hierher gemachten Überlegungen und Lösungsbestandteile zusammen und schreibe das ganze Programm auf, das die Anzahl der durch 4 teilbaren Zahlen in einem `int`-Array ermittelt. Wähle den dafür geeigneten Typ von Wiederholungsanweisung.

`int numberOfMultiplesOf4(int[] arr) {`

-----

-----

-----

-----

-----

-----

`}`

#### 2.2. Beispiel: Gibt es einen Wert grösser als 90?

Betrachte als zweites Beispiel die Frage, ob eine Sequenz von Werten eine Zahl grösser als 90 enthält.

Studiere dazu das folgende Programm:

``` rouge highlight nowrap
int[] arr; // assume this to be initialized
int i = 0;
while (i < arr.length && arr[i] <= 90) {
    i++;
}
boolean hasValueExceeding90 = ?; // needs completion
```

Die `while`-Anweisung wird beendet, sobald die Antwort bekannt ist. Weitere Rechenschritte wären Zeit- und Energie-Verschwendung. Sie würden sogar einen Teil der ermittelten Information wieder zerstören.

**Aufgabe:**

  - Betrachte nochmals [Abbildung 1](#array_schema_with_i). Welche Aussage kannst Du bei dieser Aufgabe über die markierten Elemente machen?

  - Setze diese Aussage voraus und nimm an, das Element an der Position `i` habe den Wert 91. Was kannst Du dann über den Wert von `i` nach Beendigung der Schleife und was über die Elemente im Array aussagen?

  - Nimm nun an, es gäbe *kein einziges* Element grösser als 90 im ganzen Array. Was gilt dann nach Beendigung der Schleife?

  - Schliesse aus diesen Überlegungen, welcher *logische Ausdruck* im Programm anstelle des Fragezeichens stehen sollte. Wie lässt sich der Wert für die Variable `hasValueExceeding90` am einfachsten ermitteln?

#### 2.3. Algorithmus: Sequenzielle Suche

In den vorherigen beiden Abschnitten sowie mit den Zahlenkarten hast Du Aufgaben bearbeitet, die sich in zwei Grundtypen einteilen lassen:

1.  Aufgaben, zu deren Lösung *alle* Elemente betrachtet werden müssen (Suche nach dem grössten Wert, Zählen, Summe berechnen usw.)

2.  Aufgaben, zu deren Lösung es *möglicherweise nicht nötig ist* alle Elemente zu betrachten (Suche nach einem bestimmten Wert oder nach einem Wert mit einer bestimmten Eigenschaft).

Für die Aufgaben des ersten Typs eignet sich der Denkansatz der `for`-Schleife. Bildlich: Alle Karten müssen einmal in die Hand genommen werden und für jede dieser Karten wird das *Wissen* über die Kartenmenge als Ganzes erweitert.

Aufgaben des zweiten Typs funktionieren grundsätzlich anders. Bildlich: Hier wird nach *der ersten Karte mit einer bestimmten Eigenschaft* gesucht. Der dazu passende Algorithmus ist:

``` nowrap
Solange
        noch nicht alle Karten einmal angeschaut wurden
        und
        die "oberste" Karte die gesuchte Eigenschaft (auch) nicht hat:
    Lege diese Karte beiseite.

Ist keine Karte mehr übrig,
    gibt es keine mit der gesuchten Eigenschaft
ansonsten
    ist die zuletzt aufgedeckte Karte _die erste_ solche Karte.
```

**Noch allgemeiner formuliert:**

Dieser Algorithmus *sequenzielle Suche* lässt sich auf jegliche sequenzielle Strukturen anwenden: Kartenstapel, Arrays, Dateien, die natürlichen Zahlen usw., bei denen jeweils ein Element nach dem anderen (eine *Sequenz von Elementen*) betrachtet werden kann.

Dabei verwendet man idealerweise das folgende Lösungsmuster:

**Such-Aufgabe allgemein formuliert:** Suche in einer Sequenz `s` von Elementen das erste mit der Eigenschaft `E`.

**Lösungsmuster:**

``` rouge highlight nowrap
Element fokus = erstes Element aus s;
while (fokus existiert && !(fokus erfüllt E)) {
    fokus = nächstes Element aus s;
}
boolean found = fokus existiert;
```

#### 2.4. Aufgaben für sequenzielles Suchen

Das gezeigte Lösungsmuster eignet sich also für jegliche Aufgaben, bei denen in einer Sequenz ein *erster Wert* gesucht werden soll. Davon gibt es einige mehr als nur nach einem bestimmten Wert zu suchen.

Auch die folgenden Aufgaben lassen sich mit sequenzieller Suche und damit auf immer gleiche Art lösen. Du musst nur jeweils überlegen, *wonach genau* eigentlich gesucht werden muss, und wie das Resultat (Suche erfolgreich oder nicht) zu nutzen ist.

Löse dazu die folgenden Aufgaben mit Papier und Stift. Wenn Du systematisch das Muster anwendest, sollte das mit wenigen Minuten pro Aufgabe möglich sein.

1.  Schreibe ein Programm, das in einer Variablen `hasZero` berechnet, ob `int[] a` mindestens ein Element mit Wert 0 enthält.
    
    Dazu muss gesucht werden nach:
    
    -----
    
    Programm:
    
    -----
    
    -----
    
    -----
    
    -----
    
    ` boolean hasZero =  `

2.  Schreibe ein Programm, das prüft, ob alle Werte in `int[] a` grösser als 0 sind.
    
    Dazu muss gesucht werden nach:
    
    -----
    
    Programm:
    
    -----
    
    -----
    
    -----
    
    -----
    
    ` boolean allPositive =  `

3.  Schreibe ein Programm, das nachprüft, dass zwei Arrays `int[] a` und `int[] b` genau gleich sind, d.h. bei jedem Index dieselben Werte enthalten. Du darfst annehmen, dass die Arrays dieselbe Länge haben.
    
    Dazu muss gesucht werden nach:
    
    -----
    
    Programm:
    
    -----
    
    -----
    
    -----
    
    -----
    
    ` boolean arraysEqual =  `

4.  Schreibe ein Programm, das *die erste 2er-Potenz* findet, die grösser als 123'456 ist.
    
    Dazu muss gesucht werden nach:
    
    -----
    
    Programm:
    
    -----
    
    -----
    
    -----
    
    -----
    
    `IO.println(`

5.  Schreibe ein Programm, das prüft, ob die Werte in einem `int[] a` aufsteigend geordnet sind. Das Array darf auch einzelne Werte mehrmals enthalten. Tipp: Überlege genau, was hier genau "Anfang" und "Ende" der Sequenz sind. Mache eine Skizze dazu\!
    
    Dazu muss gesucht werden nach:
    
    -----
    
    Programm:
    
    -----
    
    -----
    
    -----
    
    -----
    
    ` boolean isOrdered =  `

### 3\. Binäre Suche

Spiele mit ein paar anderen Studierenden *Zahlenraten*:

Eine Person denkt sich eine Zahl zwischen 1 und 1'000 aus. Deine Aufgabe ist es, diese Zahl zu erraten. Dazu darfst Du nach einzelnen Zahlen fragen. Als Antwort erhältst Du die Information, ob die gedachte Zahl gleich, kleiner oder grösser der gefragten Zahl ist.

Welche Strategie wendest Du beim Raten an? Warum?

Das bei diesem Spiel optimale Verfahren — der optimale Algorithmus — ist bekannt unter dem Namen *binäre Suche* oder *binary search*.

Die Grundidee ist einfach zu verstehen und zu erklären. Um sie fehlerfrei und ohne langes Herumprobieren (*debuggen?*) in ein Programm umzusetzen, lohnt es, ein paar grundlegende Überlegungen anzustellen. Beginne nochmal mit einer Veranschaulichung mit Zahlenkarten.

#### 3.1. Binäre Suche mit Zahlenkarten

Trefft Euch nochmal in den Gruppen vom Anfang.

1.  Jede Gruppe nimmt sich ca. 20 beliebige Zahlenkarten, ordnet diese aufsteigend und legt sie in dieser Reihenfolge verdeckt in einer Reihe aus.
    
    Schreibt dann auf einen Zettel eine Zahl zwischen 1 und 100, die *auf keiner* Eurer Zahlenkarten steht, aber *irgendwo dazwischen* liegt. Legt diesen Zettel offen lesbar auf den Tisch.

2.  Wechselt nun an einen anderen Tisch.
    
    Die zu lösende Aufgabe besteht darin, herauszufinden, wie viele Karten Zahlen enthalten, die kleiner sind, als diejenige auf dem Zettel. Oder, um dieselbe Frage anders zu formulieren, zwischen welchen beiden Karten in der Kartenreihe eine Karte mit der Zahl auf dem Zettel einsortiert werden müsste.
    
    Natürlich könntet Ihr alle Karten der Reihe nach anschauen (sequenzielle Suche). Das Ziel ist aber, möglichst wenige Karten umdrehen zu müssen.
    
    Verwendet die Strategie vom *Zahlenraten*. Überlegt, wie Ihr dazu vorgehen müsst.

3.  Beginnt die Suche auf der Basis Eurer Überlegungen. Wieder sollt Ihr sie aber nicht zu Ende führen, sondern nur zwei oder drei Karten anschauen und dann wieder verdeckt zurücklegen.
    
    Dokumentiert Euer dadurch aufgebautes "Wissen" so, dass andere damit weiterarbeiten können. Ihr dürft einen Zettel beschreiben (aber nicht die Karten\!) ohne Zahlen zu nennen, und auf dem Tisch könnt Ihr Markierungen deponieren (z.B. Stifte oder Papierstreifen hinterlassen). Ordnet die Karten selbst nicht um\!

4.  Wechselt nun an einen anderen Tisch, um dort die Suche auf Basis der vorgefundenen Informationen fortzusetzen. Wechselt eventuell auch noch ein weiteres Mal.

5.  Diskutiert zum Abschluss, wie diese Art der Suche funktioniert und welche Information über die Karten dabei gesammelt wird. Woran merkt man, dass die Suche beendet ist?

#### 3.2. Binäre Suche im Array aufzeichnen

Vermutlich habt Ihr beim Experiment mit den Zahlenkarten in den meisten Fällen *zwei Markierungen* benötigt, um zu kennzeichnen, auf welchen Karten zu kleine Zahlen stehen und auf welchen zu grosse.

Ein Computerprogramm wird dementsprechend *zwei Indexvariablen* benötigen, um die Elemente eines Arrays genauso aufzuteilen. [Abbildung 3](#array_schema_with_i_j) zeigt diese Situation schematisch.



Abbildung 3. Schematische Darstellung eines Arrays der Länge `l`

Wie waren diese Grenzen beim Experiment mit den Karten markiert? Waren jeweils Markierungen *zwischen zwei Karten* angebracht, oder haben sie auf Karten selbst gezeigt, wie das ein Index im Computerprogramm tut?

Wiederholt eventuell die Suche mit den Karten. Achtet aber diesmal darauf, dass nur Markierungen auf Positionen von Karten erlaubt sind, nicht dazwischen. Was müsst Ihr jetzt dem Nachfolge-Team (zusätzlich) mitteilen?

**Aufgabe:**

Bei dieser Aufgabe gibt es mehr als eine Lösungsmöglichkeit (genaugenommen vier). Es kommt nicht darauf an, welche Du wählst.

1.  Markiere in [Abbildung 3](#array_schema_with_i_j) diejenigen Elemente, von denen im Programmlauf bekannt sein soll, dass sie *kleiner* sind als der vorgegebene Wert.
    
    Beschreibe den Zusammenhang zwischen den Elementen im Array und dem Index `i` in [Abbildung 3](#array_schema_with_i_j):
    
    -----
    
    -----
    
    -----

2.  Markiere in [Abbildung 3](#array_schema_with_i_j) diejenigen Elemente, von denen im Programmlauf bekannt sein soll, dass sie *grösser* sind als der vorgegebene Wert.
    
    Beschreibe den Zusammenhang zwischen den Elementen im Array und dem Index `j` in [Abbildung 3](#array_schema_with_i_j):
    
    -----
    
    -----
    
    -----

3.  Der Index `m` soll nun das Element in der Mitte zwischen `i` und `j` bezeichnen: `int m = (i + j) / 2;`
    
    [Abbildung 4](#array_schema_with_i_m_j_1) und [Abbildung 5](#array_schema_with_i_m_j_2) zeigen diese Situation.
    
    Nimm an, an der Stelle `m` enthalte das Array eine Zahl, die *kleiner* ist als der vorgegebene Wert. Markiere in [Abbildung 4](#array_schema_with_i_m_j_1) analog zu [Abbildung 3](#array_schema_with_i_j) das *erweiterte Wissen*, das sich daraus ergibt.
    
    Zeichne ausserdem ein, welches Element der Index `i` jetzt neu bezeichnen muss so, dass es mit Deiner Antwort auf 1. übereinstimmt.
    
    
    
    Abbildung 4. Schematische Darstellung mit Index `m`

4.  Nimm an, an der Stelle `m` enthalte das Array eine Zahl, die *grösser* ist als der vorgegebene Wert. Markiere in [Abbildung 5](#array_schema_with_i_m_j_2) analog zu [Abbildung 3](#array_schema_with_i_j) das *erweiterte Wissen*, das sich daraus ergibt.
    
    Zeichne ausserdem ein, welches Element der Index `j` jetzt neu bezeichnen muss so, dass es mit Deiner Antwort auf 2. übereinstimmt.
    
    
    
    Abbildung 5. Schematische Darstellung mit Index `m`

5.  Leite aus Deinen Überlegungen bei 3. und 4. ab, wie der Kern Deines Programms zur binären Suche aussehen muss. Ordne den Fall, dass an der Stelle `m` eine Zahl gleich dem gesuchten Wert steht, einem der beiden Fälle zu. Welchem ist (erst einmal) egal. Ergänze entsprechend:
    
    ``` rouge highlight nowrap
    int m = (i + j) / 2;
    
    if (arr[m] < x) {
    
    } else {
    
    }
    ```
    
    **Genau genommen**
    
    Hast Du die Bedeutung der beiden Index `i` und `j` gewählt wie auf diesem Bild?
    
    
    
    Also: `i` ist der Index des letzten Elements, von dem bekannt ist, dass es zu klein ist, und `j` ist der Index des letzten Elements, über das noch nichts bekannt ist.
    
    Dann musst Du anstelle von `int m = (i + j) / 2;` schreiben `int m = (i + j + 1) / 2;`.
    
    Der Grund: In diesem — und nur in diesem Fall — ist es wichtig, dass bei der Division einer ungeraden Zahl auf- und nicht abgerundet wird.

6.  Dieser Programmblock muss nun so lange wiederholt werden, bis die genaue Grenze zwischen den zu kleinen und den zu grossen Werten bekannt ist.
    
    Zeichne in [Abbildung 6](#array_schema_binsearch_end) eine solche Situation ein. Auf welche Elemente müssen dann Index `i` und `j` verweisen in Einklang mit Deiner Festlegung in 1. und 2.?
    
    
    
    Abbildung 6. Schematische Darstellung eines Arrays
    
    Formuliere anhand dieser Zeichnung eine entsprechende Schleifenbedingung. Die binäre Suche muss so lange ausgeführt werden, wie die Situation noch nicht aussieht wie in [Abbildung 6](#array_schema_binsearch_end) gezeichnet:
    
    ``` rouge highlight nowrap
    while (
    
        int m = (i + j) / 2;
        ...
    ```

7.  Es bleibt eine letzte Überlegung: Wie müssen die Variablen `i` und `j` vor der `while`-Anweisung initialisiert werden?
    
    Um das herauszufinden, machst Du am besten rasch selbst eine Skizze im Stil der bisherigen Abbildungen mit folgender Überlegung:
    
    Am Anfang ist kein einziger Wert aus dem Array bekannt, noch keine Karte wurde aufgedeckt. Du darfst also in Deiner Zeichnung noch keine Elemente farbig markieren. Die Werte von `i` und `j` sollen trotzdem zu Deiner Festlegung in 1. und 2. passen. Wo müsstest Du sie einzeichnen? Welche Zuweisungen ergeben sich daraus?
    
    ``` rouge highlight nowrap
    int i =
    
    int j =
    
    while (
        ...
    ```

8.  Schaue nochmal auf Deine Zeichnung in [Abbildung 6](#array_schema_binsearch_end). Wenn Dein Programm die Frage beantworten soll, wie viele Elemente im Array kleiner als die Vergleichszahl `x` sind: Wie kannst Du dieses Resultat aus den Werten von `i` und `j` ableiten, nachdem die Schleife beendet ist?

In den bisherigen 8 Schritten hast Du nun alle Elemente entwickelt, um binäre Suche vollständig und korrekt zu programmieren.

Wichtig waren zwei Dinge:

  - In den Schritten 1. und 2. hattest Du eine freie Wahlmöglichkeit. Ab da müssen alle weiteren Schritte in Einklang mit dieser Wahl stehen, sonst geht es am Schluss nicht auf.

  - Es kommt bei der Programmierung auf die genauen Werte an. Liegt ein Index auch nur um eins daneben, funktioniert das Programm nicht in allen Fällen korrekt: *Um eins daneben ist auch vorbei.* Derartige Fehler solltest Du jetzt vermieden haben, wenn Du geduldig Schritt für Schritt die Situation immer wieder aufgezeichnet hast.
    
    Wichtig ist nun nur noch, die Zeichnungen als *Konstruktionszeichnungen* zu sehen und genau danach zu programmieren. Nenne also in Deinem Programm die Index-Variablen ebenfalls `i` und `j` (sonst besteht Verwechslungsgefahr) und programmiere genau so, wie Du es aus den Zeichnungen abgelesen hast.

### 4\. Programmieraufgaben

<table>
<colgroup>
<col style="width: 50%" />
<col style="width: 50%" />
</colgroup>
<tbody>
<tr class="odd">
<td><em></em></td>
<td><div class="paragraph">
<p>Folgende Aufgaben beginnst Du in der Übungsgruppe und schliesst sie am besten diese Woche noch ab. Es gibt dazu ein vorbereitetes Projekt auf <em>GitLab</em>, das Code-Vorlagen und Tests enthält. Die in den Aufgaben erwähnten Klassen- und Ordnernamen beziehen sich auf dieses Projekt. Du kannst das Projekt auf die gleiche Art beziehen wie das Projekt aus diesem <a href="https://sgi.pages.fhnw.ch/home/einfuehrungswoche/vorbereitung-prog1/">Tutorial</a>.</p>
</div>
<div class="paragraph">
<p>Für dieses und für die Projekte in den weiteren Wochen findest Du jeweils den im aktuellen Semester gültigen Projekt-Link auf der entsprechenden <a href="index.html">Index-Seite</a> unter <em>Zusätzliches Material</em>.</p>
</div>
<div class="paragraph">
<p>Löse die Aufgaben in dem von Dir lokal geklonten Repository.</p>
</div>
<div class="paragraph">
<p>Um Feedback von uns zu erhalten, committe in einen <a href="https://www.jetbrains.com/help/idea/manage-branches.html">separaten Branch</a> und erstelle am Schluss einen <em>Merge Request</em> auf GitLab. Wenn Du dort für eine Review den Dozenten Deines Gruppen-Anlasses als <em>Assignee</em> hinzufügst, erhält er eine Nachricht und kann Deine Lösung anschauen.</p>
</div>
<div class="paragraph">
<p>Übrigens: Bei jedem Push in Dein GitLab-Repository wird auch das Autofeedback ausgelöst. Sollte Dir insbesondere das LLM-Feedback seltsam vorkommen, nutze das gerne als Anknüpfungspunkt für eine Unterhaltung mit Deinem Dozenten oder einem Tutor oder Floor Coach.</p>
</div>
<strong>Etwas Hilfe?</strong>
<div class="content">
<div class="olist loweralpha">
<ol type="a">
<li><p>Bevor Du committest, erstelle einen neuen Branch in Deinem lokalen Repo (siehe z. B. die IntelliJ-Dokumentation oben).</p></li>
<li><p>Pushe den Branch auf GitLab.</p></li>
<li><p>Auf der GitLab-Seite für Dein Projekt solltest Du folgende Meldung sehen; drücke <em>Erstelle Merge Request</em>:</p>
<div class="imageblock">
<div class="content">
<img src="../_original/w01-programmieren/resources/merge-request-1.png" width="600" alt="merge request 1" />
</div>
</div></li>
<li><p>Füge Deinen zuständigen Dozenten als «Assignee» / «Beauftragter» hinzu:</p>
<div class="imageblock">
<div class="content">
<img src="../_original/w01-programmieren/resources/merge-request-2.png" width="600" alt="merge request 2" />
</div>
</div>
<div class="paragraph">
<p>(Solltest Du den Dozenten nicht auswählen können, musst Du ihn zuerst als «Member» / «Mitglied» zu Deinem GitLab-Projekt hinzufügen.)</p>
</div></li>
<li><p>Dein Dozent wird benachrichtigt und gibt Dir bei Gelegenheit Feedback, direkt über diesen Merge-Request.</p></li>
</ol>
</div>
</div></td>
</tr>
</tbody>
</table>

#### 4.1. Sequenz sequenzieller Suchen

Programmiere eine Java-Methode `boolean hasSequence(int[] nums)`, die prüft, ob die Zahlenfolge im Array `nums` in dieser Reihenfolge aber nicht notwendigerweise direkt hintereinander die Zahl 7, eine negative Zahl und eine gerade Zahl enthält.

Beispiele für Zahlenfolgen, für die das Ergebnis `true` erwartet wird, sind:

  - 7, -11, 6

  - 1, 7, 2, -7, 3, 7, 4, 5, 6

  - 5, 7, 2, 5, -11, 4, 5, 5, 6

  - 5, 7, 2, 7, -3, 7, -2, 6, 7

Das Ergebnis sollte `false` sein für:

  - 7, 7, -2 (keine gerade Zahl nach einer negativen Zahl)

  - 4, -2, 7, 2 (keine 7 vor negativen und geraden Zahlen)

Verwende eine geeignete Kombination aus mehreren sequenziellen Suchen. Überlege, innerhalb welcher Index-Bereiche jeweils wonach gesucht werden muss.

Programmiere Deine Lösung zu dieser Aufgabe in die Klasse `TripleSeqSearch` im vorbereiteten Projekt. In der entsprechenden JUnit-Testklasse im Ordner «test» findest Du Tests dazu. In IntelliJ kannst Du diese Tests mit einem Rechtsklick auf die Testklasse und der Option «Run 'TripleSeqSearchTest'» ausführen.

**«Klicken»? Mit einer Maus?**

Wenn Du die Kommandozeile bevorzugst, verwende folgende Befehle im Root-Verzeichnis des Projekts:

  - Windows (PowerShell):
    
    ``` nowrap
    .\mvnw.cmd test -Dtest=TripleSeqSearchTest
    ```

  - macOS / Linux:
    
    ``` nowrap
    ./mvnw test -Dtest=TripleSeqSearchTest
    ```

#### 4.2. Binäre Suche nach erstem Element

Programmiere eine binäre Suche, die in einem Array von aufsteigend angeordneten ganzen Zahlen nach einem angegebenen Wert sucht. Im Array können *gleiche Werte mehrfach* enthalten sein. Dein Programm soll immer *den ersten* davon, also den mit dem kleinsten Index finden.

Ist das gesuchte Element im Array nicht enthalten, ist die Position gesucht, an der es gemäss der Ordnung eingefügt werden müsste.



Abbildung 7. Beispieldaten für binäre Suche

Für die Beispieldaten in [Abbildung 7](#sample_array) wäre erwartet:

  - Bei Suche nach *14* das Resultat *7*.

  - Bei Suche nach *24* das Resultat *10*.

  - Bei Suche nach *17* das Resultat *9*.

  - Bei Suche nach *0* das Resultat *0*.

  - Bei Suche nach *42* das Resultat *15*.

Wie Du gesehen hast, teilt binäre Suche die Daten in zwei Bereiche auf. Ein anderer Name für den Algorithmus ist deswegen auch *Bisektion*. Überlege Dir anhand einer Zeichnung, wo die Grenze zwischen den beiden Bereichen am Schluss liegen soll, damit es leicht ist, das Resultat abzulesen. Welche Elemente müssen daher in den linken unteren Bereich und welche in den rechten oberen Bereich?

Anhand dieser Zeichnung musst Du das Kriterium für die Fallunterscheidung in der Schleife wählen.

Auch für diese Aufgabe haben wir Unit-Tests bereitgestellt. Implementiere die Methode `int binSearch(int[] data, int value)` in der Klasse `BinSearchFirstElement` und teste sie mit den entsprechenden Unit-Tests.


# W02-Dekomposition-Invarianten – Uebersicht

## [Woche 2: Dekomposition und Invarianten](https://prog1.pages.fhnw.ch/2026hs/docs/w02-dekomposition_und_invarianten/)

[**](index.pdf)

Wie kommt man von einer Programmieraufgabe zu einem Programm? Einfach am Anfang zu schreiben beginnen und dann Zeile für Zeile das Programm aufschreiben? Das funktioniert höchstens bei sehr kleinen einfachen Aufgaben.

Wenn die Aufgaben komplexer werden, muss man den Weg von der Ausgangslage zum Ziel durch Zwischenziele strukturieren. Daraus entstehen neue, kleinere Aufgaben. So entstehen in sich abgeschlossene Programmblöcke, aus denen Du eine Lösung Deiner Aufgabe zusammensetzen kannst. Der Programmtext darf nicht nur, er sollte diese Struktur widerspiegeln.

Zwischenziele bei Wiederholungsanweisungen sind hierbei von spezieller Natur. Sie lassen sich meist auf eine Art charakterisieren, die unabhängig davon, wie oft ein Programmblock schon ausgeführt wurde, immer gleich ist. Eine solche Charakterisierung nennt man Schleifeninvariante. Sie hilft beim schrittweisen Aufbau der Details eines Programms.

### Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ Dekomposition als grundlegende Technik zur Lösung von Programmieraufgaben anwenden.

  - …​ die Blockstruktur eines Lösungsansatzes oder eines Programms überblicken und ggf. mit Struktogrammen visualisieren können.

  - …​ Blockstrukturen verstehen und anwenden, um Teillösungen sinnvoll zu kombinieren.

  - …​ wissen, was eine *Schleifen-Invariante* ist.

  - …​ verstehen, wie Dir eine *Schleifen-Invariante* sowohl beim Lesen als auch Schreiben von Programmen helfen kann, eine Aufgabe in einzelne, separat zu überlegende Teilaufgaben aufzuteilen.

  - …​ die Algorithmen *Insertion-Sort* und *Selection-Sort* kennen, mit Invarianten beschreiben und erläutern sowie korrekt programmieren können.

  - …​ erläutern können, was es bedeutet, dass ein Sortierprogramm *stabil* sortiert.

### Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Puzzle: Konstruktion einer Lösung mit Dekomposition dank einer Invariante

3.  In kleinen Gruppen: Algorithmen zum Ordnen selbst finden

4.  Gemeinsame Diskussion zweier grundlegender Sortieralgorithmen

5.  Kick-Off: Programmieren mit SortDemo

### Zusätzliches Material

[Java-Projekt *Sort Demo* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/1ae95825-3834-4f88-831c-bc2035850609/accept),

[Java-Projekt *Merge Sort* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/467060dc-3477-4290-b763-9729ae0fa882/accept)

---

# W02-Dekomposition-Invarianten – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w02-dekomposition_und_invarianten/lernprogramm.html)

[**](lernprogramm.pdf)

### 1\. Denkweisen beim Programmieren - ein Beispiel

**Betrachte die folgenden beiden Programme. Was denkst Du?**

  - ** Die beiden Programme kommen nicht immer zum gleichen Resultat.

  - ** Die beiden Programme liefern immer dieselben Resultate, brauchen aber unter Umständen sehr verschieden lange.

  - ** Die beiden Programme liefern immer dieselben Resultate. Version A finde ich klarer.

  - ** Die beiden Programme liefern immer dieselben Resultate. Version B finde ich klarer.

**Programm A**

``` rouge highlight nowrap
public boolean hasSequence(int[] nums) {
    for (int i = 0; i < nums.length; i++) {
        if (nums[i] == 7) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < 0) {
                    for (int k = j + 1; k < nums.length; k++) {
                        if (nums[k] % 2 == 0) return true;
                    }
                    break;
                }
            }
            break;
        }
    }
    return false;
}
```

**Programm B**

``` rouge highlight nowrap
public boolean hasSequence(int[] nums) {
    int i = 0;
    while (i < nums.length && nums[i] != 7) {
        i++;
    }
    i++;
    while (i < nums.length && nums[i] >= 0) {
        i++;
    }
    i++;
    while (i < nums.length && nums[i] % 2 != 0) {
        i++;
    }
    return i < nums.length;
}
```

**Antwort**

Es handelt sich um zwei korrekt funktionierende Lösungen zu einer der Vertiefungsaufgaben aus Woche 1. Die beiden Programme verhalten sich gleich.

Wenn Du das Muster der *sequenziellen Suche* inzwischen verinnerlicht hast, wirst Du *Programm B* vermutlich klarer finden, denn Du erkennst dort unschwer, dass einfach drei solche Suchen *nacheinander* ausgeführt werden, wobei jede abgesuchte Sequenz hinter der vorangegangenen beginnt.

Fängt man beim Lösen einer Aufgabe mit dem Denkprozess bei der Ausgangslage an (ein Array mit Zahlen) und überlegt als nächstes, was ein allererster Schritt sein könnte, (iterieren), um sich anschliessend über den nächsten Schritt Gedanken zu machen, führt das möglicherweise zu *Programm A*.

Das Programm scheint eine Geschichte zu erzählen, die beginnt mit: *Schau Dir der Reihe nach alle Elemente des Arrays an. Immer, wenn Du dabei auf den Wert 7 stösst, dann musst Du damit etwas Spezielles tun …*

Es stellt sich dann heraus, dass der Start dieser Überlegungen in eine falsche Richtung führt. Es soll ja gar nicht für *jede* gefundene 7 nach einem negativen Element gesucht werden, sondern nur für die *erste* 7. Deswegen wird eine Korrektur auf dem Weg zum Ziel nötig. Das führt dann zu den `break`-Anweisungen.

So entsteht ein Programm, in dem sich die möglichen Pfade, in denen es durchlaufen werden kann, immer weiter verzweigen. Es ist aber nur schwer zu erkennen, wie sie wieder zusammengeführt werden.

**Genau genommen**

Die `break`-Anweisungen sind nicht zwingend notwendig, damit das Programm das korrekte Resultat berechnet. Lässt man sie weg, kann es jedoch passieren, dass das Programm sehr viele unnötige Rechenschritte macht. Überlege dazu, was passiert, wenn jedes Element im Array eine 7 ist.

Ob das beim Testen auffallen würde?

Die Geschichte, die Programm B erzählt, lautet hingegen eher: *Es muss mehrmals nacheinander etwas gesucht werden, beginnend jeweils nach der Position, bei der die vorangegangene Suche fündig geworden ist.*

Daraus ergibt sich eine Abfolge immer gleicher Blöcke, mit je einer anderen sequenziellen Suche. Das Programm spiegelt diese Überlegung in seiner Struktur wider.

### 2\. Dekomposition

Wie kannst Du also an Programmieraufgaben herangehen?

1.  Betrachte Schritte, die bei der gegebenen Ausgangslage als sinnvoll erscheinen. Wähle einen aus. Versuche dann weitere Schritte zu finden, die dann möglich werden, usw.
    
    
    
    Abbildung 1. **Lösungssuche von der Ausgangslage her**

2.  Suche nach Situationen, aus denen sich mit einem Schritt (oder wenigen klaren Schritten) das Ziel des Programms direkt erreichen lässt. Wähle eine solche Situation aus und suche wieder nach Situationen, aus denen sich diese erreichen lässt, usw.
    
    
    
    Abbildung 2. **Lösungssuche vom Ziel her**

3.  Zerlege zunächst die Gesamtaufgabe in Zwischenziele. Dabei steht jeweils nicht gerade die nächste zu schreibende Programmzeile im Vordergrund, sondern eine Vorstellung davon, welche Ziele sich beispielsweise unabhängig voneinander, oder mit Dir bekannten Verfahren erreichen lassen, wie solche Ziele aufeinander aufbauen können und wie sie gemeinsam einen plausiblen Pfad für die Lösung der Aufgabe ergeben.
    
    Im Gegensatz zu den anderen beiden Varianten, braucht es hier eine klarere Vorstellung, wie genau sich die Zwischenziele beschreiben lassen. Im Allgemeinen wird man dabei von Eigenschaften der Variablen ausgehen. Das können bestimmte Werte oder Zusammenhänge zwischen den Variablen sein.
    
    
    
    Abbildung 3. **Lösungssuche über Zwischenziele**

Der dritte dieser Denkansätze ist *Dekomposition* einer Aufgabe in kleinere Teilaufgaben, aus denen sich dann ein Lösungsweg ergibt.

*Dekomposition* hat den Vorteil, dass Du nicht nur in einzelnen (kleinteiligen Programmschritten) zu denken brauchst, sondern in gröberen Zwischenzielen. Der Weg dazwischen braucht nicht von Anfang an vollständig klar zu sein. Vielleicht ergibt er sich erst nach weiterer Dekomposition dieser Teilaufgabe.

Um sinnvolle Zwischenziele finden zu können, ist es nützlich eine "Werkzeugkiste" mit Standardverfahren zu haben, von *Algorithmen*. Im Modul *Programmieren 1* wirst Du einige kennenlernen.

Angewandt auf das Beispiel vom Anfang, wären gut geeignete Zwischenziele:

1.  Finde den kleinsten Index, bei dem eine 7 steht.

2.  Finde den kleinsten Index *ab da*, bei dem eine negative Zahl steht.

3.  Finde den kleinsten Index *ab dem nächsten*, bei dem eine gerade Zahl steht.

Als Werkzeug kannst Du dreimal hintereinander sequenzielle Suche (als Standard-Algorithmus) einsetzen und erhältst so *Programm B*.

**Aufgabe:**

Lies [die Aufgabe 1 der Basisaufgaben dieser Woche](basisaufgaben.html#number_parsing_task). Wir werden diese Aufgabe schrittweise lösen. **Für jetzt:** Die Aufgabe lässt sich gut lösen, wenn man sie in zwei Teilaufgaben zerlegt.

Worin bestehen diese beiden Aufgaben?

1\.

-----

2\.

-----

Kannst Du den *Programm-Zustand* zwischen den beiden Teilen beschreiben, d.h. wenn die erste Teilaufgabe erledigt und die zweite noch nicht begonnen ist? Welche Variablen braucht es dazu? Welche Aussage verbindest Du mit den jeweiligen Werten?

-----

-----

-----

**Antwort**

Ein Programm zur Lösung dieser Aufgabe lässt sich leicht in zwei Phasen zerlegen.

1.  Finde die erste Ziffer im String. Dafür kennst Du bereits den Lösungsansatz: sequenzielle Suche.

2.  Interpretiere die Ziffernzeichen ab dieser Position. Eine Lösung dafür wirst Du in einem der nächsten Kapitel kennenlernen.

Um den Zustand zwischen den beiden Schritten zu beschreiben, genügt (wieder) eine einzige Indexvariable `i`:

`i` ist entweder gleich der Länge des Strings (dann gibt es darin keine Zahl), oder an der Indexposition `i` steht die *erste Ziffer*, die im String vorkommt.

**Übrigens**

Das Prinzip der Dekomposition wird in der Methdoe des Stepwise Refinement^(\[[1](#_footnotedef_1 "View footnote.")\]) verwendet. Im Modul Einführung in die Informatik (eidi) wird diese Methode erklärt. Schau dir dazu die Kapitel 3.2 bis und mit 3.5 in diesem kurzen [Tutorial](https://eidi.pages.fhnw.ch/2026fs/docs/w13-das-grosse-ganze/lernprogramm.html#_die_angst_vor_dem_leeren_blatt) an.

### 3\. Denken in Blockstrukturen

#### 3.1. Blöcke lösen Teilaufgaben

*Dekomposition* zerlegt eine Aufgabe in kleinere Teilaufgaben. Aus deren Lösungen lässt sich dann wieder eine Lösung der ursprünglichen Aufgabe zusammensetzen (*komponieren*).

Die einzelnen Teillösungen lassen sich meist als *Programm-Block* realisieren. Die einzelnen Programm-Blöcke können dann aneinandergereiht werden (*Sequenz*), alternativ oder nur bedingt ausgeführt werden (*Fallunterscheidung*) oder mehrfach hintereinander (*Wiederholungsanweisung*).

*Programm-Blöcken* sind deswegen ein zentrales Strukturelement der *strukturierten Programmierung*.

Ein Block ist ein Programmteil, der in sich geschlossen ist und einen klar definierten Eintrittspunkt oben und einen eindeutigen Austrittspunkt unten hat.

#### 3.2. Block-Struktur in der Programmiersprache

Viele Programmiersprachen haben ein Block-Konstrukt in der Sprach-Syntax. In Java werden Blöcke in geschweifte Klammern eingeschlossen.

Üblicherweise wird die Block-Struktur zusätzlich durch Einrückung erkennbar gemacht. Die Programmiersprache Python verwendet nur diese Einrückung, um die Block-Struktur zu kennzeichnen, also keine zusätzlichen Symbole (Klammern).

``` rouge highlight nowrap
// begin of outermost block (finds max element in arr, given arr.length > 0)
int maxPos = 0;
int max = arr[maxPos];
for (int i = 1; i < arr.length; i++) {
    // begin of middle block (testing and updating max & maxPos)
    if (arr[i] > max) {
        // begin of inner block (setting new max & maxPos)
        maxPos = i;
        max = arr[i];
        // end of inner block
    }
    // end of middle block
}
// end of outermost block
```

**Python - nur mal zum Vergleich**

``` rouge highlight nowrap
## begin of outermost block (finds max element in arr, given len(arr) > 0)
maxPos = 0
max = arr[maxPos]
for i in range(1, len(arr)):
    # begin of middle block (testing and updating max & maxPos)
    if arr[i] > max:
        # begin of inner block (setting new max & maxPos)
        maxPos = i
        max = arr[i]
        # end of inner block
    # end of middle block
## end of outermost block
```

#### 3.3. Diagramme für Block-Strukturen

Ein standardisierter Diagrammtyp, um Blockstrukturen zu zeichnen, sind [Nassi-Shneiderman-Diagramme bzw. Struktogramme](https://de.wikipedia.org/wiki/Nassi-Shneiderman-Diagramm). Sie sind recht ähnlich, zu den Blöcken, die Du vielleicht aus der *Einführung in die Informatik* oder aus einem anderen Programmierkurs kennst.



Abbildung 4. **Übersicht über wichtigste Blöcke in Struktogrammen**

Struktogramme werden in der Praxis selten verwendet, um Programmabläufe im Detail zu zeichnen. Als Skizzen, um eine Struktur sichtbar zu machen, die dann idealerweise auch wieder im Programmtext sichtbar sein sollte, sind sie jedoch nützlich.

Ein Vorteil von Struktogrammen ist, dass Du alternativ ausgeführte Programmteile (Blöcke\!) *nebeneinander* zeichnen kannst, während sie im Programmtext untereinander stehen und explizit mit Schlüsselwörtern und Einrückung gekennzeichnet werden müssen ([Abbildung 5](#structogram_vs_java)). Insofern lohnt es zumindest, die Struktogramm-Darstellung im Hinterkopf zu haben und solche Programmtexte sich bewusst um 90 Grad gedreht vorzustellen. So sieht man zuerst die grobe Struktur des Programms und braucht dann allenfalls nur einzelne Blöcke innerhalb der Struktur anzuschauen und gar nicht alle.



Abbildung 5. **Geschachtelte Fallunterscheidung als Struktogramm und als Java-Programm**

Skizziert man so die Strukturen der beiden [*Programme A* und *B*](#triple-search-programs) vom Anfang, werden die Unterschiede klar sichtbar:



Abbildung 6. **Struktogramm zu Programm A (ohne `break`)**



Abbildung 7. **Struktogramm zu Programm B**

Jeder Block hat einen eindeutigen Eingang. Das heisst, jede Ausführung des darin enthaltenen Programms startet am selben Ort, nämlich oben.

Die Programmausführung endet nach der letzten Anweisung unten. Sollen sich Leser darauf verlassen können, darf der Programmblock *keine strukturbrechenden Anweisungen* enthalten, wie `continue`, `break` oder `return`.

Wenn Du Programmtext vollständig von vorne nach hinten liest, stören Dich solche Strukturbrüche vermutlich wenig. Versuchst Du aber ein grösseres Programm zu erfassen, hilft es, wenn Du rasch die generelle Struktur erfassen kannst, um dann gezielt einzelne Teile (innere Blöcke) zu analysieren.

**Aufgabe:**

1.  Vorhin hast Du überlegt, wie sich die [Aufgabe 1 der Basisaufgaben dieser Woche](basisaufgaben.html#number_parsing_task) mit Dekomposition aufteilen lässt. Welches der folgenden Struktogramme beschreibt, wie die Lösung wohl aussehen sollte?
    
    
    
    Abbildung 8. **Einige mögliche Struktogramme**

2.  Hast Du vorige Woche die [Basisaufgabe *Steuersatz*](../w01-programmieren/basisaufgaben.html#basisaufgabe_steuersatz) gelöst? Welches dieser Struktogramme beschreibt, wie die Lösung wohl aussehen sollte?
    
    
    
    Abbildung 9. **Einige mögliche Struktogramme**

#### 3.4. Grenzen der Block-Strukturen einfach halten

Es ist eine gute Idee, Programm-Blöcke auch zur inhaltlichen Abgrenzung zu nutzen. Möglichst viele Details *vollständig innerhalb eines Blocks* zu beschreiben, erleichtert bei der Programmanalyse den Block als "Blackbox" zu betrachten. Man muss dann nicht alle Details studierenden, wenn man nur wissen muss, was im Programm-Block erreicht wird.

Umgekehrt hilft es, wenn die Abhängigkeiten eines Blocks von seiner Umgebung möglichst gering sind, weil man sich bei der Analyse des Programm-Blocks dann nur mit wenig anderem beschäftigen muss, als dem klar abgegrenzten Programmstück selbst.

Betrachte als Beispiel die folgenden beiden Programme:

**Programm mit Block, der drei "äussere" Variablen bearbeitet:**

``` rouge highlight nowrap
int low = -1, high = data.length;
int m = (low + high) / 2;
while (low + 1 != high) {
    // begin of block using and updating m, low, high
    if (data[m] < x) {
        low = m;
    } else {
        high = m;
    }
    m = (low + high) / 2;
    // end of block
}
```

**Programm mit Block, der nur zwei "äussere" Variablen bearbeitet:**

``` rouge highlight nowrap
int low = -1, high = data.length;
while (low + 1 != high) {
    // begin of block using and updating low, high
    int m = (low + high) / 2;
    if (data[m] < x) {
        low = m;
    } else {
        high = m;
    }
    // end of block
}
```

Allgemein formuliert:  
Ein Muster, das Du, wenn möglich, vermeiden solltest (in *seltenen* Fällen geht es nicht anders, aber dann kannst Du begründen, warum nicht) ist:

``` nowrap
stelle Vorbedingung für Arbeit bei erster Wiederholung her
wiederhole:
    erledige die eigentliche Arbeit
    stelle Vorbedingung für Arbeit bei nächster Wiederholung her
```

Programmiere stattdessen:

``` nowrap
wiederhole:
    stelle Vorbedingung für die eigentliche Arbeit her
    erledige die eigentliche Arbeit
```

### 4\. Schleifen-Invarianten

Innerhalb von Wiederholungsanweisungen tritt eine spezielle Form von *Zwischenschritten* auf: Das Ergebnis wird in einzelnen aber *immer wieder gleichartigen Schritten* erreicht.

Sollen beispielsweise Elemente eines `int`-Arrays aufsummiert werden, geht das nicht in einem einzigen Schritt. Es können aber Schritt für Schritt die Werte je eines einzelnen Array-Elements zum Wert einer Summen-Variablen addiert werden.

Das Ziel ist erreicht, wenn die Werte *aller* Elemente aufaddiert wurden. In der Startsituation wurde noch *kein* Element verarbeitet. Die Zwischenschritte sind dadurch charakterisiert, dass jeweils bereits die ersten 1, 2, 3 usw. Elemente addiert wurden, aber eben noch nicht alle.

Die Zwischenschritte erreichen also gleichförmige *Teilziele*, wie z.B. eine Summen-Variable enthält die Summe *der ersten `i` Zahlen*. Es hilft beim Programmieren, solche Teilziele zu definieren.



Abbildung 10. **Skizze der Systematik von Dekomposition in gleichartige Zwischenschritte**

Der Wert der Variablen `i` in der abstrakten Darstellung in [Abbildung 10](#intermediate_steps_in_loop) markiert, wie weit die Aufgabe schon gelöst ist.

Im Summen-Beispiel wäre der Wert einer `int`-Variablen `i` die *Anzahl bereits addierter Elemente*. In einem Array, das ab 0 indiziert ist, entspricht das zugleich dem Index des als Nächstes zu addierenden Elements.

Dieser Zusammenhang zwischen den Werten von `i` und einer Summen-Variablen `sum`, in der die Elemente aufaddiert werden, gilt für *alle Zwischenzustände* gleichermassen.

Der Wahrheitsgehalt der Aussage "*`sum` enthält die Summe der ersten `i` Elemente im Array*" ändert sich nicht von Schritt zu Schritt. Die Aussage gilt *invariant*. Man bezeichnet eine solche Aussage daher als *Invariante dieser Schleife*.

Eine *Invariante* ist eine Aussage über den Programm-Zustand (die Werte der Variablen), die *wahr ist, auch wenn sich der Zustand selbst möglicherweise verändert*.

Eine *Schleifen-Invariante* ist eine invariante, die *vor und nach jeder Ausführung* des Blocks innerhalb der Schleife gilt.

*Invarianten* sind eine hilfreiche Denkweise beim Programmieren mit Wiederholungsanweisungen. Sie ermöglichen Dir eine *Dekomposition des Programms in drei Einzelaufgaben*.

1.  Im *Startzustand* müssen die Werte der betroffenen Variablen bereits die *Invariante erfüllen*. Die entsprechende Aussage muss also bereits dann wahr sein.
    
    Das ist oft leicht zu erreichen. Im Summen-Beispiel heisst das: *Setze die Summen-Variable so, dass ihr Wert noch kein aufsummiertes Element enthält und `i` auf 0.*
    
    ``` rouge highlight nowrap
    int sum = 0;
    int i = 0;
    ```

2.  Innerhalb der Schleife musst Du den *Fortschritt* programmieren, der von einem Zwischenziel zum nächsten führt. Die zu beantwortende Frage lautet hier: *Wie müssen die Variablen verändert werden, sodass der Zustand dem Ziel einen Schritt näher kommt?*
    
    Im Summen-Beispiel muss der `i`-te Wert aus dem Array zu `sum` addiert werden und dann `i` um eins erhöht werden, damit die Invariante wieder gilt. War die Aussage der Invariante vorher gültig, ist sie es nach diesen beiden Operationen immer noch.
    
    Du musst hier auf die Reihenfolge der beiden Teilschritte achten. Um Fehler zu vermeiden, hilft dann oft eine Skizze wie die in [Abbildung 10](#intermediate_steps_in_loop), in der man die genaue Bedeutung der Variablen `i` ablesen kann.
    
    ``` rouge highlight nowrap
        sum = sum + arr[i];
        i = i + 1;
    ```

3.  Dieses Programm aus 2. muss so oft wiederholt werden, bis das Ziel erreicht ist. Dazu musst Du überlegen, wie an den Variablenwerten abzulesen ist, dass es keine weiteren Wiederholungen mehr braucht.
    
    Im Summen-Beispiel ist das der Fall, wenn `i` gleich der Länge des Arrays ist. Solange das nicht der Fall ist, muss die Schleife einfach weiterlaufen.

Nun kannst Du diese drei Überlegungen zusammenfügen und erhältst ein funktionierendes Programm. Dafür, dass die Teile unmittelbar zusammenpassen, sorgt wie eine Klammer die Invariante:

``` rouge highlight nowrap
int sum = 0;
int i = 0;  // sum = Σ {}
while (i != arr.length) {   // sum = Σ {arr[0],...,arr[i-1]})
    sum = sum + arr[i];
    i = i + 1;
}
// sum = Σ {arr[0],...,arr[arr.length-1]})
```

*Anmerkung:* Natürlich kannst Du dieses Programm auch mit einer `for`-Anweisung formulieren. Alle gemachten Überlegungen funktionieren damit genauso, nur ist die jeweils gemeinsame Veränderung von `sum` und `i` dann nicht mehr so direkt erkennbar.

**Alternative mit `for`**

``` rouge highlight nowrap
int sum = 0;
for (int i = 0; i != arr.length; i++) {
    // sum = Σ {arr[0],...,arr[i-1]})
    sum = sum + arr[i];
}
// sum = Σ {arr[0],...,arr[arr.length-1]})----
```

Die *Invariante* gilt immer am Anfang und am Ende einer Schleifenausführung. Dazwischen muss sie auch vorübergehend ungültig werden können. Im Beispiel passiert das immer zwischen den beiden Zuweisungen in der Schleife, wenn `sum` schon weiter berechnet wurde, `i` aber noch nicht.

Du kannst Dir das so vorstellen, dass die Invariante vor allem dann gilt, wenn der Kontrollfluss gerade auf dem Weg "nach oben" ist, zurück zum Schleifenanfang. Wenn Du dort eine "Pausentaste" drücken würdest, kannst Du jeweils die gültige Invariante beobachten.



Abbildung 11. **Schleifen-Invarianten gelten am Ende und Anfang der Schleife**

#### 4.1. Beispiel: Exponent der ersten 2er-Potenz oberhalb einer Schranke

In einer der kleinen Aufgaben der vergangenen Woche solltest Du eine sequenzielle Suche nach der ersten 2er-Potenz oberhalb einer Schranke programmieren. Das lässt sich leicht durch *Absuchen der Sequenz von 2er-Potenzen* erreichen, die sich wiederum leicht *Schritt für Schritt* berechnen lässt:

``` rouge highlight nowrap
int x = 1;
while (x <= n) {
    x = x * 2;
}
```

Wäre nun stattdessen nicht nach der 2er-Potenz selbst, sondern nach dem *Exponenten* `i` gefragt, solltest Du der Versuchung wiederstehen, die Sequenz der Exponenten abzusuchen und in jedem Schleifendurchlauf \\(2^i\\) direkt zu berechnen. Stattdessen kannst Du das obige Programm einfach mit einer Variablen `i` ergänzen, für die *invariant* gilt: \\(2^i = x\\):

``` rouge highlight nowrap
int x = 1;
int i = 0; // 2^0 = 1
while (x <= n) {  // Inv: 2^i = x
    x = x * 2;
    i = i + 1;
}
```

**Genau genommen**

In vielen Programmiersprachen, so auch Java, gibt es eine hocheffiziente Möglichkeit 2er-Potenzen mit einer Shift-Anweisung zu berechnen: \\(2^i =\\) `1 << i`. Das wäre eine Alternative zur im Beispiel oben gezeigten Strategie.

Allerdings funktioniert das eben auch nur für 2er-Potenzen (und, ja, auch für Potenzen von 2er-Potenzen). Das Konzept mit der Invarianten kann hingegen unmittelbar für beliebige Basen verwendet werden.

#### 4.2. Beispiel: Binäre Suche

Um über Invarianten nachzudenken, sind oft kleine Konstruktionszeichnungen hilfreich. Du hast das in der vergangenen Woche mit der *binären Suche* bereits ausprobiert. Probiere das jetzt noch einmal mit einer sehr allgemeinen Variante des Verfahrens aus.

Als einfache Anwendung für den *binary Search*-Algorithmus hast Du das Suchen in einer Folge aufsteigend angeordneter Werte, z. B. Zahlen kennengelernt. Tatsächlich ist das ein sehr spezieller Fall. Der Algorithmus lässt sich nutzen, sobald die Daten-Folge sich klar *in zwei Bereiche* unterteilen lässt. Bei aufsteigend geordneten Zahlen können das ein Bereich mit allen Werte *kleiner als* ein gesuchter Wert *x* und ein Bereich mit allen Werten *grösser oder gleich* diesem *x* sein. Es könnte aber genauso gut in einem Array `String[]` ein Bereich mit tatsächlichen Strings und ein Bereich mit `null`-Werten sein.

Abstrakt formuliert: *Die Voraussetzung* (*Vorbedingung*), dass binäre Suche ein sinnvolles Ergebnis liefern kann, ist, dass sich die abzusuchenden Daten anhand irgendeiner Eigenschaft so unterscheiden lassen, dass alle Werte, welche diese Eigenschaft haben, sich vor allen Werten befinden, welche diese Eigenschaft nicht haben. Oder gerade umgekehrt.

Die oberste Zeichnung in [Abbildung 12](#binsearch_sketches) zeigt eine solche Aufteilung. Binäre Suche ist dann ein effizientes Verfahren, um die dort eingezeichnete Grenze zwischen eben diesen Bereichen zu finden.

Ist die Vorbedingung nicht erfüllt, wird der Algorithmus irgendein zufälliges Resultat liefern. Du bist also dafür verantwortlich, das Verfahren nur mit dafür geeigneten Daten zu starten.

In [Abbildung 12](#binsearch_sketches) ist eine der vier grundsätzlich frei wählbaren Möglichkeiten skizziert, das Verfahren zur programmieren.



Abbildung 12. **Skizzen zum Algorithmus "Binäre Suche"**

`E(x)` bezeichnet eine *Eigenschaft*, die ein Wert `x` entweder hat (`E(x)` gilt) oder nicht hat (`E(x)` gilt nicht bzw. `¬E(x)` gilt).

Welche Invariante kannst Du anhand von [Abbildung 12](#binsearch_sketches) formulieren?

Für alle Werte `x`, deren Index …​

-----

-----

-----

und für alle Werte `x`, deren Index …​

-----

-----

-----

**Antwort**

Für alle Werte `x`, deren Index *kleiner als* `i` ist, gilt `E(x)`,

und für alle Werte `x`, deren Index *grösser oder gleich* `j` ist, gilt `E(x)` nicht.

**Binäre Suche ist allgemeiner als Zahlenraten**

Das Verfahren kann grundsätzlich überall dort angewandt werden, wo eine **Grenze zwischen zwei homogenen Bereichen** gesucht werden muss.

[Abbildung 12](#binsearch_sketches) zeigt deswegen eine **allgemeine Situation**: `E(x)` bezeichnet irgendeine *Eigenschaft* der Werte von `x`, anhand welcher die Werte "links" von jenen "rechts" unterschieden werden können. **Möglichkeiten** solcher Eigenschaften sind:

  - `x < value`  
    funktioniert z. B. auf aufsteigend geordneten Zahlen: \[-3, -1, 5, 17\]

  - `x != 0`  
    funktioniert auf einer Liste von Zahlen ungleich 0 gefolgt von ausschliesslich 0: \[4, 7, -3, 2, 1, 0, 0, 0, 0\]

  - `x != null`  
    kannst Du Dir denken, welche Voraussetzung die Daten hierfür erfüllen müssen und selbst ein Beispiel formulieren?

Du kannst Dir `E(x)` als eine Methode mit `boolean`-Resultat vorstellen.

*Nochmal zusammengefasst:*

Die **Voraussetzung** für die Anwendung binärer Suche ist also eigentlich nur, dass es **genau eine Grenze** gibt, welche die Elemente `x` mit der Eigenschaft `E` von jenen ohne diese Eigenschaft trennt.

Die Suche in einer aufsteigend geordneten Zahlenfolge ist nur ein **Spezialfall** davon\!

Derartige Zeichnungen helfen Dir, erst einmal in Zuständen zu denken, statt gleich in Anweisungen und Operationen. Durch die Programmausführung werden die Zustände der Variablen im Speicher verändert. Wenn Du verstanden hast, welche Zustandsänderungen nötig sind, beispielsweise um eben eine invariant geltende Aussage wieder wahrzumachen, kannst Du sie auch programmieren.

In [Abbildung 12](#binsearch_sketches) steckt wesentliche Information. Sie zeigt *konsistent*, was die Bedeutung der Index-Variablen `i` und `j` ist. Diese Variablen stehen *immer* auf derselben Seite der Grenzlinie, die sie bezeichnen. Das kannst Du leicht überprüfen und dann als Grundlage Deines Programmtextes nutzen.

**Startsituation**

Schaue [Abbildung 12](#binsearch_sketches) an und entscheide, wie das zugehörige Programm beginnen muss:

  - ** `int i = -1, j = arr.length - 1;`

  - ** `int i = 0, j = arr.length - 1;`

  - ** `int i = 1, j = arr.length - 1;`

  - ** `int i = -1, j = arr.length;`

  - ** `int i = 0, j = arr.length;`

  - ** `int i = 1, j = arr.length;`

**Von Zwischensituation zu Zwischensituation**

Schaue [Abbildung 12](#binsearch_sketches) an und entscheide, wie die Fallunterscheidung in der Schleife formuliert werden muss, nach `int m = (i + j) / 2;`:

  - ** `if (E(arr[m])) i = m + 1; else j = m - 1;`

  - ** `if (E(arr[m])) i = m; else j = m - 1;`

  - ** `if (E(arr[m])) i = m + 1; else j = m;`

  - ** `if (E(arr[m])) i = m; else j = m;`

**Ende des Programms**

Schaue [Abbildung 12](#binsearch_sketches) an und entscheide, wie lange die Anweisungen in der Schleife wiederholt werden müssen:

  - ** `while (i + 1 < j) {` …​

  - ** `while (i < j) {` …​

  - ** `while (i <= j) {` …​

**Resultat des Programms**

Nehmen wir an, das Programm soll die Frage beantworten, wie viele der Elemente die Eigenschaft `E` haben.

Schaue [Abbildung 12](#binsearch_sketches) an und entscheide, wie das Resultat zu ermitteln ist:

  - ** `return i - 1;` …​

  - ** `return i;` …​

  - ** `return i + 1;` …​

  - ** Der Wert von `i` hilft nicht weiter, man muss den von `j` verwenden.

  - ** Weder der Wert von `i` noch der von `j` hilft hier weiter.

Aus den Antworten auf diese Fragen kannst Du nun sofort das vollständige Programm zusammenschreiben. Setze dabei die Existenz einer Methode `E` voraus, die Du aufrufen kannst:

`boolean E(SomeType x) { …​ }`

`int numberOfElementsMeetingConditionE (SomeType[] arr) {`

-----

-----

-----

-----

-----

-----

-----

-----

-----

`}`

Derartige Programme der binären Suche solltest Du nun also in wenigen Minuten auf Anhieb korrekt programmieren können. Beginne einfach jeweils damit, Dir eine Skizze wie in [Abbildung 12](#binsearch_sketches) zu machen.

#### 4.3. Beispiel: Zahl aus String lesen

Um die [Aufgabe 1 der Basisaufgaben](basisaufgaben.html#number_parsing_task) zu lösen, benötigst Du ein Programmstück, das eine Folge von Zeichen, die jeweils eine Ziffer zwischen 0 und 9 darstellen, in einen `int`-Wert umwandeln kann.

**Löse hier zunächst eine etwas vereinfachte Aufgabe:** In einem Zeichen-Array `char[] c` sei einzig eine ganze positive Zahl repräsentiert. `c[0]` enthält die erste Ziffer der Zahl, `c[c.length - 1]` die letzte.

Diese Zahl soll in eine Variable `int x` "eingelesen" werden. Für Zwecke der Übung, soll das natürlich ohne die Verwendung einschlägiger Methoden passieren, welche die Aufgabe ohnehin auch nicht schneller lösen können.

Stell Dir vor, es wurden bereits einige Ziffern gelesen. Um diesen Zustand zu repräsentieren, brauchst Du zwei Programm-Variablen: Die Position `i` im Zeichen-Array bis zu der schon alle Ziffern gelesen wurden und den Zahlenwert `x`, den diese gelesenen Ziffern zusammen repräsentieren.

Es drängt sich also die folgende Invariante auf:

*Der Wert von `x` enthält den Zahlenwert, den die ersten `i` Zeichen von `c` repräsentieren.*

[Abbildung 13](#number_parsing_invariant) zeigt als Beispiel eine Situation, wie sie nach drei Schleifendurchläufen aussehen könnte.



Abbildung 13. **Zustand nach Verarbeitung der ersten 3 Zeichen**

Das Programm in der Schleife muss `i` um eins erhöhen, ohne dabei die Invariante zu zerstören. Wie muss dieses Programm dann also den Wert von `x` verändern? Eine einzige Anweisung genügt dafür.

**Lösungsansatz**

Wenn an der Stelle des Index `i` eine weitere Ziffer folgt, bedeutet das, dass der in `x` enthaltene Wert das zehnfache dessen wert ist, als ohne diese Ziffer. Dazu muss dann noch der Wert der Ziffer an der Stelle `i` addiert werden.

Noch ein technischer Tipp: Um den Zahlenwert eines Zeichens `ch`, das eine der Ziffern 0 bis 9 darstellt, zu erhalten, kannst Du in Java einfach schreiben: `ch - '0'`.

**Genau genommen**

Java kennt auf dem Datentyp `char` überhaupt keine Rechenoperationen. Stattdessen wird immer dann, wenn ein `char`-Wert in einer Expression verwendet wird, direkt der diesem Zeichen entsprechende Code-Wert als `int` verwendet.

Da die Zeichen `'0'` bis `'9'` in der Code-Tabelle direkt aufeinanderfolgen, ist die Differenz des jeweiligen Zeichen-Codes zu dem des Zeichens `'0'` gerade der dargestellte Ziffernwert.

Wenn Du Dir diese Anweisung überlegt hast, ist der Rest des Programms leicht zu ergänzen und Du erhältst eine einfache wie elegante Lösung für das Lesen von Zahlen aus Strings.

Das ganze Programm lautet:

`char[] c; // assume to be initialized meaningfull`

-----

-----

-----

-----

-----

-----

-----

-----

Mit diesem Programm und Deinem Wissen über sequenzielle Suche solltest Du jetzt die [1. Aufgabe der Basisaufgaben](basisaufgaben.html#number_parsing_task) innerhalb weniger Minuten zuverlässig korrekt lösen können.

-----

[1](#_footnoteref_1). Wirth, Niklaus (April 1971). "[Program Development by Stepwise Refinement](http://sunnyday.mit.edu/16.355/wirth-refinement.html)". [Communications of the ACM](https://en.wikipedia.org/wiki/Communications_of_the_ACM). **14** (4): 221–227. [doi](https://en.wikipedia.org/wiki/Digital_object_identifier) : [10.1145/362575.362577](https://doi.org/10.1145%2F362575.362577). [hdl](https://en.wikipedia.org/wiki/Hdl_\(identifier\)) : [20.500.11850/80846](https://hdl.handle.net/20.500.11850%2F80846). [S2CID](https://en.wikipedia.org/wiki/S2CID_\(identifier\)) [13214445](https://api.semanticscholar.org/CorpusID:13214445).

---

# W02-Dekomposition-Invarianten – Basisaufgaben

## [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w02-dekomposition_und_invarianten/basisaufgaben.html)

[**](basisaufgaben.pdf)

In folgenden Aufgaben kannst Du die Inhalte aus dem [Lernprogramm](lernprogramm.html) einüben und prüfen, ob Du alles verstanden hast. Schritte zur Lösung der ersten Aufgabe hast Du ja mit dem Lernprogramm schon gemacht.

Du findest hier kleine Aufgaben, die Du am besten mit Stift und Papier löst, da es nicht viel zu schreiben, sondern vor allem zu denken gilt.

### 1\. Eine Zahl aus einem String lesen

*Das Resultat dieser Aufgabe ist idealerweise ein kompaktes elegantes Programm, das Du (nachher) kennen und verstehen solltest.*

Programmiere eine Java-Methode `int extractNumber(String s)`, die im String `s`, eine (genauer: die *erste*) Dezimalzahl als `int` extrahiert.

Alle weiteren Zahlen, die möglicherweise in `s` enthalten sind, sollen ignoriert werden.

Enthält `s` gar keine Zahl, soll das Ergebnis `0` sein.

Es kommen nur positive ganze Zahlen vor, deren Wert in den Wertebereich von `int` passt. Dein Programm braucht keine Fehlerbehandlung zu machen, falls das nicht so sein sollte.

Beispiele:

``` rouge highlight nowrap
extractNumber("Gewicht 750g") -> 750
extractNumber("Hier gibt es keine Zahl.") -> 0
extractNumber("42 ist die Antwort.") -> 42
extractNumber("Dieser String enthält 2 1-stellige Zahlen.") -> 2
extractNumber("Dieser String endet mit 1234") -> 1234
```

Verwende eine bereits vorhandene Methode `boolean isDigit(char ch)` (s. u.) sowie die beiden `String`-Methoden `char s.charAt(int i)` und `int s.length()`. Darüber hinaus darf Dein Programm *keine Methoden* aufrufen.

``` rouge highlight nowrap
boolean isDigit(char ch) {
    return ch >= '0' && ch <= '9';
}
```

**Lösung**

``` rouge highlight nowrap
int extractNumber(String s) {
    int i = 0;
    while (i < s.length() && !isDigit(s.charAt(i))) {
        i++;
    }
    int res = 0;
    while (i < s.length() && isDigit(s.charAt(i))) {
        res = res * 10 + s.charAt(i) - '0';
        i++;
    }
    return res;
}
```

### 2\. Binäre Suche

*Mit dieser Aufgabe kannst Du noch einmal Dein Verständnis der binären Suche als vielfältig nutzbares Werkzeug überprüfen.*

Du startest mit einem Array von Wahrheitswerten `boolean[] data`. Darin befinden sich am Anfang lauter `false`, gefolgt von lauter `true`. Es besteht also eine (einfache) Ordnung in diesem Array:  
`{false, false, false, …​, false, true, true, true, …​, true}`

Du sollst mittels binärer Suche ermitteln, wie viele `false` in `data` enthalten sind.

1.  Wie sieht das Programm aus, wenn Du von folgender Invarianten ausgehst (genau lesen\!):
    
    *Alle Werte in `data` mit Index kleiner oder gleich `i` sind `false`  
    und alle Werte in `data` mit Index grösser als `j` sind `true`*.
    
    Skizziere die relevanten Situationen rasch mit Stift auf Papier und leite daraus die Elemente des Programs ab.

2.  In Java wird das Resultat einer ganzzahligen Division auf den ganzzahligen Anteil beschränkt, allfällige Nachkommastellen werden "abgeschnitten". `7 / 2` ergibt 3, `-7 / 2` ergibt -3.
    
    Warum funktioniert die Version aus a) nicht mit `int m = (i + j) / 2;` aber mit `int m = (i + j + 1) / 2;`?
    
    Spiele beide Varianten einmal für den Fall durch, dass gilt `i + 1 == j` und `data[i]` den Wert `false` enthält.

3.  Beantworte sowohl für die Programm-Version im Lernprogramm als auch für die aus a), welche Resultate die Programme für die folgenden Fälle liefern. Entsprechen diese Resultate den dann zu erwartenden Ergebnissen oder braucht es Fallunterscheidungen mit Spezialbehandlungen?
    
      - `data.length == 0`
    
      - `data` enthält nur `false` (bzw. für alle `x` gilt `E(x)`)
    
      - `data` enthält nur `true` (bzw. für alle `x` gilt `¬E(x)`)

**Lösung**

1.  Die Skizze zeigt Index-Werte für die Grenzen-Markierung:
    
    
    
    Daraus ergibt sich dieses Programm:
    
    ``` rouge highlight nowrap
    int binsearch(boolean[] data) {
        int i = -1;
        int j = data.length - 1;
        while (i != j) {
            int m = (i + j + 1) / 2;
            if (!data[m]) {
                i = m;
            } else {
                j = m - 1;
            }
        }
        return i + 1;
    }
    ```

2.  Für \\(i+1=j\\) ergibt `m = (i + j) / 2` für `m` \\((2 \\cdot i+1)/2\\), was in Java-Ganzzahlarithmetik gerade wieder den Wert von `i` ergibt.
    
    Gilt nun noch `!data[m]`, besteht die einzige Operation in der Schleife darin, diesen Wert wieder an `i` zuzuweisen. Das heisst, es ändert sich nichts am Zustand der Variablen. Das Programm macht keinen Fortschritt mehr, sondern befindet sich in einer Endlosschleife.
    
    `m = (i + j + 1) / 2` hingegen berechnet für `m` \\((2 \\cdot i+2)/2=i+1\\). Damit wird im Fall `!data[m]` der Wert von `i` vergrössert.
    
    Zwar gilt jetzt \\(m = j\\), aber für den Fall `data[m]` wird `j = m - 1` ausgeführt und dabei der Wert von `j` unbedingt verändert.

3.  Edge Cases:
    
    Alle korrekt implementierten Varianten der Binären Suche funktionieren in den genannten Spezialfällen korrekt.

### 3\. Effiziente Potenzberechnung

Wie viele Schleifenläufe braucht man mindestens um \\(5^{25}\\) zu berechnen? Das Resultat ist immerhin eine recht grosse Zahl (298'023'223'876'953'125). Java kann solche Zahlen nicht mehr im Typ `int` darstellen, aber der Datentyp `long` reicht aus.

Eine offensichtliche Lösung wäre, in einer Schleifenanweisung in 24 Durchläufen immer wieder mit 5 zu multiplizieren.

Tatsächlich lässt sich die Aufgabe aber auch mit deutlich weniger Schleifendurchläufen lösen.

Dazu muss Du folgenden mathematischen Zusammenhang zwischen ganzzahligen Variablen `long x`, `long b` und `int e` verwenden:

Falls \\(e\\) ungerade: \\(x \\cdot b^e = (x \\cdot b) \\cdot b^{e-1}\\)  
und falls \\(e\\) gerade: \\(x \\cdot b^e = x \\cdot (b \\cdot b)^{e / 2}\\)

Kannst Du daraus ein Programm (zum Gebrauch in einer Schleife) ableiten, dass den Wert von `e` verkleinert, den Wert von \\(x \\cdot b^e\\) aber unverändert lässt?

Jetzt musst Du nur noch wissen, dass \\(b^0 = 1\\), um daraus ein Programm mit einer Schleife zu machen, das in der Variablen `x` den Wert von \\(b^e\\) berechnet.

**Lösung**

``` rouge highlight nowrap
long power(long b, int e) {
    long x = 1;
    while (e != 0) {
        if (e % 2 != 0) {
            x = x * b;
            e = e - 1;
        } else {
            b = b * b;
            e = e / 2;
        }
    }
    return x;
}
```

---

# W02-Dekomposition-Invarianten – Vertiefungsaufgaben

## [Vertiefungsaufgaben: Grundlegende Sortierverfahren](https://prog1.pages.fhnw.ch/2026hs/docs/w02-dekomposition_und_invarianten/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

Im [Lernprogramm](lernprogramm.html), bzw. im Unterricht am Montag hast Du die Grundlagen des Denkens in Dekomposition und mit Schleifen-Invarianten kennengelernt (oder aufgefrischt) und diese vielleicht in den [Basisaufgaben](basisaufgaben.html) bereits etwas geübt. Anhand der folgenden Aufgaben lernst Du nun, wie Du Schleifen-Invarianten auf Sortieraufgaben anwenden kannst.

|    |                                                                 |
| -- | --------------------------------------------------------------- |
| ** | Folgende Aufgaben bearbeiten wir in der Übungsgruppe gemeinsam. |

### 1\. Puzzle – Dutch National Flag

*In diesem Puzzle erarbeitest Du ein Programm anhand einer Schleifen-Invarianten, mit dem Ziel, das Denken mit Invarianten zu üben und zu beobachten, wie eine Invariante dazu hilft, dass unabhängig voneinander entwickelte Lösungsteile zusammenpassen.*

#### 1.1. Ablauf des Puzzles

Bildet 3 Gruppen A, B, C (Expertise-Gruppen) zu je einem Thema.

1.  **Durchlesen der Unterlagen (einzeln, 5 Min)**
    
    Lies die Informationen für Deine Gruppe durch und versuche, das Wesentliche des jeweiligen Teils zu erfassen.

2.  **Expertenrunde (15 Min)**
    
    Setze Dich mit Anderen aus der gleichen Gruppe (A, B oder C) zusammen.
    
    Besprecht Euren Programmteil und klärt offene Punkte. Löst die gestellten Aufgaben und überlegt, wie Ihr diese Aufgabe und deren Lösung anderen Personen erklären könnt.

3.  **Unterrichtsrunde (10 Min)**
    
    Stellt Euch gegenseitig in 3er‑Gruppen (mindestens je eine Person aus den Gruppen A, B, C) die Erkenntnisse und Ergebnisse der Expertenrunden vor. Erarbeitet dann gemeinsam folgende Ergebnisse:
    
      - Schreibt das vollständige Programm „Dutch National Flag“ zur Lösung der unten stehenden Aufgabe auf.
    
      - Überzeugt Euch von seiner Korrektheit.

#### 1.2. Die Aufgabe (von Edsger W. Dijkstra, 1930–2002)

Du erhältst eine Folge von roten, weissen und blauen Kugeln in beliebiger Reihenfolge, wie z.B. in [Abbildung 1](#dutch_national_flag_start).



Abbildung 1. **Eine mögliche Ausgangslage für das Problem der niederländischen Nationalflagge**

Schreibe ein Programm, das die Folge von Kugeln durch eine Reihe von *Vertauschungen jeweils zweier solcher Kugeln* so umordnet, dass die Reihenfolge der Kugeln der (um 90° gedrehten) Nationalflagge der Niederlande entspricht. Das heisst, alle roten Kugeln sollen links, alle blauen Kugeln rechts und alle weissen Kugeln zwischen diesen beiden Bereichen liegen.



Abbildung 2. **Ziel für das Problem der niederländischen Nationalflagge**

Die jeweilige Anzahl Kugeln pro Farbe ist nicht festgelegt. Es braucht auch nicht gleich viele rote, weisse und blaue Kugeln zu geben. (Dass es im Beispiel gleich viele rote wie blaue Kugeln gibt, ist also Zufall\!)

[Aufgabe für Gruppe A](resources/puzzle_dutch_national_flag_part_a.pdf)  
[Aufgabe für Gruppe B](resources/puzzle_dutch_national_flag_part_b.pdf)  
[Aufgabe für Gruppe C](resources/puzzle_dutch_national_flag_part_c.pdf)

**Was lässt sich aus der Aufgabe mit der Dutch National Flag lernen?**

Die Aufteilung auf Puzzle-Teile zeigt einen wichtigen Vorteil, den Du hast, wenn Du über ein Programm mit einer *Invarianten* nachdenkst. Die Aufgabe benutzt drei Puzzle-Teile, um die Arbeitszeit einigermassen gleichmässig verteilen zu können. Tatsächlich erlaubt die in der Aufgabe angegebene Invariante Dir *Dekomposition* der Gesamtaufgabe in insgesamt *fünf unabhängig lösbare* Teilaufgaben:

1.  Finde korrekte Startwerte (Initialisierung) der verwendeten Indexvariablen.

2.  Finde das korrekte Kriterium dafür, wann das Programm aufhören kann zu arbeiten (Schleifenkriterium).

3.  Finde einfache Schritte, die das vom Programm implizit erzeugte Wissen vergrössern, wenn sich an der Position `w`
    
    1.  ein *weisses* Element befindet.
    
    2.  ein *rotes* Element befindet
    
    3.  ein *blaues* Element befindet.

Die konkret ausformulierte Invariante dient Dir dabei als Richtschnur, um alle Details so zu wählen, dass die Teillösungen zusammen passen und as Puzzle ein insgesamt stimmiges Bild ergibt.

Die verwendete Invariante ist nicht die einzig mögliche. Wie auch bei der binären Suche, kannst Du für jede der verwendeten Indexvariablen `r`, `w` und `b` alternativ auch den jeweils um eins kleineren Wert verwenden. Die Aussage, die der Wert der Indexvariablen über die Elemente im Array macht, ändert sich dabei und deswegen ändern sich auch die Programmstücke, in denen die Indexvariable eine Rolle spielt. Solange Du aber für alle fünf Teilaufgaben dieselbe Invariante verwendest, erhältst Du immer eine stimmige Lösung.

**Allgemein** kannst Du bei Aufgaben mit Wiederholungsanweisungen (Schleife) so vorgehen, wenn Du eine Invariante formulieren oder zeichnen kannst:

1.  Programmiere den Programmblock im Kern, der Schleife, der den Zustand insgesamt der Lösung näher bringt so, dass danach die Aussage aus der Invariante wieder wahr ist.

2.  Überlege, welche Voraussetzungen *vor* dem Start der Schleife geschaffen werden müssen. Typischerweise ergibt das die Initialisierung von Variablen.

3.  Überlege, wie lange die Wiederholungen ausgeführt werden müssen, bis das Gesamtziel der Aufgabe erreicht ist. Das ergibt dann das Schleifenkriterium.

Abschliessend kannst Du Dir noch überlegen, ob Du für die endgültige Formulierung Deines Programms je nach diesem Kriterium lieber eine `while` oder eine `for`-Anweisung verwenden willst-

### 2\. Zwei grundlegende Sortierverfahren

Neben den Such-Algorithmen sind Algorithmen zum Sortieren eine wichtige Algorithmen-Gruppe. Es gibt hier viele verschiedene Lösungsansätze mit unterschiedlichen Eigenschaften, wie Speicherbedarf, Zeitaufwand oder Eignung für speziell strukturierte Daten.

Sortieralgorithmen ordnen Elemente in einer sequenziellen Struktur (z.B. Array) gemäss einer Ordnungsrelation (z.B. ≤ ) so an, dass die Anordnung in der Struktur mit der Ordnungsrelation zwischen den Elementen übereinstimmt.

Hat man die Elemente einmal geordnet, können andere Algorithmen davon Gebrauch machen, im Wesentlichen, indem sie das Wissen über diese Ordnung nutzen, um ihre Ziele schneller zu erreichen. Ein Beispiel dafür ist die *binäre Suche*. Es kann sich lohnen, wenn in den gleichen Daten sehr oft gesucht werden muss, diese zunächst zu sortieren, um dann mit binärer Suche sehr viel schneller suchen zu können.

Sortierte Listen werden auch für Benutzer benötigt – angefangen bei Auswahllisten, über die Anzeige von Dateilisten im Datei-Browser bis zu in Tabellen abgelegten Daten, die man nach selbst definierten Kriterien umordnen möchte.

Alle diese Aufgaben lassen sich mit Sortieralgorithmen lösen.

#### 2.1. Eine typische Invariante

*Du hast im Lernprogramm das Konzept von Schleifen-Invarianten kennengelernt. Jetzt sollst Du dieses Konzept zur Konstruktion zweier Sortieralgorithmen nutzen.*

Zur Erinnerung zeigt [Abbildung 3](#intermediate_steps_in_loop) noch einmal die schematischen Zeichnungen einer Invariante, welche *Zwischensituationen* bei der Bearbeitung von Werten eines Arrays charakterisiert.



Abbildung 3. **Schematische allgemeine Darstellung eines Programms mit Invariante**

Lässt sich eine derartige Invariante für die Aufgabe des Sortierens und daraus ein Programm finden?

Bildet Gruppen und legt je ca. 20 Zahlenkarten in einer Reihe verdeckt auf einem Tisch aus.

Wie lassen sich diese Karten in eine aufsteigende Ordnung bringen? Wie würdet Ihr das als Menschen machen?

Eine wichtige Gruppe von Sortieralgorithmen sind sogenannte *in-place* (oder auch *in situ*) Algorithmen. Sie benötigen keinen zusätzlichen Speicherplatz in Abhängigkeit der Anzahl zu sortierender Daten. (Ein paar Variablen brauchen sie natürlich schon.) Dann hat ein Computer (bzw. hast Du beim Programmieren) für eine solche Aufgabe nur zwei Operationen zur Verfügung:

  - zwei beliebige Elemente vergleichen

  - zwei beliebige Elemente miteinander vertauschen

Könnt Ihr die Kartenreihe sortieren, indem Ihr immer nur zwei Karten anschaut und ggf. miteinander vergleicht?

Wie geht Ihr vor?

Wie lassen sich wiederkehrende Zwischenzustände (*Invariante*\!) beschreiben?

Wie kommt man von einem zum nächsten Zwischenzustand? Welche Ideen habt Ihr dafür? Es gibt hier (mindestens) zwei verschiedene Lösungsansätze, die sich zu verfolgen lohnen.

*Anmerkung*: Ein Sortierprogramm muss mehr Arbeit leisten als eine sequenzielle Suche, die Berechnung einer Summe oder des maximalen Wertes. Deswegen ist auch der Schritt von einem Zwischenzustand zum nächsten etwas aufwändiger als nur ein paar einzelne Zuweisungen.

Wenn Ihr denkt, dass Ihr einen Weg gefunden habt, erklärt ihn uns Dozierenden.

#### 2.2. Vom Konzept zum Programm

Wenn Ihr den Lösungsansatz geklärt habt, könnt Ihr an einem konkreten Programm arbeiten. Geht dazu so vor:

1.  Programmiert als Erstes was es braucht, um von einem Zwischenzustand zum nächsten zu kommen. Voraussetzung ist, dass die von Euch angenommene Invariante für den Wert von `i` erfüllt ist (s. mittlere Zeichnung in [Abbildung 3](#intermediate_steps_in_loop)).
    
    Programmiert, was es braucht, damit anschliessend der Wert von `i` um 1 erhöht werden kann und die Invariante wieder gilt.
    
    Macht dafür nützliche Zeichnungen. Gibt es auch hier wieder eine separate Invariante, die Euch weiterhilft?

2.  Überlegt, was der grösste Wert von `i` ist, für den Ihr wisst, dass die Invariante bereits gilt, ohne dass dafür ein einziges Element bekannt sein muss. Damit kann `i` initialisiert werden.

3.  Überlegt, was der kleinste Wert von `i` ist, bei dem aus Eurer Invarianten unmittelbar folgt, dass alle Werte aufsteigend geordnet sind?
    
    Programmiert eine Schleife, die das Programmstück aus 1. solange wiederholt, bis `i` diesen Wert hat. Wählt sinnvoll zwischen `for`- und `while`-Anweisung.

#### 2.3. Programmieren im SortDemo

Wir haben ein Programmierprojekt *Sort Demo* vorbereitet, mit dem sich Sortieralgorithmen ausführen und visuell darstellen lassen. Programmiere die Lösung Deiner Gruppe in diesem Programm und probiere sie aus.

Einen Link, um das Projekt zu beziehen, findest Du auf der [Index-Seite](index.html).

Programmiere Deine Lösung in eine der vorbereiteten Klassen `ch.fhnw.prog1.sortalgs.InsertionSort` bzw. `ch.fhnw.prog1.sortalgs.SelectionSort`. (Welcher Name passt besser für Deine Lösung?)

*SortDemo* gibt keinen Zugriff auf konkrete Elemente, sondern stellt drei Operationen zur Verfügung:

  - `int data.size()`: Gibt die Anzahl der zu sortierenden Elemente an. Gültige Indexwerte sind 0 bis `data.size() - 1`.

  - `boolean data.less(int i, int j)`: Gibt an, ob das Element mit Index `i` (echt) *kleiner* als das Element mit Index `j` ist.
    
    `!data.less(j, i)`: ist übrigens gerade dann wahr, wenn das Element mit Index `i` *kleiner oder gleich* dem Element mit Index `j` ist.

  - `void data.swap(int i, int j)`: Vertauscht die beiden Elemente mit Index `i` und `j` miteinander.
    
    `data.swap(i, i)` hat keine Wirkung.

Zum Ausprobieren, starte die Klasse `Application`.

#### 2.4. Stabilität von Sortierverfahren

Man nennt ein Sortierprogramm stabil, wenn die Reihenfolge von Elementen, die gemäss der Ordnungsrelation als gleich gelten, nicht verändert wird. Soll z.B. nacheinander nach verschiedenen Kriterien sortiert werden, ist Stabilität wichtig.



Abbildung 4. **Stabilität einer Sortierung**

Stabilität ist an sich eine Eigenschaft der Implementierung. Allerdings lassen sich nicht alle Algorithmen stabil implementieren.

Hast Du Deinen Sortieralgorithmus stabil implementiert? Was müsstest Du sonst noch dafür tun?

#### 2.5. Weitere Aufgaben

1.  Wenn Du *Insertion-Sort* oder *Selection-Sort* programmiert hast: Tue das mit dem jeweils anderen Verfahren. Tausche Dich mit anderen Studierenden aus, um Dir deren Lösungsansatz erklären zu lassen. Gehe dann wieder vor, wie in [2.2](#konzept_zum_programm).

2.  Programmiere Deine Sortieralgorithmen so, dass sie die Ordnung in der anderen Richtung aufbauen als bisher. Das Ergebnis soll immer noch eine aufsteigend geordnete Folge sein, aber wenn sie bisher von vorne nach hinten aufgebaut wurde, soll sie nun von hinten nach vorne entstehen, oder umgekehrt.

### 3\. Zwei geordnete Sequenzen zu einer zusammenführen: merge

Die Aufgabe der [Dutch National Flag](#dutch_national_flag) lässt sich als spezialisierte Sortieraufgabe ansehen. Die Grundmenge ist auf drei gegebene Werte eingeschränkt, was eine einfachere Lösung ermöglicht als im allgemeinen Fall.

Nun sollst Du eine weitere Standard-Aufgabe lösen, bei der zwar die Grundmenge der Werte unbekannt ist, aber eine andere Einschränkung gegenüber der Allgemeinheit gilt: Statt einer völlig ungeordneten Sequenz startest Du mit zwei jeweils in sich geordneten Sequenzen. Genauer: Zwei hintereinander liegende Abschnitte eines Arrays sind jeweils für sich bereits geordnet (s. [Abbildung 5](#merge-start))



Abbildung 5. **Aufruf-Situation der Methode `merge`: Die "gelben Elemente" und die "grünen Elemente" sind jeweils aufsteigend geordnet.**

Die aus dieser Aufgabe resultierende Methode `merge` ist ein Baustein unter anderem für den schnellen Algorithmus *Mergesort*. Eine Implementierungsvariante kannst Du in der [Challenge-Aufgabe *Bottom-up-Mergesort*](challengeaufgaben.html#bottom-up-mergesort) entwickeln.

Die in [Abbildung 5](#merge-start) gezeigte Situation lässt sich mit vier Parametern beschreiben:

1.  Das Array mit den zu sortierenden Werten selbst (`a`),

2.  den Index, bei dem die erste Sequenz startet (`beg`),

3.  den Index, bei dem die erste Sequenz endet und die zweite beginnt (`m`),

4.  den Index, bei dem die zweite Sequenz endet (`end`).

`beg` und `m` als Anfangsmarkierungen bezeichnen jeweils das erste Element einer dieser Sequenzen, `m` und `end` als Endmarkierungen betrachtet, bezeichnen jeweils das erste Element *hinter* dem entsprechenden Abschnitt.

Implizit vorausgesetzt ist, dass die *gelben* und die *grünen* Elemente für sich jeweils aufsteigend geordnet sind. Damit ist auch klar, dass das erste Element der zusammengefügten Sequenz das kleinere von `a[beg]` und `a[m]` sein muss.

Gilt `a[m] < a[beg]`, muss `a[m]` an die Position `beg`. Wenn Du `a[m]` einfach mit `a[beg]` vertauschst, ist jedoch nicht mehr sicher, dass die Elemente mit Index `m` bis `end` weiterhin aufsteigend geordnet sind. Das würde die naheliegende Invariante stören. Du müsstest also stattdessen alle *gelben Elemente* um eine Position nach rechts schieben.

Um das zu vermeiden, verwendet man ein zweites Array als Hilfsspeicher und implementiert `merge` in zwei Schritten:

1.  Kopiere die Elemente aus dem Array `a` einzeln so in ein separates Array `b`, dass sie dort alle aufsteigend geordnet sind.

2.  Kopiere den Inhalt des Arrays `b` als unveränderten Block zurück in das Array `a` ab Position `beg`.

[Abbildung 6](#merge_invariant) illustriert beispielhaft die Invariante für den ersten Schritt mit Indexvariablen `i`, `j` und `k`.



Abbildung 6. **Invariante für `merge`**

Überlege, wie Du `i`, `j` und `k` am Anfang initialisieren musst.

Programmiere die Operation, die es braucht um `i` eine Position nach recht zu verschieben so, dass im Array `b` eine korrekt aufwärts geordnete Folge entsteht.

Die Herausforderung ist zu überlegen, wie lange eine Schleife dieses Programmstück wiederholen soll bzw. darf: Der Inhalt Deiner Schleife wird vermutlich nicht mehr korrekt funktionieren, sobald es entweder *nur noch gelbe* oder *nur noch grüne* Elemente gibt. Diese Situation tritt aber zuverlässig ein, denn eine der beiden Sequenzen ist zuerst "aufgebraucht".

Wie kannst Du das ohne grossen Aufwand lösen? Es gibt zwei grundsätzliche Ansätze. Diskutiere Deine Ideen in der Lerngruppe, im [Learnshop](https://css.pages.fhnw.ch/learnshops/), mit uns Dozierenden, …​

Für diese Aufgabe haben wir das Programmierprojekt *Merge Sort* vorbereitet (Link auf der [Index-Seite](index.html)\]).

Programmiere die beschriebene Lösungsstrategie als Methode `void merge(double[] a, int beg, int m, int end)`.

Vorbereitete Tests für die Methode `merge` findest Du in der Klasse `MergeTests`.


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


# W05-O-Notation – Uebersicht

## [Woche 5: Asymptotische Komplexität & O-Notation](https://prog1.pages.fhnw.ch/2026hs/docs/w05-o-notation/)

[**](index.pdf)

Welche allgemeingültigen Aussagen kann man über die Laufzeit eines Programms machen, ohne die genauen Rahmenbedingungen kennen zu müssen? Wie kann man die Leistungsfähigkeit von Algorithmen einschätzen und ggf. vergleichen? Woran lässt sich erkennen, welche Probleme zu gross sind, um sie mit einem vorhandenen Lösungsansatz noch bearbeiten zu können?

Diese und ähnliche Fragen — auch der Bedarf an Speicher oder anderen Ressourcen kann wichtig sein — lassen sich in zwei Schritten beantworten:

1.  Modelliere den infragestehenden Aspekt durch eine mathematische Funktion.

2.  Klassifiziere das so erhaltene Modell gemäss der asymptotischen Komplexität, die sich mit der O-Notation ausdrücken lässt.

Aus der asymptotische Komplexitätsklasse, die beschreibt, wie sich ein Lösungsverfahren bei zunehmender Problemgrösse entwickelt, kann man charakteristische Eigenschaften ableiten und Fragen beantworten, wie: Wie viel mehr Daten können in der gleichen Zeit verarbeitet werden, wenn ein doppelt so schneller Computer verwendet wird?

### Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ das Konzept der *asymptotischen Komplexitätsklassen* verstehen und die Angaben solcher Klassen z. B. in der Dokumentation von Operationen in Bibliotheken korrekt interpretieren können.

  - …​ die häufigsten in der Informatik anzutreffenden Komplexitätsklassen kennen und wissen, in welchem Verhältnis sie zueinander stehen.

  - …​ die wichtigsten Rechenregeln, die helfen, die asymptotische Komplexitätsklasse einer Funktion zu ermitteln, kennen und anwenden.

  - …​ für einfache eigene Programme die asymptotische Komplexität von Laufzeit und Speicheraufwand angeben.

  - …​ die asymptotische Komplexitätsklasse der Laufzeit von Programmen, die aus mehreren ineinander geschachtelten Schleifen bestehen, systematisch berechnen.

  - …​ situativ sinnvoll zwischen *Best-Case*, *Average-Case* und *Worst-Case*-Szenarien unterscheiden und relevante Anwendungsfälle kennen.

### Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

3.  Gemeinsame Diskussion der Aufgabe [Vertiefungsaufgabe 2 "Laufzeitanalyse InsertionSort"](vertiefungsaufgaben.html#insertionsort_analysis)

### Zusätzliches Material

[Java-Projekt *Asymptotic-Complexity-and-O-Notation* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/eee1a9dd-7621-46e5-9030-f995dcf4e96e/accept)

---

# W05-O-Notation – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w05-o-notation/lernprogramm.html)

[**](lernprogramm.pdf)

### 1\. Motivation

#### 1.1. Eine Vorüberlegung

Die Ausführung eines Computerprogramms oder eines Teils davon nimmt Zeit in Anspruch. Mit *Laufzeit* eines Programms bezeichnet man die Dauer, die benötigte wird, um das jeweilige Ziel des Programms zu erreichen.

Diese *Laufzeit* hängt von einer Menge verschiedener Einflüsse ab. Welche fallen Dir ein?

Was beeinflusst alles die Laufzeit eines Programms?

-----

-----

-----

-----

-----

**Lösung (ein paar Vorschläge)**

  - Art und Alter der Hardware

  - Power-Management (Energy Saver)

  - Andere gleichzeitig laufende Programme

  - Programmiersprache (Compiliert wie z.B. *Java* oder interpretiert wie z.B. *Python*)

  - Gewähltes Verfahren bzw. Algorithmus (z.B. *sequenzielle* oder *binäre Suche*)

  - Datenmenge (z.B. Anzahl Elemente in denen gesucht werden muss), als "Problemgrösse" bezeichnet

#### 1.2. Beispiel: Einfacher Primzahltest

Hast Du die Challenge-Aufgabe [*Primzahltest mit sequenzieller Suche*](../w01-programmieren/challengeaufgaben.html#challenge_isprime) aus der Woche 1 gelöst? Hier findest Du ein paar Lösungsvarianten. Um die Laufzeit sichtbar zu machen, kannst Du mit der `main`-Methode jeder dieser Lösungen alle Primzahlen kleiner als 1 Million auf die Konsole schreiben.

Probiere die verschiedenen Programmvarianten aus und beobachte die Laufzeiten. Was fällt Dir auf?

**Direkte einfache sequenzielle Suche nach kleinstem Teiler**

Suche den kleinsten Teiler \\(t\\) von \\(x\\) ab 2. Wenn \\(t = x\\), ist \\(x\\) prim.

``` rouge highlight nowrap
boolean isPrime(int x) {
    int t = 2;
    while (x % t != 0) {
        t++;
    }
    return t == x;
}

void main() {
    for (int x = 2; x < 1_000_000; x++) {
        if (isPrime(x)) IO.println(x);
    }
}
```

**Suche in den ungeraden Zahlen**

Falls \\(x\\) gerade: \\(x\\) ist prim, genau dann wenn \\(x = 2\\).  
Andernfalls suche nach dem kleinsten *ungeraden* Teiler \\(t\\) von \\(x\\) ab 3. Wenn \\(t = x\\), ist \\(x\\) prim.

``` rouge highlight nowrap
boolean isPrime(int x) {
    if (x % 2 == 0) {
        return x == 2;
    } else {
        int t = 3;
        while (x % t != 0) {
            t = t + 2;
        }
        return t == x;
    }
}

void main() {
    for (int x = 2; x < 1_000_000; x++) {
        if (isPrime(x)) IO.println(x);
    }
}
```

**Suche in den ungeraden Zahlen bis \\(\\frac{x}{2}\\)**

Falls \\(x\\) gerade: \\(x\\) ist prim, genau dann wenn \\(x = 2\\).  
Andernfalls suche nach dem kleinsten *ungeraden* Teiler \\(t\\) von \\(x\\) ab 3 solange \\(t \< \\frac{x}{2}\\). Wenn \\(t \>= \\frac{x}{2}\\), ist \\(x\\) prim.

**Warum genügt das?**

Wenn \\(t\\) ein Teiler von \\(x\\) ist, muss es einen *Kofaktor* \\(s\\) geben, sodass \\(t \\cdot s = x\\).  
\\(s\\) muss eine ganze Zahl grösser als 1 sein. 2 als Teiler wurde aber ebenfalls bereits ausgeschlossen. Daher gilt \\(2 \\lt s\\).  
Multiplikation dieser Ungleichung mit \\(t\\) ergibt \\(2 t \\lt s \\cdot t = x\\). Division durch 2 führt zu \\(t \\lt \\frac{x}{2}\\).

``` rouge highlight nowrap
boolean isPrime(int x) {
    if (x % 2 == 0) {
        return x == 2;
    } else {
        int t = 3;
        while (t < x / 2 && x % t != 0) {
            t = t + 2;
        }
        return t >= x / 2;
    }
}

void main() {
    for (int x = 2; x < 1_000_000; x++) {
        if (isPrime(x)) IO.println(x);
    }
}
```

**Suche in den ungeraden Zahlen, die nicht durch 3 teilbar sind bis \\(\\frac{x}{2}\\)**

Falls \\(x\\) gerade: \\(x\\) ist prim, wenn \\(x = 2\\).  
Falls \\(x\\) teilbar durch 3: \\(x\\) ist prim, wenn \\(x = 3\\).  
Andernfalls suche in 6er-Schritten ab 6 das kleinste \\(t\\), sodass \\(t-1\\) oder \\(t+1\\) Teiler von \\(x\\) ist.  
Wenn kein solches \\(t \< \\frac{x}{2}+1\\) existiert, ist \\(x\\) prim.

``` rouge highlight nowrap
boolean isPrime(int x) {
    if (x % 2 == 0) {
        return x == 2;
    } else if (x % 3 == 0) {
        return x == 3;
    } else {
        int t = 5;
        while (t < x / 2 && x % t != 0 && x % (t + 2) != 0) {
            t = t + 6;
        }
        return t >= x / 2;
    }
}

void main() {
    for (int x = 2; x < 1_000_000; x++) {
        if (isPrime(x)) IO.println(x);
    }
}
```

**Einfache sequenzielle Suche bis \\(\\sqrt{x}\\)**

Suche den kleinsten Teiler \\(t\\) von \\(x\\) ab 2 bis \\(\\sqrt{x}\\). Wenn keiner existiert, ist \\(x\\) prim.

**Warum genügt das?**

Wenn \\(t\\) ein Teiler von \\(x\\) ist, muss es einen *Kofaktor* \\(s\\) geben, sodass \\(t \\cdot s = x\\). Die sequenzielle Suche findet den *kleinsten* Teiler von \\(x\\). Daher muss gelten: \\(t \\le s\\).  
Multiplikation dieser Ungleichung mit \\(t\\) ergibt \\(t \\cdot t \\le s \\cdot t = x\\). Daher gilt \\(t^2 \\le x\\) bzw. \\(t \\le \\sqrt{x}\\).

``` rouge highlight nowrap
boolean isPrime(int x) {
    int t = 2;
    while (t * t <= x && x % t != 0) {
        t++;
    }
    return t * t > x;
}

void main() {
    for (int x = 2; x < 1_000_000; x++) {
        if (isPrime(x)) IO.println(x);
    }
}
```

**Analyse**

Im Verhältnis zum ersten Programm, das bei Primzahlen alle kleineren Zahlen als mögliche Teiler absucht, braucht  
das *zweite* Programm *halb so viel* Zeit,  
das *dritte* *ein Viertel so viel* Zeit  
das *vierte* *ein Sechstel so viel* Zeit.

Das *fünfte* Programm braucht hingegen sehr viel weniger — weniger als *ein Hundertstel* — der Zeit, die das erste Programm braucht.

Offenbar fällt dieses fünfte Programm in eine substanziell andere Klasse, was die benötigte Zeit betrifft. Diese Beobachtung bezieht sich auf den Algorithmus, also das Lösungsverfahren, und ist unabhängig von anderen Faktoren, wie z.B. der Rechengeschwindigkeit des Computers.

In den folgenden Abschnitten wirst Du sehen, wie sich die Unterschiede der verschiedenen Programme beschreiben und analysieren lassen. Mit dem dahinter stehenden Werkzeug von *asymptotischen Komplexitätsklassen* kannst Du Vorhersagen über die Laufzeit eines Programms unter bestimmten Bedingungen machen.

### 2\. Instruktionen zählen

#### 2.1. Erste Beispiele

Eine einfache Idee um eine Vorstellung von der Laufzeit eines Programms zu bekommen, ist zu zählen, wie viele Instruktionen während des Programmablaufs ausgeführt werden. Als *Instruktion* zählen dabei Zuweisungen oder für Fallunterscheidungen oder Schleifenbedingungen auszuwertende Ausdrücke.

Wie oft wird in folgendem Programm jede Instruktion ausgeführt?

``` rouge highlight nowrap
int i = 0;
while(i < 3) {
    IO.println(i);
    i++;
}
```

|                  |            |
| ---------------- | ---------- |
| **Instruktion**  | **Anzahl** |
| `int i = 0;`     |            |
| `i < 3`          |            |
| `IO.println(i);` |            |
| `i++;`           |            |
| *Summe*          |            |

**Lösung**

|                  |            |                      |
| ---------------- | ---------- | -------------------- |
| **Instruktion**  | **Anzahl** |                      |
| `int i = 0;`     | 1          |                      |
| `i < 3`          | 4          | für `i` = 0, 1, 2, 3 |
| `IO.println(i);` | 3          | für `i` = 0, 1, 2    |
| `i++;`           | 3          |                      |
| *Summe*          | \\(11\\)   |                      |

Beachte: Die Bedingung (hier `i < 3`) in der `while`-Anweisung wird immer *einmal öfter* ausgeführt, als die Anweisungen im wiederholten Block innerhalb der Schleife. Kannst Du erklären warum?

Versuche es doch gleich noch einmal mit dem nächsten Programm. Wenn die Anzahl der Ausführungen vom Wert der Variablen `n` abhängt, trage in der Tabelle eine Formel in Abhängigkeit von `n` ein.

``` rouge highlight nowrap
int i = 0;
while(i < n) {
    IO.println(i);
    i++;
}
```

|                  |            |
| ---------------- | ---------- |
| **Instruktion**  | **Anzahl** |
| `int i = 0;`     |            |
| `i < n`          |            |
| `IO.println(i);` |            |
| `i++;`           |            |
| *Summe*          |            |

**Lösung**

|                  |               |                              |
| ---------------- | ------------- | ---------------------------- |
| **Instruktion**  | **Anzahl**    |                              |
| `int i = 0;`     | 1             |                              |
| `i < n`          | `n` + 1       | für `i` = 0, 1, 2, …​, `n`   |
| `IO.println(i);` | `n`           | für `i` = 0, 1, 2, …​, `n`-1 |
| `i++;`           | `n`           |                              |
| *Summe*          | \\(3 n + 2\\) |                              |

Die Gesamtzahl der vom Programm ausgeführten Instruktionen hängt in diesem Fall vom Wert der Variablen `n` ab. Das könnte ein Parameter einer Methode sein oder die Länge eines zu bearbeitenden Arrays. So oder so beschreibt es *die Grösse der zu bewältigenden Aufgabe* oder in anderen Worten *die Grösse des zu lösenden Problems* oder kurz *die Problemgrösse*.

Wie viele Instruktionen muss das obige Programm ausführen, wenn die Problemgrösse `n` = 100 ist?

Ein wie grosses Problem kann das Programm lösen, wenn es insgesamt 800 Instruktionen ausführt?

**Lösung**

\\(3 \\cdot 100 + 2 = 302\\)

\\((800 - 2) / 3 = 266\\)

#### 2.2. Zwei Beispiele im Detail

Versuche es zum Abschluss noch mit zwei etwas umfangreicheren Programmen. Die sind sehr ähnlich, aber es gibt einen wichtigen Unterschied zu beachten\!

Zur Erinnerung: `for`-Anweisungen sind in Java durch gleichwertige `while`-Anweisungen definiert. Du kannst also die gleichen Überlegungen anwenden, wie in den Beispielen vorher.

**🤓 Genau genommen: `for` im Detail**

``` rouge highlight nowrap
for (int i = 0; i < n; i++) {
    IO.println(i);
}
```

erzeugt (bis auf Kleinigkeiten) denselben Byte Code wie

``` rouge highlight nowrap
int i = 0;
while (i < n) {
    IO.println(i);
    i++;
}
```

**Programm A**

``` rouge highlight nowrap
int sum = 0;
for (int i = 0; i < n; i++) {
    for (int j = 0; j < 500; j++) {
        sum = sum + i * j;
    }
}
```

|                      |            |
| -------------------- | ---------- |
| **Instruktion**      | **Anzahl** |
| `int sum = 0;`       |            |
| `int i = 0;`         |            |
| `i < n`              |            |
| `int j = 0;`         |            |
| `j < 500`            |            |
| `sum = sum + i * j;` |            |
| `j++;`               |            |
| `i++;`               |            |
| *Summe*              |            |

**Programm B**

``` rouge highlight nowrap
int sum = 0;
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        sum = sum + i * j;
    }
}
```

|                      |            |
| -------------------- | ---------- |
| **Instruktion**      | **Anzahl** |
| `int sum = 0;`       |            |
| `int i = 0;`         |            |
| `i < n`              |            |
| `int j = 0;`         |            |
| `j < n`              |            |
| `sum = sum + i * j;` |            |
| `j++;`               |            |
| `i++;`               |            |
| *Summe*              |            |

**Lösungen**

**Programm A**

|                      |                         |                                                |
| -------------------- | ----------------------- | ---------------------------------------------- |
| **Instruktion**      | **Anzahl**              |                                                |
| `int sum = 0;`       | 1                       |                                                |
| `int i = 0;`         | 1                       |                                                |
| `i < n`              | `n` + 1                 | für `i` = 0, 1, 2, …​, `n`                     |
| `int j = 0;`         | `n`                     | für `i` = 0, 1, 2, …​, `n`-1                   |
| `j < 500`            | `n` · 501               | für jeden Wert von `i` für `j` = 0, 1, …​, 500 |
| `sum = sum + i * j;` | `n` · 500               | für jeden Wert von `i` für `j` = 0, 1, …​, 499 |
| `j++;`               | `n` · 500               | für jeden Wert von `i` für `j` = 0, 1, …​, 499 |
| `i++;`               | `n`                     |                                                |
| *Summe*              | \\(1504 \\cdot n + 3\\) |                                                |

**Programm B**

|                      |                      |                                                    |
| -------------------- | -------------------- | -------------------------------------------------- |
| **Instruktion**      | **Anzahl**           |                                                    |
| `int sum = 0;`       | 1                    |                                                    |
| `int i = 0;`         | 1                    |                                                    |
| `i < n`              | `n` + 1              | für `i` = 0, 1, 2, …​, `n`                         |
| `int j = 0;`         | `n`                  | für `i` = 0, 1, 2, …​, `n`-1                       |
| `j < n`              | `n` · (`n` + 1)      | für jeden Wert von `i` für `j` = 0, 1, …​, `n`     |
| `sum = sum + i * j;` | `n` · `n`            | für jeden Wert von `i` für `j` = 0, 1, …​, `n`     |
| `j++;`               | `n` · `n`            | für jeden Wert von `i` für `j` = 0, 1, …​, `n` - 1 |
| `i++;`               | `n`                  |                                                    |
| *Summe*              | \\(3 n^2 + 4n + 3\\) |                                                    |

Bei beiden Programmen hängt die Gesamtzahl der vom Programm ausgeführten Instruktionen wieder von der Problemgrösse `n` ab. Berechne für einige Werte von `n`, wie viele Instruktionen *Programm A* und *Programm B* jeweils ausführen. Überlege zum Schluss in der hintersten Spalte für jedes der beiden Programme, wie sich die einzelnen Resultate verändern, wenn Du ein doppelt so grosses Problem lösen willst. Hier genügt eine ungefähre Angabe.

**Prog. A**: \\(1504 \\cdot n + 3\\)  
**Prog. B**: \\(3 n^2 + 4n + 3\\)

|             |               |               |               |               |                |         |
| ----------- | ------------- | ------------- | ------------- | ------------- | -------------- | ------- |
|             | **`n` = 100** | **`n` = 200** | **`n` = 400** | **`n` = 800** | **`n` = 1600** | `n` · 2 |
| **Prog. A** |               |               |               |               |                |         |
| **Prog. B** |               |               |               |               |                |         |

**Lösung**

|             |               |               |               |               |                |          |
| ----------- | ------------- | ------------- | ------------- | ------------- | -------------- | -------- |
|             | **`n` = 100** | **`n` = 200** | **`n` = 400** | **`n` = 800** | **`n` = 1600** | `n` · 2  |
| **Prog. A** | 150'403       | 300'803       | 601'603       | 1'203'203     | 2'406'403      | ca.  · 2 |
| **Prog. B** | 30'403        | 120'803       | 481'603       | 1'923'203     | 7'686'403      | ca.  · 4 |

#### 2.3. Eine Zwischenbilanz

Wenn Du zählst, wie viele Instruktionen von einem Programm ausgeführt werden, um ein Problem gegebener Grösse zu lösen, *modellierst* Du das Laufzeitverhalten des Programms mit einer mathematischen *Funktion*. Das heisst, Du findest zu einem gegebenen Programm eine Berechnungsformel, deren Resultate einen Bezug zu den Laufzeiten bei verschiedenen Problemgrössen haben. Dieser grundlegende Ansatz der Modellierung von Ressourcenbedarf mit einer Funktion lässt sich übrigens auch verwenden, wenn es um Speicherbedarf, Datenmenge bei der Datenübertragung und ähnlichem geht.

[Abbildung 1](#instructions-counted) zeigt einen Plot dieser Funktionen für die "Laufzeit" der Programme A und B. Du kannst darin gut erkennen, dass Programm B für kleine Probleme weniger Zeit braucht als Programm A, sich das aber für wachsende Problemgrössen umkehrt.



Abbildung 1. **Anzahl ausgeführte Instruktionen der Programme A und B (y-Achse) in Abhängigkeit der Problemgrösse (x-Achse)**

Vielleicht fragst Du Dich jetzt, ob dieses Zählen von Instruktionen tatsächlich ein sinnvolles Mass ist, das Rückschlüsse auf die Laufzeit eines Programms erlaubt. Die Entscheidung, was als Instruktion zählt und was nicht, ist doch recht willkürlich und die tatsächliche Ausführungszeit der einzelnen Instruktionen kann sehr verschieden sein.

Vergleiche daher nun die Resultate der theoretischen Überlegungen mit tatsächlichen Laufzeiten. Dazu findest Du hier ein Testprogramm, mit dem Du die Laufzeiten der Programme A und B in Millisekunden messen kannst. Experimentiere mit verschiedenen Problemgrössen und vergleiche die Verhältnisse der gemessenen Zeiten mit denen der berechneten Werte. Natürlich kannst Du dabei nicht einfach direkt die Zahlen (*Millisekunden* bzw. *Anzahl Instruktionen*) miteinander vergleichen. Aber welches Programm bei einer bestimmten Problemgrösse schneller abläuft und wie sich die Laufzeiten bei verdoppelter Problemgrösse verändern kannst Du mit den entsprechenden Verhältnissen der berechneten Werte vergleichen.

**Mess-Programm**

In der ersten Zeile kannst Du die Problemgrösse `n` für verschiedene Experimente setzen.

Die `main`-Methode führt beide Programme jeweils 100 Mal aus und misst die dafür insgesamt benötigte Zeit.

Damit nicht allenfalls Schleifenläufe durch Formelberechnungen "wegoptimiert" werden, hängen die Rechenschritte zusätzlich von Zufallswerten ab. Damit die Berechnungen auch gemacht werden müssen, werden die Resultate alle miteinander verrechnet und das Gesamtergebnis auf die Konsole geschrieben.

``` rouge highlight nowrap
int n = 100;  // problem size

int progA(int n) {
    int sum = 0;
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < 500; j++) {
            sum = sum + i * j * rand.nextInt(100);
        }
    }
    return sum;
}

int progB(int n) {
    int sum = 0;
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            sum = sum + i * j * rand.nextInt(100);
        }
    }
    return sum;
}

Random rand = new Random();

void main() {
    int repetitions = 100;

    progA(n);  // warm-up
    int sumA = 0;
    long timeA = System.nanoTime();
    for (int i = 0; i < repetitions; i++) {
        sumA = sumA + progA(n);
    }
    timeA = System.nanoTime() - timeA;

    progB(n);  // warm-up
    int sumB = 0;
    long timeB = System.nanoTime();
    for (int i = 0; i < repetitions; i++) {
        sumB = sumB + progB(n);
    }
    timeB = System.nanoTime() - timeB;

    IO.println(sumA + sumB);  // just to "use" computed results, value ist random
    IO.println();
    IO.println((timeA + 500_000) / 1_000_000);
    IO.println((timeB + 500_000) / 1_000_000);
}
```

Sowohl die Berechnungen als auch die Messungen zeigen, dass bei *Programm B* die Laufzeit mit zunehmender Problemgrösse viel schneller anwächst als bei *Programm A*. Wenn Du die Problemgrösse verdoppelst, werden von *Programm A* ca. 2-mal so viele Instruktionen ausgeführt, von *Programm B* aber ca. 4-mal so viele. Auch wenn für kleine Probleme *Programm A* länger braucht; irgendwann "überholt" die Laufzeit von *Programm B* und wächst dann weiterhin schneller an, als die von Programm A.

### 3\. Asymptotische Komplexität

Für kleine Probleme wird die Laufzeit (oder sonstiger Ressourcenbedarf) oft nicht als kritisch angesehen, weil die Aufgaben ohnehin schnell (oder mit wenig zusätzlichem Speicher etc.) abgearbeitet werden. Für immer grössere Probleme jedoch steigt der Aufwand, wird irgendwann deutlich spürbar und schliesslich so gross, dass ein Verfahren nicht mehr praktikabel ist. Es braucht dann zu lange oder zu viele andere Ressourcen, um in der Praxis zur Lösung der Aufgabe genutzt werden zu können.

Diese Grenzen werden immer wieder insbesondere durch leistungsfähigere Hardware verschoben. *Modell-Funktionen*, wie Du sie im vorangegangenen Kapitel gesehen hast, helfen zu verstehen, wie stark sich diese Veränderungen auf die Anwendbarkeit eines Verfahrens auswirken. Du kannst damit beispielsweise die Frage beantworten, wie viel grössere Probleme ein Verfahren in derselben Zeit lösen kann, wenn sich die Rechengeschwindigkeit verdoppelt.

#### 3.1. Definition Asymptotische Komplexität

Gemeinsam ist solchen *Modell-Funktionen*, dass

  - ihr Parameter die Problemgrösse repräsentiert,

  - die Funktionswerte mit zunehmender Problemgrösse zunehmen und

  - in den allermeisten Fällen das Verhalten dieser Funktionswerte für grosse Probleme am interessantesten ist.

Im Extrem betrachtet interessiert, wie sich die Funktionen bei der Annäherung ans Unendliche verhalten. "Unendlich" ist ja nicht wirklich erreichbar. Man kann aber überlegen, was passiert, wenn man sich immer weiter darauf zu bewegt. Diese "Annäherung" wird auch als "Asymptotik" bezeichnet. (Aus dem Altgriechischen "nicht zusammenfallend", [Wikipedia](https://de.wikipedia.org/wiki/Asymptote).)

Praktisch heisst das, die Funktionswerte nur für Situationen zu betrachten, in denen nichts Spezielles mehr passiert: Das Wachstum ist gleichmässig, und Funktionen, die schneller ansteigen, haben bereits überholt.

Die *O-Notation klassifiziert Funktionen* unter solchen Gesichtspunkten.

#### 3.2. Definition O-Notation

\\(O(g)\\) bezeichnet die *Menge von Funktionen*, die *im Unendlichen* nicht schneller wachsen als die Funktion \\(g(n)\\).

Oder andersherum:  
Eine Funktion \\(f\\) ist Element der Menge \\(O(g)\\), falls für alle Werte \\(n\\) ab einer Grenze \\(n\_0\\) der Wert von \\(g(n)\\) den von \\(f(n)\\) nach oben begrenzt. Dabei darf \\(g(n)\\) noch mit einem konstanten Wert \\(c\\) multipliziert werden.

Formal:  

\\\[f \\in O(g) = (\\exists c \\gt 0, n\_0 \\gt 0 ∶ (\\forall n \\ge n\_0 ∶ f(n) ≤ c \\cdot g(n)))\\\]

In Worten:  

\\(f(n)\\) ist Element der Menge \\(O(g)\\), genau dann,  
wenn es positive Zahlen \\(c\\) und \\(n\_0\\) gibt,  
sodass für alle \\(n\\) ab (gleich oder grösser als) \\(n\_0\\)  
der Wert von \\(f(n)\\) den von \\(c \\cdot g(n)\\) nicht übersteigt.

#### 3.3. Ein Beispiel

Betrachte als Beispiel \\(f(x) = \\frac{x^3+x+42}{4}\\).

##### 3.3.1. \\(f \\in O(n)\\)?

Ist \\(f\\) Element von \\(O(n)\\)?

[Abbildung 2](#f-inOn) zeigt Plots der Funktionen \\(f(x)\\) und \\(c \\cdot g(x)\\), wobei \\(g(x) = x\\) und \\(c=15\\). Auf den ersten Blick sieht es so aus, als seien ab dem Schnittpunkt der Kurven die Werte von \\(c \\cdot g(x)\\) immer grösser als die von \\(f(x)\\).

[Abbildung 3](#f-not-inOn) zeigt dann aber, dass das so nicht stimmt, wenn man den Ausschnitt grösser wählt. Nun ist erkennbar, dass für \\(x \\ge 8\\) gilt \\(f(x) \\gt 15 \\cdot x\\).



Abbildung 2. Funktionsplot \\(f(x) = \\frac{x^3+x+42}{4}\\) (rot) und \\(15 \\cdot x\\) (grün).



Abbildung 3. Funktionsplot \\(f(x) = \\frac{x^3+x+42}{4}\\) (rot) und \\(15 \\cdot x\\) (grün). Der schwarze Kasten markiert den in [Abbildung 2](#f-inOn) gezeigten Ausschnitt.

Bei zunehmendem \\(x\\) überholen die Werte der Funktion \\(f(x)\\) die von \\(c \\cdot x\\) und bleiben dann grösser bis ins Unendliche. Während die rote Kurve weiterhin immer steiler wird, steigt die grüne Gerade gleichmässig an und bleibt somit unter der roten Kurve.

Du kannst aus [Abbildung 3](#f-not-inOn) ablesen, dass für alle \\(n \\ge 8\\) gilt \\(f(n) \\gt 15 \\cdot n\\). Die Forderung der Definition ist also nicht erfüllt.

Könnte die Bedingung der Definition durch eine andere Wahl für \\(c\\) erfüllt werden? Der Wert \\(c=15\\) war ja im Beispiel willkürlich gewählt.

Im Fall von \\(g(x)=x\\) ist \\(c \\cdot g(x)\\) eine Gerade, deren Steigung durch \\(c\\) verändert werden kann. Gibt es eine Gerade, die so steil verläuft, dass sie nie von \\(f(x)\\) eingeholt wird?

Die Antwort ist nein. Selbst für riesig grosse \\(c\\) nahe unendlich, wird es immer noch einen Schnittpunkt geben, sodass für alle \\(x\\) rechts von diesem Schnittpunkt gilt \\(f(x) \> c \\cdot x\\). Der Schnittpunkt, verschiebt sich einfach nur immer weiter.

Das bedeutet, die Definition für \\(f \\in O(n)\\) ist nicht erfüllbar. Man schreibt auch \\(f \\notin{O(n)}\\).

##### 3.3.2. \\(f \\in O(n^3)\\)?

Eine naheliegende Vermutung ist, dass \\(f\\) in \\(O(n^3)\\) liegt. [Abbildung 4](#f-in-On3) zeigt einen Vergleich von \\(f(x)\\) mit \\(g(x)=x^3\\), was einer Wahl von \\(c=1\\) entspricht. Es ist gut erkennbar, dass für grosse Werte (\\(x \\ge 3\\)) die Werte von \\(f(x)\\) unterhalb denen von \\(g(x)\\) bleiben. Die Schere zwischen der roten und der grünen Kurve geht sogar immer weiter auseinander.



Abbildung 4. Funktionsplot: \\(f(x) = \\frac{x^3+x+42}{4}\\) (rot) und \\(g(x) = x^3\\) (grün).

**🤓 Genau genommen (kann man das auch berechnen)**

**1. Es gilt \\(f(3) \\le g(3)\\)**, denn:

\\(f(3)=\\frac{3^3 + 3 + 42}{4}=\\frac{27 + 3 + 42}{4}=\\frac{72}{4}=18\\)

\\(g(3)=3^3=27\\)

**2. \\(n^3\\) wächst auf die Dauer schneller als \\(f(n)\\)**

Betrachte dazu die Differenzen der Funktionswerte von \\(n+1\\) und \\(n\\):

\\(\\Delta f = f(n+1)-f(n)=\\frac{(n+1)^3+(n+1)+42}{4}-\\frac{n^3+n+42}{4}\\)

\\(=\\frac{(n+1)^3-n^3+1}{4}=\\frac{n^3+3n^2+3n+1-n^3+1}{4}\\)

\\(=\\frac{3n^2 + 3n + 2}{4}\\)

sowie:

\\(\\Delta g = g(n+1)-g(n)=(n+1)^3-n^3\\)

\\(=n^3+3n^2+3n+1-n^3\\)

\\(=3n^2+3n+1\\)

Die Differenz des Wachstums der beiden Funktionen ist also:

\\(\\Delta g-\\Delta f:(3n^2 + 3n + 1)-\\frac{3n^2 + 3n + 2}{4}=\\frac{12n^2 + 12n + 4 - 3n^2 - 3n - 2}{4}\\)

\\(=\\frac{9n^2 + 9n + 2}{4} \\gt 0\\), für alle \\(n \\gt 0\\).

##### 3.3.3. Schlussbemerkung

Die durch die *O-Notation* definierten Komplexitätsklassen sind *Mengen von Funktionen*. Zwischen zwei solchen Mengen besteht jeweils eine Teilmengenbeziehung.

**🤓 Genau genommen (Beweis)**

Stelle Dir dazu zwei solche Mengen vor: \\(O(g\_1)\\) und \\(O(g\_2)\\). Nimm an, es sei \\(g\_1 \\in O(g\_2)\\).

Gemäss Definition gibt es dann \\(c\_1\\) und \\(n\_1\\), sodass \\(g\_1(n) \\le c\_1 \\cdot g\_2(n)\\) für alle \\(n \\ge n\_1\\).

Sei nun \\(f\\) eine beliebige Funktion aus \\(O(g\_1)\\). Dann gibt es gemäss Definition \\(c\_0\\) und \\(n\_0\\), sodass \\(f(n) \\le c\_0 \\cdot g\_1(n)\\) für alle \\(n \\ge n\_0\\).

Daraus folgt, dass \\(f(n) \\le c\_0 \\cdot c\_1 \\cdot g\_2(n)\\) für alle \\(n \\ge \\max(n\_0,n\_1)\\). Somit ist \\(f \\in O(g\_2)\\). Da dies für alle Elemente von \\(O(g\_1)\\) gilt, ist \\(O(g\_1) \\subset O(g\_2)\\).

Funktionen sind also Elemente unendlich vieler Komplexitätsklassen. Für praktische Aussagen versucht man aber jeweils eine möglichst kleine solche Klasse zu einer Funktion zu finden.

### 4\. Gängige Komplexitätsklassen

Es gibt unendlich viele Komplexitätsklassen. In der folgenden Tabelle findest Du die am häufigsten anzutreffenden:

**Klasse**

**Bezeichnung**

**Beispiel**

**Zuwachs** \\(\\frac{f(2n)}{f(n)}\\)

**Wachstum**

\\(O(1)\\)

Konstant

Array Access

1

sublinear

\\(O(\\log{n})\\)

Logarithmisch

Binäre Suche

\\(1 + \\frac{\\log{2}}{\\log{n}}\\)

\\(O(n)\\)

Linear

Sequenzielle Suche

2

polynomial

\\(O(n \\log{n})\\)

Log-Linear

Mergesort

\\(2 + \\frac{2 \\times \\log{2}}{\\log{n}}\\)

\\(O(n^2)\\)

Quadratisch

Selectionsort

4

\\(O(n^3)\\)

Kubisch

naive Matrix Multiplikation

8

\\(O(2^n)\\)

Exponentiell

Brute Force Knapsack

\\(2^n\\)

exponentiell

\\(O(3^n)\\)

Exponentiell

Brute Force Coloring Problem (3 Colors)

\\(3^n\\)

\\(O(n\!)\\)

Fakultät

Naive Traveling Salesman

\\(\\prod\_{i=n+1}^{2n} i\\)

In dieser Tabelle sind die Komplexitätsklassen nach ihrer Grösse angeordnet. Die kleinste ist die Klasse der "konstanten Funktionen", die grösste die der "Fakultät-Funktionen". Es gibt noch viel mehr Komplexitätsklassen, die hier nicht aufgelistet sind. Eine (oder eigentlich sogar zwei) davon sind Dir in [Abschnitt 1.2](#prime-testing) schon begegnet.

Die in der Tabelle oben aufgelisteten Komplexitätsklassen lassen sich nochmal grob in drei Gruppen aufteilen.

1.  *Polynomiale Funktionen* sind alle diejenigen, deren Wachstum durch einen *konstanten Faktor* ausgedrückt werden kann. D.h., egal wie gross \\(n\\) ist, \\(f(n)\\) wird immer gleich schnell wachsen.

2.  *Sublineare Funktionen* sind alle diejenigen Funktionen \\(f(n)\\), deren Wachstum für grössere Werte von \\(n\\) *abnimmt*. Je grösser \\(n\\) ist, desto langsamer nehmen die Funktionswerte von \\(f(n)\\) zu.

3.  *Exponentielle Funktionen* sind alle diejenigen Funktionen \\(f(n)\\), deren Wachstum mit dem Wert von \\(n\\) *zunimmt*. Je grösster \\(n\\) bereits ist, desto mehr nimmt der Wert von \\(f(n)\\) zu.

Wenn \\(f(n)\\) die Laufzeit eines Programms der Problemgrösse \\(n\\) modelliert, wirst Du froh sein, wenn Du eine *sublineare Funktion* hast. Umgekehrt signalisieren *exponentielle Funktionen*, dass es nicht möglich sein wird, sehr grosse Probleme zu lösen.

**Aufgabe: Wachstum von Laufzeiten**

Asymptotische Komplexitätsklassen ergeben keine Laufzeitangaben in Sekunden. Dennoch lässt sich daraus grob erkennen, ob ein Verfahren für eine Aufgabe praktikabel sein kann. Mache dazu folgendes kleines Gedankenexperiment:

Nimm an, ein Computer führe \\(10^9\\) Instruktionen pro Sekunde aus, also jede Nanosekunde eine.

Berechne für eine Problemgrösse von \\(n = 1'000\\) wie viele Instruktionen (Grössenordnung) ausgeführt werden, wenn deren Anzahl in einer der unten angegebenen Komplexitätsklassen liegt, und berechne daraus die in Grössenordnung der zu erwartenden Laufzeit. Rechne der Einfachheit halber bei \\(O(\\log{n})\\) mit dem \\(\\log\_{10}\\).

|                   |                          |                               |
| ----------------- | ------------------------ | ----------------------------- |
| **Klasse**        | **Anzahl Instruktionen** | **Laufzeit bei 1 ns / Inst.** |
| \\(O(\\log{n})\\) |                          |                               |
| \\(O(n)\\)        |                          |                               |
| \\(O(n^2)\\)      |                          |                               |
| \\(O(n^3)\\)      |                          |                               |
| \\(O(2^n)\\)      |                          |                               |

**Lösung**

|                   |                          |                               |
| ----------------- | ------------------------ | ----------------------------- |
| **Klasse**        | **Anzahl Instruktionen** | **Laufzeit bei 1 ns / Inst.** |
| \\(O(\\log{n})\\) | 3                        | 3 ns                          |
| \\(O(n)\\)        | 1'000                    | 1 µs                          |
| \\(O(n^2)\\)      | 1'000'000                | 1 ms                          |
| \\(O(n^3)\\)      | 1'000'000'000            | 1 s                           |
| \\(O(2^n)\\)      | \\(10^{300}\\)           | \> Alter d. Universums        |

Zum Vergleich: Wie entwickeln sich diese Zeiten, wenn die Problemgrösse auf \\(1 Million = 10^6\\) ansteigt?

|                   |                          |                               |
| ----------------- | ------------------------ | ----------------------------- |
| **Klasse**        | **Anzahl Instruktionen** | **Laufzeit bei 1 ns / Inst.** |
| \\(O(\\log{n})\\) |                          |                               |
| \\(O(n)\\)        |                          |                               |
| \\(O(n^2)\\)      |                          |                               |
| \\(O(n^3)\\)      |                          |                               |

**Lösung**

|                   |                          |                               |
| ----------------- | ------------------------ | ----------------------------- |
| **Klasse**        | **Anzahl Instruktionen** | **Laufzeit bei 1 ns / Inst.** |
| \\(O(\\log{n})\\) | \\(6\\)                  | 6 ns                          |
| \\(O(n)\\)        | \\(10^6\\)               | 1 ms                          |
| \\(O(n^2)\\)      | \\(10^{12}\\)            | 1'000 s ≈ 17 min              |
| \\(O(n^3)\\)      | \\(10^{18}\\)            | 1'000'000'000 s ≈ 32 Jahre    |

**Zusammengefasst:**

1.  Laufzeit, Speicherbedarf und andere Aspekte von Programmen können *mit Funktionen modelliert* werden, mit der Grösse der zu lösenden Aufgabe (*Problemgrösse*) als Parameter.

2.  Diese Funktionen lassen sich *in asymptotische Komplexitätsklassen einteilen*.

3.  Die asymptotische Komplexitätsklasse sagt etwas über das *Wachstum der Funktion* und damit über das *Wachstum des modellierten Programmaspekts* aus.

4.  Daraus lassen sich Rückschlüsse ziehen, für wie grosse Probleme ein Program noch *praktikabel* ist, d. h. wie grosse Probleme, das Programm mit angemessenem Aufwand noch lösen kann.

### 5\. Rechenregeln mit der O-Notation

Um nicht immer direkt mit der Definition der O-Notation argumentieren zu müssen, solltest Du ein paar einfache Rechenregeln kennen. Damit kannst Du eine Funktion, die Programmverhalten beschreibt, rasch vereinfachen, und so ihre Komplexitätsklasse ermitteln.

**1. Konstante Faktoren darf man streichen.**

Es gilt \\(k \\cdot f ∈ O(f)\\).

Der konstante Faktor ändert nichts an der Komplexitätsklasse. Beispielsweise gilt sowohl \\(\\frac{n^3}{100} \\in O(n^3)\\) als auch \\(12 \\cdot n^3 \\in O(n^3)\\).  

**🤓 Genau genommen (Beweis)**

Wähle für das \\(c\\) der Definition der O-Notation den Wert \\(k\\). Es gilt dann für alle Werte von \\(n \\gt 0\\), \\(k \\cdot f(n) \\le c \\cdot f(n)\\).

**2. Bei Summen kommt es nur auf den am schnellsten wachsenden Term an.**

Falls \\(f \\in O(g)\\) folgt, dass auch \\(f+g \\in O(g)\\).

Beispielsweise \\(n^2+100n+10'000 \\in O(n^2)\\) und \\(n + \\log{n} \\in O(n)\\).

**🤓 Genau genommen (Beweis)**

Wenn \\(f \\in O(g)\\), dann gibt es Werte \\(c\\) und \\(n\_0\\), sodass für alle \\(n \\ge n\_0\\) gilt \\(f(n) \\le c \\cdot g(n)\\).

Addition von \\(g(n)\\) auf beiden Seiten der Ungleichung ergibt

\\(f(n) + g(n) \\le c \\cdot g(n) + g(n) = (c+1) \\cdot g(n)\\).

Mit der Multiplikationskonstanten \\(c+1\\) ist die Definition für \\(f+g \\in O(g)\\) erfüllt.

**3. Von Polynomen ist nur der Grad ausschlaggebend.**

Beispiel: \\(10n^5+20n^4+30n^3+40n^2+50n+60 \\in O(n^5)\\).

Diese oft nutzbare Regel ergibt sich direkt aus der Kombination der beiden vorangegangenen Regeln.

**4. Die Basis von Logarithmen ist bei der O-Notation egal und wird weggelassen.**

Beispiele: \\(\\log\_{2}{n}\\), \\(\\log\_{10}{n}\\) und \\(\\log\_{42}{n}\\) sind alle in der Klasse \\(O(\\log{n})\\).

**🤓 Genau genommen (Beweis)**

Für Logarithmusfunktionen gilt der *Basisaustauschsatz*:

\\(\\log\_{a}{n}=\\frac{\\log\_{b}{n}}{\\log\_{b}{a}}=\\frac{1}{\\log\_{b}{a}} \\cdot \\log\_{b}{n}\\).

\\(\\frac{1}{\\log\_{b}{a}}\\) ist für gegebene Basen \\(a\\) und \\(b\\) jeweils konstant. Das heisst, die Logarithmen mit zwei verschiedenen Basen unterscheiden sich nur durch eine Konstante, die gemäss der ["Konstanten-Regel"](#konst-regel) entfallen kann.

**5. Exponentialfunktionen mit grösserer Basis wachsen schneller.**

Das bedeutet beispielsweise \\(3^n\\) ∉ \\(O(2^n)\\), aber \\(2^n\\) ∈ \\(O(3^n)\\).

Exponentialfunktionen sind die Umkehrfunktionen von Logarithmen. Im Gegensatz zu diesen sind bei Exponentialfunktionen die Basen für die asymptotische Komplexitätsklasse relevant\!

**🤓 Genau genommen (Beweis)**

Betrachte zwei Exponentialfunktionen \\(f(n)=a^n\\) mit Basis \\(a\\) und \\(g(n)=b^n\\) mit Basis \\(b\\).

Nimm an, \\(a \\lt b\\).

Für \\(n \\gt 0\\) gilt dann

\\(g(n)=b^n=\\frac{a^n}{a^n} \\cdot b^n=a^n \\cdot \\frac{b^n}{a^n}=f(n) \\cdot (\\frac{b}{a})^n\\).

Aus \\(a \\lt b\\) folgt \\(1 \\lt \\frac{b}{a}\\) und daraus wiederum, dass für wachsende \\(n\\) der Wert von \\((\\frac{b}{a})^n\\) immer weiter gegen unendlich wächst. Somit gibt es *für jeden* festgelegten Wert von \\(c\\) ein \\(n\_0\\), sodass für alle \\(n \\ge n\_0\\) gilt \\((\\frac{b}{a})^n \\gt c\\).

Gesamthaft folgt dann für alle \\(n \\gt n\_0\\):

\\(f(n) \\cdot (\\frac{b}{a})^n \\gt c \\cdot f(n)\\)

was identisch ist zu

\\(g(n) \\gt c \\cdot f(n)\\).

Das widerspricht der Definition für \\(f \\in O(g)\\). Es gilt also das Gegenteil: \\(f \\notin O(g)\\).

**6. Exponentialfunktionen wachsen schneller als jedes Polynom.**

\\(b^n \\notin O(n^k)\\) für *beliebige* Werte von \\(b \\gt 0\\) und \\(k \\gt 0\\).

Merke: wenn die Problemgrösse \\(n\\) in einem Exponenten sitzt, dann handelt es sich um eine Exponentialfunktion 🧐.

**7. Produkte von Funktionen bilden jeweils eigene Klassen.**

\\(n \\cdot log(n) \\in O(n \\cdot log(n))\\)

\\(2^n \\cdot n^2 \\in O(2^n \\cdot n^2)\\)

Produkte von Funktionen sind in der Komplexitätsklasse des Produkts. Das heisst, Du kannst daran nichts vereinfachen, es wird aber auch nicht komplexer: \\(f \\cdot g \\in O(f \\cdot g)\\).

### 6\. Programmlaufzeitanalyse

#### 6.1. Rekapitulation: Wie gehst Du vor?

Aus den vorangegangenen Kapiteln solltest Du folgende Dinge gelernt haben:

  - Um eine Vorstellung davon zu bekommen, wie sich die Laufzeit eines Programms bei wachsender Problemgrösse entwickelt, *modellierst* Du die Anzahl auszuführender Schritte mit einer mathematischen *Funktion*.

  - Diese Funktion kannst Du mit den [Rechenregeln der O-Notation](#o-rechenregeln) vereinfachen, und so eine asymptotische Komplexitätsklasse ermitteln.

  - Ordne die Komplexitätsklasse in der [Tabelle gängiger Komplexitätsklassen](#complexity-classes) ein. Dann weisst schon einiges darüber, wie sich die Programmlaufzeit im allgemeinen Vergleich entwickeln wird, wenn Du grössere Aufgaben mit Deinem Programm lösen willst.

In [Abschnitt 2](#count-instructions) hast Du recht aufwändig alle ausgeführten Instruktionen während eines Programmlaufs gezählt und diese Anzahl in Abhängigkeit von der Problemgrösse als Funktion beschrieben.

Jetzt weisst Du, warum das tatsächlich ausreicht: Der genaue Zeitaufwand für die einzelnen Instruktionen ist letztlich eine *Konstante* und beeinflusst die Komplexitätsklasse nicht. Das Gleiche gilt für die Frage, ob man einzelne Schritte als eine oder mehrere Instruktionen zählen soll. Da zeigt die [Summen-Regel](#sum-regel), dass es letztlich nicht darauf ankommt.

Mit dem Ziel der asymptotischen Komplexitätsklasse vor Augen, kannst Du sogar noch einfacher vorgehen: Es ist gar nicht nötig, *alle* Instruktionen zu zählen. Es genügt *die eine* am häufigsten ausgeführte Instruktion zu finden und herauszufinden, wie oft die ausgeführt wird.

Schaue Dir mit diesem Wissen nun noch einmal die Resultate aus [Abschnitt 2](#count-instructions) an.

Welches sind die jeweils am häufigsten ausgeführten Instruktionen? (Schau die Tabellen nochmal an\!) Zu welcher Komplexitätsklasse gehören die jeweiligen Programme?

**Lösungen**

``` rouge highlight nowrap
int i = 0;
while(i < 3) {
    IO.println(i);
    i++;
}
```

Am häufigsten wird ausgeführt: `i < 3`.

Laufzeit: \\(O(1)\\)

-----

``` rouge highlight nowrap
int i = 0;
while(i < n) {
    IO.println(i);
    i++;
}
```

Am häufigsten wird ausgeführt: `i < n`.

Laufzeit: \\(O(n)\\)

-----

``` rouge highlight nowrap
int sum = 0;
for (int i = 0; i < n; i++) {
    for (int j = 0; j < 500; j++) {
        sum = sum + i * j;
    }
}
```

Am häufigsten wird ausgeführt: `j < 500`.

Laufzeit: \\(O(n)\\)

-----

``` rouge highlight nowrap
int sum = 0;
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        sum = sum + i * j;
    }
}
```

Am häufigsten wird ausgeführt: `j < n`.

Laufzeit: \\(O(n^2)\\)

#### 6.2. Geschachtelte Schleifen mit Abhängigkeiten modellieren

Bei den bisherigen Beispielen mit geschachtelten Schleifen war die Anzahl Läufe der inneren Schleifen unabhängig von Variablen der äusseren Schleifen. So konntest Du die Anzahl Läufe der inneren Schleife und die der äusseren Schleife unabhängig überlegen und die Resultate einfach multiplizieren. Das ist nicht immer so.

Hier ist ein Beispiel, bei dem die äussere Schleife die Anzahl Läufe der inneren Schleife über eine Variable beeinflusst, deren Wert schrittweise erhöht wird:

``` rouge highlight nowrap
for (int i = 0; i < n; i++) {
    for(int j = 0; j < i; j++) {
        // Some Code
    }
}
```

Die in diesem Beispiel am häufigsten ausgeführte Instruktion ist das Schleifenkriterium der inneren Schleife: `j < i`. Dieser Test wird einmal mehr ausgeführt, als die ganze Schleife selbst, weil ja erkannt werden muss, dass das Ziel erreicht ist. Du hast aber auch im [Abschnitt 5](#o-rechenregeln) gesehen, dass dieser Unterschied von 1 auf die asymptotische Komplexitätsklasse keinen Einfluss hat.

Die Anzahl Schleifenausführungen der inneren Schleife ist vom jeweiligen Wert der Variablen `i` abhängig, der von der äusseren Schleife jedes Mal geändert wird.

In der folgenden Tabelle ist der Ablauf des Programms für `n` = 5 protokolliert. Die Tabelle zeigt für jeden Wert von `i` die jeweiligen Start- und End-Werte für `j`. Daraus ergibt sich die Folge aller Werte für `j`, mit denen die Anweisungen in der inneren Schleife ausgeführt werden. Für die asymptotische Komplexitätsklasse ist die Länge dieser Folge ausschlaggebend, also *die Anzahl* der Werte, die `j` zugewiesen werden.

|         |             |                 |                   |            |
| ------- | ----------- | --------------- | ----------------- | ---------- |
| **`i`** | **`j` von** | **`j` bis vor** | **Werte von `j`** | **Anzahl** |
| 0       | 0           | 0               | \-                | 0          |
| 1       | 0           | 1               | 0                 | 1          |
| 2       | 0           | 2               | 0, 1              | 2          |
| 3       | 0           | 3               | 0, 1, 2           | 3          |
| 4       | 0           | 4               | 0, 1, 2, 3        | 4          |

Um die Laufzeit des gesamten Programms abzuschätzen, musst Du wissen, wie oft *insgesamt* der Programmblock in der innersten Schleife ausgeführt wird. Das entspricht *der Summe* der Zahlen in der hintersten Spalte: \\(0 + 1 + 2 + 3 + 4 = 10\\).

Die Programmanalyse mit so einer Tabelle funktioniert für kleine Probleme, wie hier mit `n` = 5, aber nicht mehr für grosse Werte.

Die Tabelle zeigt aber eine Systematik, aus der sich eine allgemeinere Analyse-Methode ableiten lässt.

Starte damit zu überlegen, wie oft *die innerste Schleife* ausgeführt wird. Wenn diese Anzahl von veränderlichen Werten abhängt, dann schreibe das genau so auf. Du kannst den Zusammenhang ganz explizit als Funktion für die Laufzeit (time \\(T\\)) der inneren Schleife (\\(T\_{inner}\\)) in Abhängigkeit der Variablen \\(i\\) formulieren: \\(T\_{inner}(i)\\).

Im [obigen Programmbeispiel](#code-example-2) entspricht die Anzahl Läufe der inneren Schleife ganz einfach dem jeweils gerade aktuellen Wert der Variablen `i`: \\(T\_{inner}(i) = i\\).

Im folgenden Beispiel ist das anders:

``` rouge highlight nowrap
for (int i = n; i >= 0; i--) {
    for(int j = 0; j < i * i; j++) {
        // Some Code
    }
}
```

Die Anzahl der Läufe der inneren Schleife ist in diesem Fall \\(i^2\\). Du erhältst also \\(T\_{inner}(i)=i^2\\).

Dieser innere Programmblock wird durch die äussere Schleife *mehrfach nacheinander* ausgeführt, allerdings mit verschiedenen Werten für die Variable `i`. Um eine Funktion \\(T(n)\\) für die Gesamtlaufzeit zu erhalten, musst Du diese einzelnen Laufzeiten *aufsummieren*:

\\\[T(n) = T\_{inner}(0) + T\_{inner}(1) + T\_{inner}(2) + ... + T\_{inner}(n-1).\\\]

Die Schreibweise mit den Auslassungspunkten (…​) ist etwas unhandlich und man kann damit schlecht rechnen. Deswegen verwendet man dafür meist die Notation mit *Gross-Sigma*:

\\\[\\sum\_{i=0}^{n-1} T\_{inner}(i) = T\_{inner}(0) + T\_{inner}(1) + ... + T\_{inner}(n-1).\\\]

Für das [mit der Tabelle oben untersuchte Programmbeispiel](#code-example-2) kannst Du für \\(T\_{inner}(i)\\) gerade \\(i\\) einsetzen:

\\\[T(n) = \\sum\_{i=0}^{n-1} i\\\]

Für das [andere Programmbeispiel](#code-example-3) setzt Du stattdessen \\(i^2\\) ein.

Du musst aber auch berücksichtigen, für *welche Werte von* `i` die innere Schleife "angestossen" wird. Bei diesem zweiten Beispiel sind das alle Werte ab `n` abwärts zählend bis einschliesslich 0. Für das Resultat der Summe ist die Reihenfolge allerdings egal und es gilt die Konvention bei *Gross-Sigma* immer den kleineren Wert unten zu schreiben und den grösseren oben. So erhältst Du:

\\\[T(n) = \\sum\_{i=0}^{n} i^2\\\]

Der Vorteil der *Gross-Sigma*-Schreibweise ist, dass es für solche Summen Formeln gibt. Eine davon, die sich lohnt auswendig zu kennen, ist bekannt als *Summenformel von Gauss*:

\\\[\\sum\_{i=1}^{n} i = \\frac{n \\cdot (n+1)}{2}\\\]

|    |                                                                                                                                                                                                                                                                                                                |
| -- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| ** | Wenn Du mit der Schreibweise und dem Rechnen mit der *Gross-Sigma*-Notation noch nicht geübt bist, hilft Dir vielleicht das Blatt [Keine Angst vor Gross-Sigma](resources/Keine%20Angst%20vor%20Gross-Sigma.pdf) weiter, auf dem wir Rechenregeln und auch ein paar nützliche Summenformeln aufgelistet haben. |

Setzt Du diese Schritte für das erste unserer beiden Programme zusammen, erhältst Du:

\\\[T(n) = \\sum\_{i=0}^{n-1} i = \\frac{(n-1) \\cdot n}{2} = \\frac{n^2}{2} - \\frac{n}{2}\\\]

Zusammen mit der [Regel für die asymptotische Komplexität von Polynomen](#polynom-regel) führt das dann schliesslich zu:

\\\[T(n) = \\frac{n^2}{2} - \\frac{n}{2} \\in O(n^2)\\\]

Etwas anders sieht der Fall aus für das zweite Beispielprogramm:

\\\[T(n) = \\sum\_{i=0}^{n} i^2 = \\frac{n^3}{3} + \\frac{n^2}{2} + \\frac{n}{6} \\in O(n^3)\\\]

Die beiden Beispiele zeigen, dass eine beliebte Faustregel zur Bestimmung von Komplexitätsklassen mit Vorsicht zu geniessen ist. Manchmal — aber eben nicht in unserem zweiten Beispiel — kannst Du die Komplexitätsklasse einfach dadurch ablesen, dass Du zählst, wie viele Schleifen ineinander geschachtelt sind.

Für Programme wie eine Matrix-Multiplikation funktioniert das gut. Nimm zur Vereinfachung an, die Matrizen `m1` und `m2` seien quadratisch mit Dimension `n`:

``` rouge highlight nowrap
for (int i = 0; i < n; i++) {
    for (j = 0; j < n; j++) {
        for (k = 0; k < n; k++) {
            m3[i][j] += m1[i][k] * m2[k][j];
        }
    }
}
```

Hier sind drei Schleifen ineinander geschachtelt und aus der Multiplikation der Laufzeiten (jeweils `n`) ergibt sich ein Polynom dritten Grades:

\\\[T(n) \\in O(n^3)\\\]

Betrachte zum Schluss dieses Abschnitts noch dieses Programm. In welche Komplexitätsklasse fällt es?

``` rouge highlight nowrap
for (int i = 1; i <= n; i++) {
    int j = 1;
    while (j * j <= i) {
        // do something here
        j++;
    }
}
```

Notiere zunächst die Funktion \\(T(n)\\) als Summe. (Denke daran, mit \\(T\_{inner}(i)\\) zu beginnen.) Vermutlich brauchst Du danach etwas Hilfe mit der Summenformel. Die findest Du in der *Lösung*.

**Lösung**

\\\[T\_{inner}(i) = \\sqrt(i)\\\]

\\\[T(n) = \\sum\_{i=1}^{n} \\sqrt{i}\\\]

Mithilfe der Summenformel

\\\[\\sum\_{i=1}^{n} \\sqrt{i} ≈ \\frac{2}{3} n^\\frac{3}{2}\\\]

erhältst Du:

\\\[T(n) \\in O(n^\\frac{3}{2}) = O(n \\sqrt{n})\\\]

Wo würdest Du diese Klasse in der [Tabelle gängiger Komplexitätsklassen](#_gängige_komplexitätsklassen_und_deren_anwendungen) einordnen?

**Programme mit geschachtelten Schleifen analysieren - so gehst Du vor**

1.  Analysiere zunächst nur die *innerste* Schleife. *Ignoriere* dabei zunächst das Programm darum herum.
    
    Modelliere das Verhalten mit einer *mathematischen Funktion* \\(T\_{inner}(...)\\). Modelliere *alle* Variablen, die das Verhalten dieses Programmstücks beeinflussen, als *Parameter dieser Funktion*.

2.  Modelliere *die jeweils nächste, weiter aussen liegende Schleife* als *Summe von Funktionswerten \\(T\_{inner}\\)*. Setze für Parameter von \\(T\_{inner}(...)\\), denen in der gerade betrachteten Schleife pro Aufruf Werte zugewiesen sind, diese Werte ein.
    
    So erhältst Du eine neue Funktion \\(T(...)\\) evtl. mit weniger Parametern.
    
    Oft eignet sich für diesen Schritt die Schreibweise mit dem Summenzeichen \\(\\sum\\).

3.  *Wiederhole Punkt 2*, bis Du das *gesamte Programm modelliert* hast. Leite die dann immer noch verbliebenen Parameter aus der Problemgrösse ab.

4.  Vereinfache die schliesslich so erhaltene Funktion \\(T(...)\\) z. B. mit Formeln und Rechenregeln von [Keine Angst vor Gross-Sigma](resources/Keine%20Angst%20vor%20Gross-Sigma.pdf) und ermittle z. B. mit den [Rechenregeln der O-Notation](#o-rechenregeln) die \_asymptotische Komplexitätsklasse.

5.  Ziehe aus dieser Komplexitätsklasse *Schlüsse über das Wachstumsverhalten* Deines Programms bei zunehmender Problemgrösse.

### 7\. Worst, Best und Average Case

Betrachte als Beispiel folgende Aufgabe: Suche in einem Array `a` den kleinsten Index `i` für den gilt: `a[i]` = 42.

Das lässt sich leicht mit dem Muster der sequenziellen Suche erledigen:

``` rouge highlight nowrap
int i = 0;
while (i < a.length && a[i] != 42) {
    i++;
}
```

Im Vergleich zu den bisher in diesem Kapitel untersuchten Programmen gibt es aber einen wichtigen Unterschied: Wie oft wird die `while`-Schleife ausgeführt? Wie würdest Du den Laufzeitaufwand des Programms mit der O-Notation beschreiben?

**Lösung**

Das lässt sich nicht genau beantworten, denn je nachdem, ob im Array der Wert 42 überhaupt, eher am Ende oder eher am Anfang enthalten ist, wird die Schleife öfter oder weniger oft ausgeführt.

Betrachte dazu folgende Situationen:



Abbildung 5. Die gesuchte Zahl ist im Array nicht enthalten.



Abbildung 6. Die gesuchte Zahl findet sich an der ersten Position im Array.



Abbildung 7. Es werden mehrmals hintereinander verschiedene Elemente gesucht, deren Position nicht vorhersagbar ist.

In den bisher betrachteten Programmbeispielen, war die Laufzeit immer *nur* von der Problemgrösse abhängig, aber nie von den Daten selbst. Das ist hier anders. Die Laufzeit hängt davon ab, ob und wenn wo in der abzusuchenden Sequenz sich ein "Treffer" ergibt.

Um die Frage nach der asymptotischen Laufzeitkomplexität zu beantworten, musst Du also zunächst klären, für welche Situation die Antwort gesucht ist. Zu unterscheiden sind:

  - *Worst Case*: Der ungünstigste Fall bzw. der maximal zu erwartende Aufwand.  
    Eine solche Situation ist dann ausschlaggebend, wenn die Analyse zeigen muss, mit welchem Aufwand in jedem Fall eine Lösung der Aufgabe möglich ist.  
    Die *Worst Case Analyse* untersucht die Situationen, in denen das Programm die maximale Anzahl Schritte macht.  
    Bei der sequenziellen Suche beispielsweise tritt dieser Fall ein, wenn die `while`-Schleife erst beendet wird, wenn `i < a.length` nicht mehr gilt. Das passiert, wenn das gesuchte Element gar nicht in der Sequenz zu finden ist. Die Laufzeit fällt dann in \\(O(n)\\).

  - *Best Case*: Der günstigste Fall bzw. der minimal zu erwartende Aufwand.  
    Eine solche Situation ist dann ausschlaggebend, wenn zu erwarten ist, dass die zu bearbeitenden Daten so strukturiert sind, dass sich die Aufgabe auf spezielle Art schnell erledigen lässt. Algorithmen, die von dieser Situation Gebrauch machen können, haben dann einen Vorteil gegenüber Verfahren, bei denen das nicht der Fall ist. Die *Best-Case-Analyse* untersucht die Situationen, in denen das Programm die minimale Anzahl Schritte macht.  
    Bei der sequenziellen Suche beispielsweise tritt dieser Fall ein, wenn die `while`-Schleife bei der ersten möglichen Gelegenheit beendet wird, weil `a[i] != 42` nicht gilt. Das passiert, wenn das gesuchte Element gerade am Anfang der Sequenz zu finden ist. Die Laufzeit fällt dann in \\(O(1)\\).

  - *Average Case*: Der durchschnittlich zu erwartende Fall.  
    Wird das Programm sehr oft und in unterschiedlichen Situationen ausgeführt, stellt sich die Frage, was der zu erwartende durchschnittliche Aufwand ist. Das beantwortet die *Average-Case-Analyse*, die jedoch meist weniger leicht fällt als die von Worst oder Best Case. Sie benötigt die Mittel der Wahrscheinlichkeitsrechnung und als Ausgangslage eine *Wahrscheinlichkeitsverteilung* der verschiedenen möglichen Fälle.  
      
    Im Fall der sequenziellen Suche stellt sich dazu einerseits die Frage, wie oft nach Elementen gesucht wird, die gar nicht in der Sequenz vorhanden sind, oder andersherum formuliert, mit welcher Wahrscheinlichkeit das gesuchte Element überhaupt gefunden wird. Die zweite Frage ist, wie verschiedene Elemente auf die Plätze verteilt sind. Hier kann man oft annehmen, dass alle `n` Plätze gleich wahrscheinlich sind, oder andersherum, dass für jeden Platz \\(i\\) die Wahrscheinlichkeit das Element dort das erste Mal anzutreffen gerade \\(\\frac{1}{n}\\) ist.  
      
    Die im Mittel zu erwartende Anzahl Schleifendurchläufe berechnest Du dann als Summe der mit der jeweiligen Wahrscheinlichkeit gewichteten Anzahl Schleifenläufe für jeden Platz:

\\\[\\sum\_{i=0}^{n-1} (\\frac{1}{n} \\cdot (i+1)) = \\frac{1}{n} \\cdot \\sum\_{i=1}^{n} i = \\frac{n \\cdot (n+1)}{2n} = \\frac{n+1}{2} \\in O(n)\\\]

*Average Case Analyse* werden wir im Modul *Programmieren 1* nicht weiter vertiefen.

### 8\. Komplexitätsklassen und kleine Problemgrössen

Das Mass der Asymptotischen Komplexität mit seiner O-Notation wurde bewusst so definiert, dass es für Problemgrössen etwas aussagt, die gegen unendlich wachsen. Das passt insofern zur Praxis, als Algorithmen auf immer grössere Probleme angewendet werden und ein Mass für den Zuwachs der Rechenzeit (oder des Bedarfs an anderen Ressourcen wie Speicher) dann wichtig ist. Ausserdem ist oft der Grenzwert \\(n\_0\\) aus der Definition der O-Notation genügend klein, um von realen Problemgrössen bereits überschritten zu werden.

Andererseits erklärt diese Grenze bei \\(n\_0\\), warum für kleine Probleme ein asymptotisch effizienter Algorithmus langsamer sein kann, als ein asymptotisch ineffizienter.

Achte auf diese Möglichkeit\!



Abbildung 8. Laufzeit-Modelle von zwei Algorithmen: \\(f(n \\cdot log\_2{n}+40)\\) (rot) und \\(g(n^2 + 2)\\) (grün).

Obwohl der Algorithmus mit der Komplexität \\(n \\cdot log\_2{n}+40\\) in die effizientere Komplexitätsklasse \\(O(n \\cdot log(n))\\) fällt, wird er bei einer kleinen Problemgrösse, vom Algorithmus mit der Komplexität \\(n^2 + 2\\), welcher in die schneller wachsende Komplexitätsklasse \\(O(n^2)\\) fällt, überholt.

Falls Schnittpunkt der Funktionen bekannt ist oder sich einigermassen genau abschätzen lässt, kann man sich dies zunutze machen und einen Cutoff im Code einführen:

``` rouge highlight nowrap
if(n < CUTOFF){
    algoN2(...); // faster until CUTOFF
}
else {
    algoNLogN(...); // faster after CUTOFF
}
```

### 9\. Zum Abschluss: Analyse des Motivations-Beispiels

Nun kannst Du den Kreis schliessen und die Programme [vom Anfang](#prime-testing) nochmals anschauen.

Die Methode `isPrime` ist jeweils eine sequenzielle Suche nach dem kleinsten Teiler. Ein genaues Modell, wann diese Suche genau abbricht, ist zu schwierig zu finden, da Primzahlen sehr unregelmässig verteilt sind. Beschränke Dich daher auf eine Worst Case Analyse.

Die Worst Case Laufzeit der fünf Versionen von `isPrime` zur Suche eines Teilers von `x` lassen sich durch die folgenden Funktionen beschreiben: \\(f\_1(x)=x\\), \\(f\_2(x) = \\frac{x}{2}\\), \\(f\_3(x) = \\frac{x}{4}\\), \\(f\_(x)=\\frac{x}{6}\\), \\(f\_5(x)=\\sqrt{x}\\).

Da konstante Faktoren auf die asymptotische Komplexitätsklasse keinen Einfluss haben, gehören die Funktionen \\(f\_1(n)\\) bis \\(f\_4(n)\\) allesamt zu \\(O(n)\\). Für alle vier Programme gilt deswegen gleichermassen, dass sie auf eine Verdoppelung der Problemgrösse mit einer Verdoppelung der Laufzeit reagieren.

Anders sieht es bei dem fünften Programm aus. Es gilt \\(f\_5(n) \\in O(\\sqrt{n})\\).

Es gilt: \\(\\frac{\\sqrt{2n}}{\\sqrt{n}} = \\sqrt{\\frac{2n}{n}}=\\sqrt{2}=1.41421...\\). Diese Rechnung zeigt, dass bei einer Verdoppelung der Problemgrösse die Zeit nur um den Faktor 1.41421 …​ anwächst. [Abbildung 9](#plot_isprime_o) zeigt diese Verhältnisse. Auch für anwachsende Werte bleibt \\(f\_5\\) vergleichsweise nahe bei der x-Achse, während sich die Geraden von \\(f\_1\\) bis \\(f\_4\\) klar davon entfernen.



Abbildung 9. **Funktionen \\(f\_1\\) bis \\(f\_5\\)**

Noch deutlicher wird dieser Unterschied, wenn Du in [Abbildung 10](#plot-million-primes-o) die Summen der Funktionen betrachtest, entsprechend der Berechnung aller Primzahlen bis zur Grenze `n`. Hier kannst Du gut den Unterschied zwischen dem Wachstum *irgendeiner* quadratisch anwachsenden Funktion zu einer Funktion aus \\(O(n\\sqrt{n})\\) erkennen.



Abbildung 10. **Summen der Funktionswerte von \\(f\_1\\) bis \\(f\_5\\)**

---

# W05-O-Notation – Basisaufgaben

## [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w05-o-notation/basisaufgaben.html)

[**](basisaufgaben.pdf)

### 1\. Laufzeit-Analyse

Gegeben sind mehrere Codesnippets. Es gilt nun für jedes Snipped folgende Fragen, ohne den Computer, zu beantworten:

1.  Findet das für die Laufzeitkomplexität relevante Codestück / Das Codestück welches am meisten ausgeführt wird.

2.  Wie oft wird dieser Teil ausgeführt?

3.  Gib die asymptotische Komplexität des Codestücks mit der O-Notation an.

a)

``` rouge highlight nowrap
int t = 0, i = 0;
while (i < 20 * n) {
    t += i;
    i++;
}
```

**Lösung**

1.  Die Schleifenbedingung `i < 20 * n`

2.  \\(T(n) = 20 \* n +1\\)

3.  \\(T(n) ∈ O(n)\\)

b)

``` rouge highlight nowrap
int t = 0;
for (int i = n; i >= 0; i--) {
    for (int j = 0; j < n; j++) {
        t += i * j;
    }
}
```

**Lösung**

1.  Die innere Schleifenbedingung `j < n`

2.  \\(T(n) = (n+1)^2\\)

3.  \\(T(n) ∈ O(n^2)\\)

c)

``` rouge highlight nowrap
int t = 0;
for (int i = 1; i <= n; i++) {
    for (int j = 0; j < n / 2; j++) {
        t += i * j;
    }
    for (int j = 0; j < n; j++){
        t += i * j;
    }
    for (int j = 0; j * j < n; j++) {
        t += i * j;
    }
}
```

**Lösung**

Die drei innere Schleifenbedingungen `j < n / 2`, `j < n` und `j * j < n`

Wir finden zuerst die Laufzeit der inneren Loops:

\\(T\_1(n) = \\frac{n}{2}+1\\)

\\(T\_2(n) = n+1\\)

\\(T\_3(n) = \\sqrt{n}+1\\)

Somit ergibt sich eine Gesamtkomplexität:

\\\[T(n) = n × (T\_1(n) + T\_2(n) + T\_3(n)) = n × (\\frac{n}{2}+1 + n+1 + \\sqrt{n}+1)\\\]

Dies vereinfachen wir:

\\\[T(n) = \\frac{n^2}{2}+n + n^2+n + n^{\\frac{3}{2}}+n = \\frac{3}{2}n^2 + n^{\\frac{3}{2}} + 3n\\\]

Und kommen zum Fazit:

\\(T(n) ∈ O(n^2)\\)

d)

``` rouge highlight nowrap
int i = 0;
while (i < n) {
    if (i * 2 == 4) {
        break;
    } else {
        i++;
    }
}
```

**Lösung**

Zuerst sollte man das Program umschreiben:

``` rouge highlight nowrap
int i = 0;
while (i < n && i * 2 != 4) {
    i++;
}
```

Der meist ausgeführte / relevante Codeteil ist auch hier die Schleifenbedingung. Sobald das `i` den Wert 2 erreicht, brechen wir ab. Somit lässt sich sagen:

\\(T(n) = 3\\) | \\(n\>2\\)

\\(T(n) ∈ O(1)\\)

### 2\. Programm Vergleich

Für zwei Programme A und B wurden folgende Laufzeiten ermittelt:

\\(f\_A(n)=150n \\times log\_2 n\\)

\\(f\_B(n)=n^2\\)

Beantworte dazu folgende Fragen:

1.  Welches Programm läuft schneller für Problemgrössen von n \> 10‘000?

2.  Welches Programm läuft schneller für Problemgrössen von n \< 100?

3.  Welches Programm läuft schneller für eine Problemgrösse von n = 1000?

4.  Welcher Cutoff Punkt sollte man wählen um die Geschwindigkeit zu maximieren? Löse dies grafisch mit [Geogebra](https://www.geogebra.org/calculator).

**Lösung**

|    |        |               |    |               |
| -- | ------ | ------------- | -- | ------------- |
|    | n      | \\(f\_A(n)\\) |    | \\(f\_B(n)\\) |
| a. | 10'001 | 19'933'778.14 | \< | 100'020'001   |
| b. | 99     | 98'445.95     | \> | 9'801         |
| c. | 1'000  | 1'494'867.64  | \> | 1'000'000     |

Lösung zu d.



Figure 1. Man erkennt die beiden Funktionen für \\(f\_A\\) und \\(f\_B\\). Folgt man der im Schnittpunkt A gelegten Senkrechten sieht man den Punkt B auf der x-Achse. Der Cutoff Punkt liegt somit bei \~ 1600.

### 3\. Komplexität von Funktionen

Du hast die O-Notation als Werkzeug kennengelernt, mit dem Funktionen nach ihrem Wachstumsverhalten für annähernd ins Unendliche wachsende Parameter klassifiziert werden können.

a) Gebe zu den folgenden Funktionen die Komplexitätsklasse mit der O-Notation an:

\\(f\_1(n) = 24 + 2^n + 4^n + n \\times log\_4(n)\\)

\\(f\_2(n) = 5n^3 + 25n + 125\\)

\\(f\_3(n) = 2n + 4 \\times log\_{10}(n) + 8n\\)

\\(f\_4(n) = 7n \\times (log\_2(n) + 15)\\)

b) Ordne die Funktionen \\(f\_1\\) bis \\(f\_4\\) aus a) aufsteigend nach ihrem asymptotischen Wachstum. Gruppiere gleich schnell wachsende Funktionen dabei klar erkennbar.

**Lösung**

a)

\\(f\_1(n) ∈ O(4^n)\\)  
\\(f\_2(n) ∈ O(n^3)\\)  
\\(f\_3(n) ∈ O(n)\\)  
\\(f\_4(n) ∈ O(n \\times log(n))\\)

b)

\\(f\_3\\), \\(f\_4\\), \\(f\_2\\), \\(f\_1\\)

---

# W05-O-Notation – Vertiefungsaufgaben

## [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w05-o-notation/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

### 1\. Laufzeitanalyse der binären Suche

In Woche 2 haben wir die sequenzielle und binäre Suche angeschaut. Erstere haben wir bereits im Lernprogramm analysiert und sind zum Schluss gekommen, dass diese im Worst- und Average-Case in der Komplexitätsklasse \\(O(n)\\) zu Hause ist.

Nun geht es darum, die binäre Suche zu untersuchen. Gegeben sind diese beiden Implementationen:

Binäre Suche Implementationsbeispiel 1

``` rouge highlight nowrap
int binSearch(int[] a, int val) {
    int l = -1, h = a.length;
    while (l + 1 != h) {
        int m = (l + h) / 2;
        if (a[m] < val)
            l = m;
        else
            h = m;
    }
    return h;
}
```

Binäre Suche Implementationsbeispiel 2

``` rouge highlight nowrap
int binSearch(int[] a, int val) {
    int l = -1, h = a.length;
    while (l + 1 != h) {
        int m = (l + h) / 2;
        if (a[m] < val)
            l = m;
        else if(a[m] > val)
            h = m;
        else
            return m;
    }
    return -1;
}
```

1.  Studiere die beiden Implementationen und finde zwei konkrete Arrays mit fünf Elementen. Für das erste sollen sich die beiden Implementation möglichst gleich verhalten und für das zweite möglichst unterschiedlich. Welche Werte von `val` setzt Du dabei jeweils voraus?

2.  Betrachte als Nächstes nur die erste Implementation. Wie könntest Du die Komplexitätsklasse dieses Algorithmus bestimmen? Im Gegensatz zu den Beispielen im Lernprogramm lässt sich die Anzahl Wiederholungen der `while`-Schleife nicht so leicht anhand einer Summenformel bestimmen. Versuche stattdessen, die Frage grafisch zu beantworten, indem Du den Algorithmus je einmal für ein Array mit Länge 5, 9 und 17 durchführst und am Anfang und nach jedem Schleifendurchlauf eine kleine Zeichnung mit dem Array und dem aktuellen Suchbereich anfertigst. Kannst Du anhand des entstehenden Musters (und mit etwas Mathematik) eine Formel ableiten?

3.  Untersuche mit Deinen Erkenntnissen aus a) und b) den Best-, Average- und Worst-Case der beiden oberen Implementationen. Gib dabei immer die Komplexitätsklasse an.

### 2\. Laufzeitanalyse InsertionSort

Ebenfalls in Woche 2 haben wir in der Vertiefungslektion simple Sortieralgorithmen angeschaut. Dabei sind wir auf den InsertionSort gestossen. In dieser Aufgabe gilt es nun sich tiefer mit diesem Sortieralgorithmus auseinander zu setzen.

Gegeben sei folgende Implementation:

InsertionSort

``` rouge highlight nowrap
void insertionSort(int[] a) {
    for (int i = 1; i < a.length; i++) {
        int j = i, t = a[j];
        while (j > 0 && a[j - 1] > t) {
            a[j] = a[j - 1];
            j--;
        }
        a[j] = t;
    }
}
```

1.  Studiert die Implementation und vergleicht diese mit Eurer eigenen aus Woche 02. Was stellst Du fest?

2.  Der InsertionSort reagiert auf verschiedene Inputdaten unterschiedlich. Überlege dir welche Datenkonstellationen zu welchen Ergebnissen führen. Schreibe dazu jeweils die Komplexitätsklasse auf.
    
    **Tipp**
    
    Je nach Datenlage kannst Du einen Worst / Best Case provozieren, welcher den Algorithmus beschleunigen kann.

3.  Die obere Implementation nutzt eine sequentielle Suche, um den Einfügeort im bereits sortierten Teil zu bestimmen. Da der "bereits sortierte Teil" sortiert ist (ba-dum-ts🥁), kann man auch die binäre Suche verwenden. Implementiere dies in das Sortierframework aus Woche 2.

4.  Untersuche Deine Implementation aus c. mit den aus b. gefundenen Erkenntnissen und führe wieder eine Komplexitätsanalyse durch.

5.  Ziehe ein Fazit - welche Implementation ist für welche Anwendung besser geeignet?

### 3\. The Wolf of While Street

Angenommen, man handelt mit Aktien und möchte rückblickend den grössten möglichen Kursgewinn berechnen, d.h. den optimalen Einstiegs- (Kauf) und Ausstiegszeitpunkt (Verkauf) bestimmen. Oft sieht man die Kurse in einem Graphen. Die folgende Abbildung illustriert die Aufgabe.



Figure 1. Beispielkurs für eine Aktie A. Der Grüne Punkt und rote Punkt markieren den optimalen Kauf- respektive Verkauf Zeitpunkt.

Der Kursverlauf der Aktie ist als Array mit den Differenzen von Tag zu Tag gegeben:

{ 31, -41, 59, 26, -53, 58, 97, -93, -23 }

Wenn wir die ersten drei Tage beachten, steigt der Kurs am ersten Tag um 31 Punkte, sinkt am zweiten um 41 Punkte, und steigt am dritten wieder um 59 Punkte. Nach drei Tagen stieg die Aktie also gesamthaft um 49 Punkte.

Dein Programm soll den maximal erreichbaren Gewinn berechnen, wenn die Einstiegs- und Ausstiegstage frei gewählt werden können. Im Beispiel liegt der maximale erreichbare Gewinn zwischen Start-Index 2 und End-Index 6. Die Summe der Werte in diesem Bereich ist 59 + 26 ‑ 53 + 58 + 97 = 187.

Sinkt der Kurs über die ganze Periode, sind alle Werte im Array negativ. Dann ist es natürlich am besten, **gar nicht** erst zu kaufen und entsprechend auch nichts zu verkaufen. Der Gewinn ist dann 0.

Im Package `….maxsubsequence` in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation.

1.  Löse die Aufgabe, indem Du die Methode `public int maxSub(int[] data)` implementierst. Prüfe Deine Implementation auf Korrektheit über die mitgelieferten Tests.  
    
    <table>
    <colgroup>
    <col style="width: 50%" />
    <col style="width: 50%" />
    </colgroup>
    <tbody>
    <tr class="odd">
    <td><em></em></td>
    <td>Beachte, dass die Methode nur den maximalen Gewinn zurückgibt und nicht die Einkauf / Verkaufstage.<br />
    </td>
    </tr>
    </tbody>
    </table>

2.  Leite die Komplexitätsklasse aus Deiner Implementation ab.

3.  Lass den mitgelieferten Benchmark (in `…​.test\ …​.\MeasureMaxSubProblem.java`) über Deine Lösung laufen und betrachte die gemessenen Resultate. Vergleiche Deine Implementation mit Deinen Klassenkollegen, was stellst Du fest?


# W06-Listen-Sets-Maps – Uebersicht

## [Woche 6: Listen, Sets & Maps](https://prog1.pages.fhnw.ch/2026hs/docs/w06-listen-sets-maps/)

[**](index.pdf)

### Motivation

Es werden immer wieder Objekte gebraucht, die eine *Ansammlung* mehrerer einzelner Objekte darstellen bzw. eine Anzahl anderer Objekte *enthalten* können. Bei verschiedenen objektorientierten Entwürfen haben wir *Arrays* verwendet, wenn ein Objekt auf mehrere andere Objekte verweisen sollte.

*Arrays* sind sehr hardwarenahe Datenstrukturen und die darauf möglichen Operationen selbst sind sehr schnell. Sie sind aber auch eher elementar. Sobald die Datenverwaltung etwas anspruchsvoller wird und beispielsweise Elemente dazukommen oder entfernt werden müssen, musst Du Dir leistungsfähigere Operationen selbst programmieren.

Alle Programmiersprachen bieten daher auf irgendeine Art Datenstrukturen auf höherem Abstraktionsniveau an. *Listen* sind im Wesentlichen eine komfortabler zu benutzende Variante von Arrays, *Mengen* und *Maps* bieten hingegen schnelle Operationen, falls Du auf Dinge wie eine definierte Reihenfolge von Elementen oder nummerierte Plätze verzichten kannst.

### Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ die Unterschiede und Gemeinsamkeiten der Datenstrukturen *Array* und *ArrayList* verstehen und erklären können.

  - …​ die Notwendigkeit und die Funktionsweise der Wrapper-Klassen für elementare Datentypen in Java verstehen und erklären können.

  - …​ die spezifischen Eigenschaften der Datenstrukturen für *Listen* und für *Mengen* kennen, insbesondere die jeweils für diese Datenstrukturen definierten Operationen.

  - …​ die asymptotische Komplexität der Laufzeit der Operationen auf *ArrayList* kennen und begründen können und die der Operationen auf *HashSet* kennen.

  - …​ die spezifischen Eigenschaften, Operationen und deren asymptotischer Laufzeitkomplexität der Datenstruktur *HashMap* kennen.

  - …​ im Kontext konkreter Aufgaben zwischen *Array*, *ArrayList*, *HashSet* und *HashMap* begründet auswählen und die entsprechenden Datenstrukturen situationsgerecht einsetzen sowie in vorhandenen Programmen den Einsatz dieser Datenstrukturen kritisch beurteilen.

### Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Kurze Rekapitulation zur [Vertiefungsaufgabe *The Wolf of While Street* in Woche 5](../w05-o-notation/vertiefungsaufgaben.html#wolf_of_while_street)

3.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

4.  Gemeinsame Diskussion von Lösungsansätzen zur [Vertiefungsaufgabe "Sieb des Eratosthenes"](vertiefungsaufgaben.html#sieb_des_eratosthenes)

### Zusätzliches Material

[Java Project *Lists-Sets-Maps* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/d4c09d20-70c7-4850-bf5f-e113b08aa153/accept)

---

# W06-Listen-Sets-Maps – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w06-listen-sets-maps/lernprogramm.html)

[**](lernprogramm.pdf)

### 1\. Collections: Sammlungen von Objekten

Schon [bei den ersten Zeichnungen von Objektdiagrammen](../w03-objekte-klassen/lernprogramm.html#webshop) mussten immer wieder Referenzen auf mehrere Objekte dargestellt werden. In den Programmieraufgaben haben wir Arrays verwendet, um beispielsweise Referenzen auf mehrere Lampen in einem Raum-Objekt speichern zu können, oder um eine wechselnde Anzahl von Bällen eines Pong-Spiels zusammenzuhalten.

Für derartige Aufgaben gibt es in wohl allen Programmiersprachen spezielle *Sammlungstypen* (englisch. *Collections*). Werte solcher Datentypen sind eben gerade *(An-)Sammlungen* einer unterschiedlichen Anzahl von Objekten.

In Java sind *Collections* als Klassen für Objekte im *Collection Framework* programmiert. In anderen Sprachen, z.B. Python, sind solche Datentypen direkt in die Sprache integriert.

Es gibt drei wesentliche Grundtypen von *Collections*, die sich dadurch unterscheiden, wie die Daten organisiert sind: *Liste*, *Menge* und *Map*.

### 2\. Lists

#### 2.1. Motivation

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

#### 2.2. Arrays sind statisch

*Arrays* sind eine hardwarenahe Datenstruktur. Technisch handelt es sich schlicht um einen zusammenhängenden Speicherblock. Das hat den Vorteil, dass die Operationen darauf jeweils sehr schnell ausgeführt werden können. Beispielsweise lässt sich aus dem Index eines Elements sehr einfach und schnell die Speicheradresse berechnen, an der dieses Element zu finden ist.



Abbildung 1. In Arrays kann man die Adressen der Elemente aus dem Index direkt berechnen

Weil *Arrays* als Speicherblock praktisch direkt von der Speicherverwaltung der Maschine bezogen werden, können sie nicht verschoben, vergrössert oder verkleinert werden. Sie haben eine fixe Grösse, die man bei der Erzeugung festlegt. Möchte man die Grösse ändern, um wie in unserem Beispiel Platz für zusätzliche Elemente zu schaffen oder damit die Anzahl Plätze exakt der Anzahl tatsächlich enthaltener Elemente entspricht, muss ein neues Array erzeugt werden. Anschliessend müssen alle Elemente dorthin kopiert werden.

#### 2.3. Listen sind dynamisch

Listen sind eine verbreitete Art um Informationen zu sammeln und zu präsentieren. Sie werden auch in Computer-Programmen häufig als Datenstruktur oder eben *Collection* von Objekten verwendet.

Listen und Arrays haben denselben Informationsgehalt. Darin enthaltene Objekte haben

  - eine definierte und

  - beeinflussbare Reihenfolge und

  - sind über ihre Position in der Liste, also einen Index, identifizierbar,

  - können in einer Liste mehrfach enthalten sein.

Es gibt verschiedene Möglichkeiten, Listen zu implementieren. Hier geht es aber jetzt ausdrücklich um Implementierungen *auf der Basis von Arrays*. Das ist auch die am meisten genutzte Variante.

Ein typisches solches Array-Listen-Objekt hat zwei Variablen: Ein *Array* als Datenspeicher (`elementData`) und die *Anzahl aktuell enthaltener Elemente* (`size`). Die in der Liste enthaltenen Elemente sind dann in `elementData[0]` bis `elementData[size-1]` gespeichert, also gerade wie in einem Array von der genau richtigen Grösse `size`. Entsprechende [Klassen-Invarianten](../w04-objekte-verbinden-kapseln/lernprogramm.html#_klasseninvarianten) schützen die Einhaltung.



Abbildung 2. `ArrayList` mit Datenspeicher und Grössenangabe

Das tatsächlich verwendete Array kann dann grösser sein als die Anzahl gerade darin gespeicherter Elemente. So muss nicht bei jedem Einfügen oder Entfernen eines Elements ein neues Array erzeugt werden.

Solche Array-Listen sind beim Programmieren "komfortabler" zu benutzen, weil sie Operationen auf höherem Abstraktionsniveau anbieten, als die maschinennahen Arrays. Programme, die das höhere Abstraktionsniveau nutzen, werden kürzer und damit schneller zu überschauen. Da diese Abstraktionen aber auch sehr häufig gebraucht werden, lohnt es, sie als fertige Komponente anzubieten.

Array-Listen-Objekte kapseln also oft benötigte Operationen, um aus Arrays allgemeinere Listen zu machen. Gegenüber Arrays benötigen Listen zusätzliche Laufzeit und zusätzlichen Speicher, aber nur im Rahmen von (eher kleinen) konstanten Faktoren. Die asymptotischen Komplexitätsklassen bleiben daher gleich. Als Gewinn dieses Trade-Offs kann man mit den Operationen auf höherem Abstraktionsniveau schneller und kürzer programmieren.

**🤓 Genau genommen …**

Listen auf Array-Basis lösen das Problem der fixen Array-Grösse natürlich auch dadurch, dass sie gelegentlich neue Arrays erzeugen und alle Elemente umkopieren. Wählt man dafür die richtige Vergrösserungsstrategie, wird dieser Zusatzaufwand sich auf die Dauer jedoch nur als (geringer) konstanter Faktor niederschlagen und so kaum auffallen. Man sagt auch, der Aufwand wird *amortisiert*.

Konkret bedeutet das, dass der Aufwand, \\(n\\) Elemente in eine richtig programmierte Liste einzufügen, bei \\(O(n)\\) bleibt, auch wenn dabei einige Male alle bereits eingefügten Elemente in ein grösseres Array umkopiert werden müssen. (Mit einer weniger guten Lösung entsteht Aufwand von \\(O(n^2)\\).)

#### 2.4. Java-Klasse `ArrayList`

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

##### 2.4.1. Wesentliche Unterschiede zwischen Arrays und `ArrayList`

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

##### 2.4.2. Weitere Operationen auf `ArrayList`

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

### 3\. Sets

Arrays und Listen sind einfach verständliche Datenstrukturen. Die Idee einer Liste mit durchnummerierten Plätzen ist aus dem Alltagsleben gut bekannt.

Für manche Anwendungen spielen jedoch Positionen und Reihenfolge von Elementen in einer Ansammlung gar keine Rolle. Ein Index als Platznummer ist dann nicht nötig. Oft genügt es auch, wenn Elemente nur einmalig enthalten sein können und nicht in unterschiedlicher Anzahl, beispielsweise immer dann, wenn man einfach prüfen können möchte, ob bestimmte Objekte in der Sammlung vorhanden sind.

Stelle Dir beispielsweise Eintritts-Tickets zu einer Veranstaltung vor. Von diesen wird ein Code gescannt und es muss geprüft werden, ob der gültig ist, d.h. ob ein Ticket mit diesem Code verkauft wurde und ob dieses Ticket nicht schon benutzt wurde. Müsstest Du das anhand einer Papierdokumentation prüfen, wäre das sicher eine Liste, auf der Du den Code suchen und nachher streichen könntest.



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

### 4\. Maps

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

---

# W06-Listen-Sets-Maps – Basisaufgaben

## [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w06-listen-sets-maps/basisaufgaben.html)

[**](basisaufgaben.pdf)

### 1\. Code mit Listen lesen

Welche Ausgabe produziert folgendes Programmstück, wenn `contacts` zu Beginn eine leere Liste enthält?

``` rouge highlight nowrap
contacts.add(new Contact("Hanna Müller", "hanna@muell.er"));
contacts.add(new Contact("Max Monstermann", "max@gmail.com"));
contacts.add(new Contact("Lena Lane", "lena@students.fhnw.ch"));
contacts.add(new Contact("Tony Schwach", "tony@se.com"));

contacts.remove(1);
contacts.add(0, contacts.get(2));
contacts.remove(contacts.size() - 1);

for (int i = 0; i < contacts.size(); i++) {
    IO.println(contacts.get(i).getEmail());
}
```

**Lösung**

``` nowrap
tony@se.com
hanna@muell.er
lena@students.fhnw.ch
```

### 2\. Listen-Rätsel

Da Listen eine dynamische Grösse haben, muss man anders mit ihnen arbeiten als mit Arrays. Versuche, folgende "Rätsel" zu lösen:

1.  Programm `ListeLeeren`: alle Elemente aus der Liste entfernen, mit einer Schleife und mit der Methode `remove(int)` von `ArrayList`

2.  Programm `ElementeVerdoppeln`: alle Elemente in der Liste verdoppeln, mit einer Schleife und der Methode `add(int, E)`

3.  Programm `ListeUmkehren`

4.  Programm `DuplikateEntfernen`

### 3\. `ArrayList`-Fail

`ArrayList` bietet viele nützliche Operationen, aber nicht alle davon sind effizient. Eine falsche Verwendung gewisser Operationen kann zu massiven Performance-Problemen führen. Als Beispiel sei folgendes Programm gegeben, welches alle Strings mit gerader Länge aus einer `ArrayList` entfernt:

``` rouge highlight nowrap
List<String> list = new ArrayList<>();
// Liste füllen…

int i = 0;
while (i < list.size()) {
    String s = list.get(i);
    if (s.length() % 2 == 0) {
        list.remove(i);
    } else {
        i++;
    }
}
```

Für 50'000 Elemente wurde auf einem bestimmten Rechner eine Laufzeit von 0.15 Sekunden gemessen. Für 500'000 Elemente stieg die Laufzeit auf 15 Sekunden. Und für 5'000'000 Elemente dauerte das Programm über 15'000 Sekunden, also mehr als 4 Stunden\!

1.  Versuche anhand Deiner Kenntnisse über `ArrayList` zu erklären, warum das Programm für eine grössere Anzahl Elemente so viel langsamer wird.

2.  Findest Du einen effizienteren Ansatz, um alle Strings mit gerader Länge aus einer `ArrayList` zu entfernen?

**Lösungen**

1.  Die `remove`-Methode von `ArrayList` ist ineffizient, da sie alle Elemente nach dem gelöschten Element verschieben muss. Wenn von 5'000'000 Elementen etwa die Hälfte entfernt wird, resultiert das in ungefähr 2'500'000 × 2'500'000 Verschiebungen insgesamt\!

2.  Eine effizientere Lösung ist, die Elemente, die *nicht entfernt* werden sollen, in einer neuen `ArrayList` zu sammeln:
    
    ``` rouge highlight nowrap
    List<String> result = new ArrayList<>();
    for (int i = 0; i < list.size(); i++) {
        String s = list.get(i);
        if (s.length() % 2 == 1) {
            result.add(s);
        }
    }
    ```
    
    Im Gegensatz zur `remove`-Methode ist die `add(s)`-Methode von `ArrayList` effizient, da keine Elemente verschoben werden müssen. Selbst wenn man danach die originale `list` leert und die Elemente von `result` wieder in `list` zurückkopiert, dauert das immer noch um Welten weniger lang als die ursprüngliche Lösung (weniger als 1 Sekunde für 5'000'000 Elemente auf einem modernen Rechner).

---

# W06-Listen-Sets-Maps – Vertiefungsaufgaben

## [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w06-listen-sets-maps/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

### 1\. Zahlenpaar finden

Zu Beginn dieses Semesters haben wir eine einfache [Beispielaufgabe](../w01-programmieren/lernprogramm.html#beispielaufgabe) gezeigt. Als Teilprobleme ([Dekomposition\!](../w02-dekomposition_und_invarianten/lernprogramm.html#chapter_decomposition)) davon haben wir vorgeschlagen:

1.  Wie kann die Textdatei gelesen werden?

2.  Wie werden aus je einer Zeile der Textdatei Zahlen?

3.  Wie können die bereits aus der Datei gelesenen Zahlen gespeichert werden? (Organisation im Speicher / Datenstruktur)

4.  Wie kann unter den Zahlen ein Paar gefunden werden, dessen Summe gerade der Wert von `x` ist?

5.  Wie lässt sich der genaue Ablauf des Programms beschreiben?

6.  Wie bringe ich das Programm konkret zum Laufen?

7.  Wie kann ich überprüfen, ob das Programm in allen Fällen korrekt funktioniert?

Nun sollst Du diese Aufgabe lösen. Programmiere dazu eine Funktion `boolean hasSum(int goal, String path)`, die ermittelt, ob sich in der mit `path` bezeichneten Textdatei zwei Zahlen lesen finden, die sich zu `goal` addieren.

Für die ersten beiden Teilaufgaben, das zeilenweise Lesen einer Textdatei, brauchst Du vielleicht noch etwas Unterstützung. Du kannst dazu diese beiden Methoden `openFile` und `nextInt` verwenden:

``` rouge highlight nowrap
BufferedReader openFile(String path) {
    try {
        return Files.newBufferedReader(Path.of(ClassLoader.getSystemResource(path).toURI()));
    } catch (Exception e) {
        throw new RuntimeException("Can't open file: " + path, e);
    }
}

Integer nextInt(BufferedReader reader) {
    try {
        String line = reader.readLine();
        if (line != null) return Integer.parseInt(line);
        else return null;
    } catch (Exception e) {
        return null;
    }
}
```

Du kannst damit ein Programm nach dem Muster der sequenziellen Suche aufbauen:

``` rouge highlight nowrap
    BufferedReader reader = openFile(path);
    Integer i = nextInt(reader);
    while (i != null && ... ) {
```

Auf der [Index-Seite](index.html) ist ein Repository verlinkt und dort im Package `…​exercise.pair` findest Du eine Vorlage für diese Aufgabe und Tests.

Die Datei `numbers.txt` im Verzeichnis `src/test/resources` enthält Beispieldaten. Zwei Zahlen aus dieser Datei addieren sich zu 1234567.

Damit kannst Du Dein Programm ausprobieren. Die Laufzeit sollte weniger als eine Sekunde sein.

### 2\. Sieb des Eratosthenes

Ein Lösungsansatz, um rasch alle Primzahlen bis zu einem maximalen Wert zu finden, ist das "Sieb des Eratosthenes". Die Idee dahinter ist, aus allen Zahlen von 2 bis zum maximalen Wert nach und nach alle nicht-Primzahlen wegzustreichen so, dass am Ende nur noch die Primzahlen übrig bleiben. Die Primzahlen werden also aus der Menge der Zahlen 2 bis `n` ausgesiebt.

Da 2 bekanntlich eine Primzahl ist, kann man in einer ersten Runde alle geraden Zahlen streichen (ausser der 2 selbst natürlich).

Die nächst grössere nicht gestrichene Zahl muss nun ebenfalls eine Primzahl sein, und deren Vielfache werden ebenfalls gestrichen. Also zunächst alle Vielfachen von 3, dann von 5, 7 usw.

Es genügt dabei, jeweils beim Quadrat der neu gefundenen Primzahl zu starten, denn alle kleineren Vielfachen wurden bereits entfernt.

Ist dieses Quadrat grösser als der maximale Wert, bis zu dem die Primzahlen gesucht werden sollen, hat man alle nicht-Primzahlen gestrichen und es sind nur noch die Primzahlen übrig.

[Hier](https://youtu.be/mX6VQtbNywg?t=91) findest Du ein Video, das dieses Verfahren zeigt.

Programmiere in der Klasse `…​.execise.eratosthenes.Eratosthenes` die Funktion `ArrayList<Integer> eratosthenes(int n)`, die dieses Verfahren implementiert und alle Primzahlen kleiner als `n` in einer aufsteigend sortierten Liste zurückgibt.

Für `n` = 100 sollte sich folgendes Resultat ergeben:

2,3,5,7,11,13,17,19,23,29,31,37,41,43,47,53,59,61,67,71,73,79,83,89,97

Für wie grosse Werte von `n` funktioniert Deine Lösung noch schnell?

### 3\. Lampen-Verzeichnis im SmartHome

|    |                                                                                                                                                                 |
| -- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| ** | Löse diese Aufgabe im selben Projekt, wie die [SmartHome Vertiefungsaufgabe in Woche 3](../w04-objekte-verbinden-kapseln/vertiefungsaufgaben.html#_smart_home). |

Füge der Klasse `Home` die Methode `public Lamp getLampByName(String name)` hinzu. Damit soll es möglich sein, Lampen anhand ihres Namens zu finden, ohne die Datenstruktur aus Raum- und Lampen-Arrays jedes Mal neu abzusuchen.

`getLampByName` soll zu Strings, die aus einem Raumnamen und einem Lampennamen (mit einem Schrägstrich `/` dazwischen) zusammengesetzt sind, das entsprechende Lampen-Objekt finden. Beispiele für solche Namen sind `Kitchen/Ceiling Lamp` und `Living Room/Table Lamp`.

Existiert keine Lampe mit dem angegebenen Namen, soll das Resultat `null` sein.

Die Methode `getLampByName` kannst Du mit *konstantem Laufzeitaufwand* (\\(O(1)\\)) implementieren. Dazu musst Du in der Klasse `Home` eine zusätzliche Instanzvariable einfügen mit einer geeigneten Datenstruktur, die im Konstruktor von `Home` initialisiert werden kann.

Du findest unten im Falt-Block eine Test-Methode, die Du z.B. in die Klasse `HomeTest` kopieren kannst.

**Test Programm**

``` rouge highlight nowrap
    @Test
    public void testLampIndex() {
        Lamp[] kitchenLamps = {
                new Lamp("Ceiling Lamp", 2.5)};
        Room kitchen = new Room("Kitchen", kitchenLamps);
        Lamp[] livingRoomLamps = {
                new Lamp("Table Lamp", 7.0),
                new Lamp("Ceiling Lamp", 13.6)};
        Room livingRoom = new Room("Living Room", livingRoomLamps);
        Lamp[] hallwayLamps = {
                new Lamp("Ceiling Lamp", 22.4),
                new Lamp("Mirror Lamp 1", 3.5)};
        Room hallway = new Room("Hallway", hallwayLamps);
        Lamp[] bedroomLamps = {
                new Lamp("Ceiling Lamp", 10.1)};
        Room bedroom = new Room("Bedroom", bedroomLamps);
        Room[] rooms = {kitchen, livingRoom, hallway, bedroom};
        Home home = new  Home(rooms);
        assertEquals(livingRoomLamps[0], home.getLampByName("Living Room/Table Lamp"));
        assertEquals(livingRoomLamps[1], home.getLampByName("Living Room/Ceiling Lamp"));
        assertEquals(bedroomLamps[0], home.getLampByName("Bedroom/Ceiling Lamp"));
        assertEquals(kitchenLamps[0], home.getLampByName("Kitchen/Ceiling Lamp"));
        assertEquals(null, home.getLampByName("Bedroom/Not existing Lamp"));
    }
```

**Zusatzaufgabe:**  
Falls Du die im [Lernprogramm](lernprogramm.html#motivation) diskutierten Methoden `installLamp` und `removeLamp` ebenfalls implementieren möchtest, kannst Du das tun. In diesem Fall müsstest Du auch überlegen, was Du tun musst, damit auch das Resultat von `getLampByName` nach Aufrufen davon weiterhin stimmt.

Überlege Dir auch, mit welchen Tests Du die Klasse `HomeTest` erweitern könntest.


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


# W09-Rekursion-Backtracking – Uebersicht

## [Woche 9: Rekursion](https://prog1.pages.fhnw.ch/2026hs/docs/w09-rekursion-backtracking/)

[**](index.pdf)

Rekursion ist ein grundlegendes Konzept der Informatik und Mathematik, bei dem ein Problem gelöst wird, indem es in kleinere, einfachere Teilprobleme derselben Art zerlegt wird. Ein rekursiver Vorgang zeichnet sich dadurch aus, dass eine Funktion sich selbst aufruft, um eine Teilaufgabe zu bearbeiten.

Was Rekursionen sind, wie man diese anwendet und welche Algorithmen sich damit elegant lösen lassen, schauen wir diese Woche an.

### Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ verstehen, dass Methoden "sich selbst aufrufen" können und was dabei mit lokalen Variablen passiert.

  - …​ wissen, dass eine Rekursion nicht nur bei fehlendem Basisfall mit einem *Stack Overflow* abbricht, sondern auch bei sehr grosser Rekursionstiefe, und für konkrete Programme einschätzen können, ob das realistischerweise droht.

  - …​ das Zusammenspiel der wesentlichen Aspekte eines rekursiven Programms (Basisfall mit Ende-Kriterium, Fortschritt durch Verkleinerung der zu lösenden Aufgabe, Startwerte mit Fassadenmethode) verstehen und darauf achten, dass jeweils alle davon programmiert sind.

  - …​ wichtige Anwendungsgebiete rekursiver Programmierung kennen, wie *Divide and Conquer*, *Backtracking-Algorithmen* sowie *Branch-and-Bound* und diese Lösungsstrategien in bestehenden Programmen erkennen sowie selbst situationsgerecht einsetzen.

  - …​ das *Rucksack-Problem* und den Lösungsansatz mit *Pruning* erläutern können.

### Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Gemeinsame Diskussion von Lösungsansätzen zur [Vertiefungsaufgabe "Türme von Hanoi"](vertiefungsaufgaben.html#_türme_von_hanoi)

3.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

4.  Kick-Off zur [Vertiefungsaufgabe "Sudoku"](vertiefungsaufgaben.html#_sudoku)

### Zusätzliches Material

[Java-Projekt *Recursion* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/36345c19-2d93-469b-9bfa-8d1bee44d6f2/accept)

---

# W09-Rekursion-Backtracking – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w09-rekursion-backtracking/lernprogramm.html)

[**](lernprogramm.pdf)

### 1\. Motivation

#### 1.1. Karten sortieren

Du bekommst einen Stapel von Zahlenkarten und den Auftrag, die Karten gemäss den Zahlen aufsteigend zu ordnen. Das erscheint Dir als zu viel Arbeit. Deswegen suchst Du Dir zwei andere Personen, die je eine Hälfte der Karten für Dich ordnen sollen. Das ist ja weniger Arbeit und Du nimmst an, dass die Beiden diese kleineren Aufträge erledigen können.

Vielleicht machen sie es aber genauso, wie Du …​

Die sortierten Kartenstapel, die Du zurückbekommst, fügst Du zu einem gesamthaft geordneten Stapel zusammen. Dazu musst Du jede Karte nur einmal in die Hand nehmen und immer nur zwei Karten miteinander vergleichen. So etwas hast Du als `merge`-Methode für eine [Vertiefungsaufgabe in der Woche 2](../w02-dekomposition_und_invarianten/vertiefungsaufgaben.html#merge-methode) schon einmal programmiert.

#### 1.2. Dateien in einem hierarchischen Dateiverzeichnis auflisten

Dein Computer speichert alle Dateien in einem *hierarchischen Filesystem*. [Abbildung 1](#fig:folders) zeigt schematisch eine solche Verzeichnis- oder Ordnerstruktur.

Wie gehst Du vor, wenn Du eine Liste aller Dateien haben möchtest, die irgendwo in diesem Verzeichnisbaum enthalten sind?



Abbildung 1. Baumstruktur eines Filesystems mit Ordnern und Dateien. Jeder Ordner kann weitere Ordner und Dateien enthalten. (Aus Michael Freeman, Joel Ross and Ott Toomet: Technical Foundations of Informatics)

**Lösung**

Iteriere über alle Einträge im "Wurzel-Verzeichnis". Für die Einträge, die eine Datei direkt bezeichnen, füge den Namen dieser Datei der Liste hinzu. Für die Einträge, die ein weiteres Verzeichnis darstellen, lasse jemand anderen denselben Prozess ausführen, mit diesem Verzeichnis als "Wurzel-Verzeichnis".

### 2\. Rekursive Lösungen

Die in den beiden Motivations-Beispielen skizzierten Lösungsansätze folgen einer gemeinsamen Grundstruktur: Die zu lösende Aufgabe wird auf kleinere Aufgaben gleicher Art zurückgeführt, die dann wieder genauso gelöst werden, wie die ursprüngliche Aufgabe.

Statt eine Aufgabe in einem Schritt — mit einem Methodenaufruf — vollständig zu lösen, wird nur deren Grösse reduziert bzw. die Aufgabe auf kleinere Teilaufgaben aufgeteilt. Die reduzierte(n) Aufgabe(n) zu lösen ist dann ein separater Schritt.

  - Statt viele Karten zu sortieren, genügt es einen Kartenstapel zu halbieren und, nachdem jemand die Hälften sortiert hat, diese geordnet zusammenzufügen. Das ist viel einfacher, als die ursprünglich völlig ungeordneten Karten zu sortieren.

  - Es ist vergleichsweise einfach, alle Dateien eines Verzeichnisses aufzulisten, und die Unterverzeichnisse separat bearbeiten zu lassen.

Wenn Aufgaben immer kleiner werden, ist zu hoffen, dass sie irgendwann so klein sind, dass sie eine einfache offensichtliche Lösung haben.

  - Beim Sortieren ist das der Fall, wenn ein Kartenstapel leer ist oder nur noch aus einer Karte besteht. Da braucht nichts mehr geordnet zu werden.

  - Der Inhalt eines Dateiverzeichnisses lässt sich komplett auflisten, wenn keine Unterverzeichnisse darin enthalten sind.

Dieses "Zurückführen" einer Lösung auf die Lösung kleinerer Aufgaben der genau gleichen Art wird als "Rekursion" bezeichnet. Einen rekursiven Lösungsansatz für eine Aufgabe findest Du, indem Du überlegst:

1.  Wie kann die Aufgabe so verkleinert oder aufgeteilt werden, dass es genügt eine oder mehrere genau gleichartige aber kleinere Aufgaben zu lösen?

2.  Für wie kleine Aufgaben ist eine direkte Lösung einfach möglich, sodass es keine weitere Aufteilung mehr braucht?

**Aufgabe**

Wie würdest Du die Anzahl aller Dateien (Unterverzeichnisse selbst zählen hierbei nicht mit, deren Inhalt natürlich schon) in einem Dateiverzeichnisbaum wie in [Abbildung 1](#fig:folders) berechnen?

**Lösung**

Die Anzahl aller Dateien in einem Verzeichnisbaum ist die Summe der Anzahlen der Dateien jedes Unterverzeichnisses plus die Anzahl der Dateien im Wurzel-Verzeichnis selbst.

**Rekursion in Mathematik und Programmierung**

In der Mathematik wird das Konzept von Rekursion ebenfalls verwendet. Vielleicht hast Du es im Modul [Mathematische Grundlagen der Informatik (*mgli*)](https://www.fhnw.ch/de/studium/module/9813296) schon angetroffen oder wirst es demnächst dort sehen. Eine Anwendung dort ist, die Elemente einer Folge anhand vorangegangener Elemente zu *beschreiben*.

Bei der Programmierung geht es darum, ein Resultat zu *berechnen*. Dann interpretierst Du die rekursiv beschriebene Struktur als Rechenschritte: Um das \\(n\\)-te Element einer Folge zu berechnen, musst Du zunächst das \\(n-1\\)-te Element, dafür erst das \\(n-2\\)-te Element berechnen, usw.

Eine solche rekursive Beschreibung einer Folge ist eine Funktion, deren Definition ein Resultat derselben Funktion enthält. Rechnet man solche Funktionswerte aus, folgt man einem rekursiven Programm.

Die Frage nach der Anzahl von Dateien in einem Verzeichnisbaum lässt sich gut mit einer rekursiven Funktion beantworten:

Sei

  - \\(d\\) ein Datei-Verzeichnis (Directory),

  - \\(f(d)\\) die Anzahl der unmittelbar im Verzeichnis \\(d\\) enthaltenen Files und

  - \\(s(d)\\) die Menge aller unmittelbar in \\(d\\) enthaltenen Unterverzeichnisse.

Dann berechnet die Funktion \\(F(d)\\):

\\\[F(d)=f(d)+\\sum\_{v \\in s(d)}{F(v)}\\\]

die Anzahl aller Dateien im Verzeichnis \\(d\\).

Lässt sich das so in Java notieren?

``` rouge highlight nowrap
int F(File d) { // assume here `d.isDirectory()`
    int sum = 0;
    for (File e : d.listFiles()) {
        if (e.isFile()) {
            sum = sum + 1;       // to compute f(d)
        } else if (e.isDirectory()) {  // e in s(d)
            sum = sum + F(e);
        }
    }
    return sum;
}
```

### 3\. Rekursive Programmierung

#### 3.1. Selbstaufrufe von Methoden

**Frage**

Was denkst Du: Ist es erlaubt, in einer Methode einen Aufruf ebendieser Methode zu programmieren?

``` rouge highlight nowrap
int example(int x) {
    ...
    y = example(z);
    ...
    return ...;
}
```

Wenn Du das noch nie gemacht hast, fühlt es sich vermutlich seltsam an. Während Du eine Methode programmierst, ist die noch nicht fertig und kann gar nicht ausgeführt werden. Dann bereits einen Aufruf, als Teil der Lösung hinzuschreiben, ist doch seltsam …​

Allerdings: Bevor die Methode das erste Mal ausgeführt wird, wirst Du sie ja fertig programmiert haben. Sie steht dann bereit, ihre Aufgabe zu erledigen. Und in dem dann auszuführenden Programm kannst Du das durchaus verwenden, um eine Teilaufgabe erledigen zu lassen.



Abbildung 2. Methoden-Signatur als Schnittstelle zwischen Aussen- und Innensicht

[Abbildung 2](#fig:signature_as_interface) stellt die Aussensicht auf eine Methode und die Innensicht dar. Die Methodensignatur funktioniert als Schnittstelle:

  - Wenn Du eine Methode benutzt, also einen Aufruf programmierst, verwendest Du einen fertigen Baustein zur Lösung einer Aufgabe.

  - Wenn Du eine Methode programmierst, beschreibst Du den Lösungsweg für eine Aufgabe.

Gewöhnlich konzentrierst Du Dich auf eine der beiden Seiten der Schnittstelle. Ein Selbstaufruf verbindet jedoch auf zunächst ungewohnte Weise die Innensicht mit der Aussensicht. Er verwendet einen als fertig betrachteten Baustein, um eine Aufgabe zu lösen, deren Lösungsweg Du gerade erst beschreibst. Letztlich funktioniert das aber gut und es ist nur Gewöhnung, bis Dir das ganz normal erscheint.

#### 3.2. Lokale Variablen in rekursiven Methoden

**Aufgabe**

Was ist die Ausgabe bei einem Aufruf `meth1(1, 1, false)`?

``` rouge highlight nowrap
void meth1(int i, int j, boolean innerCall) {
    int k = 2 * j;
    if (innerCall) {
        i++;
        IO.println("inner: " + i + ", " + j + ", " + k);
    } else {
        i++;
        IO.println("pre: " + i + ", " + j + ", " + k);
        meth1(i, j + 1, true);
        IO.println("post: " + i + ", " + j + ", " + k);
    }
}
```

``` nowrap
pre: ___, ___, ___

inner: ___, ___, ___

post: ___, ___, ___
```

**Lösung**

``` nowrap
pre: 2, 1, 2
inner: 3, 2, 4
post: 2, 1, 2
```

Aus dem Beispiel kannst Du erkennen, dass die Variablendeklarationen zwar nur einmal im Code stehen, die Werte aber für jeden Aufruf unterschiedlich sein können. Bei der Ausführung (zur Laufzeit) wird für jede *Aufruf-Instanz* der Methode ein separater Speicherbereich verwendet.

Das gilt auch für Parameter. In der Innensicht sind das ebenfalls lokale Variablen, die beim Aufruf den Wert einer dann ausgewerteten Expression erhalten.

#### 3.3. Aufruf-Stack: Die Technik im Hintergrund

Offensichtlich wird bei jedem Methoden-Aufruf separater Speicher für die lokalen Variablen der Methode bereitgestellt. Das ist gut so, denn dadurch funktioniert die in [Abbildung 2](#fig:signature_as_interface) gezeigte Abstraktion der Methoden-Schnittstelle. Beim Aufruf einer Methode brauchst Du die lokalen Variablen innerhalb der aufgerufenen Methode nicht zu kennen, und beim Programmieren der eigentlichen Lösung brauchst Du nicht zu wissen, wo sonst noch der Name einer lokalen Variablen Deiner Methode vorkommt.

Organisiert wird der Speicher in einem *Stapel* (englisch *Stack*) von *Blöcken* (sog. *Frames*). [Abbildung 3](#fig:stack_1) zeigt den obersten Teil dieses Stacks nach dem Aufruf von `meth1(1, 1, false)`. Über den lokalen Variablen der aufrufenden Methode (rot) werden die zum Aufruf selbst gehörenden Werte gespeichert (weiss). Das sind von unten nach oben:

  - die Argumente des Aufrufs,

  - die Adresse im Programm-Speicher, an der nach Ausführung der ganzen Methode das aufrufende Programm fortgesetzt werden muss, und

  - die Speicheradresse der Basis des Stack Frames der aufrufenden Methode.

Darüber (blau) befindet sich dann Speicher für die lokalen Variablen der aufgerufenen Methode.



Abbildung 3. **Programm-Stack nach Aufruf von `meth1(1, 1, false)`**

Für *jeden* Methodenaufruf wird so ein Stack Frame angelegt. Auf diese Art gibt es für die Parameter und lokalen Variablen der Methode pro Aufruf immer einen eigenen Speicherplatz.

Das gilt natürlich auch bei einem Selbstaufruf einer Methode. [Abbildung 4](#fig:stack_2) zeigt den obersten Teil desselben Stacks nachdem `meth1` von sich selbst aufgerufen wurde.



Abbildung 4. **Programm-Stack nach rekursivem Selbst-Aufruf von `meth1`**

Unten siehst Du noch ein paar der Speicherplätze aus dem ersten Aufruf von `meth1` und die Variable `k`. Darüber liegt der Aufrufblock des rekursiven Selbstaufrufs mit den Argumenten und der Rückkehrinformation. Darüber siehst Du den Platz für die neue Instanz der Variablen `k`.

**Aufgabe**

Was ist die Ausgabe bei einem Aufruf `meth2(1, 1, false)`?

``` rouge highlight nowrap
void meth2(int i, int j, boolean innerCall) {
    if (innerCall) {
        IO.println("inner: " + i + ", " + j);
    } else {
        i++;
        IO.println("pre: " + i + ", " + j);
        meth2(i++, ++j, true);
        IO.println("post: " + i + ", " + j);
    }
}
```

``` nowrap
pre: ___, ___

inner: ___, ___

post: ___, ___
```

Was ist die Ausgabe bei einem Aufruf `meth3(new int[]{1}, false)`?

``` rouge highlight nowrap
void meth3(int[] arr, boolean innerCall) {
    if (innerCall) {
        arr[0]++;
        IO.println("inner: " + arr[0]);
    } else {
        IO.println("pre: " + arr[0]);
        meth3(arr, true);
        IO.println("post: " + arr[0]);
    }
}
```

``` nowrap
pre: ___

inner: ___

post: ___
```

Was ist die Ausgabe bei einem Aufruf `meth4(new int[]{1}, false)`?

``` rouge highlight nowrap
void meth4(int[] arr, boolean innerCall) {
    if (innerCall) {
        arr = new int[1];
        arr[0] = 42;
        IO.println("inner: " + arr[0]);
    } else {
        IO.println("pre: " + arr[0]);
        meth4(arr, true);
        IO.println("post: " + arr[0]);
    }
}
```

``` nowrap
pre: ___

inner: ___

post: ___
```

**Lösungen**

``` nowrap
pre: 2, 1
inner: 2, 2
post: 3, 2

pre: 1
inner: 2
post: 2

pre: 1
inner: 42
post: 1
```

### 4\. Bestandteile einer rekursiven Lösung

Rekursive Programmierung ist eine *Technik*, Programme zu formulieren. Du kannst diese Technik als Alternative zu Formulierungen mit Schleifen anwenden.

**Beispiel Summe von Zahlen im Array**

Statt die Summe der Elemente in einem Array mit einer Schleife zu berechnen, kannst Du das auch rekursiv programmieren. Anstelle von

``` rouge highlight nowrap
public int sumArr(int[] a) {
    int sum = 0;
    for (int i = 0; i < a.length; i++) {
        sum = sum + a[i];                       // Task
    }
    return sum;
}
```

schreibst Du dann

``` rouge highlight nowrap
public int sumArr(int[] a) {                    // Wrapper / Fassaden-Methode
    return sumArrRec(a, 0);
}

private int sumArrRec(int[] a, int i) {        // Recursive Function / Rekursive Funktion
    if (i == a.length) {                       // Base Case / Basisfall
        return 0;
    } else {
        return a[i] + sumArrRec(a, i + 1);     // Task and recursive computation of subtask
    }
}
```

**Binäre Suche**

Auch die binäre Suche lässt sich rekursiv formulieren statt mit einer Schleife. Anstelle von

``` rouge highlight nowrap
public int binarySearch(double[] a, double x) {
    int left = -1, right = a.length;            // initial values describing full task
    while (left + 1 < right) {                 // condition under which to compute further
        int m = left + (right - left) / 2;
        if (a[m] < x) {                        // task reduction
            left = m;
        } else {
            right = m;
        }
    }
    return right;
}
```

schreibst Du dann

``` rouge highlight nowrap
public int binarySearch(double[] a, double x) {  // Wrapper / Fassaden-Methode
    return binarySearchRec(a, x, -1, a.length);  // initial values describing full task
}

private int binarySearchRec(double[] a, double x, int left, int right) { // Recursive Function / Rekursive Funktion
    if (left + 1 >= right) {                      // Base Case / Basisfall
        return right;
    } else {
        int m = left + (right - left) / 2;
        if (a[m] < x) {                          // task reduction
            return binarySearchRec(a, x, m, right);     // Task and recursive call to compute subtask
        } else {
            return binarySearchRec(a, x, left, m);
        }
    }
}
```

Für diese und ähnliche Programme gibt es eigentlich keinen Grund, warum man sie mit Rekursion anstelle einer Schleife formulieren sollte. Die Beispiele eignen sich aber für einen Vergleich der beiden Formulierungsarten.

Du erkennst Ähnlichkeiten und korrespondierende Elemente in den Versionen mit Schleife bzw. mit Rekursion. (Die Code-Beispiele in Klammern sind dem vorangegangenen `binarySearch`-Beispiel entnommen.)

1.  Es braucht ein **Ende-Kriterium**, ob ein weiterer Schleifendurchlauf bzw. ein weiterer Rekursionsschritt nötig ist. Das ist das Schleifenkriterium (z. B. `while (left + 1 < right)`) bzw. der Basisfall (z. B. `if (left + 1 >= right)`). Die Lösung für den Basisfall lässt sich direkt programmieren (`return right;`) ohne weitere Rekursion. Ohne Basisfall würde eine Rekursion genauso unendlich lange laufen, wie eine Schleife ohne Ende-Kriterium.
    
    *Na ja:* Das stimmt natürlich nicht wirklich\! Weil jeder Methodenaufruf etwas Speicherplatz beansprucht und Speicher nicht unendlich gross ist, wird das rekursive Programm nach kurzer Zeit mit einem `StackOverflowError` abgebrochen. So oder so liefert es dann aber keine brauchbaren Resultate.
    
    Auch mit korrektem Basisfall kann ein `StackOverflowError` auftreten, wenn die Rekursion sehr tief wird. Bei `sumArrRec` gibt es für jedes Array-Element einen Aufruf, die Rekursionstiefe wächst also linear mit der Länge des Arrays. Für Arrays mit Millionen von Elementen reicht der Stack dann nicht mehr aus. Bei `binarySearchRec` halbiert jeder Aufruf die Aufgabe, die Tiefe wächst also nur logarithmisch: Selbst bei einer Milliarde Elementen sind es nur etwa 30 Aufrufe.

2.  Die Berechnung muss **Fortschritte** machen. Jeder Schleifendurchlauf muss die noch zu lösende Aufgabe verkleinern, im Allgemeinen durch Zuweisung neuer Werte an Variablen (z. B. `left = m;`), was den Zustand im Speicher näher an das Ziel des Programms heranbringt. Genauso muss jeder rekursive Aufruf eine kleinere noch zu lösende Aufgabe beschreiben (z. B. `binarySearchRec(a, x, m, right);`).
    
    Welche Rechenschritte es braucht, um die Lösung einer Aufgabe auf die Lösung einer kleineren Aufgabe zurückzuführen, hängt von der konkreten Aufgabe ab.

3.  Die Lösung der verkleinerten Aufgabe(n) muss ausgelöst werden. Bei Schleifen passiert das bereits automatisch durch die **Wiederholungsanweisung** selbst. In einem rekursiven Programm musst Du den oder die rekursiven Aufrufe explizit aufschreiben.
    
    Während in Schleifen einfach die veränderten Werte der Variablen für den nächsten Lauf weiterverwendet werden, muss bei Rekursion das Resultat explizit per Zuweisung gespeichert oder an den Aufrufer weitergegeben werden (`return binarySearchRec(…​);`).

4.  Die Variablen müssen zu Beginn mit den richtigen **Startwerten** initialisiert werden. Bei einer Schleife kannst Du das einfach im Programmtext *davor* hinschreiben (z. B. `int left = -1, right = a.length;`), denn dieser Programmteil ist klar ausserhalb des wiederholt ausgeführten Blocks.
    
    Bei einem rekursiven Programm fehlt dieser natürliche Ort und muss extra geschaffen werden, immer wenn es Werte braucht, die nicht vom Klienten bereits im Aufruf angegeben werden. Das ist meist nötig, da der rekursive Ablauf Parameter in der rekursiven Methode braucht, die bei jedem Rekursionsschritt fortgeschrieben werden.
    
    Wenn Du nicht möchtest, dass Benutzer Deiner Programme die Startwerte für diese Parameter korrekt setzen müssen, programmierst Du eine "Fassaden-Methode" oder "Wrapper-Methode", die mit weniger Parametern aufgerufen werden kann und dann die rekursive Methode mit den richtigen Startwerten aktiviert:
    
    ``` rouge highlight nowrap
    public int binarySearch(double[] a, double x) {
        return binarySearchRec(a, x, -1, a.length);
    }
    ```
    
    Das ist ein häufig anzutreffendes Muster bei rekursiven Programmen.

### 5\. Aufgaben rekursiv lösen

#### 5.1. Programme auf rekursiven Strukturen

Das am Anfang diskutierte Beispiel von Operationen auf einem hierarchischen Dateisystem ist typisch für Programme, die man rekursiv programmiert, weil die zu bearbeitenden Daten eine rekursive Struktur haben. Die Analyse der geschachtelten Datei-Verzeichnisse übersetzt sich fast von selbst auf eine entsprechende Programmstruktur.

Eine andere Art von Beispiel sind Grafiken, deren Struktur rekursiv ist. Probiere das an einer Aufgabe selbst aus.

**Aufgabe**

Das folgende Programm kannst Du in einem Projekt ausführen, das auf `trick17` Zugriff hat. Du kannst das Programmierprojekt zu dieser Woche (Link auf der Index-Seite) nehmen oder Du verwendest dafür eines der früheren Projekte mit `trick17`.

``` rouge highlight nowrap
import ch.trick17.gui.Gui;

double SQRT3 = Math.sqrt(3);

void main() {
    Gui gui = Gui.create("Simple Fractal", 800, 300);
    gui.open();
    drawLines(gui, 50, 250, 750, 250);
    gui.refresh();
    gui.waitUntilClosed();
}

void drawLines(Gui gui, double x1, double y1, double x2, double y2) {
    double dx = (x2 - x1) / 3;
    double dy = (y2 - y1) / 3;
    double x3 = x1 + dx * 1.5 + dy * SQRT3 / 2;
    double y3 = y1 + dy * 1.5 - dx * SQRT3 / 2;
    gui.drawLine(x1, y1, x1 + dx, y1 + dy);
    gui.drawLine(x1 + dx, y1 + dy, x3, y3);
    gui.drawLine(x3, y3, x2 - dx, y2 - dy);
    gui.drawLine(x2 - dx, y2 - dy, x2, y2);
}
```

Wenn Du das Programm ausführst, zeichnet die Methode `drawLines` ein Bild mit 4 gleich langen Linien ([Abbildung 5](#fig:fractal0)). Die Figur verbindet die beiden als Parameter angegebenen Punkte \\((x1, y1)\\) und \\((x2, y2)\\). Probiere es aus\!



Abbildung 5. **Grundfigur (Level 1)**

Zeichnet man anstelle jeder Linie eine auf ein Drittel verkleinerte Figur genau derselben Art, entsteht das in [Abbildung 6](#fig:fractal1) gezeigte Bild.



Abbildung 6. **Jede Linie der Grundfigur ersetzt durch vier (kürzere) Linien der gleichen Form (Level 2)**

Ersetzt man auch darin jede Linie durch eine gleichartige Figur und dann wieder und wieder, entsteht irgendwann die Figur in [Abbildung 7](#fig:fractal2).

Ändere die Methode `drawLines` so ab, dass sie das Bild aus [Abbildung 7](#fig:fractal2) zeichnet. Orientiere Dich bei Deinen Überlegungen an den aus den beiden Beispielen oben zusammengetragenen Aspekten von rekursiven Programmen. Wie kannst Du die Tiefe der Rekursion (d. h. die Anzahl rekursiver Aufrufe oder umgekehrt das Ende der Rekursion) beeinflussen?



Abbildung 7. **Fraktale Kurve (Level 6)**

**Lösung**

Die Tiefe der Rekursion lässt sich mit einem zusätzlichen Parameter `level` steuern. Dieser Parameter wird in der internen Methode `drawLinesRec` definiert. Die ursprüngliche Methode `drawLines` dient als Fassade und startet die Rekursion mit einem festen Startwert:

``` rouge highlight nowrap
void drawLines(Gui gui, double x1, double y1, double x2, double y2) { // Fassade
    drawLinesRec(gui, x1, y1, x2, y2, 6);
}

void drawLinesRec(Gui gui, double x1, double y1, double x2, double y2, int level) {
    if (level == 0) {                                        // base case
        gui.drawLine(x1, y1, x2, y2);
    } else {
        double dx = (x2 - x1) / 3;
        double dy = (y2 - y1) / 3;
        double x3 = x1 + dx * 1.5 + dy * SQRT3 / 2;
        double y3 = y1 + dy * 1.5 - dx * SQRT3 / 2;
        drawLinesRec(gui, x1, y1, x1 + dx, y1 + dy, level - 1);
        drawLinesRec(gui, x1 + dx, y1 + dy, x3, y3, level - 1);
        drawLinesRec(gui, x3, y3, x2 - dx, y2 - dy, level - 1);
        drawLinesRec(gui, x2 - dx, y2 - dy, x2, y2, level - 1);
    }
}
```

Jeder der vier `gui.drawLine`-Aufrufe im vorgegebenen Programm wird durch einen rekursiven Aufruf mit denselben Endpunkten ersetzt. Nur im Basisfall (`level == 0`) werden die Linien tatsächlich gezeichnet. Die Tiefe der Rekursion lässt sich durch den Startwert im Fassaden-Aufruf (hier `6`) einstellen.

#### 5.2. Divide and Conquer

Als [Motivations-Beispiel](#mergesort) am Anfang dieses Lernprogramms hast Du eine rekursiv auszuführende Form von *Mergesort* gesehen. Die Grundidee ist, die zu sortierenden Elemente in zwei gleich grosse Gruppen zu teilen, was die zu lösende Aufgabe schnell verkleinert, vor allem, wenn man das ein paar mal wiederholt.

Statt dass Du überlegen musst, wie Du viele Elemente sortieren kannst, brauchst Du nur ein Programm, das zwei bereits geordnete Sequenzen zusammenführt. Das ist nicht nur einfacher zu programmieren, es ist als \\(O(n)\\)-Prozess auch effizient.

**🤓 Kurzer Exkurs in die asymptotische Komplexität …​**

Der Laufzeitaufwand für *Insertionsort* und *Selectionsort* liegt im Mittel sowie im schlimmsten Fall in \\(O(n^2)\\).

Wird nur eine Hälfte von \\(n\\) Elementen geordnet, reduziert sich die Laufzeit auf ein Viertel, denn \\((\\frac{n}{2})^2 = \\frac{n^2}{4}\\). Um beide Hälften zu ordnen, braucht es \\(\\frac{2}{4} = \\frac{1}{2}\\) des Aufwands für \\(n\\) Elemente. Allerdings müssen diese beiden sortierten Hälften noch mit Aufwand \\(n\\) wieder zusammengefügt werden. Es gilt aber: \\(\\frac{n^2}{2} + n \< n^2\\), falls \\(n \> 2\\) (also in jedem Fall für "grosse Werte" von \\(n\\)). Bereits ein einziger solcher Halbierungs- und Merge-Schritt reduziert also den Aufwand gegenüber einer quadratischen Lösung.

Setzt man das Teilen und Lösen der kleineren Probleme fort, konsolidiert sich auch die Zeitersparnis. Tatsächlich ist der asymptotische Aufwand für *Mergesort* \\(O(n \\cdot \\log(n))\\), im Mittel wie im Worst Case.

Eine solche Strategie wird als "Teilen und Beherrschen", lateinisch "Divide et Impera" oder englisch "Divide and Conquer" bezeichnet.

Um eine Aufgabe mit "Divide and Conquer" zu lösen, brauchst Du

1.  die Möglichkeit, die Aufgabe in kleinere Aufgaben genau derselben Art aufzuteilen,

2.  ein Verfahren, um aus den Lösungen der kleineren Aufgaben die Lösung der ganzen Aufgabe zusammenzusetzen und

3.  eine Möglichkeit, kleine Aufgaben direkt zu lösen (Basisfall).

Diese Elemente übersetzen sich dann direkt auf die entsprechenden Aspekte der rekursiven Programmierung.

Bereits im Alten Rom wurden übrigens eroberte Territorien in kleine, gut überschaubare und vor allem leichter verwaltbare Provinzen aufgeteilt. Die Strategie als solche ist also alt, die Bezeichnung [Divide et Impera](https://de.wikipedia.org/wiki/Divide_et_impera) entstand aber wohl erst später.

#### 5.3. Alle Kombinationen testen: das Rucksack-Problem

Eine rekursive Strategie eignet sich auch, um alle Kombinationen unabhängig zu treffender Entscheidungen aufzuzählen.

Ein beliebtes Illustrations-Beispiel ist das "Knapsack-Problem" oder auf Deutsch "Rucksack-Problem":  
Stell Dir vor, Du musst einen Rucksack mit möglichst wertvollen Gegenständen beladen, ohne dass er so schwer wird, dass Du ihn nicht mehr tragen kannst. Welche Gegenstände, mit je unterschiedlichem Wert und Gewicht packst Du ein?

Für eine exakte Lösung musst Du eine Maximumsuche für den Wert jeder möglichen Kombination von Gegenständen berechnen, deren Gesamtgewicht nicht zu hoch ist.

Betrachte dieses konkrete Beispiel mit vier Gegenständen:

| Gegenstand | Index i | Gewicht \\(g\_i\\) | Wert \\(w\_i\\) |
| ---------- | ------- | ------------------ | --------------- |
| ●          | 0       | 7                  | 70              |
| ▲          | 1       | 6                  | 54              |
| ◆          | 2       | 5                  | 50              |
| ■          | 3       | 3                  | 24              |

Welche Gegenstände sollen in den Rucksack eingepackt werden, um einen möglichst hohen Gesamtwert zu erreichen, *ohne das Gewicht von 9 zu überschreiten*?

Gegenstand Nummer 0 (●) ist am wertvollsten. Soll man ihn mitnehmen? Leider ist sein Gewicht so hoch, dass jeder weitere Gegenstand dazu bereits zu einem Rucksack-Gewicht von mehr als 9 führt. Vielleicht ist es ja besser, mehrere leichtere Gegenstände einzupacken?

[Abbildung 8](#table:knapsack.empty) zeigt, wie der Reihe nach für je einen Gegenstand die Varianten "liegen lassen" und "einpacken" ausprobiert werden können. Das führt letztlich in den hinteren Spalten zur Aufzählung aller möglichen *Kombinationen* von eingepackten Gegenständen. Zu all diesen Kombinationen kannst Du Gesamtwert und Gesamtgewicht bestimmen und so die eigentliche Aufgabe lösen.



Abbildung 8. **Visualisierung der Entscheidungen für das Rucksack-Problem. Grüne Pfeile bedeuten "Gegenstand einpacken", rote Pfeile bedeuten "Gegenstand nicht einpacken".**

**Aufgabe**

Ergänze in [Abbildung 8](#table:knapsack.empty) für jede Kombination das Gesamtgewicht \\(\\sum g\_i\\) und den Gesamtwert \\(\\sum w\_i\\). Welche Kombinationen sind zu schwer? Welche Kombination ist die beste Lösung des Rucksack-Problems?

**Lösung**

| Eingepackt | \\(\\sum g\_i\\) | \\(\\sum w\_i\\) | Gewicht ≤ 9 |
| ---------- | ---------------- | ---------------- | ----------- |
| –          | 0                | 0                | ✓           |
| ■          | 3                | 24               | ✓           |
| ◆          | 5                | 50               | ✓           |
| ◆■         | 8                | 74               | ✓           |
| ▲          | 6                | 54               | ✓           |
| **▲■**     | **9**            | **78**           | ✓           |
| ▲◆         | 11               | 104              | ✗           |
| ▲◆■        | 14               | 128              | ✗           |
| ●          | 7                | 70               | ✓           |
| ●■         | 10               | 94               | ✗           |
| ●◆         | 12               | 120              | ✗           |
| ●◆■        | 15               | 144              | ✗           |
| ●▲         | 13               | 124              | ✗           |
| ●▲■        | 16               | 148              | ✗           |
| ●▲◆        | 18               | 174              | ✗           |
| ●▲◆■       | 21               | 198              | ✗           |

Die beste Lösung ist ▲■ mit Gewicht 9 und Wert 78. Der wertvollste Gegenstand ● gehört also nicht dazu.

Das Aufzählen aller Kombinationen lässt sich als rekursives Programm formulieren:

  - Für einige Gegenstände (Index 0 bis `i`-1) sei bereits entschieden, ob sie in der aktuellen "Rucksack-Version" eingepackt werden.

  - Für den Gegenstand mit Index `i` hast Du zwei Möglichkeiten: Du kannst ihn liegen lassen oder einpacken.

  - Für beide Möglichkeiten möchtest Du alle möglichen Kombinationen der restlichen Gegenstände mit Index ab `i`+1 ausprobieren. Das kannst Du mit einem rekursiven Selbstaufruf erreichen.

Diese Idee ist in folgendem Java Code vorbereitet. Du musst nur noch den rekursiven Teil, die Methode `pack`, fertig programmieren. [Abbildung 9](#fig:knapsack_single_step) zeigt einen Ausschnitt aus dem Baum in [Abbildung 8](#table:knapsack.empty). Die Methode `pack` muss genau so einen Ausschnitt abbilden.



Abbildung 9. **Entscheidung über Gegenstand mit Nummer i im Rucksack**

**Aufgabe**

Programmiere die Methode `pack`:

``` rouge highlight nowrap
// task description
private int[] weights = {7, 6, 5, 3};
private int[] values = {70, 54, 50, 24};
private int maxWeight = 9;

// knapsack state
private int currWeight = 0;
private int currValue = 0;
private int maxValue = 0;

void main() {
    IO.println(maxValue());
}

private int maxValue() {            // Fassade
    currWeight = 0;                 // Knapsack init
    currValue = 0;
    maxValue = 0;
    pack(0);                        // start recursion with item 0
    return maxValue;
}

private void pack(int i) {          // decide on item i
    // TODO: Base Case: no more items to consider
    {
        // TODO: continue process without item i
        // TODO: continue process with item i
    }
}

// helper methods to load / unload item
private void loadItem(int i) {
    currWeight = currWeight + weights[i];
    currValue = currValue + values[i];
}

private void unloadItem(int i) {
    currWeight = currWeight - weights[i];
    currValue = currValue - values[i];
}
```

**Lösung**

``` rouge highlight nowrap
private void pack(int i) {          // decide on item i
    if (i == weights.length) {      // everything decided, evaluate combination
        if (currWeight <= maxWeight && currValue > maxValue) {
            maxValue = currValue;
        }
    } else {
        pack(i + 1);
        loadItem(i);
        pack(i + 1);
        unloadItem(i);
    }
}
```

Zusatzfrage: Wieso braucht es in `pack` einen Aufruf von `unloadItem(i)`?

**Lösung der Zusatzfrage**

Die rekursive Methode `pack` ist so programmiert, dass davon ausgegangen wird, dass ein *rekursiver Selbstaufruf* den Rucksack *unverändert* lässt bzw. eben alle Änderungen am Rucksack wieder rückgängig macht. Oder anders gesagt: Die Annahme ist, dass der Rucksack nach `pack(i + 1)` genauso aussieht wie vorher.

Deswegen ist `pack` verpflichtet, am Ende der Methode den Zustand vom Anfang wieder herzustellen.

Das ist ein Beispiel, wie Vor- und Nachbedingungen sich auf Innen- und Aussensicht auswirken und bei rekursiven Programmen eine direkte Verbindung schaffen.

#### 5.4. Pruning

Im [vorherigen Abschnitt](#sec_knapsack) stand im Vordergrund, *alle* Kombinationen auswählbarer Gegenstände aufzuzählen. Erst im Basisfall der Rekursion wird die Auswahl bewertet.

Wenn die Anzahl der Gegenstände zunimmt, wird das Verfahren rasch langsamer. Du kannst Dir das relativ leicht überlegen:  
Für die Entscheidung, ob der Gegenstand mit Index 0 eingepackt werden soll, gibt es zwei Möglichkeiten. In jedem dieser beiden Fälle gibt es zwei weitere Möglichkeiten: nämlich zu entscheiden, ob der Gegenstand mit Index 1 eingepackt werden soll. Das lässt sich so für alle \\(n\\) Gegenstände überlegen. Die Anzahl aufgezählter Fälle ist daher \\(2^n\\).

Es handelt sich hier also um einen exponentiellen \\(O(2^n)\\)-Algorithmus\!

Das lässt sich zwar nicht grundsätzlich verbessern, aber je nach Datenlage doch deutlich abmildern, indem Du darauf verzichtest, Wege im Baum der [Abbildung 8](#table:knapsack.empty) zu verfolgen, bei denen klar ist, dass sie zu keinem Erfolg führen können. Beim Rucksack-Problem ist das offensichtlich der Fall, wenn das Gewicht des Rucksacks bereits zu gross geworden ist. Zumindest, wenn es keine Gegenstände mit negativem Gewicht wie Heliumballone gibt, kann der Rucksack ja nicht mehr leichter werden und sein Wert das Resultat nicht beeinflussen. [Abbildung 10](#figure:knapsack.pruning) zeigt das für unser konkretes Beispiel.



Abbildung 10. **Visualisierung der Entscheidungen für das Rucksack-Problem. Grüne Pfeile bedeuten "Gegenstand einpacken", rote Pfeile bedeuten "Gegenstand nicht einpacken", lila Pfeile bedeuten: Rucksack wird zu schwer, Weg wird nicht weiterverfolgt.**

Je früher so ein Fall einer Gewichtsüberschreitung eintritt, desto grössere *Teilbäume* können aus dem Gesamtbild herausgeschnitten werden.

Das *Abschneiden* von Ästen oder ganzen Teilbäumen aus einem nach Lösungen abzusuchenden Baum bezeichnet man als *Pruning*.

**Frage**

Wo und wie würdest Du einen entsprechenden Teilabbruch der Suche in Deine Lösung [der Rucksack-Aufgabe](#task_knapsack) einbauen?

**Lösung**

Sobald der Rucksack zu schwer ist, braucht `pack` nichts mehr zu tun. Am einfachsten lässt sich das zu Beginn der Methode prüfen, zusammen mit dem Basisfall:

``` rouge highlight nowrap
private void pack(int i) {
    if (i == weights.length) {
        ...                                 // evaluate combination as before
    } else if (currWeight <= maxWeight) {   // too heavy: skip whole subtree
        pack(i + 1);
        loadItem(i);
        pack(i + 1);
        unloadItem(i);
    }
}
```

Die Überschreitung wird erst erkannt, nachdem der Gegenstand eingepackt und `pack(i + 1)` aufgerufen wurde. Ab dort werden aber keine weiteren Gegenstände mehr ausprobiert.

Alternativ kann schon vor dem Einpacken geprüft werden, ob der Gegenstand noch Platz hat:

``` rouge highlight nowrap
    } else {
        pack(i + 1);
        if (currWeight + weights[i] <= maxWeight) {
            loadItem(i);
            pack(i + 1);
            unloadItem(i);
        }
    }
```

So wird der Rucksack nie zu schwer und die Gewichtsprüfung im Basisfall ist überflüssig.

Um einen *Baum von Möglichkeiten* abzusuchen, wobei die Verzweigungen jeweils durch eine zu fällende Entscheidung entstehen, eignet sich ein rekursives Programm dann, wenn diese Entscheidungen immer gleicher Art sind.

*Pruning* bedeutet, bei Entscheidungen, die zur Folge haben, dass dann das Ziel der Suche als Ganzes nicht mehr erfüllt werden kann, die weiteren nachgelagerten Entscheidungsmöglichkeiten nicht mehr in Betracht gezogen werden. Es wird also der entsprechende *Teilbaum* von der weiteren Suche ausgeschlossen. Stattdessen wird sofort zu einer Alternative der eben gefällten Entscheidung gewechselt.

Dieser Ausschluss ganzer Teilbäume kann den Laufzeitaufwand deutlich spürbar reduzieren bzw. das Lösungsverfahren überhaupt erst praktikabel machen.

Du könntest auch noch einen Schritt weitergehen und neben der Prüfung des Rucksack-Gewichts eine *zweite Pruning-Regel* einführen: Die Suche soll auch dann abbrechen, wenn ein Teilbaum zwar gültige Lösungen enthält, aber keine, die *besser sein kann als die beste bisher gefundene*.

Dazu braucht es eine *obere Schranke* (englisch *bound*) für den Wert, der in einem Teilbaum noch erreichbar ist.

Eine einfache obere Schranke für den noch erreichbaren Rucksackwert ist der aktuelle Wert plus die Werte *aller* noch nicht entschiedenen Gegenstände, die *einzeln* noch ins Restgewicht passen. Das zu prüfen ist allerdings ein \\(O(n)\\)-Schritt bei jedem Aufruf von `pack`.

Im Beispiel: Ist ● eingepackt, bleibt noch ein Restgewicht von 2. Kein weiterer Gegenstand passt, die Schranke ist also 70. Da zu diesem Zeitpunkt bereits die Kombination ▲■ mit Wert 78 gefunden wurde, kann der ganze Teilbaum unter ● sofort übersprungen werden.

Wird nicht nur *irgendeine Lösung* gesucht, sondern eine *optimale Lösung*, wie der maximale Wert beim Rucksack-Problem, kann man *Pruning* einsetzen, um Teilbäume abzuschneiden, sobald erkennbar ist, dass darin keine *bessere* Lösung als die bereits bekannte mehr erreichbar ist.

Dann spricht man auch von *Branch-and-Bound*-Verfahren.

Probiere das in der [Basisaufgabe](basisaufgaben.html#_branch_and_bound_beim_rucksack_problem) zu Branch and Bound aus.

#### 5.5. Backtracking

Wird nur eine einzige Lösung gesucht und *Pruning* benutzt, sobald erkennbar ist, dass eine Entscheidung eine Lösung verhindert, sodass man diese Entscheidung *zurücknehmen* muss, spricht man auch von *Backtracking*.

Wenn Du schon einmal ein anspruchsvolles Sudoku gelöst hast, wirst Du das schon selbst ausprobiert haben. Bei solchen anspruchsvollen Rätseln kann man meist nicht für alle Felder eindeutig erkennen, welche Werte sie enthalten müssen. Stattdessen entsteht irgendwann eine Situation, wie sie [Abbildung 11](#fig:sudoku_1) zeigt. Die schwarzen Zahlen sind die Vorgabe des Rätsels, die roten Zahlen konnten eindeutig ergänzt werden. In den Feldern, in denen mehrere kleine Zahlen stehen, erscheinen alle diese Zahlen möglich.



Abbildung 11. **Sudoku, nachdem alle fix erschliessbaren Felder gefüllt wurden (schwarz: Originalrätsel, rot: erschlossene Zahlen)**

In einer solchen Situation bleibt Dir nichts anderes übrig, als einen Versuch zu starten und in einem der Felder einen möglichen Wert auszuprobieren. [Abbildung 12](#fig:sudoku_2) zeigt, was passiert, wenn Du in der obersten Reihe im sechsten Feld der 1 den Vorzug gibst. Nachdem Du konsequent daraus ableitbar weitere Felder gefüllt hast, bleibt für ein Feld kein möglicher Wert mehr übrig. Das Rätsel ist so nicht lösbar. In der Mathematik würdest Du das einen *Beweis durch Widerspruch* nennen.



Abbildung 12. **Widerspruch nach Annahme, dass das sechste Feld in oberster Reihe 1 enthält.**

Damit weisst Du, dass im sechsten Feld in der obersten Reihe keine 1 stehen darf. Du kannst also die alternative Zahl 5 einsetzen. Vorher musst Du aber in allen Feldern, in denen Du aufgrund Deiner Annahme einen Wert eingesetzt hattest, den vorherigen Zustand wieder herstellen. So wie Du nach Deiner Annahme Schritt für Schritt Zahlen für Felder abgeleitet hast, musst Du jetzt beim *Zurückgehen* die vorherigen Werte wieder restaurieren. Das riecht nach einem rekursiven Programm: Wie beim [Rucksack-Problem](#sec_knapsack) muss erst eine Entscheidung getroffen, dann das restliche Rätsel vervollständigt werden, und anschliessend (vielleicht) wieder der vorherige Zustand hergestellt werden.

[Abbildung 13](#fig:sudoku_3) zeigt die tatsächliche Lösung des Rätsels.



Abbildung 13. **Fertig gelöstes Sudoku**

In den Vertiefungsaufgaben kannst Du das ausprobieren und einen ganzen Sudoku-Solver auf der Basis von Backtracking programmieren.

---

# W09-Rekursion-Backtracking – Basisaufgaben

## [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w09-rekursion-backtracking/basisaufgaben.html)

[**](basisaufgaben.pdf)

### 1\. Umformungsaufgaben

Schreibe die folgenden Programme in eine rekursive Form um.

Aufgabe 1

``` rouge highlight nowrap
public int[] addArr(int[] a, int[] b) {
    assert a.length == b.length : "length of a and b has to match";

    int[] c = new int[a.length];
    for (int i = 0; i < a.length; ++i) {
        c[i] = a[i] + b[i];
    }

    return c;
}
```

**Lösung 1**

``` rouge highlight nowrap
public int[] addArr(int[] a, int[] b) {
    assert a.length == b.length : "length of a and b has to match";

    int[] c = new int[a.length];
    addRec(a, b, c, 0);
    return c;
}

private void addRec(int[] a, int[] b, int[] c, int i) {
    if (i == a.length) {
        return;
    } else {
        c[i] = a[i] + b[i];
        addRec(a, b, c, i + 1);
    }
}
```

oder kurz

``` rouge highlight nowrap
private void addRec(int[] a, int[] b, int[] c, int i) {
    if (i < a.length) {
        c[i] = a[i] + b[i];
        addRec(a, b, c, i + 1);
    }
}
```

Aufgabe 2

``` rouge highlight nowrap
public int findMax(int[] a) {
    int max = Integer.MIN_VALUE;
    for (int i = 0; i < a.length; i++) {
        if (a[i] > max) {
            max = a[i];
        }
    }
    return max;
}
```

**Lösung 2**

``` rouge highlight nowrap
public int findMax(int[] a) {
    return findMaxRec(a, 0, Integer.MIN_VALUE);
}

private int findMaxRec(int[] a, int i, int max) {
    if (i == a.length) {
        return max;
    } else {
        return findMaxRec(a, i + 1, Math.max(max, a[i]));
    }
}
```

oder mit einem echt rekursiv gedachten Lösungsansatz:  
*Der maximale Wert in `a` bis und mit Index `i` ist  
das Maximum von `a[i]` und  
dem maximalen Wert in `a` bis und mit Index `i - 1`.*

``` rouge highlight nowrap
public int findMax(int[] a) {
    return a.length > 0 ? findMaxRec(a, a.length - 1) : Integer.MIN_VALUE;
}

private int findMaxRec(int[] a, int i) {
    if (i == 0) {
        return a[0];
    } else {
        return Math.max(a[i], findMaxRec(a, i - 1));
    }
}
```

Aufgabe 3

``` rouge highlight nowrap
public String reverse(String s) {
    String res = "";
    for (int i = s.length() - 1; i >= 0; i--) {
        res += s.charAt(i);
    }
    return res;
}
```

**Lösung 3**

``` rouge highlight nowrap
public String reverse(String s) {
    return reverseRec(s, s.length() - 1, "");
}

private String reverseRec(String s, int i, String res) {
    if (i < 0) {
        return res;
    } else {
        res += s.charAt(i);
        return reverseRec(s, i - 1, res);
    }
}
```

oder mit einem echt rekursiv gedachten Lösungsansatz:  
*Der umgekehrte String in `s` ab Index `i` ist  
der umgekehrte String in `s` ab Index `i + 1`  
konkateniert mit dem Zeichen `s[i]`.*

``` rouge highlight nowrap
public String reverse(String s) {
    return reverseRec(s, 0);
}

private String reverseRec(String s, int i) {
    if (i == s.length()) {
        return "";
    } else {
        return reverseRec(s, i + 1) + s.charAt(i);
    }
}
```

### 2\. Stack untersuchen

Zu der iterativen Version aus der [Aufgabe 3](#aufgabe::3) gibt Dir jede anständige IDE den Hinweis: **String concatenation += in a loop**. Was bedeutet das?

Verwende den [Java Visualizer](https://cscircles.cemc.uwaterloo.ca/java_visualize) für diese Aufgabe. Wähle dazu dort die Option «*Show String/Integer/etc objects, not just values*»:



<table>
<colgroup>
<col style="width: 50%" />
<col style="width: 50%" />
</colgroup>
<tbody>
<tr class="odd">
<td><em></em></td>
<td><div class="paragraph">
<p>Der Java Visualizer verwendet eine ältere Java-Version und braucht deswegen ein vollständiges Programm mit einer Klasse und einer klassischen <code>main</code>-Methode. Füge die zu untersuchende Methode in diese Vorlage ein:</p>
</div>
<div class="listingblock">
<div class="content">
<pre class="rouge highlight nowrap"><code>public class Main {
    public static void main(String[] args) {
        System.out.println(new Main().reverse(&quot;hallo&quot;));
    }

    // insert reverse (and reverseRec) here
}</code></pre>
</div>
</div></td>
</tr>
</tbody>
</table>

1.  Kopiere zunächst die iterative Programm-Version in den Java Visualizer und lasse das Programm ausführen. Erkennst Du etwas Verdächtiges?

2.  Kopiere nun die rekursive Version in den Java Visualizer und lasse sie ausführen. Erkennst Du jetzt etwas Verdächtiges?

3.  Implementiere je eine iterative und eine rekursive Version, die von diesem Problem nicht betroffen sind.

**Lösung**

1.  Nein 😇

2.  Da Strings unveränderlich (*immutable*) sind, wird bei jeder Konkatenation ein neues String-Objekt erzeugt. Im Java Visualizer siehst Du deutlich, dass jeder Aufruf von `reverseRec` seinen eigenen String `res` festhält. Bis der Basisfall erreicht ist, existieren gleichzeitig \\(n+1\\) Strings, wenn \\(n\\) die Länge des ursprünglichen Strings ist.
    
    Für einen Aufruf mit `"hallo"` erhältst Du:  
    `""`  
    `"o"`  
    `"ol"`  
    `"oll"`  
    `"olla"`  
    `"ollah"`
    
    Diese Strings sind zusammen \\(0 + 1 + \\ldots + n\\) Zeichen lang. Das entspricht einem Speicherbedarf in \\(O(n^2)\\).
    
    In der iterativen Version werden dieselben Strings ebenfalls erzeugt. Der Visualizer zeigt sie aber nicht, weil `res` jeweils mit dem neuen String überschrieben wird und der alte nicht mehr gebraucht wird. Gleichzeitig im Speicher sind dort also nur wenige Strings. Das Problem ist hier die Laufzeit: Bei jeder Konkatenation werden alle bisherigen Zeichen kopiert, insgesamt also \\(O(n^2)\\) Zeichen. Genau davor warnt die IDE. Für kurze Strings sagt die asymptotische Komplexität allerdings wenig über die tatsächliche Laufzeit aus.

3.  Du kannst anstelle der String-Variablen den Typ `StringBuilder` verwenden, oder ein `char[]` in geeigneter Länge.

Iterative Version

``` rouge highlight nowrap
public String reverse(String s) {
    StringBuilder res = new StringBuilder();
    for (int i = s.length() - 1; i >= 0; i--) {
        res.append(s.charAt(i));
    }
    return res.toString();
}
```

Rekursive Version

``` rouge highlight nowrap
public String reverse(String s) {
    StringBuilder res = new StringBuilder();
    reverseRec(s, s.length() - 1, res);
    return res.toString();
}

private void reverseRec(String s, int i, StringBuilder res) {
    if (i >= 0) {
        res.append(s.charAt(i));
        reverseRec(s, i - 1, res);
    }
}
```

### 3\. Branch and Bound beim Rucksack-Problem

Im Lernprogramm hast Du das Rucksack-Problem kennengelernt. In der Beispielaufgabe war aus vier Gegenständen die wertvollste Kombination mit einem Gesamtgewicht von höchstens 9 zu finden.

Hier nochmals die Tabelle aus dem Lernprogramm:

| Gegenstand | Index i | Gewicht \\(g\_i\\) | Wert \\(w\_i\\) |
| ---------- | ------- | ------------------ | --------------- |
| ●          | 0       | 7                  | 70              |
| ▲          | 1       | 6                  | 54              |
| ◆          | 2       | 5                  | 50              |
| ■          | 3       | 3                  | 24              |

Als Teil des Lernprogramms hast Du einen *Brute-Force-Ansatz* implementiert. Dabei wurden *alle* möglichen Kombinationen von Gegenständen abgesucht.

In einer weiteren Frage hast Du überlegt, wie Du diesen Ansatz mit *Pruning* bei zu schwer gewordenem Rucksack verfeinern kannst. Wenn Du das noch nicht gemacht hast, erweitere Dein ursprüngliches Programm damit.

Programmiere nun eine weitere Variante mit der im Lernprogramm beschriebenen [*Pruning*-Regel für *Branch and Bound*](lernprogramm.html#branch_and_bound).

Für die Berechnung des jeweils aktuellen *Bounds* programmierst Du am besten eine eigene Methode `int bound(int i)`.

**Lösung**

``` rouge highlight nowrap
// task description
private int[] weights = {7, 6, 5, 3};
private int[] values = {70, 54, 50, 24};
private int maxWeight = 9;

// knapsack state
private int currWeight = 0;
private int currValue = 0;
private int maxValue = 0;

void main() {
    IO.println(maxValue());
}

private int maxValue() {            // Fassade
    currWeight = 0;                 // Knapsack init
    currValue = 0;
    maxValue = 0;
    pack(0);                        // start recursion with item 0
    return maxValue;
}

private void pack(int i) {          // decide on item i
    if (i == weights.length) {      // everything decided, evaluate combination
        if (currWeight <= maxWeight && currValue > maxValue) {
            maxValue = currValue;
        }
    } else if (currWeight <= maxWeight && bound(i) > maxValue) {
        pack(i + 1);
        loadItem(i);
        pack(i + 1);
        unloadItem(i);
    }
}

private void loadItem(int i) {
    currWeight = currWeight + weights[i];
    currValue = currValue + values[i];
}

private void unloadItem(int i) {
    currWeight = currWeight - weights[i];
    currValue = currValue - values[i];
}

private int bound(int i) {
    int value = currValue;
    for (int j = i; j < weights.length; j++) {
        if (currWeight + weights[j] <= maxWeight) {
            value += values[j];
        }
    }
    return value;
}
```

---

# W09-Rekursion-Backtracking – Vertiefungsaufgaben

## [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w09-rekursion-backtracking/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

### 1\. Türme von Hanoi

*Türme von Hanoi* ist eine klassische Aufgabe, um einen rekursiven Lösungsansatz zu studieren.

Es gibt drei Stapel (im Bild Stäbe): *A*, *B* und *C*. Auf dem Stapel *A* liegen `n` Scheiben, die von unten nach oben immer kleiner werden. Ziel ist es, alle Scheiben von *A* nach *C* zu bewegen — unter Verwendung von *B* als Hilfsstapelplatz.

Dabei gelten diese Regeln:

  - Es darf immer nur eine Scheibe gleichzeitig bewegt werden.

  - Es darf nur die oberste Scheibe eines Stapels bewegt werden.

  - Es darf nie eine grössere Scheibe auf einer kleineren liegen.



Überlege Dir zunächst einen *rekursiven Lösungsansatz* bevor Du anfängst zu programmieren. Vielleicht helfen Dir dabei diese Anregungen:

1.  Die Aufgabe ist einfach lösbar, wenn `n`=1, also der zu verschiebende "Stapel" nur aus einer Scheibe besteht. Wie würdest Du die auszuführenden Tätigkeiten dann beschreiben?

2.  Betrachte nun die Situation für eine beliebige Anzahl von Scheiben. Irgendwann muss einmal die grösste und unterste Scheibe bewegt werden. Vergleiche das mit Deinen Überlegungen für den Fall `n`=1. Unter welcher Vorbedingung lassen sich diese beiden Situationen direkt vergleichen?

3.  Dein Ziel ist es, eine Methode zu haben, die `n` Scheiben von einem *Start-Stapel* auf einen *Ziel-Stapel* unter Verwendung eines *Hilfs-Stapels* umplatziert. Wie könnte das funktionieren? (Denke an das Konzept *Rekursion*\!)

Wenn Du einen kurzen Lösungsansatz gefunden hast, der Dich überzeugt, kannst Du Deine Lösung mit diesen beiden Klassen programmieren.

Klasse `Tower`: Objekte repräsentieren je einen Stapel und sichern die Regeln

``` rouge highlight nowrap
import java.util.Stack;

class Tower {
    private Stack<Integer> stack;
    public String name;

    public Tower(String name) {
        stack = new Stack<>();
        this.name = name;
    }

    public void push(int i) {
        if (!stack.empty() && (stack.peek() <= i)) {
            throw new IllegalStateException("rule broken!");    // rule check
        }
        stack.push(i);
    }

    public int pop() {
        return stack.pop();
    }

    @Override
    public String toString() {
        return name + ": " + stack;
    }
}
```

Klasse `TowersOfHanoi`: Aufrufbare Klasse. Programmiere Deine Lösung in der Methode `hanoi`.

``` rouge highlight nowrap
public class TowersOfHanoi {
    Tower[] towers = new Tower[3];

    void main() {
        towers[0] = new Tower("A");
        towers[1] = new Tower("B");
        towers[2] = new Tower("C");

        int n = 5; // Anzahl der Scheiben
        for (int i = 0; i < n; ++i) {
            towers[0].push(n - i);
        }

        IO.println("Before the algorithm");
        printState();

        // size, A, C, B
        hanoi(n, towers[0], towers[2], towers[1]);

        IO.println("After the algorithm");
        printState();
    }

    public void hanoi(int n, Tower from, Tower to, Tower helper) {
        // TODO: implement
    }

    public void printState() {           // use this function to see the current state
        IO.println(towers[0]);
        IO.println(towers[1]);
        IO.println(towers[2]);
        IO.println("-------------------");
    }
}
```

### 2\. Mergesort Top-Down

Programmiere ein rekursives *Top-Down*-Verfahren von Mergesort, das so abläuft, wie im Abschnitt [Motivation](lernprogramm.html#_motivation) im Lernprogramm beschrieben. Ergänze dazu zur Rekapitulation dieses Bild:



In Woche 2 hast Du bereits eine `merge`-Methode programmiert, die Du für diese Aufgabe unverändert verwenden kannst, und eventuell auch Bottom-Up-Mergesort. Da das Verhalten der beiden Varianten von *Mergesort* von aussen betrachtet identisch ist, kannst Du das Programmierprojekt aus Woche 2 und auch die Tests darin wiederverwenden. Du findest den Link darauf auf der [Index-Seite von Woche 2](../w02-dekomposition_und_invarianten/index.html).

1.  Analysiere die Speicher- und Laufzeitkomplexität von Mergesort.

2.  Mini-Challenge: Kommst Du auf ein smartes Verfahren, um den aufgewendeten Zusatzspeicher auf die Hälfte zu verkleinern?

### 3\. Rekursive Figuren zeichnen

In dieser Aufgabe geht es darum, rekursiv Figuren zu zeichnen. Es gibt diese sogenannten [Fraktale](https://de.wikipedia.org/wiki/Fraktal) in allen möglichen Formen.

Ziel ist es, folgende Formen zu zeichnen:



Im Package ….fractal in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation.

1.  Schaue Dir zunächst die Klasse `Fractal` an und mache Dich vertraut mit dem Code in der `main`-Methode.

2.  Implementiere die beiden `draw`-Methoden in den Klassen `Boxes` und `Triangles`. Die Fassade für beide Implementationen ist bereits mit Werten, welche auf eine Fenstergrösse von 800 × 800 Pixel passen, vorgegeben. Falls Du die Fenstergrösse verändern möchtest, denke daran, diese Werte auch anzupassen.

### 4\. Knapsack: n gleiche Gegenstände zur Auswahl

Im Lernmaterial hast Du das Rucksack-Problem gesehen und programmiert. Diese Aufgabe ist eine erweiternde Variante davon: Jeder Gegenstand ist nicht nur einmal, sondern in `n` Exemplaren vorhanden, kann also auch bis zu `n`-mal eingepackt werden.

Im Package ….knapsack in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation.

In welche Komplexitätsklasse fällt diese Variante des Knapsack-Problems?

### 5\. Sudoku

In der letzten Vertiefungsaufgabe geht es darum, ein Sudoku mit einem Backtracking-Algorithmus zu lösen.

Im Package ….sudoku in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation.



1.  Falls Du Sudoku nicht kennst, mach Dich vertraut mit den [Regeln](https://sudoku.com/de/wie-man-spielt/sudoku-regeln-fur-komplette-anfanger/)

2.  Implementiere die Methode `solved` in ….sudoku/solver/SudokuSolverImpl.java

3.  Überlege Dir, wie Du statt das Sudoku "nur" zu lösen, die Anzahl Lösungen zählen kannst.

4.  Implementiere Deine Überlegungen in der Methode `nofSolutions`.


# W10-Polymorphie-Interfaces – Uebersicht

## [Woche 10: Polymorphie & Interfaces](https://prog1.pages.fhnw.ch/2026hs/docs/w10-polymorphie-und-interfaces/)

[**](index.pdf)

In dieser Woche steigst Du in den dritten und letzten Bogen des Moduls ein: *gemeinsam Lösungen programmieren*. Du lernst die Bedeutung von *Schnittstellen* für die Arbeitsteilung beim Programmieren und wie Du solche in Java (und anderen Programmiersprachen🦆) am besten umsetzt. Dabei erfährst Du auch die Bedeutung von *Polymorphie*, ein zentrales Konzept der objektorientierten Programmierung.

### Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ verstehen, wie Schnittstellen im Allgemeinen die Arbeitsteilung bei der Software-Entwicklung unterstützen und in welchen Situationen Arbeitsteilung auftritt.

  - …​ das Prinzip von *Duck-Typing* einiger Programmiersprachen wie *Python* verstehen und die Unterschiede zu statischen Typsystemen wie bei *Java* erläutern können.

  - …​ Interfaces als Sprachkonstrukte verstehen und zur Umsetzung von Arbeitsteilung, Polymorphismus und Erweiterungsszenarien nutzen.

  - …​ die wichtigsten Interfaces des Java Collection Frameworks kennen und Dich bei Bedarf in der Dokumentation über die dazugehörigen Pre- und Postconditions informieren.

### Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

3.  Diskussion von Lösungsansätzen zur [Vertiefungsaufgabe "Swiss Map"](vertiefungsaufgaben.html#swiss-map)

### Zusätzliches Material

[Java-Projekt *Polymorphism and Interfaces* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/08b159e1-322f-4a32-b34b-0dd456d17a55/accept)

---

# W10-Polymorphie-Interfaces – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w10-polymorphie-und-interfaces/lernprogramm.html)

[**](lernprogramm.pdf)

### 1\. Motivation

In dieser Woche starten wir mit dem dritten und letzten Bogen des Moduls: *gemeinsam Lösungen programmieren*. Betrachte dazu folgendes Bild, das die Grössen der Softwaresysteme visualisiert, welche involviert sind, wenn Du diesen Text auf der Unterrichtsseite liest:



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

#### Diskussion: Softwaregrösse für Menschen & KI

Machen wir kurz einen Schritt zurück: Wäre es in der heutigen Zeit nicht vielleicht doch möglich, dass eine einzige Person – mit modernen Hilfsmitteln – einen kompletten Browser oder ein ganzes Betriebssystem wie Android entwickelt? KI-Agenten generieren doch Code um ein Vielfaches schneller als Menschen?

Mach Dir dazu kurz Gedanken oder (wenn verfügbar) diskutiere mit Deinen Mitstudierenden.

#### 1.1. Komplexität & Information Hiding

Vielleicht bist Du auf folgenden Gedanken gestossen: Der einschränkende Faktor beim Entwickeln eines grossen Softwaresystems ist nicht per se die Geschwindigkeit, mit der Code geschrieben oder generiert wird, sondern das *Verständnis* des Systems. Oder anders gesagt: Das Problem ist nicht der Umfang der Software, sondern die *Komplexität* (die aber natürlich vom Umfang abhängt). Wenn die Komplexität das Verständnis übersteigt, dann können keine sinnvollen Änderungen oder Erweiterungen mehr vorgenommen werden, egal wie schnell man «tippen» kann.

Kein Mensch kann beliebig viele Details aufs Mal im Kopf haben. Und bei generativer KI ist es genau das Gleiche: KI-Modelle haben ein sogenanntes [*Kontextfenster*](https://www.ibm.com/think/topics/context-window), also eine maximale Menge an Information, die sie gleichzeitig berücksichtigen können. Die Grösse des Kontextfensters ist zwar in den letzten Jahren stark gewachsen und beträgt mittlerweile mehrere Zehntausend, Hunderttausend oder sogar Millionen *Tokens* (Worte oder Wortteile). Aber der Kontext ist begrenzt und grössere Kontextfenster sind mit höheren Kosten und [niedrigerer Genauigkeit](https://arxiv.org/abs/2307.03172) verbunden.

Das bedeutet: Ob mit oder ohne KI, die Aufteilung eines Softwaresystems muss so gemacht werden, dass die Arbeit in einem Teil des Systems *nicht das Verständnis des ganzen Rests* voraussetzt. Stattdessen müssen die verschiedenen Teile so gestaltet werden, dass sie möglichst viel Komplexität verbergen und von aussen gesehen nur eine relativ kleine «Oberfläche» haben, die man verstehen muss, um damit interagieren zu können. Dieses Prinzip heisst *Information Hiding*.

Eine Art von Information Hiding kennst Du schon: Datenkapselung. Du erinnerst Dich vielleicht an folgende Analogie aus [Woche 4](../w04-objekte-verbinden-kapseln/lernprogramm.html#encapsulation):



Der interne Aufbau einer Klasse (des Radios) ist `private`, nur eine ausgewählte Menge von Methoden (Knöpfe, Schalter, etc.) sind `public`. Als «Client» der Klasse (des Radios) musst Du nur das von aussen sichtbare Verhalten der `public`-Methoden verstehen, um mit dem Objekt interagieren zu können, die restliche Komplexität braucht Dich nicht zu kümmern.

#### 1.2. Arbeitsteilung mittels Schnittstellen

Der Schlüssel zum Bauen von komplexen Softwaresystemen ist also die Aufteilung in verschiedene *Komponenten* und die Trennung der «Oberfläche» und dem «Inhalt» einer Komponente. Oder in Fachbegriffen: Die Trennung von *Schnittstelle* und *Implementation*. Die Schnittstelle definiert, welche Interaktionsmöglichkeiten eine Komponente bietet, die Implementation definiert, wie die (eine Seite der) Interaktion umgesetzt wird.

Der Begriff «Schnittstelle» ist treffend: An einer solchen Stelle wird das System in zwei Teile «geschnitten». Wenn der Schnitt sauber gemacht ist, entstehen dadurch *zwei* Oberflächen, die aufeinander passen:



Und wie beim Schneiden eines physischen Objekts entstehen je nach Schnitt grössere oder kleinere Oberflächen. Beim Schneiden von Softwaresystemen möchte man grundsätzlich möglichst kleine Oberflächen, denn damit minimiert man die Komplexität, welche die andere Seite verstehen muss:



Die Analogie mit dem Schneiden von physischen Objekten hat aber einen Haken: Beim arbeitsteiligen Entwickeln von Software muss der Schnitt gemacht werden, *bevor das System fertig ist*, ansonsten wäre die Arbeit ja schon erledigt (zumindest zum Teil). Bei der Softwareentwicklung ist es also nicht so, dass man ein fertiges «Ding» schneiden kann und dadurch *automatisch* zwei Teile erhält, die aufeinander passen. Stattdessen beginnt man oft auf zwei Seiten zu bauen und *muss darauf hinarbeiten*, dass die beiden fertigen Teile am Schluss aufeinander passen:



Das ist ähnlich wie beim Bau eines Tunnels: Man beginnt von beiden Seiten zu bohren und die Ingenieurinnen und Ingenieure sind dafür verantwortlich, dass man sich in der Mitte trifft.

Arbeitsteilung in der Softwareentwicklung bringt (unter anderem) folgende Herausforderungen mit sich:

1.  Verschiedene Parteien müssen sich auf Schnittstellen einigen.

2.  Schnittstellen müssen präzise definiert sein, damit beide Parteien sie gleich verstehen. Die höchstmögliche Präzision wird durch *formale* Definitionen erreicht, aber solche sind nicht immer möglich oder praktikabel.

3.  Je nach Arbeitsteilung wird zuerst an der einen oder der anderen Seite von einer Schnittstelle oder an beiden Seiten gleichzeitig gearbeitet.

Betrachte als konkretes Beispiel die Übung mit der [SortDemo](../w02-dekomposition_und_invarianten/vertiefungsaufgaben.html#sort-demo) aus Woche 2. Dort haben die Dozierenden ein Programm zur Visualisierung von Sortieralgorithmen entwickelt, und Du hast verschiedene Sortieralgorithmen implementiert. Das ist auch eine Art von Arbeitsteilung, wenn auch mit anderer Motivation. Die beiden Komponenten interagieren über eine Schnittstelle, die sich wie folgt illustrieren lässt:



Ein wichtiger Teil einer Schnittstelle sind die Operationen, die auf beiden Seiten der Schnittstelle zur Verfügung stehen; in diesem Fall können wir das als Sammlung von Methodensignaturen darstellen. Zur Schnittstelle gehören aber nicht nur Signaturen, d. h. Namen und Typinformationen, sondern auch Beschreibungen vom *Verhalten* der Methoden. Zum Beispiel musstest Du beim Schreiben der Sortieralgorithmen wissen, was gültige Argumente für `less` und `swap` sind (`0` bis `size() - 1`).

Um den Überblick über verschiedene Aufrufe zu bekommen, hilft es oft ein einfaches Sequenzdiagramm aufzuzeichnen. Für das SortDemo könnte das so aussehen:



Du kannst Dir Softwareschnittstellen ziemlich genau so vorstellen wie physische Schnittstellen wie USB oder HDMI:



Verschiedene Gerätehersteller einigen sich auf einen Standard, zum Beispiel den [HDMI-Standard](https://de.wikipedia.org/wiki/High_Definition_Multimedia_Interface#Geschichte). Anschliessend (nachher\!) können sie Geräte bauen, die miteinander kompatibel sind, ohne dass sie wissen müssen, wie die Geräte der anderen Hersteller intern funktionieren. Sie müssen diesen anderen Hersteller nicht einmal kennen.

Dieses Thema wird uns für den Rest des Semesters beschäftigen. Heute lernst Du in einem ersten Schritt, wie Du die Trennung von Schnittstelle und Implementation im Kleinen umsetzt. Insbesondere lernst Du, wie Du mittels Java-*Interfaces* eine Komponente so programmierst, dass sie mit Objekten von unterschiedlichsten Klassen arbeiten kann. Eine solche «Mehrfachverwendung» wird häufig benötigt, so auch bei der SortDemo-Übung, wo die Visualisierung mit beliebigen Sortieralgorithmen funktioniert, die sich alleine mit Vergleichen und Vertauschen zweier Elemente formulieren lassen.

### 2\. Über Schnittstellen nachdenken

Um die Denkweise hinter Schnittstellen zu üben, betrachte als Erstes zwei Programmierprobleme, die in zwei durch eine Schnittstelle getrennte Komponenten aufgeteilt werden sollen.

#### Übung: Maps-Applikation

In einer *Google-Maps*-ähnlichen Applikation sollen verschiedene *Features* auf einer Karte angezeigt werden. Features sind zum Beispiel Städte, Seen oder Berge. Wenn man mit der Maus über ein Feature fährt, sollen zusätzliche Informationen angezeigt werden (z. B. Name, Höhe, Einwohnerzahl, etc.) und die Darstellung kann sich ändern:



Die Applikation soll zum einen aus einer GUI-Bibliothek bestehen, welche grundlegende Zeichenbefehle bereitstellt und sich um das Handling von Input-Events kümmert. Zum andern soll die konkrete Darstellung und das genaue Verhalten der verschiedenen Features aber getrennt von der GUI-Bibliothek implementiert werden. Insbesondere sollen neue Feature-Typen hinzugefügt werden können, ohne dass die GUI-Bibliothek geändert werden muss:



Entwerfe eine Schnittstelle zwischen der GUI-Bibliothek und den Feature-Objekten. Überlege konkret auf der Ebene von Methoden: Welche Methoden muss die GUI-Bibliothek auf den Feature-Objekten aufrufen können und umgekehrt? Welche Parameter und Rückgabetypen haben diese Methoden und gibt es spezielle [Pre- oder Postconditions](../w04-objekte-verbinden-kapseln/lernprogramm.html#pre-postconditions), die beachtet werden müssen?

Du erkennst hier wiederkehrende Elemente beim Software-Entwurf:

1.  Überlege, aus welchen Bestandteilen Dein Programm bestehen soll oder in welche es sich zerlegen lässt. Oft geben Anwendungsszenarien oder eine Aufteilung auf ganz verschiedene Entwicklungsorganisationen hier Hinweise.

2.  Überlege und beschreibe, wofür die einzelnen Bestandteile zuständig oder verantwortlich sein sollen.

3.  Überlege, wie die Bestandteile zusammenarbeiten müssen, um *gemeinsam* die Aufgabe des Programms zu erfüllen. Welche Bestandteile müssen wann, welche anderen aktivieren? Welche Informationen müssen sie dabei mitgeben? Welche Resultate müssen dabei herauskommen?
    
    Notiere dafür geeignete Methoden-Aufrufe.

#### Übung: Parking-System

In einer Software für Parkhäuser sollen verschiedene Typen von Parkkarten abgebildet werden. Die verschiedenen Parkkartentypen entsprechen unterschiedlichen Preismodellen. Zum Beispiel gibt es Einzelkarten, mit welchen man einfach einen bestimmten Tarif pro Minute bezahlt. Bei Gruppenkarten, die von mehreren Personen geteilt werden können, wird auch pro Minute bezahlt, aber der Tarif ist höher, abhängig von der Anzahl Personen. Abos erlauben unbegrenztes Parkieren für einen fixen Monatsbetrag.

Die Software soll aus einer Klasse `ParkingSystem` bestehen, welche die Verwaltung der Parkkarten übernimmt und immer am Ende eines Monats den Gesamtumsatz berechnet. Die Preisberechnung der verschiedenen Parkkartentypen soll aber getrennt von `ParkingSystem` implementiert werden, sodass neue Parkkartentypen hinzugefügt werden können, ohne dass `ParkingSystem` geändert werden muss:



Entwerfe auch für diese Software eine Schnittstelle zwischen `ParkingSystem` und den Parkkarten-Objekten.

### 3\. Polymorphie & Interfaces

#### 3.1. Trennung von Schnittstelle und Implementation programmieren?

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

#### 3.2. Duck-Typing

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

#### 3.3. Objekte, Klassen, Typen & Mengen

Du kannst das Problem auch aus folgender Perspektive betrachten: Ein Typ definiert eine *Menge* von möglichen Werten oder Objekten. Als Menge betrachtet enthält der Typ `int` zum Beispiel alle ganzen Zahlen im Bereich von -2'147'483'648 bis und mit 2'147'483'647. Der Typ `boolean` beinhaltet genau zwei Werte: `true` und `false`. Die Klasse `String` definiert eine unendliche Menge von Objekten, die Zeichenketten repräsentieren:



Auch wenn Du selbst eine Klasse programmierst, z. B. `ParkingCard`, definierst Du damit eine Menge von möglichen Objekten, die den Typ `ParkingCard` haben, nämlich alle Objekte, die mit `new ParkingCard(…)` erzeugt werden:



Das Problem ist nun, dass alle diese Typen *disjunkte* Mengen von Objekten definieren; wir kennen keinen Typ, der Objekte von verschiedenen Klassen (also mit unterschiedlichem Verhalten) umfasst. Aber genau das bräuchten wir, um verschiedene Implementationen mit derselben Schnittstelle verwenden zu können. Zum Beispiel müsste der Typ `ParkingCard` Objekte von verschiedenen Parkkarten-Klassen umfassen können, z. B. `IndividualCard`, `GroupCard` und `FlatRateCard`:



Wenn ein Typ verschiedene Objekte mit unterschiedlichem Verhalten umfasst, bzw. wenn eine Variable wie `ParkingCard card` verschiedene solche Objekte speichert, spricht man von *Polymorphie* (griechisch für *Vielgestaltigkeit*).

#### 3.4. Interfaces definieren & implementieren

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



Und noch wichtiger: Du hast jetzt eine explizite Trennung zwischen der Parkkarten-Schnittstelle (dem `ParkingCard`-Interface) und den verschiedenen Parkkarten-Implementationen (den Klassen `IndividualCard`, `FlatRateCard`, etc.). Die Klasse `ParkingSystem` kann programmiert werden, ohne dass die konkreten Parkkarten-Implementationen bekannt sein müssen. Und Parkkarten-Implementationen können programmiert werden, ohne dass die `ParkingSystem`-Klasse bekannt sein muss:



Damit sind wir genau bei der Situation angekommen, die auch für Hardware-Schnittstellen wie HDMI gilt: Verschiedene Parteien brauchen nur die Schnittstelle zu kennen, um kompatible Implementationen zu bauen. Und natürlich spielt es keine Rolle, wie viele verschiedene Implementationen es gibt: An einen Beamer oder einen Bildschirm mit HDMI-Anschluss kannst Du sowohl einen Laptop, eine Spielekonsole oder sonstige HDMI-Geräte anschliessen:



Eine saubere Trennung von Schnittstelle und Implementation hängt also eng mit Polymorphie zusammen.

**🤓 Genau genommen …**

Da HDMI-Kabel auf beiden Seiten den gleichen Stecker haben, könntest Du auf die Idee kommen, dass es sich um eine symmetrische Schnittstelle handelt. Oder sogar, dass Schnittstellen allgemein symmetrisch sind.

Das ist natürlich nicht der Fall: Wenn Du nochmals die Illustration der SortDemo-Schnittstelle anschaust, dann ist sofort klar, dass die beiden Seiten unterschiedliche Operationen bieten:



Bei genauerer Betrachtung gilt das auch für HDMI: Die eine Seite (z. B. der Laptop) stellt Signale zur Verfügung, die andere Seite (z. B. der Bildschirm) empfängt diese Signale und stellt sie dar. Dass HDMI-Kabel symmetrisch sind, ist einfach eine praktische Eigenschaft, die den Anschluss erleichtert; es ändert aber nichts daran, dass es sinnlos ist, zwei Laptops über HDMI zu verbinden.

#### Übung: Parking-System implementieren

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

#### 3.5. Duck-Typing vs. Interfaces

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

#### Übung: Umgang mit Interfaces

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

#### 3.6. Typ-Hierarchien & Polymorphie

Die letzte Übung hat gezeigt, dass die Idee von Interfaces als Schnittstellen zwar prinzipiell einfach ist, aber dass sie im Rahmen eines rigorosen Typsystems einige Konsequenzen hat, die nicht gerade offensichtlich sind. Als Nächstes betrachtest Du deshalb die Beziehung zwischen Interfaces und den Klassen, welche diese Interfaces implementieren, aus einer etwas abstrakteren Perspektive.

Ein Interface und die implementierenden Klassen bilden zusammen eine sogenannte *Typ-Hierarchie*. In einer solchen Hierarchie gibt es *Subtypen* und *Supertypen*. Eine Klasse, die ein Interface implementiert, ist ein *Subtyp* des Interfaces, und das Interface ist ein *Supertyp* der Klasse:



Wenn die Typen in der Hierarchie Dinge aus der realen Welt repräsentieren, dann entspricht die Subtyp-Beziehung einer sogenannten [*«Ist-ein»-Beziehung*](https://en.wikipedia.org/wiki/Is-a). Du kannst zum Beispiel sagen, eine Einzelparkkarte *ist eine* Parkkarte. Und eine Gruppenparkkarte *ist (auch) eine* Parkkarte. Oder ein Apfel *ist ein* essbares Ding (oder kurz: Ein Apfel *ist* essbar).

Solche *«Ist-ein»-Beziehungen* sind in der realen Welt allgegenwärtig. Ein Beispiel aus dem Hochschulumfeld:😉



Mit diesem Verständnis von Sub- und Supertypen verstehst Du vielleicht die Zuweisungsregeln in Java & Co. besser. Sie lassen sich vereinfacht in einem Satz zusammenfassen:

Eine Zuweisung zu einer Variable vom Typ X ist genau dann erlaubt, wenn der zugewiesene Ausdruck den Typ X oder einen Subtyp von X hat.

**🤓 Genau genommen …**

Je nach Definition gilt auch X selbst als Subtyp von X, dann ist der Satz noch einfacher: *Eine Zuweisung zu einer Variable vom Typ X ist genau dann erlaubt, wenn der zugewiesene Ausdruck einen Subtyp von X hat.*

Oder anders gesagt: Zuweisungen sind nur «von unten nach oben» in der Typ-Hierarchie erlaubt, nicht umgekehrt. Betrachte zum Beispiel nochmals das `Essbar`-Interface und die `Apfel`-Klasse aus der letzten Übung:



Jetzt sollte klar sein, weshalb in der letzten Übung die Zuweisung von `new Apfel(…)` zu einer Variable vom Typ `Essbar` erlaubt ist, aber die Zuweisung von einer Variable vom Typ `Essbar` zu einer Variable vom Typ `Apfel` nicht. Das entspricht auch der «Ist-ein»-Logik: Jeder Apfel *ist* essbar (sagen wir mal😜), aber nicht jedes essbare Ding *ist ein* Apfel; es könnte auch eine Birne, ein Brot, ein Birnenbrot (und damit ein Brot?) oder ein Sugus sein.

Typ-Hierarchien müssen übrigens auch in Java nicht nur zweistufig sein (Interface ← Klasse): Ein Interface kann ein anderes Interface *erweitern* und wird damit zu dessen Subtyp.

Ein Interface erweitert ein anderes Interface mit dem Schlüsselwort `extends`:

``` rouge highlight nowrap
public interface Digitalprodukt extends Produkt {
    String downloadLink();
}
```

`Digitalprodukt` umfasst damit alle Methoden von `Produkt` und zusätzlich die Methode `downloadLink`. Eine Klasse, die `Digitalprodukt` implementiert, muss deshalb die Methoden beider Interfaces bereitstellen und ist ein Subtyp von beiden.

#### Übung: Erlaubte Zuweisungen

Überprüfe Dein Verständnis von Typ-Hierarchien kurz. Gegeben sei folgende Typ-Hierarchie:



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

#### 3.7. Polymorphie & dynamische Bindung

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



Wenn der Zielort eines Methodenaufrufs hingegen schon zur Compile-Zeit bekannt ist, dann spricht man von *statischer Bindung*. Das ist (unter anderem) der Fall, wenn eine Methode auf eine Klasse und *nicht auf ein Objekt aufgerufen* wird. Beispiele dafür sind Hilfsmethoden wie `Math.sin(…)` oder `Integer.parseInt(…)`. Bei diesen Methoden ist der Zielort schon zur Compile-Zeit bekannt; schliesslich gibt es nur eine Implementation, eben die in der entsprechenden Klasse.

Methoden, die auf ein Objekt aufgerufen werden (auch wenn der Typ des Ausdrucks kein Interface ist), werden in Java grundsätzlich dynamisch gebunden. Dynamische Bindung ist also quasi der Normalfall, und deshalb musst Du das (eigentlich ziemlich technische) Wort `static` für Methoden verwenden, die auf eine Klasse aufgerufen werden. Bei Attributen wie `HOURLY_RATE` bedeutet `static` übrigens etwas leicht anderes: Das Attribut gehört zur Klasse statt zu einem einzelnen Objekt. Gemeinsam ist beiden Fällen, dass schon zur Compile-Zeit feststeht, worauf zugegriffen wird.

### 4\. Collection-Interfaces

Zum Schluss lernst Du noch einige wichtige Interfaces kennen, welche mit den Collection-Klassen zusammenhängen, die Du in [Woche 6](../w06-listen-sets-maps/lernprogramm.html) und [8](../w08-collections-iteratoren/lernprogramm.html#linked-list) kennengelernt hast. Diese dienen einerseits als weitere Illustration der Konzepte, die Du heute gelernt hast; andererseits werden diese Interfaces so häufig verwendet, dass Du sie auch einfach kennen solltest.

#### 4.1. `List`, `Set` & `Map`

Du kennst bereits die Klassen `ArrayList` und `LinkedList`. Wenn Du die Dokumentation der [beiden](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ArrayList.html) [Klassen](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/LinkedList.html) anschaust, wirst Du feststellen, dass sie viele gleiche Methoden haben, z. B. `add`, `get`, `remove`, `size`, etc. Das ist kein Zufall: Beide Klassen implementieren das gleiche Interface namens `List`, welches diese Methoden vorgibt:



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

#### 4.2. Grenzen von Interfaces

Interfaces ermöglichen Arbeitsteilung und Polymorphie, aber sie können nicht alles festhalten, was zu einer Schnittstelle gehört. Zwei Beispiele dafür lernst Du in diesem Abschnitt kennen.

#### Übung: Langsam wegen Interface?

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

#### Übung: Crash trotz Interface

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

---

# W10-Polymorphie-Interfaces – Basisaufgaben

## [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w10-polymorphie-und-interfaces/basisaufgaben.html)

[**](basisaufgaben.pdf)

### 1\. Klasse vervollständigen

Gegeben sei das Interface `Shape`:

``` rouge highlight nowrap
public interface Shape {
    double area();
    double circumference();
}
```

Eine Klasse `Circle` soll dieses Interface implementieren. Ergänze den Programmtext bei den Platzhaltern `__` (ohne Hilfe einer IDE).

``` rouge highlight nowrap
public class Circle ____ Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public ____() {
        return radius * radius * Math.PI;
    }

    public ____() {
        return radius * 2 * Math.PI;
    }
}
```

**Lösung**

``` rouge highlight nowrap
public class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double area() {
        return radius * radius * Math.PI;
    }

    public double circumference() {
        return radius * 2 * Math.PI;
    }
}
```

### 2\. Interfaces implementieren

Gegeben seien folgende Interfaces:

``` rouge highlight nowrap
public interface Hangable {
    void hangUp();
    void takeDown();
}
```

``` rouge highlight nowrap
public interface Movable {
    void move(double x, double y);
}
```

``` rouge highlight nowrap
public interface Rotatable {
    void rotate(double degrees);
}
```

Folgende Klassen implementieren ein oder mehrere dieser Interfaces. Gib für jede an, ob sie kompiliert, d. h. ob sie alle nötigen Methoden implementiert. Achte auch auf die Parameter.

1.  ``` rouge highlight nowrap
    public class ClothesHanger implements Hangable {
        public void hangUp() {
            IO.println("Clink!");
        }
    }
    ```

2.  ``` rouge highlight nowrap
    public class Picture implements Hangable {
        public void hangUp() {
            IO.println("Nice touch.");
        }
        public void takeDown() {
            IO.println("Doesn't really fit after all...");
        }
    }
    ```

3.  ``` rouge highlight nowrap
    public class OldPhone implements Rotatable {
        public void rotate(double deg) {
            IO.println("Dialing " + (int) (deg / 36));
        }
    }
    ```

4.  ``` rouge highlight nowrap
    public class Car implements Movable, Rotatable {
        public void move() {
            IO.println("That's how we roll.");
        }
        public void rotate(double degrees) {
            if (degrees >= 0) {
                IO.println("Turning left");
            } else {
                IO.println("Turning right");
            }
        }
    }
    ```

**Lösungen**

1.  **Kompiliert nicht:** Methode `takeDown()` fehlt

2.  **Kompiliert**

3.  **Kompiliert**

4.  **Kompiliert nicht:** Die Methode `move(double, double)` fehlt. `move()` ohne Parameter stellt eine separate Methode dar (Overloading).

### 3\. Typ-Hierarchie implementieren

Programmiere eine Typ-Hierarchie für geometrische Formen:



Erstelle ein Interface `Shape` mit Methoden `name`, `area` und `circumference`, dann drei Klassen `Rectangle`, `Circle` und `Triangle`, die `Shape` implementieren. Folgender Client-Code sollte funktionieren:

``` rouge highlight nowrap
Shape[] shapes = {
        new Rectangle(10.0, 5.5),       // width, height
        new Circle(3.0),                // radius
        new Triangle(3.0, 4.0, 5.0)};   // a, b, c

for (Shape s : shapes) {
    double area = Math.round(s.area() * 10) / 10.0;
    double circ = Math.round(s.circumference() * 10) / 10.0;
    IO.println(s.name() + ": " + "area=" + area + ", circ=" + circ);
}
```

und folgende Ausgabe produzieren:

``` nowrap
Rectangle: area=55.0, circ=31.0
Circle: area=28.3, circ=18.8
Triangle: area=6.0, circ=12.0
```

Versuche, das Interface und die Klassen möglichst ohne Hilfe der IDE zu implementieren. Falls Du dennoch eine Starthilfe brauchst, kannst Du auf dem Interface `Shape` und der Klasse `Circle` aus der Aufgabe [Klasse vervollständigen](#_klasse_vervollständigen) aufbauen.

**Lösung**

``` rouge highlight nowrap
public interface Shape {
    String name();
    double area();
    double circumference();
}
```

``` rouge highlight nowrap
public class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public String name() {
        return "Rectangle";
    }

    public double area() {
        return width * height;
    }

    public double circumference() {
        return 2 * (width + height);
    }
}
```

``` rouge highlight nowrap
public class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public String name() {
        return "Circle";
    }

    public double area() {
        return radius * radius * Math.PI;
    }

    public double circumference() {
        return radius * 2 * Math.PI;
    }
}
```

``` rouge highlight nowrap
public class Triangle implements Shape {
    private double a;
    private double b;
    private double c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public String name() {
        return "Triangle";
    }

    public double area() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double circumference() {
        return a + b + c;
    }
}
```

### 4\. Polymorphie

Gegeben seien folgende Interfaces und Klassen:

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

Zeichne als Erstes die Typ-Hierarchie auf, so wie im Unterricht gezeigt. Bestimme dann für jedes folgende Programmsegment, ob es fehlerfrei kompiliert und ausgeführt werden kann und, falls ja, welche Ausgabe es produziert.

1.  ``` rouge highlight nowrap
    Wizard w = new Gandalf();
    IO.print(w.name() + ": ");
    w.printSlogan();
    Magical m = w;
    IO.print("Magical: " + m.power());
    ```

2.  ``` rouge highlight nowrap
    Magical m = new Wizard();
    IO.println(m.name());
    m = new Gandalf();
    IO.println(m.name());
    ```

3.  ``` rouge highlight nowrap
    Balrog b = new Balrog();
    Magical m = b;
    IO.println(m.name() + ": " + m.power());
    b.makeSound();
    ```

4.  ``` rouge highlight nowrap
    Balrog b = new Balrog();
    Wizard w = b;
    IO.println("Name: " + w.name());
    IO.println("Power: " + w.power());
    ```

5.  ``` rouge highlight nowrap
    Gandalf g = new Gandalf();
    Wizard w = g;
    IO.print(w.name() + ": ");
    Magical m = w;
    m.printSlogan();
    g.printSlogan();
    ```

**Lösungen**

Typ-Hierarchie: `Gandalf` implementiert `Wizard`, `Wizard` erweitert `Magical`, und `Balrog` implementiert `Magical` direkt.

1.  ``` nowrap
    Gandalf the Grey: You shall not pass!
    Magical: 9001
    ```

2.  Kompilierfehler auf Zeile 1: `Wizard` ist ein Interface, daraus kann man nicht direkt ein Objekt erzeugen.

3.  ``` nowrap
    Durin's Bane: 9000
    GROAR!
    ```

4.  Kompilierfehler auf Zeile 2: `Balrog` implementiert nicht `Wizard`, deshalb kann man `b` vom Typ `Balrog` nicht der Variable `w` vom Typ `Wizard` zuweisen.

5.  Kompilierfehler auf Zeile 5: Die Variable `m` hat den Typ `Magical`; dieses Interface hat keine Methode `printSlogan`, deshalb kann man diese Methode nicht aufrufen. Dabei ist es egal, dass `m` zur Laufzeit ein Objekt vom Typ `Gandalf` ist, das `printSlogan` implementiert; der Compiler schaut nur auf den Variablentyp.

---

# W10-Polymorphie-Interfaces – Vertiefungsaufgaben

## [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w10-polymorphie-und-interfaces/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

### 1\. Swiss Map

In dieser Aufgabe setzt Du die Maps-Applikation um, für welche Du im Lernprogramm bereits eine [Schnittstelle entworfen](lernprogramm.html#maps-app-exercise) hast. Die GUI-Bibliothek schreibst Du allerdings nicht selbst und wirst deshalb eine vorgegebene Schnittstelle verwenden müssen, nicht Deine eigene.



Als GUI-Bibliothek setzt Du jene ein, die schon in [verschiedenen](../w03-objekte-klassen/challenge-aufgaben.html#pong) [Aufgaben](../w04-objekte-verbinden-kapseln/vertiefungsaufgaben.html#_smart_home) [zum Zug](../w04-objekte-verbinden-kapseln/challenge-aufgaben.html#asteroids) gekommen ist. Eine vollständige Schnittstellen-Dokumentation der GUI-Bibliothek findest Du unter <https://gui.pages.fhnw.ch/gui/apidocs/>. In diesen Programmen wurde eine einfache Schnittstelle verwendet, mit welcher die Applikation mittels einer Hauptschleife an einem zentralen Ort sämtliche User-Eingaben verarbeitet und alle Dinge gezeichnet hat.

Die `Gui`-Bibliothek bietet jedoch noch eine zweite Schnittstelle im Package `ch.trick17.gui.component`, die es Dir erlaubt, einzelne GUI-Komponenten zu registrieren, welche sich selbstständig zeichnen und auf User-Eingaben reagieren. Dazu ist eine kleine Hierarchie von Interfaces vorgegeben:



Es gibt z. B. ein `Drawable`-Interface; eine Klasse, welche dieses Interface implementiert, muss eine `draw`-Methode haben, welche das entsprechende Objekt ins Fenster zeichnet. Die Interfaces `Clickable` und `Hoverable` erweitern beide das Interface `Interactive` und fügen weitere Methoden hinzu, welche aufgerufen werden, wenn man etwas mit der Maus macht. (Das `Component`-Interface enthält selber keine Methoden und dient nur als gemeinsamer Supertyp.)

1.  Führe das `SwissMapApp`-Programm im Package `….swissmap` einmal aus. Das Fenster bleibt leer, weil noch keine `Component`-Objekte hinzugefügt wurden. Erstelle in der `main`-Methode ein `SwissMap`-Objekt und füge es mittels `gui.addComponent(…)` hinzu. Jetzt sollte die Karte angezeigt werden. Du kannst das Fenster grösser und kleiner machen; die `draw`-Methode von `SwissMap` wird laufend aufgerufen und sorgt dafür, dass die Karte skaliert wird.

2.  Als Nächstes erweiterst Du die Klassen `City`, `Lake` und `Mountain` so, dass die entsprechenden Objekte auf der Karte angezeigt werden. Ändere die Klassen erst mal so ab, dass sie `Drawable` implementieren. Die `draw`-Methoden sollen das entsprechende Objekt auf das übergebene `Gui` zeichnen. Versuche, die Objekte wie oben dargestellt darzustellen.
    
    **Tipps**
    
    Für Seen und Berge kannst Du die Bilder im «resources»-Ordner mit `drawImage(…)` verwenden (siehe als Beispiel die `draw`-Methode von `SwissMap`). Um ein Objekt an der richtigen Position darzustellen, verwendest Du die `toGuiX`- und `toGuiY`-Methoden des `Coordinate`-Objekts, das in jedem der Objekte als Attribut vorhanden ist. (Da das Kartenfenster skalierbar ist, haben die Methoden einen `Gui`-Parameter, damit die Fenstergrösse in die Umrechnung einfliesst.)
    
    Sorge anschliessend in der `main`-Methode dafür, dass die `City`-, `Lake`- und `Mountain`-Objekte als Komponenten zum `Gui` hinzugefügt werden. Starte das Programm und prüfe, dass alles richtig angezeigt wird.

3.  Erweitere die drei Klassen so, dass man mit der Maus auf ein Objekt auf der Karte zeigen kann, um dessen Beschreibung anzuzeigen. Dazu muss zusätzlich `Hoverable` implementiert werden, mit den beiden Methoden `onMouseEnter` und `onMouseExit`, sowie der Methode `getInteractiveArea` aus dem Interface `Interactive`. Mit letzterer gibt eine Komponente ihren interaktiven Bereich mithilfe eines `Shape`-Objekts an (im Package `gui.component`). Wenn sich die Maus in diesen Bereich hinein oder aus dem Bereich hinausbewegt, wird `onMouseEnter` bzw. `onMouseExit` aufgerufen. Du kannst entweder selbst eine Klasse schreiben, welche `Shape` implementiert, oder die vordefinierte `Rectangle`-Klasse verwenden.
    
    **Tipps**
    
    Implementiere `onMouseEnter` und -`Exit` so, dass sich die Objekte «merken», ob im Moment gerade darauf gezeigt wird, und verwende diese Information dann in `draw`, um die Beschreibung anzuzeigen oder nicht. In `onMouseEnter` oder -`Exit` kann man nicht direkt zeichnen\!
    
    Du kannst auch das Aussehen der Objekte ändern, wenn man darauf zeigt.

4.  Erstelle als Letztes eine neue Klasse `ModeButton`, welche nicht nur `Drawable` und `Hoverable`, sondern auch `Clickable` implementiert und als Knopf auf der Karte angezeigt wird. Wenn er geklickt wird, soll die Karte in den «Satelliten-Modus» wechseln, in welchem ein anderer Hintergrund angezeigt wird (und bei einem erneuten Klick wieder der originale).
    
    <table>
    <tbody>
    <tr class="odd">
    <td><div class="content">
    <div class="imageblock">
    <div class="content">
    <img src="../_original/w10-polymorphie-und-interfaces/resources/satellite-1.png" width="400" alt="satellite 1" />
    </div>
    </div>
    </div></td>
    <td><div class="content">
    <div class="imageblock">
    <div class="content">
    <img src="../_original/w10-polymorphie-und-interfaces/resources/satellite-2.png" width="400" alt="satellite 2" />
    </div>
    </div>
    </div></td>
    </tr>
    </tbody>
    </table>
    
    **Tipps**
    
    `Clickable` deklariert die Methode `onLeftClick`. Implementiere sie so, dass sie `setSatelliteMode` auf dem `SwissMap`-Objekt aufruft. Dazu musst Du dem `ModeButton`-Konstruktor eine Referenz zum `SwissMap`-Objekt übergeben und sie als Attribut speichern. Beachte, dass `Clickable` auch `onRightClick` deklariert. Der Compiler zwingt Dich, diese Methode ebenfalls zu implementieren, aber Du kannst sie leer lassen.

### 2\. Labyrinth-Algorithmen implementieren

In dieser Aufgabe entwirfst Du verschiedene Algorithmen, um in Labyrinthen ein Ziel zu finden. Du findest in der Vorlage für diese Woche im Package `….labyrinth` bereits ein vollständiges Programm `LabyrinthApp`, welches eine Figur in einem Labyrinth anzeigt. Stelle es Dir als eine Art Spiel mit mehreren Levels vor – ausser, dass Du nur ein einziges Mal ins Spiel eingreifen kannst: ganz am Anfang, wenn Du den Algorithmus angibst.



Dasselbe Grundprogramm mit verschiedenen Algorithmen durchzuführen ist ein Paradebeispiel für Polymorphie. Entsprechend gibst Du Deine Navigations-Algorithmen an, indem Du mehrere Klassen schreibst, die alle ein vorgegebenes Interface implementieren.

1.  Starte `LabyrinthApp`. Es wird das erste Level angezeigt, aber die Figur bewegt sich noch nicht, da noch kein Navigations-Algorithmus definiert wurde. Erstelle als Erstes eine Klasse `StupidAlgorithm`, welche das `NaviAlgorithm`-Interface implementiert. Die Methode `navigate` bekommt als Argument ein `Figure`-Objekt, welches die Figur im Labyrinth repräsentiert.
    
    Du kannst die Figur mit `turnLeft()`, `turnRight()`, und `moveForward()` steuern. Ausserdem kannst Du Abfragen machen: `pathAhead()`, `pathToTheLeft()`, `pathToTheRight()` und `isGoalReached()`. Der `StupidAlgorithm` soll mit einer `while`-Schleife einfach so lange *geradeaus* steuern, bis das Ziel erreicht ist.
    
    Erstelle dann in `LabyrinthApp` an der Stelle `TODO` ein `StupidAlgorithm`-Objekt. Damit solltest Du die ersten beiden Level schaffen, aber weitere kaum.

2.  Schreibe einen zweiten Algorithmus namens `TryStraightFirst`, welcher in jedem Schleifendurchlauf überprüft, ob es geradeaus weitergeht, und in dem Fall einen Schritt nach vorne macht. Falls es keinen Pfad geradeaus gibt, wird links oder rechts versucht. Sollte das alles nicht gehen, soll die Figur umkehren (180°).
    
    Mit diesem Algorithmus solltest Du die ersten vier Levels schaffen. Denke daran, in der `main`-Methode den `StupidAlgorithm` mit dem `TryStraightFirst` zu ersetzen.

3.  Für die letzten Levels musst Du Dir was Besseres überlegen. Finde einen allgemeinen Algorithmus, der für alle diese Labyrinthe funktioniert und implementiere ihn in einer Klasse `BacktrackingAlgorithm`. Tipp: Der Name ist Programm.😉

Für die drei Klassen sind auch Unit-Tests vorgegeben, welche testen, ob der Algorithmus die entsprechenden Levels besteht. Die Tests sind auskommentiert, da die Klassen zu Beginn ja noch nicht vorhanden sind und der Code deshalb nicht kompilieren würde.

### 3\. Schnittstelle für Datenvisualisierung entwerfen

In dieser Aufgabe wirst Du eine Applikation umsetzen, welche drei verschiedene Datensätze visualisiert, Filme, Länder und Computerprozessoren:

<table>
<tbody>
<tr class="odd">
<td><div class="content">
<div class="imageblock">
<div class="content">
<img src="../_original/w10-polymorphie-und-interfaces/resources/movies.png" width="400" alt="movies" />
</div>
</div>
</div></td>
<td><div class="content">
<div class="imageblock">
<div class="content">
<img src="../_original/w10-polymorphie-und-interfaces/resources/movies-hover.png" width="400" alt="movies hover" />
</div>
</div>
</div></td>
</tr>
<tr class="even">
<td><div class="content">
<div class="imageblock">
<div class="content">
<img src="../_original/w10-polymorphie-und-interfaces/resources/countries.png" width="400" alt="countries" />
</div>
</div>
</div></td>
<td><div class="content">
<div class="imageblock">
<div class="content">
<img src="../_original/w10-polymorphie-und-interfaces/resources/countries-hover.png" width="400" alt="countries hover" />
</div>
</div>
</div></td>
</tr>
<tr class="odd">
<td><div class="content">
<div class="imageblock">
<div class="content">
<img src="../_original/w10-polymorphie-und-interfaces/resources/processors.png" width="400" alt="processors" />
</div>
</div>
</div></td>
<td><div class="content">
<div class="imageblock">
<div class="content">
<img src="../_original/w10-polymorphie-und-interfaces/resources/processors-hover.png" width="400" alt="processors hover" />
</div>
</div>
</div></td>
</tr>
</tbody>
</table>

Die Programmierarbeiten dafür wurden bereits aufgeteilt und (stell Dir das so vor) von verschiedenen Teams auch schon zu einem grossen Teil umgesetzt – aber die Teams hatten sich nicht auf eine Schnittstelle geeinigt und die verschiedenen Teile der Applikation sind noch nicht zusammengefügt. Deine Aufgabe ist es, eine Schnittstelle zu entwerfen, diese als Java-Interface umzusetzen und damit die Teile der Applikation zu integrieren.

1.  Die Applikation wurde in zwei Arten von Komponenten aufgeteilt: auf der einen Seite die Visualisierungslogik (Klasse `Visualizer`) und auf der anderen Seite drei Klassen für die Repräsentation der einzelnen Objekte der drei Datensätze (`Movie`, `Country` und `Processor`). Studiere die Screenshots oben, um zu verstehen, wie die Visualisierung funktionieren soll. Der linke Screenshot zeigt jeweils die Standardansicht, der rechte Screenshot die Ansicht, wenn man mit der Maus über einen Datenpunkt fährt.
    
    Überlege Dir dann, welche Informationen ein einzelner Datensatzpunkt (z. B. ein Film) dem Visualisierer bereitstellen muss, damit dieser die Darstellung wie oben umsetzen kann. Diese Informationen entsprechen der Schnittstelle zwischen den Datensatz-Klassen und dem Visualisierer\!

2.  Im Package `….visualizer` findest Du die vorhandenen Programmteile. Es ist auch ein Interface `DataPoint` vorhanden, aber es ist noch leer. Setze Deine Überlegungen aus dem vorherigen Schritt um, indem Du das `DataPoint`-Interface mit entsprechenden Methoden erweiterst. Dokumentiere das erwartete Verhalten der Methoden mit Javadoc-Kommentaren.

3.  Studiere nun die Klasse `Visualizer`. Sie deklariert bereits verschiedene Variablen mit dem Typ `DataPoint`, aber dort, wo die Methoden vom Interface verwendet werden müssten, stehen noch Dummy-Werte. Gehe die Klasse durch und überlege Dir überall, wo `DUMMY_DOUBLE` oder `DUMMY_STRING` steht, welche Deiner Methoden dort aufgerufen werden muss. Ersetze die Dummy-Werte durch entsprechende Aufrufe auf das `DataPoint`-Objekt, das in diesem Kontext sinnvoll ist.

4.  Jetzt kommt noch die andere Seite der Schnittstelle. Mache als Erstes den Film-Datensatz kompatibel mit dem `Visualizer`, indem Du die `Movie`-Klasse so erweiterst, dass sie das `DataPoint`-Interface implementiert. Auf der *x*-Achse ([unabhängige Variable](https://de.wikipedia.org/wiki/Abh%C3%A4ngige_und_unabh%C3%A4ngige_Variable)) soll das Filmbudget, auf der *y*-Achse (abhängige Variable) das User-Rating zurückgegeben werden. Die restlichen Details solltest Du den Screenshots oben entnehmen können.
    
    Ändere dann die `main`-Methode in `VisualizerApp`, sodass als Datensatz die Filme übergeben werden, welche durch `loadMovies` geladen werden. Jetzt solltest Du das Programm starten und die Visualisierung der Filme sehen können. Gratulation, Du hast die Arbeit von zwei Teams erfolgreich integriert\! (Jetzt darfst Du Dir auch in aller Ruhe die Visualisierung zu Gemüte führen und Deine Schlüsse daraus ziehen.😏)

5.  Integriere zum Schluss noch die beiden anderen Datensätze. Der Länder-Datensatz soll aufzeigen, welcher Zusammenhang zwischen der Lesefähigkeit (*literacy*) der Bevölkerung eines Landes und dessen Bruttoinlandprodukt pro Kopf (*GDP per capita*) besteht. Und anhand des Prozessor-Datensatzes soll die Entwicklung der Rechengeschwindigkeit von Computerprozessoren im Verlauf der Zeit dargestellt werden.
    
    Ändere jeweils die `main`-Methode um die Länder oder Prozessoren anstelle der Filme zu visualisieren.
    
    **Tipps**
    
    Beim Prozessor-Datensatz gibt es ein paar Besonderheiten:
    
      - Als erster Wert (*x*-Achse) soll der Veröffentlichungsmonat verwendet werden. Kombiniere dazu das Jahr und den Monat zu einem einzigen Wert.
    
      - Als zweiter Wert (*y*-Achse) soll die «effektive Rechengeschwindigkeit» verwendet werden. Als Vereinfachung multiplizierst Du dafür einfach die Taktfrequenz (*clock rate*) mit der Anzahl Cores. Da sich die Anzahl Transistoren pro Chip etwa alle zwei Jahre verdoppelt ([Mooresches Gesetz](https://de.wikipedia.org/wiki/Mooresches_Gesetz)) und damit auch die Geschwindigkeit von Prozessoren über die Jahre etwa *exponentiell* ansteigt, solltest Du für eine gute Darstellung eine logarithmische *y*-Achse verwenden.
    
      - Die Taktfrequenz in der Detailbeschreibung soll in eine geeignete Einheit (kHz, MHz oder GHz) umgerechnet werden; kHz- und MHz-Werte werden dabei als ganze Zahlen (z. B. 800 MHz), GHz-Werte als Kommazahlen angezeigt (z. B. 2.5 GHz).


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


# W12-Schnittstellen-entwerfen – Uebersicht

## [Woche 12: Schnittstellen entwerfen & implementieren](https://prog1.pages.fhnw.ch/2026hs/docs/w12-schnittstellen-entwerfen-und-implementieren/)

[**](index.pdf)

Über die letzten Wochen hast Du Dich mit einigen grundlegenden Aspekten des Programmierens auseinandergesetzt:

  - Dekomposition / Komposition: Probleme in Teilprobleme zerlegen und Lösungen wieder zusammensetzen.

  - Denk- und Arbeitsweisen (Planen mit Invarianten, Denken mit Rekursion), mit denen Du zielgerichtet zu korrekten Programmen (Algorithmen) kommst.

  - Möglichkeiten zur Strukturierung und Abstraktion mit den Mitteln der objektorientierten Programmierung (Objekte, Klassen, Information Hiding, Vermeidung von Aliasing, unveränderliche Objekte).

  - Beurteilung des Ressourcen-Aufwands bei der Ausführung von Programmen (Laufzeit, Speicherbedarf, asymptotische Komplexität).

  - Eigenschaften, Kosten und Nutzen von allgemein üblichen Datenstrukturen (verschiedene Listen, Mengen, Maps, Hash Tables).

  - Umgang mit Indexierung und Iteratoren.

  - Schnittstellen-Definitionen, um Programmteile unabhängig programmieren, verbinden und austauschen zu können (Interfaces, Callbacks).

In dieser Woche sollst Du nun zusammen mit ein paar anderen Studierenden eine selbstgewählte Aufgabe lösen. Wählt sie so, dass Du damit Themen aus den obigen Bereichen üben und vertiefen kannst, bei denen Du selbst noch Bedarf siehst. Und da die Zeit kurz ist, müsst Ihr die Arbeit an einzelnen Programmteilen untereinander aufteilen, und so auch Programmierung in Arbeitsteilung einmal ganz konkret ausprobieren.

Beachte den detaillierten Ablaufplan für Deinen Studienort ([Brugg-Windisch](ablaufplan_W.html)).

Zum Start findest Du hier noch ein kurzes [Lernprogramm](lernprogramm.html) mit einem Vorschlag für ein paar einfache erste Schritte, um Schnittstellen zu entwerfen.

---

# W12-Schnittstellen-entwerfen – Lernprogramm

## [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w12-schnittstellen-entwerfen-und-implementieren/lernprogramm.html)

[**](lernprogramm.pdf)

### Übersicht

Hier noch ein Vorschlag für ein paar Schritte, um Schnittstellen für gemeinsames Arbeiten zu entwerfen.

1.  Schreibe die Abläufe zwischen benutzenden Personen und dem geplanten System als *Szenarien* auf.

2.  Überlege, was für *Objekte* an der Ausführung dieser Szenarien beteiligt sein könnten bzw. wie Du die Verantwortung auf mehrere Objekte aufteilen möchtest.  
    Denke dabei an die Strukturierung der Daten, an Schutz durch Information Hiding und an die Zerlegung aufwändiger Operationen in Teilaufgaben, die verschiedene Objekte übernehmen und die sich so auch auf mehrere Personen verteilen lassen.

3.  Überlege, wie diese Objekte *gemeinsam* die in den Szenarien beschriebenen Abläufe ausführen können.

4.  Leite daraus die *Schnittstellen* der Objekte ab. Auf dieser Basis lässt sich die Implementierung auf mehrere Personen aufteilen.

### 1\. Szenarien aus User-Sicht

Beantwortet gemeinsam die Fragen:

  - Was soll die Software tun?

  - Wie sehen die Interaktionen mit Eurer Software aus?

  - Was tut die benutzende Person, welche Resultate hat das?

Das lässt sich beispielsweise als Folge von nummerierten Schritten aufschreiben.

**Zum Beispiel**:  
Für das *SortDemo*, das Ihr aus den Vertiefungsaufgaben kennt, könnte der Anfang eines solchen Szenarios so aussehen:

``` nowrap
1. Die Software öffnet ein Fenster und zeigt darin sortierte Daten an
2. User wählt im Kontextmenu «Mischen»
3. Die Software mischt die Daten und zeigt jede Vertauschung an
4. User wählt im Kontextmenu ein Sortierverfahren
5. Die Software sortiert die Daten und zeigt jede Vertauschung an
…
```

### 2\. Objekte / Verantwortung teilen

Beantwortet gemeinsam die Fragen:

  - Welche Objekte soll es geben?

  - Welche Teilaufgaben ergeben sich aus dem Szenario?

  - Wie kann Verantwortung aufgeteilt werden?

Notiert die Antworten in einer Tabelle mit je einer Zeile für jede Art (Klasse) von Objekten.

**Zum Beispiel**:

<table>
<tbody>
<tr class="odd">
<td><p><strong>Objekt</strong></p></td>
<td><p><strong>Verantwortung / Zuständigkeit</strong></p></td>
</tr>
<tr class="even">
<td><p><code>Daten</code></p></td>
<td><p>Konsistente, geschützte Speicherung zu sortierender Werte,<br />
Callbacks auf UI bei Operationen auf Daten, um Visualisierung zu aktualisieren.</p></td>
</tr>
<tr class="odd">
<td><p><code>UI</code></p></td>
<td><p>Nimmt Kommandos entgegen, zeigt aktuellen Zustand an</p></td>
</tr>
<tr class="even">
<td><p>…​</p></td>
<td><p>…​</p></td>
</tr>
</tbody>
</table>

Welche Beziehungen braucht es zwischen den Objekten, damit diese *gemeinsam* die zuvor entwickelten Szenarien ausführen können?

Skizziert Objekt-Diagramme.

**Zum Beispiel**:



### 3\. Zusammenarbeit / Schnittstellen

Beantwortet gemeinsam die Fragen:

  - Wie arbeiten die Objekte zusammen, um die gestellte Aufgabe zu lösen?

  - Wie laufen die Szenarien als Folge von Methodenaufrufen ab?

Skizziert Sequenzdiagramme.

**Zum Beispiel**:



Überprüft: Lässt sich der Ablauf wie ein Faden vom Anfang bis zum Ende verfolgen, ohne dass ein Objekt «von selbst» aktiv wird? Ein Objekt kann nur dann etwas aufrufen, wenn es gerade selbst aufgerufen wurde. Kennt jedes Objekt die Objekte, die es aufruft (Pfeile im Objektdiagramm)?

Leitet daraus die Schnittstellen ab, d. h. die öffentlichen Methoden der Klassen bzw. Interfaces, wo es Polymorphismus braucht:  
*Wo ein durchgezogener Pfeil hinzeigt, muss eine Methode aufgerufen werden können.*

**Zum Beispiel**:  
Es soll mehrere Sortierverfahren geben, die austauschbar (polymorph) verwendet werden können. Dafür wird ein Interface benötigt:

``` rouge highlight nowrap
public interface SortAlg {
    void sort(SortData data);
}
```

Für die Daten braucht es keinen Polymorphismus; eine Klasse `SortData` mit diesen öffentlichen Methoden genügt:

``` rouge highlight nowrap
public class SortData {
    public int size() { ... }
    public boolean less(int i, int j) { ... }
    public void swap(int i, int j) { ... }
    // ...
}
```

Weitere Methoden ergeben sich aus weiteren Sequenzdiagrammen, z. B. für den Aufbau der Objektstruktur.

Damit `Daten` Callbacks auf `UI`-Objekten machen können, implementieren letztere ein Interface:

``` rouge highlight nowrap
public interface SwapListener {
    void drawSwap(int i, int j);
}
```

### 4\. Aufteilung der Arbeit

Auf der Basis solcher Schnittstellen könnt Ihr nun vereinbaren, wer welche Schnittstellen implementiert, d. h. die notwendigen Klassen dafür programmiert.

Vereinbart dabei nicht nur die Signaturen, sondern auch, was jede Methode genau tun soll: Was muss beim Aufruf gelten (*Precondition*, z. B. gültige Indizes bei `less` und `swap`), und was gilt danach (*Postcondition*, z. B. dass nach `swap` die beiden Werte vertauscht sind)?

---

# W12-Schnittstellen-entwerfen – ablaufplan_W

## [Ablaufplan «Programmieren in Arbeitsteilung» — Brugg-Windisch](https://prog1.pages.fhnw.ch/2026hs/docs/w12-schnittstellen-entwerfen-und-implementieren/ablaufplan_W.html)

[**](ablaufplan_W.pdf)

### 1\. Übersicht

Ziel ist, dass Du in einem Team aus 3–5 Personen ein kleines selbstgewähltes Software-Projekt *arbeitsteilig* programmierst. Dafür investierst Du ca. 8–9 Stunden in Deinen Anteil am Projekt. Kommunikation und Koordination organisiert Ihr im Team selbstständig.

|                                                 |             |                                                                         |
| ----------------------------------------------- | ----------- | ----------------------------------------------------------------------- |
| **Wann**                                        | **Wo**      | **Was**                                                                 |
| bis Mo 30. 11.                                  |             | Projektideen sammeln, Mitstreitende suchen                              |
| Mo 30. 11., 9:15–12:00                          | 6.0D13      | **Kick-Off**: Teams bilden, Projekt planen, Schnittstellen vereinbaren  |
| Di 1. 12. und Do 3. 12., zu den üblichen Zeiten | wie gewohnt | **Gruppenanlässe**: Fragen, Diskussion und Feedback mit den Dozierenden |
| Mo 7. 12., 9:15–10:00                           | 6.0D13      | *CAMPLA-Probelauf*                                                      |
| Mo 7. 12., ab 10:15                             | 6.0D13      | **Abschlusspräsentationen** (max. 8 Minuten pro Team)                   |

### 2\. Anforderungen an die Projekte

Überlege Dir, was Du gerne zusammen mit ein paar anderen Studierenden programmieren würdest. Grundsätzlich eignen sich einfache Spiele, Simulationsprogramme, Visualisierungen etc.

Die Ideen / Vorschläge müssen folgende Bedingungen erfüllen:

1.  *Interesse bei anderen Studierenden*: Es müssen sich genügend viele Studierende für die Idee begeistern lassen, um ein Team in der verlangten Grösse (3–5 Personen) bilden zu können.

2.  *Dem gegebenen Zeitrahmen und der Teamgrösse angemessen*: Der Umfang der Arbeit muss auf die zur Verfügung stehende Zeit und Teamgrösse passen und so umsetzbar sein, dass die Abhängigkeiten beim Programmieren möglichst gering sind.

3.  *Objektorientierte Programmierung in Java*: Die Umsetzung muss mit objektorientierter Programmierung in Java möglich sein. Dabei sollen die Mittel der objektorientierten Programmierung (separate Klassen, Interfaces, etc.) ausgenutzt werden, um einzelne Programmteile gleichzeitig und möglichst unabhängig voneinander zu programmieren.

4.  *Herausforderung mit Bezug zu den Themen aus prog1*: Es soll mindestens zu einem der weiteren Themen aus dem *prog1*-Modul ein Bezug hergestellt sein, am besten zu einem, das Ihr selbst noch vertiefen möchtet. Das kann die Verwendung spezieller Algorithmen, effizienter Umgang mit einer grossen Datenmenge oder Ähnliches sein.

### 3\. Ablauf im Detail

#### Bis Montag, 30. November 2026

Überlege Dir, was Du gerne im Rahmen der [Anforderungen an die Projekte](#anforderungen) zusammen mit anderen programmieren würdest. Sprich darüber mit anderen Studierenden und versuche sie für Deine Ideen zu begeistern. Selbstverständlich darfst Du Dich auch von den Ideen anderer Studierender anstecken lassen.

Wenn sich Ideen konkretisieren, hole auch ein kurzes Feedback dazu von uns Dozierenden ein.

Nutze den Kanal *Projekt-Ideen* im *prog1*-Teams, um andere Studierende auf Deine Idee aufmerksam zu machen.

#### Montag, 30. November 2026, 9:15–12:00, Raum 6.0D13: Kick-Off

**Ziele:**

  - Teams aus 3–5 Personen sind gebildet.

  - Die selbst gestellten Aufgaben sind in wenigen Sätzen formuliert und mit den Dozierenden abgesprochen und angemeldet.

  - In Deinem Team ist die Arbeitsaufteilung beschlossen, und die dafür nötigen Schnittstellen sind vereinbart.
    
      - Arbeitsteilung und Zusammenspiel dokumentiert mit *Objekt-* oder *Klassendiagramm*, *Sequenzdiagrammen* sowie Zuständigkeiten.
    
      - *Schnittstellen* dokumentiert mit Java-Interfaces bzw. den öffentlichen Methoden der Klassen, samt Kommentaren zu *Pre- und Postconditions*.

  - Dein Team hat sich ein *GitLab-Repository* eingerichtet und nutzt es als gemeinsame Ablage.

**Ablauf:**

Wir beginnen mit einer kurzen organisatorischen Einführung und einer Zusammenfassung des Lernprogramms.

Wenn Du noch weitere Studierende von einer Idee überzeugen möchtest, kannst Du mit einem kurzen (2 Minuten) Pitch Interesse wecken. Bereite dafür ein oder zwei Slides vor.

Spätestens nach der ersten Stunde solltest Du wissen, mit wem zusammen Du an welcher Projektidee arbeiten wirst, sodass genug Zeit bleibt, die Projektidee mit den Dozierenden zu besprechen und ggf. zu überarbeiten. Sobald wir Dozierenden Team und Projektidee akzeptiert und registriert haben, könnt Ihr loslegen.

Nutzt den Rest der Zeit bis 12:00, um die obigen Ziele zu erreichen. Vereinbart ausserdem, wie Ihr Euch in den nächsten Tagen austauscht und wie Ihr vorgeht, wenn sich bei der Arbeit zeigt, dass Schnittstellen geändert werden müssen.

#### Arbeitswoche

Nutzt die restliche für *prog1* reservierte Zeit der Woche, um in Arbeitsteilung zu programmieren. Testet auch immer wieder, ob alles nach Plan geht. An den Gruppenanlässen könnt Ihr Eure Arbeit mit den Dozierenden diskutieren.

Weitere *prog1*-Aufgaben gibt es in dieser Woche nicht.

#### Montag, 7. Dezember 2026, ab 10:15, Raum 6.0D13: Abschlusspräsentation

Jedes Team präsentiert den anderen Teams in max. 8 Minuten das Erreichte, wenn möglich mit einer Demonstration des Programms als Einstieg. Schwerpunkt ist die mit dem Programm gezeigte *Kompetenz* Eures Teams in Bezug auf die Themen des Moduls *prog1*.


# W13-Arbeitsteilig-programmieren – Uebersicht

## [Woche 13: Arbeitsteilig Programmieren](https://prog1.pages.fhnw.ch/2026hs/docs/w13-arbeitsteilig-programmieren/)

[**](index.pdf)

Stellt zum Abschluss der Projektarbeit «Programmieren in Arbeitsteilung» Eure Resultate, wesentlichen Entscheidungen und Lernerlebnisse in einer kurzen Präsentation vor. Ein paar Leitfragen dazu findet Ihr unten.

Ansonsten steht diese Woche zur Prüfungsvorbereitung und für Restklärungen zur Verfügung. Nutzt dafür auch die Gruppenanlässe\!

### Inhalt der Präsentationen

Bitte zeigt in einem kurzen Vortrag, was Ihr gemacht und vor allem was Ihr gelernt habt. Hört Euch auch an, wie es den anderen ergangen ist und lernt daraus ebenfalls.

Erzählt und zeigt in **8 Minuten** (mehr bekommt Ihr nicht\!):

  - Was habt Ihr gemacht? (Demonstriert Euer Produkt)

  - 1 Punkt auf den Ihr besonders stolz seid

  - Wie ist Euer Programm aufgebaut? Wie funktioniert das? (1-2 Objekt-/Sequenz-Diagramme)

  - Wie gut konntet Ihr unabhängig voneinander programmieren?

  - 1 Punkt, was Ihr unbedingt wieder so machen würdet

  - 1 Punkt, was Ihr unbedingt anders machen würdet
