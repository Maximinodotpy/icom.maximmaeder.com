# [Vertiefungsaufgaben: Grundlegende Sortierverfahren](https://prog1.pages.fhnw.ch/2026hs/docs/w02-dekomposition_und_invarianten/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

Im [Lernprogramm](lernprogramm.html), bzw. im Unterricht am Montag hast Du die Grundlagen des Denkens in Dekomposition und mit Schleifen-Invarianten kennengelernt (oder aufgefrischt) und diese vielleicht in den [Basisaufgaben](basisaufgaben.html) bereits etwas geübt. Anhand der folgenden Aufgaben lernst Du nun, wie Du Schleifen-Invarianten auf Sortieraufgaben anwenden kannst.

|    |                                                                 |
| -- | --------------------------------------------------------------- |
| ** | Folgende Aufgaben bearbeiten wir in der Übungsgruppe gemeinsam. |

## 1\. Puzzle – Dutch National Flag

*In diesem Puzzle erarbeitest Du ein Programm anhand einer Schleifen-Invarianten, mit dem Ziel, das Denken mit Invarianten zu üben und zu beobachten, wie eine Invariante dazu hilft, dass unabhängig voneinander entwickelte Lösungsteile zusammenpassen.*

### 1.1. Ablauf des Puzzles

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

### 1.2. Die Aufgabe (von Edsger W. Dijkstra, 1930–2002)

