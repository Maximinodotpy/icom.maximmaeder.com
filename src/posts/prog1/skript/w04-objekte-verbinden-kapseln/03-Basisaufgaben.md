# [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w04-objekte-verbinden-kapseln/basisaufgaben.html)

[**](basisaufgaben.pdf)

## 1\. Verknüpfte Objekte

Übe nochmals Deine Vorstellungskraft und den Umgang mit verknüpften Objekten, indem Du ein weiteres Programm in Bezug auf eine gegebene Objektstruktur von Hand auswertest. Gegeben seien folgende beiden Klassen:

``` rouge highlight nowrap
public class Module {
    private String name;
    private int credits;
    private Person lecturer;

    // Konstruktor, Getter und Setter
}

public class Person {
    private String name;
    private int age;

    // Konstruktor, Getter und Setter
}
```

Ausserdem gibt es folgenden Client-Code:

``` rouge highlight nowrap
Person mona = new Person("Mona", 38);
Person lisa = new Person("Lisa", 47);
Module prog1 = new Module("prog1", 6, mona);
Module prog2 = new Module("prog2", 6, mona);
Module mgli = new Module("mgli", 3, lisa);
```

1.  Zeichne das Objektdiagramm auf, das dem Programmzustand am Ende vom Client-Code entspricht. Achte darauf, dass alle relevanten Elemente enthalten sind (Variablen, Werte, Objekte und Referenzen). Strings kannst Du als einfache Werte darstellen.

2.  Welche Ausgabe erzeugt folgendes Codestück, wenn man es an den obigen Client-Code anhängt?
    
    ``` rouge highlight nowrap
    prog1.getLecturer().setAge(39);
    
    IO.println(prog1.getLecturer().getAge());
    IO.println(prog2.getLecturer().getAge());
    IO.println(mgli.getLecturer().getAge());
    ```

**Lösungen**

1.  ![modules lecturers solution](../_original/w04-objekte-verbinden-kapseln/resources/modules-lecturers-solution.jpg)

2.  ``` nowrap
    39
    39
    47
    ```

## 2\. Rekursive Objektstrukturen

Besonders komplex werden Objektstrukturen, wenn Objekte auf andere Objekte derselben Klasse verweisen können:

``` rouge highlight nowrap
public class Person {
    private String name;
    private Person bestFriend;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public Person getBestFriend() {
        return bestFriend;
    }
    public void setBestFriend(Person bestFriend) {
        this.bestFriend = bestFriend;
    }
}
```

Bestimme wieder von Hand die Ausgabe der folgenden Stücke von Client-Code (unabhängig voneinander). Versuche es mal im Kopf, aber zögere nicht, ein Objektdiagramm zu zeichnen, wenn es zu komplex wird.

1.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    IO.println(joe.getName());
    ```

2.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    IO.println(joe.getBestFriend());
    ```

3.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    Person ann = new Person("Ann");
    joe.setBestFriend(ann);
    ann.setBestFriend(moe);
    IO.println(joe.getBestFriend().getName());
    ```

4.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    Person ann = new Person("Ann");
    joe.setBestFriend(ann);
    ann.setBestFriend(moe);
    IO.println(joe.getBestFriend().getBestFriend().getName());
    ```

5.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    Person ann = new Person("Ann");
    joe.setBestFriend(ann);
    ann.setBestFriend(moe);
    joe.setBestFriend(null);
    IO.println(joe.getBestFriend().getBestFriend().getName());
    ```

6.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    Person ann = new Person("Ann");
    joe.setBestFriend(ann);
    ann.setBestFriend(moe);
    IO.println(joe.getBestFriend().getBestFriend()
            .getBestFriend().getName());
    ```

7.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    Person ann = new Person("Ann");
    joe.setBestFriend(moe);
    moe.setBestFriend(joe);
    IO.println(ann.getBestFriend().getName());
    ```

8.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    Person ann = new Person("Ann");
    joe.setBestFriend(moe);
    moe.setBestFriend(ann);
    ann.setBestFriend(joe);
    IO.println(joe.getBestFriend().getBestFriend()
            .getBestFriend().getName());
    ```

