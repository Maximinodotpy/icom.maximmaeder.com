# [Lernprogramm](https://prog1.pages.fhnw.ch/2026hs/docs/w12-schnittstellen-entwerfen-und-implementieren/lernprogramm.html)

[**](lernprogramm.pdf)

## Übersicht

Hier noch ein Vorschlag für ein paar Schritte, um Schnittstellen für gemeinsames Arbeiten zu entwerfen.

1.  Schreibe die Abläufe zwischen benutzenden Personen und dem geplanten System als *Szenarien* auf.

2.  Überlege, was für *Objekte* an der Ausführung dieser Szenarien beteiligt sein könnten bzw. wie Du die Verantwortung auf mehrere Objekte aufteilen möchtest.  
    Denke dabei an die Strukturierung der Daten, an Schutz durch Information Hiding und an die Zerlegung aufwändiger Operationen in Teilaufgaben, die verschiedene Objekte übernehmen und die sich so auch auf mehrere Personen verteilen lassen.

3.  Überlege, wie diese Objekte *gemeinsam* die in den Szenarien beschriebenen Abläufe ausführen können.

4.  Leite daraus die *Schnittstellen* der Objekte ab. Auf dieser Basis lässt sich die Implementierung auf mehrere Personen aufteilen.

## 1\. Szenarien aus User-Sicht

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

## 2\. Objekte / Verantwortung teilen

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

![sortdemo simple object diagram](../_original/w12-schnittstellen-entwerfen-und-implementieren/resources/sortdemo_simple_object_diagram.png)

## 3\. Zusammenarbeit / Schnittstellen

Beantwortet gemeinsam die Fragen:

  - Wie arbeiten die Objekte zusammen, um die gestellte Aufgabe zu lösen?

  - Wie laufen die Szenarien als Folge von Methodenaufrufen ab?

Skizziert Sequenzdiagramme.

**Zum Beispiel**:

![sortdemo simple sequence diagram](../_original/w12-schnittstellen-entwerfen-und-implementieren/resources/sortdemo_simple_sequence_diagram.png)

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

## 4\. Aufteilung der Arbeit

Auf der Basis solcher Schnittstellen könnt Ihr nun vereinbaren, wer welche Schnittstellen implementiert, d. h. die notwendigen Klassen dafür programmiert.

Vereinbart dabei nicht nur die Signaturen, sondern auch, was jede Methode genau tun soll: Was muss beim Aufruf gelten (*Precondition*, z. B. gültige Indizes bei `less` und `swap`), und was gilt danach (*Postcondition*, z. B. dass nach `swap` die beiden Werte vertauscht sind)?