Du erhältst eine Folge von roten, weissen und blauen Kugeln in beliebiger Reihenfolge, wie z.B. in [Abbildung 1](#dutch_national_flag_start).

![dutch national flag start](../_original/w02-dekomposition_und_invarianten/resources/dutch_national_flag_start.png)

Abbildung 1. **Eine mögliche Ausgangslage für das Problem der niederländischen Nationalflagge**

Schreibe ein Programm, das die Folge von Kugeln durch eine Reihe von *Vertauschungen jeweils zweier solcher Kugeln* so umordnet, dass die Reihenfolge der Kugeln der (um 90° gedrehten) Nationalflagge der Niederlande entspricht. Das heisst, alle roten Kugeln sollen links, alle blauen Kugeln rechts und alle weissen Kugeln zwischen diesen beiden Bereichen liegen.

![dutch national flag goal](../_original/w02-dekomposition_und_invarianten/resources/dutch_national_flag_goal.png)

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

## 2\. Zwei grundlegende Sortierverfahren

Neben den Such-Algorithmen sind Algorithmen zum Sortieren eine wichtige Algorithmen-Gruppe. Es gibt hier viele verschiedene Lösungsansätze mit unterschiedlichen Eigenschaften, wie Speicherbedarf, Zeitaufwand oder Eignung für speziell strukturierte Daten.

Sortieralgorithmen ordnen Elemente in einer sequenziellen Struktur (z.B. Array) gemäss einer Ordnungsrelation (z.B. ≤ ) so an, dass die Anordnung in der Struktur mit der Ordnungsrelation zwischen den Elementen übereinstimmt.

Hat man die Elemente einmal geordnet, können andere Algorithmen davon Gebrauch machen, im Wesentlichen, indem sie das Wissen über diese Ordnung nutzen, um ihre Ziele schneller zu erreichen. Ein Beispiel dafür ist die *binäre Suche*. Es kann sich lohnen, wenn in den gleichen Daten sehr oft gesucht werden muss, diese zunächst zu sortieren, um dann mit binärer Suche sehr viel schneller suchen zu können.

Sortierte Listen werden auch für Benutzer benötigt – angefangen bei Auswahllisten, über die Anzeige von Dateilisten im Datei-Browser bis zu in Tabellen abgelegten Daten, die man nach selbst definierten Kriterien umordnen möchte.

Alle diese Aufgaben lassen sich mit Sortieralgorithmen lösen.

### 2.1. Eine typische Invariante

*Du hast im Lernprogramm das Konzept von Schleifen-Invarianten kennengelernt. Jetzt sollst Du dieses Konzept zur Konstruktion zweier Sortieralgorithmen nutzen.*

Zur Erinnerung zeigt [Abbildung 3](#intermediate_steps_in_loop) noch einmal die schematischen Zeichnungen einer Invariante, welche *Zwischensituationen* bei der Bearbeitung von Werten eines Arrays charakterisiert.

![intermediate steps in loop](../_original/w02-dekomposition_und_invarianten/resources/intermediate_steps_in_loop.png)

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

### 2.2. Vom Konzept zum Programm

Wenn Ihr den Lösungsansatz geklärt habt, könnt Ihr an einem konkreten Programm arbeiten. Geht dazu so vor:

1.  Programmiert als Erstes was es braucht, um von einem Zwischenzustand zum nächsten zu kommen. Voraussetzung ist, dass die von Euch angenommene Invariante für den Wert von `i` erfüllt ist (s. mittlere Zeichnung in [Abbildung 3](#intermediate_steps_in_loop)).
    
    Programmiert, was es braucht, damit anschliessend der Wert von `i` um 1 erhöht werden kann und die Invariante wieder gilt.
    
    Macht dafür nützliche Zeichnungen. Gibt es auch hier wieder eine separate Invariante, die Euch weiterhilft?

2.  Überlegt, was der grösste Wert von `i` ist, für den Ihr wisst, dass die Invariante bereits gilt, ohne dass dafür ein einziges Element bekannt sein muss. Damit kann `i` initialisiert werden.

3.  Überlegt, was der kleinste Wert von `i` ist, bei dem aus Eurer Invarianten unmittelbar folgt, dass alle Werte aufsteigend geordnet sind?
    
    Programmiert eine Schleife, die das Programmstück aus 1. solange wiederholt, bis `i` diesen Wert hat. Wählt sinnvoll zwischen `for`- und `while`-Anweisung.

### 2.3. Programmieren im SortDemo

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

### 2.4. Stabilität von Sortierverfahren

Man nennt ein Sortierprogramm stabil, wenn die Reihenfolge von Elementen, die gemäss der Ordnungsrelation als gleich gelten, nicht verändert wird. Soll z.B. nacheinander nach verschiedenen Kriterien sortiert werden, ist Stabilität wichtig.

![stability in sorting](../_original/w02-dekomposition_und_invarianten/resources/stability_in_sorting.png)

Abbildung 4. **Stabilität einer Sortierung**

Stabilität ist an sich eine Eigenschaft der Implementierung. Allerdings lassen sich nicht alle Algorithmen stabil implementieren.

Hast Du Deinen Sortieralgorithmus stabil implementiert? Was müsstest Du sonst noch dafür tun?

### 2.5. Weitere Aufgaben

1.  Wenn Du *Insertion-Sort* oder *Selection-Sort* programmiert hast: Tue das mit dem jeweils anderen Verfahren. Tausche Dich mit anderen Studierenden aus, um Dir deren Lösungsansatz erklären zu lassen. Gehe dann wieder vor, wie in [2.2](#konzept_zum_programm).

2.  Programmiere Deine Sortieralgorithmen so, dass sie die Ordnung in der anderen Richtung aufbauen als bisher. Das Ergebnis soll immer noch eine aufsteigend geordnete Folge sein, aber wenn sie bisher von vorne nach hinten aufgebaut wurde, soll sie nun von hinten nach vorne entstehen, oder umgekehrt.

## 3\. Zwei geordnete Sequenzen zu einer zusammenführen: merge

Die Aufgabe der [Dutch National Flag](#dutch_national_flag) lässt sich als spezialisierte Sortieraufgabe ansehen. Die Grundmenge ist auf drei gegebene Werte eingeschränkt, was eine einfachere Lösung ermöglicht als im allgemeinen Fall.

Nun sollst Du eine weitere Standard-Aufgabe lösen, bei der zwar die Grundmenge der Werte unbekannt ist, aber eine andere Einschränkung gegenüber der Allgemeinheit gilt: Statt einer völlig ungeordneten Sequenz startest Du mit zwei jeweils in sich geordneten Sequenzen. Genauer: Zwei hintereinander liegende Abschnitte eines Arrays sind jeweils für sich bereits geordnet (s. [Abbildung 5](#merge-start))

![merge start](../_original/w02-dekomposition_und_invarianten/resources/merge_start.png)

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

![merge invariant](../_original/w02-dekomposition_und_invarianten/resources/merge_invariant.png)

Abbildung 6. **Invariante für `merge`**

Überlege, wie Du `i`, `j` und `k` am Anfang initialisieren musst.

Programmiere die Operation, die es braucht um `i` eine Position nach recht zu verschieben so, dass im Array `b` eine korrekt aufwärts geordnete Folge entsteht.

Die Herausforderung ist zu überlegen, wie lange eine Schleife dieses Programmstück wiederholen soll bzw. darf: Der Inhalt Deiner Schleife wird vermutlich nicht mehr korrekt funktionieren, sobald es entweder *nur noch gelbe* oder *nur noch grüne* Elemente gibt. Diese Situation tritt aber zuverlässig ein, denn eine der beiden Sequenzen ist zuerst "aufgebraucht".

Wie kannst Du das ohne grossen Aufwand lösen? Es gibt zwei grundsätzliche Ansätze. Diskutiere Deine Ideen in der Lerngruppe, im [Learnshop](https://css.pages.fhnw.ch/learnshops/), mit uns Dozierenden, …​

Für diese Aufgabe haben wir das Programmierprojekt *Merge Sort* vorbereitet (Link auf der [Index-Seite](index.html)\]).

Programmiere die beschriebene Lösungsstrategie als Methode `void merge(double[] a, int beg, int m, int end)`.

Vorbereitete Tests für die Methode `merge` findest Du in der Klasse `MergeTests`.
