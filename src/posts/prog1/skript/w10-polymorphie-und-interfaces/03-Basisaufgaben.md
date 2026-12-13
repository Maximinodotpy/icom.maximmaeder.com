# [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w10-polymorphie-und-interfaces/basisaufgaben.html)

[**](basisaufgaben.pdf)

## 1\. Klasse vervollständigen

Gegeben sei das Interface `Shape`:

``` rouge highlight nowrap
public interface Shape {
    double area();
    double circumference();
}
```

Eine Klasse `Circle` soll dieses Interface implementieren. Ergänze den Programmtext bei den Platzhaltern `__` (ohne Hilfe einer IDE).

``` rouge highlight nowrap
public class Circle ____ Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public ____() {
        return radius * radius * Math.PI;
    }

    public ____() {
        return radius * 2 * Math.PI;
    }
}
```

**Lösung**

``` rouge highlight nowrap
public class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double area() {
        return radius * radius * Math.PI;
    }

    public double circumference() {
        return radius * 2 * Math.PI;
    }
}
```

## 2\. Interfaces implementieren

Gegeben seien folgende Interfaces:

``` rouge highlight nowrap
public interface Hangable {
    void hangUp();
    void takeDown();
}
```

``` rouge highlight nowrap
public interface Movable {
    void move(double x, double y);
}
```

``` rouge highlight nowrap
public interface Rotatable {
    void rotate(double degrees);
}
```

Folgende Klassen implementieren ein oder mehrere dieser Interfaces. Gib für jede an, ob sie kompiliert, d. h. ob sie alle nötigen Methoden implementiert. Achte auch auf die Parameter.

1.  ``` rouge highlight nowrap
    public class ClothesHanger implements Hangable {
        public void hangUp() {
            IO.println("Clink!");
        }
    }
    ```

2.  ``` rouge highlight nowrap
    public class Picture implements Hangable {
        public void hangUp() {
            IO.println("Nice touch.");
        }
        public void takeDown() {
            IO.println("Doesn't really fit after all...");
        }
    }
    ```

3.  ``` rouge highlight nowrap
    public class OldPhone implements Rotatable {
        public void rotate(double deg) {
            IO.println("Dialing " + (int) (deg / 36));
        }
    }
    ```

4.  ``` rouge highlight nowrap
    public class Car implements Movable, Rotatable {
        public void move() {
            IO.println("That's how we roll.");
        }
        public void rotate(double degrees) {
            if (degrees >= 0) {
                IO.println("Turning left");
            } else {
                IO.println("Turning right");
            }
        }
    }
    ```

**Lösungen**

1.  **Kompiliert nicht:** Methode `takeDown()` fehlt

2.  **Kompiliert**

3.  **Kompiliert**

4.  **Kompiliert nicht:** Die Methode `move(double, double)` fehlt. `move()` ohne Parameter stellt eine separate Methode dar (Overloading).

## 3\. Typ-Hierarchie implementieren

Programmiere eine Typ-Hierarchie für geometrische Formen:

![formen](../_original/w10-polymorphie-und-interfaces/resources/formen.png)

Erstelle ein Interface `Shape` mit Methoden `name`, `area` und `circumference`, dann drei Klassen `Rectangle`, `Circle` und `Triangle`, die `Shape` implementieren. Folgender Client-Code sollte funktionieren:

``` rouge highlight nowrap
Shape[] shapes = {
        new Rectangle(10.0, 5.5),       // width, height
        new Circle(3.0),                // radius
        new Triangle(3.0, 4.0, 5.0)};   // a, b, c

for (Shape s : shapes) {
    double area = Math.round(s.area() * 10) / 10.0;
    double circ = Math.round(s.circumference() * 10) / 10.0;
    IO.println(s.name() + ": " + "area=" + area + ", circ=" + circ);
}
```

und folgende Ausgabe produzieren:

``` nowrap
Rectangle: area=55.0, circ=31.0
Circle: area=28.3, circ=18.8
Triangle: area=6.0, circ=12.0
```

