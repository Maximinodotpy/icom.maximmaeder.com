# [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w06-listen-sets-maps/basisaufgaben.html)

[**](basisaufgaben.pdf)

## 1\. Code mit Listen lesen

Welche Ausgabe produziert folgendes Programmstück, wenn `contacts` zu Beginn eine leere Liste enthält?

``` rouge highlight nowrap
contacts.add(new Contact("Hanna Müller", "hanna@muell.er"));
contacts.add(new Contact("Max Monstermann", "max@gmail.com"));
contacts.add(new Contact("Lena Lane", "lena@students.fhnw.ch"));
contacts.add(new Contact("Tony Schwach", "tony@se.com"));

contacts.remove(1);
contacts.add(0, contacts.get(2));
contacts.remove(contacts.size() - 1);

for (int i = 0; i < contacts.size(); i++) {
    IO.println(contacts.get(i).getEmail());
}
```

**Lösung**

``` nowrap
tony@se.com
hanna@muell.er
lena@students.fhnw.ch
```

## 2\. Listen-Rätsel

Da Listen eine dynamische Grösse haben, muss man anders mit ihnen arbeiten als mit Arrays. Versuche, folgende "Rätsel" zu lösen:

1.  Programm `ListeLeeren`: alle Elemente aus der Liste entfernen, mit einer Schleife und mit der Methode `remove(int)` von `ArrayList`

2.  Programm `ElementeVerdoppeln`: alle Elemente in der Liste verdoppeln, mit einer Schleife und der Methode `add(int, E)`

3.  Programm `ListeUmkehren`

4.  Programm `DuplikateEntfernen`

## 3\. `ArrayList`-Fail

`ArrayList` bietet viele nützliche Operationen, aber nicht alle davon sind effizient. Eine falsche Verwendung gewisser Operationen kann zu massiven Performance-Problemen führen. Als Beispiel sei folgendes Programm gegeben, welches alle Strings mit gerader Länge aus einer `ArrayList` entfernt:

``` rouge highlight nowrap
List<String> list = new ArrayList<>();
// Liste füllen…

int i = 0;
while (i < list.size()) {
    String s = list.get(i);
    if (s.length() % 2 == 0) {
        list.remove(i);
    } else {
        i++;
    }
}
```

Für 50'000 Elemente wurde auf einem bestimmten Rechner eine Laufzeit von 0.15 Sekunden gemessen. Für 500'000 Elemente stieg die Laufzeit auf 15 Sekunden. Und für 5'000'000 Elemente dauerte das Programm über 15'000 Sekunden, also mehr als 4 Stunden\!

1.  Versuche anhand Deiner Kenntnisse über `ArrayList` zu erklären, warum das Programm für eine grössere Anzahl Elemente so viel langsamer wird.

2.  Findest Du einen effizienteren Ansatz, um alle Strings mit gerader Länge aus einer `ArrayList` zu entfernen?

**Lösungen**

1.  Die `remove`-Methode von `ArrayList` ist ineffizient, da sie alle Elemente nach dem gelöschten Element verschieben muss. Wenn von 5'000'000 Elementen etwa die Hälfte entfernt wird, resultiert das in ungefähr 2'500'000 × 2'500'000 Verschiebungen insgesamt\!

2.  Eine effizientere Lösung ist, die Elemente, die *nicht entfernt* werden sollen, in einer neuen `ArrayList` zu sammeln:
    
    ``` rouge highlight nowrap
    List<String> result = new ArrayList<>();
    for (int i = 0; i < list.size(); i++) {
        String s = list.get(i);
        if (s.length() % 2 == 1) {
            result.add(s);
        }
    }
    ```
    
    Im Gegensatz zur `remove`-Methode ist die `add(s)`-Methode von `ArrayList` effizient, da keine Elemente verschoben werden müssen. Selbst wenn man danach die originale `list` leert und die Elemente von `result` wieder in `list` zurückkopiert, dauert das immer noch um Welten weniger lang als die ursprüngliche Lösung (weniger als 1 Sekunde für 5'000'000 Elemente auf einem modernen Rechner).