9.  ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    joe.setBestFriend(moe);
    moe.setBestFriend(joe);
    IO.println(joe.getBestFriend().getBestFriend()
            .getBestFriend().getName());
    ```

10. ``` rouge highlight nowrap
    Person joe = new Person("Joe");
    Person moe = new Person("Moe");
    joe.setBestFriend(moe);
    moe.setBestFriend(moe);
    IO.println(joe.getBestFriend().getBestFriend().getName());
    ```

**Lösungen**

1.  `Joe`

2.  `null`

3.  `Ann`

4.  `Moe`

5.  Fehler (`NullPointerException`)

6.  Fehler (`NullPointerException`)

7.  Fehler (`NullPointerException`)

8.  `Joe`

9.  `Moe`

10. `Moe`

## 3\. Datenkapselung und Getter-Methoden: Syntax

Gegeben sei folgender Client-Code einer Klasse `Film`. Zusätzlich gibt es eine Klasse `Person`, deren Definition hier nicht relevant ist.

``` rouge highlight nowrap
Person sam = ...
Film snakes = new Film("Snakes on a Plane", 2006, sam);
IO.println(snakes.getTitle());
IO.println(snakes.getYear());
IO.println(snakes.getMainActor());
```

Vervollständige die Klasse `Film`, indem Du die Platzhalter `____` so einfüllst, dass der oben stehende Client-Code funktioniert. Die Klasse soll korrekt gekapselt sein und keinen Schreibzugriff auf die Attribute zulassen.

``` rouge highlight nowrap
public class Film {
    __________________ title;
    __________________ year;
    __________________ mainActor;

    ___________________________________________________________ {
        ____________________ = title;
        ____________________ = year;
        ____________________ = mainActor;
    }

    ______________________ {
        return title;
    }

    ______________________ {
        return year;
    }

    __________________________________ {
        return mainActor;
    }
}
```

**Lösung**

``` rouge highlight nowrap
public class Film {
    private String title;
    private int year;
    private Person mainActor;

    public Film(String title, int year, Person mainActor) {
        this.title = title;
        this.year = year;
        this.mainActor = mainActor;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public Person getMainActor() {
        return mainActor;
    }
}
```

## 4\. Datenkapselung & Client-Code

Gegeben sei eine Klasse `Book`, welche drei Eigenschaften eines Buchs speichert: Titel (ein `String`), Autor (ein `String`) und Anzahl Seiten (ein `int`). Die Klasse enthält einen Konstruktor, welche diese drei Eigenschaften (in dieser Reihenfolge) als Argumente nimmt und das Objekt damit initialisiert. Sie enthält für jede Eigenschaft eine Getter-Methode: `getTitle`, `getAuthor` und `getPages` und analog je eine Setter-Methode. Die Klasse ist korrekt gekapselt und implementiert eine `format`-Methode, welche alle Eigenschaften komma-getrennt in einem String zurückgibt.

Vervollständige den Client-Code unten, sodass er folgende Ausgabe produziert:

``` nowrap
The Hobbit wurde von J. R. R. Tolkien geschrieben.
Es enthält 275 Seiten.

Building Java Programs, S. Reges & M. Stepp, 1204
```

Überlege wieder, was bei den Platzhaltern `____` stehen muss. Verwende die vorhandenen Daten im Programm wo möglich.

``` rouge highlight nowrap
____ hobbit = __________("The Hobbit", null, 0);
__________________ "J. R. R. Tolkien" ____
__________________ 275 ____
IO.println(________________ + " wurde von " + ________________ + " geschrieben.");
IO.println(_______________________________________________);
IO.println();
_____________________________________________________________________________;
IO.println(javaBook.format());
```

**Lösung**

``` rouge highlight nowrap
Book hobbit = new Book("The Hobbit", null, 0);
hobbit.setAuthor("J. R. R. Tolkien");
hobbit.setPages(275);
IO.println(hobbit.getTitle() + " wurde von " + hobbit.getAuthor() + " geschrieben.");
IO.println("Es enthält " + hobbit.getPages() + " Seiten.");
IO.println();
Book javaBook = new Book("Building Java Programs", "S. Reges & M. Stepp", 1204);
IO.println(javaBook.format());
```
