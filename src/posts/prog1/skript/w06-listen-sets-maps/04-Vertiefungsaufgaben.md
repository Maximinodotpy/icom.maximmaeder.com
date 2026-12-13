# [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w06-listen-sets-maps/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

## 1\. Zahlenpaar finden

Zu Beginn dieses Semesters haben wir eine einfache [Beispielaufgabe](../w01-programmieren/lernprogramm.html#beispielaufgabe) gezeigt. Als Teilprobleme ([Dekomposition\!](../w02-dekomposition_und_invarianten/lernprogramm.html#chapter_decomposition)) davon haben wir vorgeschlagen:

1.  Wie kann die Textdatei gelesen werden?

2.  Wie werden aus je einer Zeile der Textdatei Zahlen?

3.  Wie können die bereits aus der Datei gelesenen Zahlen gespeichert werden? (Organisation im Speicher / Datenstruktur)

4.  Wie kann unter den Zahlen ein Paar gefunden werden, dessen Summe gerade der Wert von `x` ist?

5.  Wie lässt sich der genaue Ablauf des Programms beschreiben?

6.  Wie bringe ich das Programm konkret zum Laufen?

7.  Wie kann ich überprüfen, ob das Programm in allen Fällen korrekt funktioniert?

Nun sollst Du diese Aufgabe lösen. Programmiere dazu eine Funktion `boolean hasSum(int goal, String path)`, die ermittelt, ob sich in der mit `path` bezeichneten Textdatei zwei Zahlen lesen finden, die sich zu `goal` addieren.

Für die ersten beiden Teilaufgaben, das zeilenweise Lesen einer Textdatei, brauchst Du vielleicht noch etwas Unterstützung. Du kannst dazu diese beiden Methoden `openFile` und `nextInt` verwenden:

``` rouge highlight nowrap
BufferedReader openFile(String path) {
    try {
        return Files.newBufferedReader(Path.of(ClassLoader.getSystemResource(path).toURI()));
    } catch (Exception e) {
        throw new RuntimeException("Can't open file: " + path, e);
    }
}

Integer nextInt(BufferedReader reader) {
    try {
        String line = reader.readLine();
        if (line != null) return Integer.parseInt(line);
        else return null;
    } catch (Exception e) {
        return null;
    }
}
```

Du kannst damit ein Programm nach dem Muster der sequenziellen Suche aufbauen:

``` rouge highlight nowrap
    BufferedReader reader = openFile(path);
    Integer i = nextInt(reader);
    while (i != null && ... ) {
```

Auf der [Index-Seite](index.html) ist ein Repository verlinkt und dort im Package `…​exercise.pair` findest Du eine Vorlage für diese Aufgabe und Tests.

Die Datei `numbers.txt` im Verzeichnis `src/test/resources` enthält Beispieldaten. Zwei Zahlen aus dieser Datei addieren sich zu 1234567.

Damit kannst Du Dein Programm ausprobieren. Die Laufzeit sollte weniger als eine Sekunde sein.

## 2\. Sieb des Eratosthenes

Ein Lösungsansatz, um rasch alle Primzahlen bis zu einem maximalen Wert zu finden, ist das "Sieb des Eratosthenes". Die Idee dahinter ist, aus allen Zahlen von 2 bis zum maximalen Wert nach und nach alle nicht-Primzahlen wegzustreichen so, dass am Ende nur noch die Primzahlen übrig bleiben. Die Primzahlen werden also aus der Menge der Zahlen 2 bis `n` ausgesiebt.

Da 2 bekanntlich eine Primzahl ist, kann man in einer ersten Runde alle geraden Zahlen streichen (ausser der 2 selbst natürlich).

Die nächst grössere nicht gestrichene Zahl muss nun ebenfalls eine Primzahl sein, und deren Vielfache werden ebenfalls gestrichen. Also zunächst alle Vielfachen von 3, dann von 5, 7 usw.

Es genügt dabei, jeweils beim Quadrat der neu gefundenen Primzahl zu starten, denn alle kleineren Vielfachen wurden bereits entfernt.

Ist dieses Quadrat grösser als der maximale Wert, bis zu dem die Primzahlen gesucht werden sollen, hat man alle nicht-Primzahlen gestrichen und es sind nur noch die Primzahlen übrig.

[Hier](https://youtu.be/mX6VQtbNywg?t=91) findest Du ein Video, das dieses Verfahren zeigt.

Programmiere in der Klasse `…​.execise.eratosthenes.Eratosthenes` die Funktion `ArrayList<Integer> eratosthenes(int n)`, die dieses Verfahren implementiert und alle Primzahlen kleiner als `n` in einer aufsteigend sortierten Liste zurückgibt.

Für `n` = 100 sollte sich folgendes Resultat ergeben:

2,3,5,7,11,13,17,19,23,29,31,37,41,43,47,53,59,61,67,71,73,79,83,89,97

Für wie grosse Werte von `n` funktioniert Deine Lösung noch schnell?

## 3\. Lampen-Verzeichnis im SmartHome

|    |                                                                                                                                                                 |
| -- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| ** | Löse diese Aufgabe im selben Projekt, wie die [SmartHome Vertiefungsaufgabe in Woche 3](../w04-objekte-verbinden-kapseln/vertiefungsaufgaben.html#_smart_home). |

Füge der Klasse `Home` die Methode `public Lamp getLampByName(String name)` hinzu. Damit soll es möglich sein, Lampen anhand ihres Namens zu finden, ohne die Datenstruktur aus Raum- und Lampen-Arrays jedes Mal neu abzusuchen.

`getLampByName` soll zu Strings, die aus einem Raumnamen und einem Lampennamen (mit einem Schrägstrich `/` dazwischen) zusammengesetzt sind, das entsprechende Lampen-Objekt finden. Beispiele für solche Namen sind `Kitchen/Ceiling Lamp` und `Living Room/Table Lamp`.

Existiert keine Lampe mit dem angegebenen Namen, soll das Resultat `null` sein.

Die Methode `getLampByName` kannst Du mit *konstantem Laufzeitaufwand* (\\(O(1)\\)) implementieren. Dazu musst Du in der Klasse `Home` eine zusätzliche Instanzvariable einfügen mit einer geeigneten Datenstruktur, die im Konstruktor von `Home` initialisiert werden kann.

Du findest unten im Falt-Block eine Test-Methode, die Du z.B. in die Klasse `HomeTest` kopieren kannst.

**Test Programm**

``` rouge highlight nowrap
    @Test
    public void testLampIndex() {
        Lamp[] kitchenLamps = {
                new Lamp("Ceiling Lamp", 2.5)};
        Room kitchen = new Room("Kitchen", kitchenLamps);
        Lamp[] livingRoomLamps = {
                new Lamp("Table Lamp", 7.0),
                new Lamp("Ceiling Lamp", 13.6)};
        Room livingRoom = new Room("Living Room", livingRoomLamps);
        Lamp[] hallwayLamps = {
                new Lamp("Ceiling Lamp", 22.4),
                new Lamp("Mirror Lamp 1", 3.5)};
        Room hallway = new Room("Hallway", hallwayLamps);
        Lamp[] bedroomLamps = {
                new Lamp("Ceiling Lamp", 10.1)};
        Room bedroom = new Room("Bedroom", bedroomLamps);
        Room[] rooms = {kitchen, livingRoom, hallway, bedroom};
        Home home = new  Home(rooms);
        assertEquals(livingRoomLamps[0], home.getLampByName("Living Room/Table Lamp"));
        assertEquals(livingRoomLamps[1], home.getLampByName("Living Room/Ceiling Lamp"));
        assertEquals(bedroomLamps[0], home.getLampByName("Bedroom/Ceiling Lamp"));
        assertEquals(kitchenLamps[0], home.getLampByName("Kitchen/Ceiling Lamp"));
        assertEquals(null, home.getLampByName("Bedroom/Not existing Lamp"));
    }
```

**Zusatzaufgabe:**  
Falls Du die im [Lernprogramm](lernprogramm.html#motivation) diskutierten Methoden `installLamp` und `removeLamp` ebenfalls implementieren möchtest, kannst Du das tun. In diesem Fall müsstest Du auch überlegen, was Du tun musst, damit auch das Resultat von `getLampByName` nach Aufrufen davon weiterhin stimmt.

Überlege Dir auch, mit welchen Tests Du die Klasse `HomeTest` erweitern könntest.
