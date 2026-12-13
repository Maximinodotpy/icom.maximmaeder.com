# [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w03-objekte-klassen/basisaufgaben.html)

[**](basisaufgaben.pdf)

## 1\. Klassen: Struktur & Syntax

Wähle aus folgenden Code-Zeilen die richtigen aus, um eine Klasse für E‑Books zusammenzustellen, mit Titel, Autor und Seitenzahl. Titel und Autor sollen via Konstruktor-Parameter initialisiert werden und die Seitenzahl mit 0; eine Methode `format` gibt einen String in der Form `<Autor>: <Titel>` zurück.

Bringe die Code-Zeilen in die richtige Reihenfolge (zuerst Attribute, dann Konstruktor, dann Methode) und achte auf korrekte Einrückung.

## 2\. Klassen und Client-Code

Gegeben sei folgende Klasse:

``` rouge highlight nowrap
public class Movie {
    String title;
    int year;
    int length;          // minutes
    int currentPlayTime; // minutes

    public Movie(String title, int year, int length) {
        this.title = title;
        this.year = year;
        this.length = length;
    }

    public void play(int minutes) {
        if (minutes >= 0) {
            currentPlayTime = Math.min(currentPlayTime + minutes, length);
        }
    }

    public int timeLeft() {
        return length - currentPlayTime;
    }
}
```

Welche der folgenden Codestücke stellen gültigen (kompilierbaren) Client-Code für die Klasse `Movie` dar? Falls ein Codestück gültig ist, welche Ausgabe erzeugt es?

1.  ``` rouge highlight nowrap
    Movie.length = 60;
    Movie.currentPlayTime = 30;
    IO.println(Movie.timeLeft());
    ```

2.  ``` rouge highlight nowrap
    Movie matrix = new Movie("The Matrix", 1999, 136);
    matrix.play(120);
    IO.println(matrix.timeLeft());
    ```

3.  ``` rouge highlight nowrap
    Movie movie = new Movie("Inception", 2010, 148);
    movie = "Interstellar";
    IO.println(movie);
    ```

4.  ``` rouge highlight nowrap
    Movie darkKnight = new Movie("The Dark Knight", 2008, 152);
    darkKnight.play = 120;
    IO.println(darkKnight.timeLeft);
    ```

5.  ``` rouge highlight nowrap
    Movie m = new Movie("Back to the Future", 1985, 116);
    m = new Movie("Back to the Future II", 1989, 108);
    m = new Movie("Back to the Future III", 1990, 118);
    IO.println(m.title);
    ```

6.  ``` rouge highlight nowrap
    Movie oceans = new Movie();
    oceans.title = "Ocean’s Eleven";
    oceans.year = 2001;
    oceans.length = 116;
    IO.println(oceans.timeLeft());
    ```

7.  ``` rouge highlight nowrap
    Movie starWars = new Movie("Star Wars", 1977, -121);
    IO.println(starWars.timeLeft());
    ```

**Lösungen**

1.  **Ungültig:** Auf Attribute und Instanzmethoden kann man nicht über die Klasse zugreifen, sondern nur über ein bestimmtes Objekt.

2.  **Gültig.** Ausgabe: `16`.

3.  **Ungültig:** Die Variable `movie` hat den Typ `Movie`, deshalb kann man ihr auf der zweiten Zeile keinen String zuweisen.

4.  **Ungültig:** `play` ist eine Methode, kein Attribut, genauso `timeLeft`.

5.  **Gültig.** Ausgabe: `Back to the Future III`.

6.  **Ungültig:** Die Klasse `Movie` definiert einen Konstruktor mit drei Parametern, deshalb kann man mittels `new Movie()` kein Objekt erzeugen.

7.  **Gültig.** Die Klasse `Movie` gibt nicht vor, welche Werte für `length` legal sind. Wie das geht, wirst Du später im Semester sehen. Ausgabe: `-121`.

## 3\. Objektmethode schreiben

Schreibe auf Papier oder in einem einfachen Texteditor eine `format`-Methode für die Klasse `Movie` oben, sodass folgender Client-Code kompiliert:

``` rouge highlight nowrap
Movie empire = new Movie("The Empire Strikes Back", 1980, 124);
empire.play(118);
IO.println(empire.format());
```

und die Ausgabe wie folgt aussieht:

``` nowrap
The Empire Strikes Back (1980): 6 minutes left
```

Kopiere die `Movie`-Klasse und Deine `format`-Methode anschliessend in Deine IDE, füge eine `main`-Methode hinzu und überprüfe, ob alles wie gewünscht funktioniert.

**Lösung**

