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
