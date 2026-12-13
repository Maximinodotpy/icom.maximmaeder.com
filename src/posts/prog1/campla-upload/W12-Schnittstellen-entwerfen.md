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
