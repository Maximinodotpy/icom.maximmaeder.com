# [Vertiefungsaufgaben: Suchen in Sequenzen](https://prog1.pages.fhnw.ch/2026hs/docs/w01-programmieren/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

Im [Lernprogramm](lernprogramm.html), bzw. im Unterricht am Montag hast Du die Grundlagen vom strukturierten Programmieren in Java kennengelernt (oder aufgefrischt) und diese vielleicht in den [Basisaufgaben](basisaufgaben.html) bereits etwas geübt. Anhand der folgenden Aufgaben lernst Du nun, wie Du für einige bestimmte Arten von Problemen *systematisch* gute Lösungen programmieren kannst. Dazu wirst Du zuerst eine Reihe von Überlegungen «auf Papier» entwickeln, aber diese in einem zweiten Schritt auch auf konkrete Programmierprobleme anwenden.

|    |                                                              |
| -- | ------------------------------------------------------------ |
| ** | Folgende Aufgaben bearbeiten wir im Gruppenanlass gemeinsam. |

## 1\. Suchen in Kartenstapeln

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

## 2\. Sequenzielles Suchen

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

### 2.1. Beispiel: Ermittle Anzahl der durch 4 teilbaren Zahlen

Zeichnet man so ein Array auf, kann man sich vorstellen, eine solche Schleife wäre eine Weile gelaufen und würde dann quasi mit einer Pausentaste angehalten, gerade wenn ein Durchlauf zu Ende ist, bevor der nächste beginnt (s. [Abbildung 1](#array_schema_with_i)).

![array schematic left marked](../_original/w01-programmieren/resources/array_schematic_left_marked.png)

Abbildung 1. **Schematische Darstellung eines Arrays mit markierten Elementen**

In [Abbildung 1](#array_schema_with_i) sind diejenigen Elemente farbig markiert, über die ein Programm nach obigem Muster Informationen angesammelt hat.

Wie diese *Informationen* repräsentiert werden, hängt natürlich von der zu lösenden Aufgabe ab. Betrachten wir das Beispiel, dass die Anzahl der durch 4 teilbaren Zahlen gesucht ist. Dann muss im Programm die Information repräsentiert sein, wie viele solche Elemente im bereits "abgesuchten Bereich" enthalten sind.

Information zu repräsentieren heisst im Allgemeinen, eine Programmvariable zu unterhalten. Nennen wir diese Variable hier kurz `n4` (die Anzahl von Vielfachen von 4 — der Gültigkeitsbereich dieser Variablen ist ja eher klein, es genügt also ein kurzer Name).

In der gefärbten Zeichnung in [Abbildung 1](#array_schema_with_i) kannst Du ablesen, wie sich der Wert von `n4` entwickeln muss, wenn `i` um eine Position nach rechts geschoben werden soll. Bei diesem Beispiel braucht es eine Fallunterscheidung:

-----

-----

Damit hast Du den Kern einer Lösung bereits programmiert. Was übrig bleibt, ist eine Wiederholungsanweisung, die diesen Kern umgibt und genügend oft ausführt.

**Aufgabe:** Markiere in [Abbildung 2](#array_schema) alle Elemente farbig, über die `n4` Information enthalten soll, *wenn das Programm fertig ist*. Leite daraus ab, welchen Wert die Variable `i` dann haben muss und trage sie in der Zeichnung am entsprechenden Ort ein.

![array schematic](../_original/w01-programmieren/resources/array_schematic.png)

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

### 2.2. Beispiel: Gibt es einen Wert grösser als 90?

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

### 2.3. Algorithmus: Sequenzielle Suche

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

### 2.4. Aufgaben für sequenzielles Suchen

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

## 3\. Binäre Suche

Spiele mit ein paar anderen Studierenden *Zahlenraten*:

Eine Person denkt sich eine Zahl zwischen 1 und 1'000 aus. Deine Aufgabe ist es, diese Zahl zu erraten. Dazu darfst Du nach einzelnen Zahlen fragen. Als Antwort erhältst Du die Information, ob die gedachte Zahl gleich, kleiner oder grösser der gefragten Zahl ist.

Welche Strategie wendest Du beim Raten an? Warum?

Das bei diesem Spiel optimale Verfahren — der optimale Algorithmus — ist bekannt unter dem Namen *binäre Suche* oder *binary search*.

Die Grundidee ist einfach zu verstehen und zu erklären. Um sie fehlerfrei und ohne langes Herumprobieren (*debuggen?*) in ein Programm umzusetzen, lohnt es, ein paar grundlegende Überlegungen anzustellen. Beginne nochmal mit einer Veranschaulichung mit Zahlenkarten.

### 3.1. Binäre Suche mit Zahlenkarten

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

### 3.2. Binäre Suche im Array aufzeichnen

Vermutlich habt Ihr beim Experiment mit den Zahlenkarten in den meisten Fällen *zwei Markierungen* benötigt, um zu kennzeichnen, auf welchen Karten zu kleine Zahlen stehen und auf welchen zu grosse.

Ein Computerprogramm wird dementsprechend *zwei Indexvariablen* benötigen, um die Elemente eines Arrays genauso aufzuteilen. [Abbildung 3](#array_schema_with_i_j) zeigt diese Situation schematisch.

![array schematic with i j](../_original/w01-programmieren/resources/array_schematic_with_i_j.png)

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
    
    ![array schematic with i m j](../_original/w01-programmieren/resources/array_schematic_with_i_m_j.png)
    
    Abbildung 4. Schematische Darstellung mit Index `m`

4.  Nimm an, an der Stelle `m` enthalte das Array eine Zahl, die *grösser* ist als der vorgegebene Wert. Markiere in [Abbildung 5](#array_schema_with_i_m_j_2) analog zu [Abbildung 3](#array_schema_with_i_j) das *erweiterte Wissen*, das sich daraus ergibt.
    
    Zeichne ausserdem ein, welches Element der Index `j` jetzt neu bezeichnen muss so, dass es mit Deiner Antwort auf 2. übereinstimmt.
    
    ![array schematic with i m j](../_original/w01-programmieren/resources/array_schematic_with_i_m_j.png)
    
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
    
    ![array difficult choice](../_original/w01-programmieren/resources/array_difficult_choice.png)
    
    Also: `i` ist der Index des letzten Elements, von dem bekannt ist, dass es zu klein ist, und `j` ist der Index des letzten Elements, über das noch nichts bekannt ist.
    
    Dann musst Du anstelle von `int m = (i + j) / 2;` schreiben `int m = (i + j + 1) / 2;`.
    
    Der Grund: In diesem — und nur in diesem Fall — ist es wichtig, dass bei der Division einer ungeraden Zahl auf- und nicht abgerundet wird.

6.  Dieser Programmblock muss nun so lange wiederholt werden, bis die genaue Grenze zwischen den zu kleinen und den zu grossen Werten bekannt ist.
    
    Zeichne in [Abbildung 6](#array_schema_binsearch_end) eine solche Situation ein. Auf welche Elemente müssen dann Index `i` und `j` verweisen in Einklang mit Deiner Festlegung in 1. und 2.?
    
    ![array schematic](../_original/w01-programmieren/resources/array_schematic.png)
    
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

## 4\. Programmieraufgaben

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

### 4.1. Sequenz sequenzieller Suchen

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

### 4.2. Binäre Suche nach erstem Element

Programmiere eine binäre Suche, die in einem Array von aufsteigend angeordneten ganzen Zahlen nach einem angegebenen Wert sucht. Im Array können *gleiche Werte mehrfach* enthalten sein. Dein Programm soll immer *den ersten* davon, also den mit dem kleinsten Index finden.

Ist das gesuchte Element im Array nicht enthalten, ist die Position gesucht, an der es gemäss der Ordnung eingefügt werden müsste.

![sample array](../_original/w01-programmieren/resources/sample_array.png)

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