``` rouge highlight nowrap
public String format() {
    return title + " (" + year + "): " + timeLeft() + " minutes left";
}
```

Beachte den Aufruf `timeLeft()`, der eine weitere Methode desselben Objekts aufruft (also auf `this`).

## 4\. Overloading

Gegeben seien folgende Methoden. (Diese sind `static`, d. h. sie gehören zu keinem Objekt, sondern funktionieren für sich alleine.)

``` rouge highlight nowrap
public static void foo(int a) {
    IO.println(a);
}

public static void foo(double a, double b) {
    IO.println(a + "," + b);
}

public static void foo() {
    IO.println("foo");
}
```

Bestimme für folgende Aufrufe, ob sie gültig sind und welche Ausgabe sie erzeugen.

1.  `foo(23);`

2.  `foo(2.5,-0.5);`

3.  `foo(4,10);`

4.  `foo(1,2,3);`

5.  `foo();`

6.  `foo(12.0);`

7.  `foo(3.5,0);`

8.  `foo("foo");`

**Lösungen**

1.  `23`

2.  `2.5,-0.5`

3.  `4.0,10.0`

4.  ungültig: keine Version der Methode `foo` mit drei Parametern vorhanden

5.  `foo`

6.  ungültig: keine Version der Methode `foo` mit einem einzelnen `double`-Parameter vorhanden

7.  `3.5,0.0`

8.  ungültig: keine Version der Methode `foo` mit einem einzelnen `String`-Parameter vorhanden

## 5\. Objekte und Referenzen

Gegeben sei wieder die `Movie`-Klasse oben und folgender Client-Code:

``` rouge highlight nowrap
Movie m1 = new Movie("Toy Story", 1995, 81);
Movie m2 = new Movie("Up", 2009, 96);
Movie m3 = m2;

m1.play(30);
m2.play(30);
m3.play(30);

IO.println(m1.timeLeft());
IO.println(m2.timeLeft());
IO.println(m3.timeLeft());
```

1.  Zeichne ein Diagramm, das alle Variablen, Werte, Objekte und Referenzen zeigt, nachdem die ersten drei Codezeilen ausgeführt wurde. Stelle die Elemente wie im [Lernprogramm](lernprogramm.html#object-diagram-hand-drawn) gezeigt dar. (Strings kannst Du als einfache Werte darstellen.)

2.  Welche Ausgabe erzeugt der obige Code?

**Lösungen**

1.  ![movie objects](../_original/w03-objekte-klassen/resources/movie-objects.jpg)
    
    Entscheidend ist der Zusammenhang der Variablen `m2` und `m3`: Diese zeigen nicht auf zwei verschiedene Objekte, sondern enthalten Referenzen, die auf dasselbe Objekt zeigen. Man sieht leicht, wie viele verschiedene `Movie`-Objekte es in diesem Programm gibt, indem man die Aufrufe zu `new Movie(…​)` zählt: nur zwei.

2.  ``` nowrap
    51
    36
    36
    ```

Da `m2` und `m3` zwei gleiche Referenzen enthalten, wird die Methode `play` zweimal auf dasselbe Objekt aufgerufen. Und anschliessend auch die Methode `timeLeft`.

## 6\. Objekt- und Klassenmethoden

Das folgende Programm lässt sich nicht kompilieren. Erkläre, was das Problem ist.

Es gibt drei verschiedene Möglichkeiten, mit jeweils einer kleinen lokalen Änderung das Programm lauffähig zu machen. Findest Du alle drei?

``` rouge highlight nowrap
class Mystery {
    static void main() {
        reveal();
    }

    void reveal() {
        int r = 10_000;
        int count = 0;
        for (int x = -r; x <= r; x++) {
            for (int y = -r; y <= r; y++) {
                if (x * x + y * y <= r * r) {
                    count++;
                }
            }
        }
        IO.println((double) count / (r * r));
    }
}
```

**Lösung**

Die *statische* Methode `main` wird ausgeführt, ohne dass dafür ein `Hello`-Objekt erzeugt wird. Deswegen kann die *Objektmethode* `reveal` nicht einfach aufgerufen werden. Es fehlt das Objekt, auf dem diese Methode ausgeführt werden könnte.

Auf folgende drei Arten lässt sich das reparieren:

1.  `static void reveal() {`  
    macht `reveal` ebenfalls zur Klassenmethode.

2.  `void main() {`  
    macht `main` zur Objektmethode, die dann auf einem implizit erzeugten Objekt ausgeführt wird, mit `reveal` als Objektmethode.

3.  `Mystery m = new Mystery(); m.reveal();`  
    Die `main`-Methode erzeugt ein eigenes `Mystery`-Objekt.