Versuche, das Interface und die Klassen möglichst ohne Hilfe der IDE zu implementieren. Falls Du dennoch eine Starthilfe brauchst, kannst Du auf dem Interface `Shape` und der Klasse `Circle` aus der Aufgabe [Klasse vervollständigen](#_klasse_vervollständigen) aufbauen.

**Lösung**

``` rouge highlight nowrap
public interface Shape {
    String name();
    double area();
    double circumference();
}
```

``` rouge highlight nowrap
public class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public String name() {
        return "Rectangle";
    }

    public double area() {
        return width * height;
    }

    public double circumference() {
        return 2 * (width + height);
    }
}
```

``` rouge highlight nowrap
public class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public String name() {
        return "Circle";
    }

    public double area() {
        return radius * radius * Math.PI;
    }

    public double circumference() {
        return radius * 2 * Math.PI;
    }
}
```

``` rouge highlight nowrap
public class Triangle implements Shape {
    private double a;
    private double b;
    private double c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public String name() {
        return "Triangle";
    }

    public double area() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double circumference() {
        return a + b + c;
    }
}
```

## 4\. Polymorphie

Gegeben seien folgende Interfaces und Klassen:

``` rouge highlight nowrap
public interface Magical {
    String name();
    int power();
}
```

``` rouge highlight nowrap
public interface Wizard extends Magical {
    void printSlogan();
}
```

``` rouge highlight nowrap
public class Gandalf implements Wizard {
    public String name() {
        return "Gandalf the Grey";
    }
    public int power() {
        return 9001;
    }
    public void printSlogan() {
        IO.println("You shall not pass!");
    }
}
```

``` rouge highlight nowrap
public class Balrog implements Magical {
    public String name() {
        return "Durin's Bane";
    }
    public int power() {
        return 9000;
    }
    public void makeSound() {
        IO.println("GROAR!");
    }
}
```

Zeichne als Erstes die Typ-Hierarchie auf, so wie im Unterricht gezeigt. Bestimme dann für jedes folgende Programmsegment, ob es fehlerfrei kompiliert und ausgeführt werden kann und, falls ja, welche Ausgabe es produziert.

1.  ``` rouge highlight nowrap
    Wizard w = new Gandalf();
    IO.print(w.name() + ": ");
    w.printSlogan();
    Magical m = w;
    IO.print("Magical: " + m.power());
    ```

2.  ``` rouge highlight nowrap
    Magical m = new Wizard();
    IO.println(m.name());
    m = new Gandalf();
    IO.println(m.name());
    ```

3.  ``` rouge highlight nowrap
    Balrog b = new Balrog();
    Magical m = b;
    IO.println(m.name() + ": " + m.power());
    b.makeSound();
    ```

4.  ``` rouge highlight nowrap
    Balrog b = new Balrog();
    Wizard w = b;
    IO.println("Name: " + w.name());
    IO.println("Power: " + w.power());
    ```

5.  ``` rouge highlight nowrap
    Gandalf g = new Gandalf();
    Wizard w = g;
    IO.print(w.name() + ": ");
    Magical m = w;
    m.printSlogan();
    g.printSlogan();
    ```

**Lösungen**

Typ-Hierarchie: `Gandalf` implementiert `Wizard`, `Wizard` erweitert `Magical`, und `Balrog` implementiert `Magical` direkt.

1.  ``` nowrap
    Gandalf the Grey: You shall not pass!
    Magical: 9001
    ```

2.  Kompilierfehler auf Zeile 1: `Wizard` ist ein Interface, daraus kann man nicht direkt ein Objekt erzeugen.

3.  ``` nowrap
    Durin's Bane: 9000
    GROAR!
    ```

4.  Kompilierfehler auf Zeile 2: `Balrog` implementiert nicht `Wizard`, deshalb kann man `b` vom Typ `Balrog` nicht der Variable `w` vom Typ `Wizard` zuweisen.

5.  Kompilierfehler auf Zeile 5: Die Variable `m` hat den Typ `Magical`; dieses Interface hat keine Methode `printSlogan`, deshalb kann man diese Methode nicht aufrufen. Dabei ist es egal, dass `m` zur Laufzeit ein Objekt vom Typ `Gandalf` ist, das `printSlogan` implementiert; der Compiler schaut nur auf den Variablentyp.
