# [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w10-polymorphie-und-interfaces/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

## 1\. Swiss Map

In dieser Aufgabe setzt Du die Maps-Applikation um, für welche Du im Lernprogramm bereits eine [Schnittstelle entworfen](lernprogramm.html#maps-app-exercise) hast. Die GUI-Bibliothek schreibst Du allerdings nicht selbst und wirst deshalb eine vorgegebene Schnittstelle verwenden müssen, nicht Deine eigene.

![map](../_original/w10-polymorphie-und-interfaces/resources/map.png)

Als GUI-Bibliothek setzt Du jene ein, die schon in [verschiedenen](../w03-objekte-klassen/challenge-aufgaben.html#pong) [Aufgaben](../w04-objekte-verbinden-kapseln/vertiefungsaufgaben.html#_smart_home) [zum Zug](../w04-objekte-verbinden-kapseln/challenge-aufgaben.html#asteroids) gekommen ist. Eine vollständige Schnittstellen-Dokumentation der GUI-Bibliothek findest Du unter <https://gui.pages.fhnw.ch/gui/apidocs/>. In diesen Programmen wurde eine einfache Schnittstelle verwendet, mit welcher die Applikation mittels einer Hauptschleife an einem zentralen Ort sämtliche User-Eingaben verarbeitet und alle Dinge gezeichnet hat.

Die `Gui`-Bibliothek bietet jedoch noch eine zweite Schnittstelle im Package `ch.trick17.gui.component`, die es Dir erlaubt, einzelne GUI-Komponenten zu registrieren, welche sich selbstständig zeichnen und auf User-Eingaben reagieren. Dazu ist eine kleine Hierarchie von Interfaces vorgegeben:

![interfaces](../_original/w10-polymorphie-und-interfaces/resources/interfaces.svg)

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

## 2\. Labyrinth-Algorithmen implementieren

In dieser Aufgabe entwirfst Du verschiedene Algorithmen, um in Labyrinthen ein Ziel zu finden. Du findest in der Vorlage für diese Woche im Package `….labyrinth` bereits ein vollständiges Programm `LabyrinthApp`, welches eine Figur in einem Labyrinth anzeigt. Stelle es Dir als eine Art Spiel mit mehreren Levels vor – ausser, dass Du nur ein einziges Mal ins Spiel eingreifen kannst: ganz am Anfang, wenn Du den Algorithmus angibst.

![labyrinth](../_original/w10-polymorphie-und-interfaces/resources/labyrinth.webp)

Dasselbe Grundprogramm mit verschiedenen Algorithmen durchzuführen ist ein Paradebeispiel für Polymorphie. Entsprechend gibst Du Deine Navigations-Algorithmen an, indem Du mehrere Klassen schreibst, die alle ein vorgegebenes Interface implementieren.

1.  Starte `LabyrinthApp`. Es wird das erste Level angezeigt, aber die Figur bewegt sich noch nicht, da noch kein Navigations-Algorithmus definiert wurde. Erstelle als Erstes eine Klasse `StupidAlgorithm`, welche das `NaviAlgorithm`-Interface implementiert. Die Methode `navigate` bekommt als Argument ein `Figure`-Objekt, welches die Figur im Labyrinth repräsentiert.
    
    Du kannst die Figur mit `turnLeft()`, `turnRight()`, und `moveForward()` steuern. Ausserdem kannst Du Abfragen machen: `pathAhead()`, `pathToTheLeft()`, `pathToTheRight()` und `isGoalReached()`. Der `StupidAlgorithm` soll mit einer `while`-Schleife einfach so lange *geradeaus* steuern, bis das Ziel erreicht ist.
    
    Erstelle dann in `LabyrinthApp` an der Stelle `TODO` ein `StupidAlgorithm`-Objekt. Damit solltest Du die ersten beiden Level schaffen, aber weitere kaum.

2.  Schreibe einen zweiten Algorithmus namens `TryStraightFirst`, welcher in jedem Schleifendurchlauf überprüft, ob es geradeaus weitergeht, und in dem Fall einen Schritt nach vorne macht. Falls es keinen Pfad geradeaus gibt, wird links oder rechts versucht. Sollte das alles nicht gehen, soll die Figur umkehren (180°).
    
    Mit diesem Algorithmus solltest Du die ersten vier Levels schaffen. Denke daran, in der `main`-Methode den `StupidAlgorithm` mit dem `TryStraightFirst` zu ersetzen.

3.  Für die letzten Levels musst Du Dir was Besseres überlegen. Finde einen allgemeinen Algorithmus, der für alle diese Labyrinthe funktioniert und implementiere ihn in einer Klasse `BacktrackingAlgorithm`. Tipp: Der Name ist Programm.😉

Für die drei Klassen sind auch Unit-Tests vorgegeben, welche testen, ob der Algorithmus die entsprechenden Levels besteht. Die Tests sind auskommentiert, da die Klassen zu Beginn ja noch nicht vorhanden sind und der Code deshalb nicht kompilieren würde.

## 3\. Schnittstelle für Datenvisualisierung entwerfen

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
