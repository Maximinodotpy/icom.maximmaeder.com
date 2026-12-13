# [Vertiefungsaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w08-collections-iteratoren/vertiefungsaufgaben.html)

[**](vertiefungsaufgaben.pdf)

## 1\. Text-Analyse

Programmiere eine Klasse `WordCounter` entsprechend dem nachfolgenden Muster.

Objekte dieser Klasse sollen benutzt werden können, um das am häufigsten auftretende Wort in einem (grösseren) Text zu ermitteln. Mit der Methode `add` können nach und nach die Wörter eines Textes zu diesen Objekten hinzugefügt werden.

Die `WordCounter`-Objekte müssen eine geeignete interne Datenstruktur unterhalten, um die relevante Information zu sammeln. Überlege, welche der Dir inzwischen bekannten *Collection*-Typen sich für die Aufgabe eignen.

Die Methode `topWord` soll dann das am häufigsten vorkommende Wort zurückgeben. Bei gleicher Häufigkeit mehrerer Wörter einfach eines davon.

Überlege dabei auch, was für Dich als "gleiches Wort" zählt: Sind z.B. "The" und "the" dasselbe Wort?

``` rouge highlight nowrap
public class WordCounter {

    public void add(String word) {
        // TODO: add `word` to your data structure
    }

    public String topWord() {
        // TODO: return the word most frequently occurring in your data structure
        return "";
    }
}
```

Du kannst Deine Lösung beispielsweise mit dem [Gesamtwerk von William Shakespeare](https://www.gutenberg.org/ebooks/100.txt.utf-8) bei *Project Gutenberg* testen. Diesen Text sowie ein Testprogramm findest Du in der aktuellen Code-Vorlage.

*Falls Du eine zusätzliche Herausforderung suchst:*  
Programmiere eine zusätzliche Methode `String topWordK(int k)` für den `WordCounter`, die das am `k`-häufigsten vorkommende Wort zurückgibt. Alternativ kannst Du eine Methode `String[] topWords(int k)` programmieren, die ein Array mit den `k` häufigsten Wörtern zurückgibt.

## 2\. Lotterie

Implementiere eine Lotterie, welche zuerst Lose verkauft, dann 6 Gewinnzahlen zieht und schliesslich Gewinne ausbezahlt. Verwende dabei *Collections* aus dem *Java Collection Framework*.

Die Lotterie besteht aus zwei Klassen, `Lottery` und `Ticket`. Die beiden Klassen arbeiten eng zusammen und können folgendermassen verwendet werden:

``` rouge highlight nowrap
Lottery lottery = new Lottery(42); // Zahlen 1 bis 42

// wähle 6 Zahlen und kaufe ein Los:
Ticket tic = lottery.buyTicket(new Integer[]{1, 42, 23, 8, 12, 37});

// jetzt wird gezogen:
lottery.draw();
IO.println("Gewinnzahlen: " + lottery.getWinningNumbers());

// Los "kennt" jetzt die korrekten Zahlen und berechnet den Gewinn:
IO.println("Los " + tic.getId() + ":");
IO.println("Richtige: " + Arrays.toString(tic.getCorrectNumbers()));
IO.println(tic.getPrize() + " CHF gewonnen!");
```

Eine Besonderheit ist, dass der Client-Code selbst nicht direkt `Ticket`-Objekte erstellen kann – nur die `Lottery` kann das, da der Konstruktor von `Ticket` nicht `public` ist, sondern die Default-Sichtbarkeit "package-private" hat (und sich `Ticket` und `Lottery` im selben Package befinden). Zudem hat jedes `Ticket`-Objekt eine Referenz zur `Lottery`, welche das `Ticket` ausgestellt hat; dadurch kann ein `Ticket` die Gewinnzahlen der Lotterie abfragen und so die korrekten Zahlen und den Gewinn bestimmen.

1.  Die Code-Vorlage enthält bereits Teile der Klassen `Lottery` und `Ticket` und zudem ein fertiges Programm `LotteryApp`, mit dem man Lose kaufen und den Gewinn berechnen kann. Mache Dich mit dem vorhandenen Code vertraut.
    
    Implementiere dann die Methode `buyTicket` in `Lottery`. Diese erstellt ein `Ticket` mit einer neuen ID und den gegebenen Zahlen und gibt das Ticket zurück. Das erste Ticket bekommt die ID 1, das zweite die ID 2, usw. Die Methode muss zudem prüfen, dass die gegebenen Zahlen für das Ticket gültig sind, d. h. genau 6 Zahlen vorhanden sind, alle zwischen 1 und der Höchstzahl liegen, und auch 6 *verschiedene* gewählt wurden. Die ersten zwei Tests in `LotteryTest` prüfen dieses Verhalten.

2.  Implementiere die Methode `Lottery.draw`, welche die Ziehung durchführt, d. h. 6 zufällige, *verschiedene* Gewinnzahlen auswählt und speichert. Diese können anschliessend mit `getWinningNumbers` abgefragt werden. Die nächsten drei Unit-Tests sollten damit durchlaufen.

3.  Die Lotterie hat zwei Zustände: "vor der Ziehung" und "nach der Ziehung". Viele Methoden dürfen nur in einem der beiden Zustände aufgerufen werden. Zum Beispiel darf `getWinningNumbers` erst nach der Ziehung aufgerufen werden; vorher wird eine `IllegalStateException` geworfen (*state* = Zustand). Umgekehrt darf `draw` nach der Ziehung nicht noch einmal aufgerufen werden. Ähnliches gilt für `buyTicket`\! Ergänze wo nötig die Methoden so, dass die nächsten drei Unit-Tests durchlaufen.

4.  Zum Schluss musst Du noch den Konstruktor und drei Methoden in `Ticket` implementieren. Entscheide Dich für eine Datenstruktur, in der die zum `Ticket` gehörigen Zahlen in einer Instanzvariablen gespeichert werden sollen und ergänze eine solche Variable.
    
    Implementiere dann `getNumbers` so, dass alle Zahlen des Tickets zurückgegeben werden. `getCorrectNumbers` soll ein Array mit den korrekten Zahlen auf dem Los zurückgeben, also jene, welche zu den gezogenen Gewinnzahlen gehören.
    
    Aufgrund der Anzahl korrekter Zahlen soll `getPrize` schliesslich den Gewinn für dieses Los berechnen. Bei 0 korrekten Zahlen ist der Gewinn 0 Franken, bei einer einzigen Zahl 5 Franken. Für jede weitere korrekte Zahl verzwanzigfacht sich der Gewinn; bei einem "Sechser" kommt man somit auf 16'000'000 Franken.

Führe zum Schluss die `LotteryApp` aus und versuche Dein Glück\! 🍀
