# [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w03-objekte-klassen/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

## 1\. Von prozedural zu objektorientiert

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

## 2\. Energy Meter

Um das Programmieren von Objektmethoden zu üben, implementierst Du in dieser Aufgabe eine kleine Komponente, die in einem Adventure-Spiel verwendet werden könnte: einen *Energy-Meter*, der einen Player-Zustand wie Leben, Magie oder Ausdauer verwaltet. Ein bekanntes Beispiel ist der Magic-Meter in verschiedenen Zelda-Spielen:

![magic meter](../_original/w03-objekte-klassen/resources/magic-meter.png)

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

## 3\. To-do-App

In dieser Aufgabe programmierst Du eine Konsolen-Applikation, welche es Dir erlaubt, To-dos zu notieren, aufzulisten und als erledigt zu markieren. Die To-dos modellierst Du als Objekte einer Klasse `Task`. Die Applikation soll am Ende so funktionieren:

![todo app](../_original/w03-objekte-klassen/resources/todo-app.gif)

Entwerfe das Programm so, dass z. B. nach folgenden vier Eingaben:

``` nowrap
add Waschen
add Lernen
add Einkaufen
mark done 0
```

folgende Objekte vorhanden sind:

![todo app objekte](../_original/w03-objekte-klassen/resources/todo-app-objekte.png)

Das Grundgerüst, welches die Befehle vom User einliest und parst, ist im Package `….todo` bereits vorhanden. Deine Aufgabe ist es, die `Task`-Klasse zu implementieren, in `ToDoApp` ein Array für `Task`-Objekte zu erstellen und drei vorgegebene Methoden zu implementieren. Folge dazu den `// TODO`s im Programm und beachte die Methodenkommentare, welche Dir Hinweise darauf geben, was die Methoden tun sollen.
