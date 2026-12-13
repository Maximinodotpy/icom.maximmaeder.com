# [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w04-objekte-verbinden-kapseln/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

## 1\. Smart Home

In dieser Übung arbeitest Du mit verknüpften Objekten in einer etwas grösseren GUI-Applikation, die ein SmartHome-System simuliert. Zudem übst Du nochmals die Denkweisen für algorithmische Probleme aus [Woche 2](../w02-dekomposition_und_invarianten/lernprogramm.html).

![smarthome](../_original/w04-objekte-verbinden-kapseln/resources/smarthome.png)

Im Package `….smarthome` in der Code-Vorlage für diese Woche findest Du die Vorlage für diese Applikation. Der Einstieg befindet sich in der Klasse `SmartHomeApp`. Diese Klasse kannst Du kurz anschauen, aber Du musst sie (im Gegensatz zu den anderen Klassen) nicht vollständig verstehen.

Die Klasse `Home` enthält eine Reihe von Methoden, welche Du implementieren wirst; diese werden aufgerufen, wenn die Buttons unten im GUI gedrückt werden. Zum Beispiel soll die Methode `turnAllOff` alle Lampen in allen Räumen im Haus ausschalten. Deine Lösungen sollen immer allgemein sein, das heisst mit beliebigen Zimmern und Lampen funktionieren. Du kannst sie mit dem GUI ausprobieren, aber es gibt zusätzlich Unit-Tests vorhanden, welche mit anderen Home-Konfigurationen arbeiten.

1.  Studiere die Klassen `Home`, `Room` und `Lamp` und zeichne ein passendes Objektdiagramm mit einem Beispiel-Home auf, z. B. Deinem eigenen Zuhause. (Gehe davon aus, dass alle Deine Lampen «smart» sind und erfinde gegebenenfalls ein paar Informationen.)

2.  Implementiere die Methode `turnAllOff` in der Klasse `Home`, welche alle Lampen in allen Räumen im Haus ausschaltet. Starte die `SmartHomeApp`, um das Resultat zu sehen, und führe die Unit-Tests in `HomeTest` aus, um Deine Lösung zu überprüfen. Die ersten beiden Tests sollten jetzt durchlaufen.

3.  Implementiere die restlichen Methoden in `Home`. Versuche jeweils, eine möglichst saubere [Blockstruktur](../w02-dekomposition_und_invarianten/lernprogramm.html#block-structures) für Deine Lösung zu finden und versuche, sämtliche Methoden ohne `break`, `continue` und *early return* zu schreiben. Hingegen könnte es nützlich sein, Hilfsmethoden zu definieren. Wenn Du es sinnvoll findest, kannst Du solche Methoden auch in den Klassen `Room` und `Lamp` programmieren. Für die letzte Methode, `nightMode`, sind sogar schon zwei Hilfsmethoden vorgegeben, die Du vorher implementieren und testen solltest.

## 2\. Gekapselte Adresse-Klasse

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

## 3\. Invarianten & Preconditions für Zeitspannen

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

## 4\. Bosses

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
    
    ![bosses](../_original/w04-objekte-verbinden-kapseln/resources/bosses.jpg)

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
