# [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w11-standardschnittstellen-und-callback/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

## 1\. Labyrinthe mit Schlaufen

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

## 2\. Flood Fill

In dieser Aufgabe erweiterst Du eine einfache Mal-App um ein nützliches Feature namens *Flood Fill*, das Du wahrscheinlich aus Bildbearbeitungsprogrammen kennst und dort meistens ein Kübel-Symbol hat: ![fill drip solid](../_original/w11-standardschnittstellen-und-callback/resources/fill-drip-solid.svg)

![draw flood fill](../_original/w11-standardschnittstellen-und-callback/resources/draw-flood-fill.webp)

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
    
    ![flood fill neighbors](../_original/w11-standardschnittstellen-und-callback/resources/flood-fill-neighbors.png)
    
    **Tipp 2**
    
    Wie könnte eine [rekursive Lösung](../w09-rekursion-backtracking/lernprogramm.html#recursive-solutions) für dieses Problem aussehen, bzw. wie kannst Du das Problem in kleinere *Teilprobleme* zerlegen?
    
    Zum Beispiel so: Wenn das Pixel mit den Koordinaten (*x*, *y*) die gesuchte Farbe hat, dann sind die erreichbaren Pixel von (*x*, *y*) aus das Pixel bei (*x*, *y*) selbst, plus die erreichbaren Pixel von den (bis zu) vier direkten Nachbarn (*x*, *y* − 1), (*x* + 1, *y*), (*x*, *y* + 1) und (*x* − 1, *y*):
    
    ![flood fill recursion](../_original/w11-standardschnittstellen-und-callback/resources/flood-fill-recursion.png)
    
    Allerdings musst Du sicherstellen, dass Du von einem Nachbarn aus nicht wieder zu (*x*, *y*) zurückkehrst, sonst wird das zu lösende Problem nicht verkleinert und es gibt keinen Fortschritt (sondern eine Endlosrekursion).
    
    **Tipp 3**
    
    Wann soll die Rekursion abbrechen, also wie lautet der *Basisfall*? Ganz einfach: Wenn das Pixel mit den Koordinaten (*x*, *y*) eine andere Farbe hat als das Startpixel – dann gibt es für diese Koordinaten nichts mehr zu tun.
    
    Das Problem der Endlosrekursion löst Du am einfachsten, indem Du das Pixel mit den Koordinaten (*x*, *y*) einfärbst, *bevor* Du zu den Nachbarn übergehst: Wenn die Rekursion zu einem bereits besuchten Pixel zurückkehrt, dann hat dieses Pixel bereits die neue Farbe und der Basisfall tritt ein. Dadurch wird auch jedes Pixel nur einmal eingefärbt und seine Nachbarn nur einmal weiterverfolgt, selbst wenn es von mehreren Nachbarn aus erreicht wird.
    
    Zusätzlich musst Du natürlich noch sicherstellen, dass die Rekursion nicht über den Bildbereich hinausläuft. Das kannst Du entweder als zusätzlichen Basisfall formulieren oder vor einem Rekursionsaufruf prüfen.
    
    **Tipp 4**
    
    Da man für den Basisfall prüfen muss, ob das Pixel die gleiche Farbe hat wie das angeklickte Pixel, muss die Farbe des angeklickten Pixels bei der Rekursion «mitgegeben» werden.
    
    Die vom Interface vorgegebene `fill`-Methode hat aber als Parameter nur das Bild, die Koordinaten und die *neue* Farbe. Du kannst das Problem lösen, indem Du die vorgegebene `fill`-Methode nur als *Fassade* verwendest, welche die Farbe des angeklickten Pixels ermittelt und dann eine private Hilfsmethode mit einem zusätzlichen Parameter `oldColor` aufruft, welche die eigentliche Rekursion implementiert.

## 3\. Flood Fill iterativ

|    |                                            |
| -- | ------------------------------------------ |
| ** | Diese Aufgabe baut auf der vorherigen auf. |

Deine bisherige Implementierung des Flood-Fill-Algorithmus hat ein Problem, das sie für die Praxis unbrauchbar macht. In dieser Aufgabe implementierst Du mehrere weitere Flood-Fill-Varianten und arbeitest nochmals mit verschiedenen Arten von Schnittstellen.

1.  Worin könnte das Problem der rekursiven Implementierung liegen und wann tritt es auf?
    
    Wenn Du keine Idee hast, dann versuche Folgendes: Ändere in `DrawingApp` die Bildgrösse, indem Du die Konstanten `IMG_WIDTH` und `IMG_HEIGHT` auf je 100 setzt (und ggf. die `SCALE`-Konstante reduzierst). Starte die App und «flute» das Bild mit einer neuen Farbe. (Evtl. musst Du die Bildgrösse weiter erhöhen, damit das Problem sichtbar wird.) Was stellst Du fest?
    
    **Lösung**
    
    Bei einer grossen zu füllenden Fläche kann die rekursive Implementierung einen *Stack-Overflow* erzeugen:
    
    ![flood fill stack overflow](../_original/w11-standardschnittstellen-und-callback/resources/flood-fill-stack-overflow.gif)
    
    Das Problem ist, dass die Rekursionstiefe im Worst Case gleich der Anzahl der zu füllenden Pixel ist, d. h. dass für *jedes Pixel* ein neues Frame auf den [Call-Stack](../w09-rekursion-backtracking/lernprogramm.html#call-stack) gelegt wird.
    
    Der Worst Case tritt ein, wenn die ganze Fläche quasi «in einem Rutsch» gefüllt werden kann. Im Gegensatz dazu kann es vorkommen, dass mehrere Teilflächen nacheinander gefüllt werden; dann ist die Rekursionstiefe kleiner, da verschiedene Teilflächen von verschiedenen Aufrufketten gefüllt werden:
    
    ![flood fill no stack overflow](../_original/w11-standardschnittstellen-und-callback/resources/flood-fill-no-stack-overflow.webp)
    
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
    
    ![flood fill worklists](../_original/w11-standardschnittstellen-und-callback/resources/flood-fill-worklists.webp)
    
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
    

## 4\. To-do-App mit Task-Prioritäten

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
