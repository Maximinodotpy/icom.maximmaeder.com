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
