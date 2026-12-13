# [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w11-standardschnittstellen-und-callback/basisaufgaben.html)

[**](basisaufgaben.pdf)

## 1\. Einsatz von Interfaces

Erkläre in eigenen Worten: Wann solltest Du in Java ein *Interface* einsetzen und wann reicht es, eine Schnittstelle einfach durch `public`-Methoden einer Klasse auszudrücken? Es gibt mindestens zwei Aspekte zu beachten, welche in dieser und der [letzten Woche](../w10-polymorphie-und-interfaces/lernprogramm.html) thematisiert wurden.

**Lösung**

1.  Ein Grund für den Einsatz von einem Interface ist, wenn es *mehrere* unterschiedliche Implementationen einer Schnittstelle geben soll. In diesem Fall löst Du das am besten durch die Definition eines Interfaces und nutzt [Polymorphie](../w10-polymorphie-und-interfaces/lernprogramm.html#polymorphism-interfaces), um die verschiedenen Implementationen einheitlich zu verwenden.

2.  Einen weiteren Grund hast Du diese Woche kennengelernt: Wenn eine Komponente A eine andere Komponente B verwenden soll, die *vor* A entwickelt wurde, aber Methoden von A aufrufen soll. Zum Beispiel könnte B eine Bibliothek sein, die von einer Applikation A verwendet wird, aber auch [Callbacks](lernprogramm.html#callback) zu A machen soll. In diesem Fall kann die Bibliothek B ein Interface definieren, das von Klassen in A implementiert wird.

## 2\. `equals`-Methode schreiben

Ergänze folgende Klasse um eine `equals`-Methode, die Du ohne IDE-Unterstützung schreibst. Zwei `WebUrl`-Objekte gelten als gleichwertig, wenn die einzelnen Attribute gleichwertig sind:

``` rouge highlight nowrap
public class WebUrl {
    public final boolean secure;
    public final String host;
    public final int port;
    public final String path;

    public WebUrl(boolean secure, String host, String path) {
        this(secure, host, secure ? 443 : 80, path);
    }

    public WebUrl(boolean secure, String host, int port, String path) {
        if (host == null || host.isBlank() || port < 0 || port > 65535 || path == null) {
            throw new IllegalArgumentException();
        }
        this.secure = secure;
        this.host = host;
        this.port = port;
        this.path = path;
    }

    // TODO: equals-Methode ergänzen
}
```

Kopiere die Klasse anschliessend in Deine IDE und überprüfe Deine Implementation anhand folgender Tests. Der Test-Code setzt JUnit 5 voraus; Du kannst ihn z. B. in den «test»-Ordner im Projekt in der Übungsvorlage für diese Woche einfügen (siehe [Index-Seite](index.html)).

**Tests**

``` rouge highlight nowrap
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WebUrlTest {

    @Test
    void equals() {
        WebUrl url1 = new WebUrl(true, "example.com", 443, "/path");
        WebUrl url2 = new WebUrl(true, "example.com", 443, "/path");
        assertEquals(url1, url2);
        assertEquals(url2, url1);

        WebUrl url3 = new WebUrl(false, "example.com", 443, "/path");
        WebUrl url4 = new WebUrl(true, "example.org", 443, "/path");
        WebUrl url5 = new WebUrl(true, "example.com", 80, "/path");
        WebUrl url6 = new WebUrl(true, "example.com", 443, "/other");
        assertNotEquals(url1, url3);
        assertNotEquals(url1, url4);
        assertNotEquals(url1, url5);
        assertNotEquals(url1, url6);

        assertFalse(url1.equals(null));
        assertFalse(url1.equals("some string"));
        assertFalse(url1.equals(42));

        WebUrl url7 = new WebUrl(true, new String("example.com"), 443, "/path");
        WebUrl url8 = new WebUrl(true, "example.com", 443, new String("/path"));
        assertEquals(url1, url7);
        assertEquals(url1, url8);
    }
}
```

**Mögliche Lösung**

``` rouge highlight nowrap
public boolean equals(Object obj) {
    if (obj instanceof WebUrl) {
        WebUrl other = (WebUrl) obj;
        return secure == other.secure &&
                host.equals(other.host) &&
                port == other.port &&
                path.equals(other.path);
    } else {
        return false;
    }
}
```

Oder, mit *Pattern-Variable*-Syntax (siehe [«`instanceof` mit Pattern-Variable» im Lernprogramm](lernprogramm.html#pattern-variable)):

``` rouge highlight nowrap
public boolean equals(Object obj) {
    return obj instanceof WebUrl other &&
           secure == other.secure &&
           host.equals(other.host) &&
           port == other.port &&
           path.equals(other.path);
}
```

Wichtig ist, dass Du zum Vergleichen der Strings in `host` und `path` wiederum die `equals`-Methode verwendest und nicht den `==`-Operator. Die letzten beiden Tests überprüfen genau das.

## 3\. Up- und Down-Casts

Im Lernprogramm hast Du *Casts* kennengelernt. Trainiere Dein Verständnis davon, indem Du folgende «Trockenübungen» löst. Gegeben seien nochmals die gleichen Interfaces und Klassen wie in einer [Übung](../w10-polymorphie-und-interfaces/basisaufgaben.html#polymorphism) von letzter Woche:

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

Bestimme für jedes der folgenden Programmsegmente, in welche Kategorie es passt:

  - Fehlerfrei

  - Fehlerfrei, aber enthält einen unnötigen *Up-Cast*. Das bedeutet, dass ein Objekt zu einem seiner *Supertypen* gecastet wird (in der Typhierarchie aufwärts); das funktioniert immer, aber ist nicht nötig, da ein Objekt auch ohne Cast als Supertyp verwendet werden kann.

  - Erzeugt einen Kompilierfehler

  - Wirft bei der Ausführung eine `ClassCastException`

<!-- end list -->

1.  ``` rouge highlight nowrap
    Gandalf g = new Gandalf();
    Wizard w = g;
    ```

2.  ``` rouge highlight nowrap
    Balrog b = new Balrog();
    Wizard w = b;
    ```

3.  ``` rouge highlight nowrap
    Wizard w = new Gandalf();
    Magical m = (Magical) w;
    ```

4.  ``` rouge highlight nowrap
    Gandalf g = new Gandalf();
    Magical m = g;
    ```

5.  ``` rouge highlight nowrap
    Wizard w = new Gandalf();
    Gandalf g = w;
    ```

6.  ``` rouge highlight nowrap
    Wizard w = new Gandalf();
    Gandalf g = (Gandalf) w;
    ```

7.  ``` rouge highlight nowrap
    Balrog b = new Balrog();
    Magical m = b;
    ```

8.  ``` rouge highlight nowrap
    Magical m = new Balrog();
    Wizard w = (Wizard) m;
    ```

**Lösungen**

1.  Fehlerfrei

2.  Kompilierfehler: `b` vom Typ `Balrog` kann man nicht einer Variable vom Typ `Wizard` zuweisen, denn `Balrog` ist kein Subtyp von `Wizard`.

3.  Fehlerfrei, aber der Cast von `Wizard` zu `Magical` ist ein unnötiger Up-Cast, da `Wizard` ein Subtyp von `Magical` ist.

4.  Fehlerfrei

5.  Kompilierfehler: `w` vom Typ `Wizard` kann man nicht einer Variable vom Typ `Gandalf` zuweisen, denn `Wizard` ist kein Subtyp von `Gandalf`. Nochmals: Es spielt keine Rolle, dass `w` zur Laufzeit ein `Gandalf`-Objekt enthält; der Compiler schaut nur auf den Variablentyp.

6.  Fehlerfrei: Der Cast von `Wizard` zu `Gandalf` ist ein Down-Cast, der zur Laufzeit funktioniert, da `w` ein `Gandalf`-Objekt enthält.

7.  Fehlerfrei

8.  `ClassCastException`: `m` enthält ein `Balrog`-Objekt, das man nicht zum Typ `Wizard` casten kann. Mit dem Cast sagen wir dem Compiler im Prinzip: «Ich weiss, dass ich `m` nicht direkt als Typ `Wizard` verwenden kann, aber ich weiss, dass `m` zur Laufzeit ein Objekt enthält, das zu `Wizard` kompatibel ist.» In diesem Fall stimmt das halt nicht, deshalb gibt es eine Exception.

## 4\. Komplexe Typ-Hierarchie

Übe nochmals Deine Programmlesefähigkeit im Zusammenhang mit Interfaces und Klassen. Die Namen der folgenden Typen sind bewusst so gewählt, dass man nicht ohne weiteres bestimmen kann, wie die Typen miteinander verwandt sind:

``` rouge highlight nowrap
public interface Aleph {}
public class AlephImpl implements Aleph {}

public interface Beth extends Aleph {}
public class BethImpl implements Beth {}

public interface Gimel extends Aleph {}
public class GimelImpl implements Gimel {}

public interface Daleth extends Gimel {}
public class DalethImpl implements Daleth {}

public interface He extends Gimel {}
public class HeImpl implements He {}

public interface Taw {}
public class TawImpl implements Taw {}
```

Zeichne als Erstes die Typ-Hierarchie auf und bestimme dann wieder für jedes der folgenden Programmsegmente, in welche Kategorie es passt:

  - Fehlerfrei

  - Fehlerfrei, aber enthält einen unnötigen *Up-Cast*

  - Erzeugt einen Kompilierfehler

  - Wirft bei der Ausführung eine `ClassCastException`

<!-- end list -->

1.  ``` rouge highlight nowrap
    Aleph a = new AlephImpl();
    Beth b = a;
    ```

2.  ``` rouge highlight nowrap
    Gimel g = new GimelImpl();
    Aleph a = g;
    ```

3.  ``` rouge highlight nowrap
    Beth b = new BethImpl();
    Gimel g = b;
    ```

4.  ``` rouge highlight nowrap
    He h = new HeImpl();
    Aleph a = h;
    ```

5.  ``` rouge highlight nowrap
    Gimel g = new DalethImpl();
    Aleph a = g;
    Daleth d = (Daleth) a;
    ```

6.  ``` rouge highlight nowrap
    Taw t = new TawImpl();
    Aleph a = t;
    ```

7.  ``` rouge highlight nowrap
    Aleph a = new HeImpl();
    Gimel g = (Gimel) a;
    He h = (He) g;
    ```

8.  ``` rouge highlight nowrap
    Aleph a = (Aleph) new DalethImpl();
    a = (Aleph) new GimelImpl();
    a = (Aleph) new HeImpl();
    ```

9.  ``` rouge highlight nowrap
    Gimel g = (Gimel) new AlephImpl();
    Aleph a = g;
    ```

10. ``` rouge highlight nowrap
    Beth b = new BethImpl();
    Aleph a = b;
    b = (Beth) a;
    ```

**Lösungen**

AlephAlephImplBethBethImplGimelGimelImplDalethDalethImplHeHeImplTawTawImpl

1.  Kompilierfehler

2.  Fehlerfrei

3.  Kompilierfehler

4.  Fehlerfrei

5.  Fehlerfrei

6.  Kompilierfehler

7.  Fehlerfrei

8.  Unnötige Up-Casts

9.  `ClassCastException`

10. Fehlerfrei

## 5\. Sequenzdiagramme & Callbacks

Du hast gelernt, wie man die Interaktion zwischen Objekten oder sonstigen Komponenten mit Sequenzdiagrammen darstellen kann. Insbesondere hast Du gesehen, wie Callbacks in solchen Diagrammen aussehen. Zeichne (von Hand) ein Sequenzdiagramm für folgendes Programmsegment:

``` rouge highlight nowrap
Color black = new Color(0, 0, 0);
Color peach = new Color(255, 200, 150);
Color green = new Color(0, 200, 0);
Color brown = new Color(150, 75, 0);
List<Color> colors = List.of(black, peach, green, brown);

Color other = new Color(0, 200, 0);
IO.println(colors.indexOf(other));
```

Das Sequenzdiagramm soll folgende Objekte enthalten:

ProgrammStandardbibliothek

App

black

peach

green

brown

other

List

AppblackpeachgreenbrownotherList

Nimm an, dass sich das Programmsegment oben in der `App`-Klasse befindet und dass für `Color` eine `equals`-Methode ähnlich wie im Lernprogramm vorhanden ist. Triff Annahmen über die Details der `indexOf`-Methode, falls nötig.

**Lösung**

Die `indexOf`-Methode sucht sequenziell nach einem Element, das gemäss `equals` gleichwertig mit dem gesuchten Objekt ist. Die `equals`-Methode von `Color` wird also dreimal aufgerufen, einmal für `black` und `other`, einmal für `peach` und `other` und einmal für `green` und `other`; dann ist ein gleichwertiges Objekt gefunden. Je nachdem, ob `List` die Methode auf dem gesuchten Objekt oder auf den Listenelementen aufruft, sieht das Diagramm entweder so aus:

ProgrammStandardbibliothek

App

black

peach

green

List

App

black

peach

green

brown

other

List

AppblackpeachgreenbrownotherList

App

black

peach

green

List

indexOf(other)equals(other)falseequals(other)falseequals(other)true2

Oder so:

ProgrammStandardbibliothek

App

other

other

other

List

App

black

peach

green

brown

other

List

AppblackpeachgreenbrownotherList

App

other

other

other

List

indexOf(other)equals(black)falseequals(peach)falseequals(green)true2

## 6\. Vererbung und Polymorphie

Im Lernprogramm hast Du die Grundlagen von Vererbung kennengelernt. Auch wenn wir in «Programmieren 1» nicht erwarten, dass Du selbst Vererbung beim Programmieren einsetzt, ist es trotzdem nützlich, wenn Du Programme mit Vererbung lesen und verstehen kannst. Übe dies anhand der folgenden Klassen-Hierarchie:

``` rouge highlight nowrap
public class Monster {
    public void makeSound() {
        IO.println("Groar!");
    }
}
```

``` rouge highlight nowrap
public class Pokemon extends Monster {
    public String pokedexNum() {
        return "MISSINGNO.";
    }
}
```

``` rouge highlight nowrap
public class Bulbasaur extends Pokemon {
    public void makeSound() {
        IO.println("Bulbasaur!");
    }
    public String pokedexNum() {
        return "001";
    }
}
```

``` rouge highlight nowrap
public class Pikachu extends Pokemon {
    public void makeSound() {
        IO.println("Pika pika!");
    }
    public String pokedexNum() {
        return "025";
    }
}
```

Bestimme für jedes folgende Programmsegment, ob es fehlerfrei kompiliert, und, wenn ja, welche Ausgabe es produziert.

1.  ``` rouge highlight nowrap
    Pikachu p = new Pikachu();
    IO.print(p.pokedexNum() + ": ");
    p.makeSound();
    Monster m = p;
    IO.print("Monster: ");
    m.makeSound();
    ```

2.  ``` rouge highlight nowrap
    Pokemon p = new Bulbasaur();
    IO.print(p.pokedexNum() + ": ");
    p.makeSound();
    p = new Pikachu();
    IO.print(p.pokedexNum() + ": ");
    p.makeSound();
    ```

3.  ``` rouge highlight nowrap
    Pokemon p = new Pokemon();
    IO.print(p.pokedexNum() + ": ");
    p.makeSound();
    Monster m = new Monster();
    IO.print("Monster: ");
    m.makeSound();
    ```

4.  ``` rouge highlight nowrap
    Monster m = new Pokemon();
    IO.print(m.pokedexNum() + ": ");
    m.makeSound();
    m = new Pikachu();
    IO.print(m.pokedexNum() + ": ");
    m.makeSound();
    ```

**Lösungen**

1.  ``` nowrap
    025: Pika pika!
    Monster: Pika pika!
    ```

2.  ``` nowrap
    001: Bulbasaur!
    025: Pika pika!
    ```

3.  ``` nowrap
    MISSINGNO.: Groar!
    Monster: Groar!
    ```

4.  Fehler: Variable `m` hat den Typ `Monster`, deshalb kann man auf `m` die Methode `pokedexNum` nicht aufrufen (auch wenn ein Objekt der Klasse `Pokemon` in der Variable ist – *der Compiler schaut nur auf den Variablentyp*, siehe letzte Woche).

## 7\. Vertrag von `hashCode`

Formuliere in eigenen Worten den Vertrag von `hashCode` und erkläre, welche Bedeutung dieser Vertrag für die Verwendung von Objekten in `HashSet` hat.

**Lösung**

Der `hashCode`-Vertrag besagt, dass zwei Objekte, die gemäss `equals` gleichwertig sind, auch denselben `hashCode` haben müssen.

Eine entscheidende Funktionalität von `HashSet` ist ja, dass Duplikate eliminiert werden (gemäss `equals`). Um effizient zu entscheiden, ob ein Objekt bereits im `HashSet` vorhanden ist, werden alle Objekte intern in einem Array gespeichert, wobei die Position durch den `hashCode` bestimmt wird. Wenn nun zwei Objekte, die gemäss `equals` gleich sind, unterschiedliche `hashCode`-Werte hätten, würden sie (möglicherweise) an unterschiedlichen Positionen im Array gespeichert und das `HashSet` würde nicht erkennen, dass es sich um Duplikate handelt.

## 8\. `hashCode`-Vertrag erfüllt?

Trainiere nochmals Dein Verständnis vom `hashCode`-Vertrag und allgemein Deine Programmlesefähigkeit und entscheide für jede der folgenden Klassen, ob der Vertrag eingehalten ist. Begründe Deine Antwort.

(Beachte, dass die `equals`-Methoden die *Pattern-Variable*-Syntax verwenden – siehe [«`instanceof` mit Pattern-Variable» im Lernprogramm](lernprogramm.html#pattern-variable).)

1.  ``` rouge highlight nowrap
    public class Student {
        private final int matrikelnummer;
        private final String name;
    
        // ...
    
        public boolean equals(Object o) {
            return o instanceof Student other &&
                    matrikelnummer == other.matrikelnummer;
        }
    
        public int hashCode() {
            return matrikelnummer;
        }
    }
    ```

2.  ``` rouge highlight nowrap
    public class Module {
        private final String name;
        private final String kuerzel;
    
        // ...
    
        public boolean equals(Object o) {
            return o instanceof Module other &&
                    kuerzel.equals(other.kuerzel);
        }
    }
    ```

3.  ``` rouge highlight nowrap
    public class Book {
        private final String title;
        private final String author;
    
        // ...
    
        public int hashCode() {
            return title.hashCode() + 31 * author.hashCode();
        }
    }
    ```

4.  ``` rouge highlight nowrap
    public class Author {
        private final String firstName;
        private final char middleInitial;
        private final String lastName;
    
        // ...
    }
    ```

5.  ``` rouge highlight nowrap
    public class ModuleGroup {
        private final Module module1, module2;
    
        // ...
    
        public boolean equals(Object o) {
            return o instanceof ModuleGroup other &&
                    module1.equals(other.module1) &&
                    module2.equals(other.module2);
        }
    
        public int hashCode() {
            return module1.hashCode() + 31 * module2.hashCode();
        }
    }
    ```

**Lösungen**

1.  `Student` erfüllt den Vertrag. Zwei Studierende sind laut `equals` gleichwertig, wenn sie dieselbe Matrikelnummer haben. Der `hashCode` entspricht der Matrikelnummer, was bedeutet, dass zwei Studierende mit gleicher Matrikelnummer auch denselben `hashCode` haben.
    
    (Natürlich würde man erwarten, dass zwei Studierende mit gleicher Matrikelnummer auch denselben Namen haben. Dass `equals` und `hashCode` nur die Matrikelnummer berücksichtigen, kann aber z. B. aus Effizienzgründen sinnvoll sein.)

2.  `Module` erfüllt den Vertrag **nicht**. Zwei Module sind laut `equals` gleichwertig, wenn sie dasselbe Kürzel haben. Die `hashCode`-Methode ist nicht überschrieben, wodurch die Implementation von `Object` geerbt wird. Diese basiert auf der *Identität* des Objekts, d. h. zwei unterschiedliche `Module`-Instanzen haben immer unterschiedliche `hashCode`-Werte, egal welche Attribute sie haben.

3.  `Book` erfüllt den Vertrag. Da `equals` nicht überschrieben ist, wird die Implementation von `Object` geerbt, die auf der *Identität* des Objekts basiert. Das heisst, eine Instanz von `Book` ist nur gleichwertig mit sich selbst, auch wenn eine andere Instanz die gleichen Attribute enthält. `hashCode` gibt für die gleiche Instanz immer den gleichen Wert zurück, womit der Vertrag erfüllt ist.

4.  `Author` erfüllt den Vertrag. Da weder `equals` noch `hashCode` überschrieben sind, wird die Implementation von `Object` geerbt, die in beiden Fällen auf der *Identität* des Objekts basiert.

5.  `ModuleGroup` erfüllt den Vertrag **nicht**. Die Implementationen von `equals` und `hashCode` sind zwar für sich gesehen korrekt, aber sie gehen davon aus, dass die `Module`-Klasse den `equals`-`hashCode`-Vertrag erfüllt. Das ist aber nicht der Fall (siehe oben). Dadurch gelten zwei `ModuleGroup`-Objekte als gleichwertig, wenn die Module jeweils dieselben Kürzel haben, aber die `hashCode`-Werte können unterschiedlich sein.

## 9\. `hashCode`-Methode schreiben

Ergänze die `WebUrl`-Klasse von [oben](#equals-method) ohne IDE-Unterstützung um eine `hashCode`-Methode, die den `hashCode`-Vertrag erfüllt und eine relativ gute Verteilung der Hash-Werte gewährleistet.

**Mögliche Lösung**

``` rouge highlight nowrap
public int hashCode() {
    int result = secure ? 1 : 0;
    result = 31 * result + host.hashCode();
    result = 31 * result + port;
    result = 31 * result + path.hashCode();
    return result;
}
```

## 10\. Rätsel um `HashSet`

Studiere folgende Klasse und den Client-Code unten.

``` rouge highlight nowrap
public class Person {
    private String name;
    private int age;

    // ...

    public boolean equals(Object o) {
        return o instanceof Person other &&
                name.equals(other.name) &&
                age == other.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int hashCode() {
        return name.hashCode() + 31 * age;
    }
}
```

``` rouge highlight nowrap
var hans = new Person("Hans", 21);

var list = new ArrayList<>();
list.add(hans);
var set = new HashSet<>();
set.add(hans);

hans.setAge(22);

IO.println(list.contains(hans));
IO.println(set.contains(hans));
```

Der Client-Code produziert folgende Ausgabe:

``` nowrap
true
false
```

Formuliere eine Erklärung für dieses Verhalten.

**Lösung**

Das `HashSet` speichert die Objekte in einem internen Array, wobei die Position durch den Hash-Wert bestimmt wird. Durch die Änderung des Alters von `hans` wird indirekt auch der Hash-Wert von `hans` geändert, aber das `HashSet` merkt das nicht. (Wie auch?) Wenn `contains` aufgerufen wird, wird der Hash-Wert von `hans` neu berechnet und das `HashSet` schaut an der entsprechenden Position im Array nach, ob sich das Objekt dort befindet. Da `hans` aber an der Position gespeichert ist, die durch den alten Hash-Wert bestimmt wurde, wird er nicht gefunden.

In `ArrayList` ist `contains` hingegen mit einer sequenziellen Suche über alle vorhandenen Elemente mittels `equals` implementiert. Das `hans`-Objekt ist natürlich immer noch gleichwertig mit sich selbst, deshalb wird es gefunden.

Die Take-Home-Message ist, dass Objekte, die in einem `HashSet` gespeichert sind, nicht verändert werden sollten, zumindest nicht in einer Weise, die das Resultat von `hashCode` beeinflusst. Als Empfehlung gilt: Objekte, die in einem `HashSet` verwendet werden, sollten [unveränderlich](../w04-objekte-verbinden-kapseln/lernprogramm.html#immutable-objects) sein.

## 11\. Eigene Objekte sortieren

Repetiere Dein Wissen über die `Comparable`-Schnittstelle, indem Du folgende Klasse um eine Implementation von `Comparable` ergänzt:

``` rouge highlight nowrap
public class Hotel {
    private final String name;
    private final int stars;

    public Hotel(String name, int stars) {
        if (stars < 1 || stars > 5) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.stars = stars;
    }

    public String getName() {
        return name;
    }

    public int getStars() {
        return stars;
    }

    public String toString() {
        return "*".repeat(stars) + " " + name;
    }
}
```

Hotels sollen gemäss ihrer Sternebewertung sortiert werden (Hotels mit mehr Sternen sollen vor Hotels mit weniger Sternen einsortiert werden). Falls zwei Hotels dieselbe Sternebewertung haben, sollen sie gemäss ihres Namens in alphabetischer Reihenfolge sortiert werden.

Verwende folgenden Client-Code, um Deine Implementation zu testen:

``` rouge highlight nowrap
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Hotels {
    void main() {
        List<Hotel> hotels = new ArrayList<>(List.of(
                new Hotel("ibis Budget", 1),
                new Hotel("Radisson Blu", 4),
                new Hotel("Hyperion", 4),
                new Hotel("Motel One", 3),
                new Hotel("Hotel Rochat", 3),
                new Hotel("Rheinfelderhof", 2),
                new Hotel("Les Trois Rois", 5)));

        Collections.sort(hotels);

        for (Hotel h : hotels) {
            IO.println(h);
        }
    }
}
```

Erwartete Ausgabe:

``` nowrap
***** Les Trois Rois
**** Hyperion
**** Radisson Blu
*** Hotel Rochat
*** Motel One
** Rheinfelderhof
* ibis Budget
```

**Lösung**

``` rouge highlight nowrap
public class Hotel implements Comparable<Hotel> {
    private final String name;
    private final int stars;

    public Hotel(String name, int stars) {
        if (stars < 1 || stars > 5) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.stars = stars;
    }

    public String getName() {
        return name;
    }

    public int getStars() {
        return stars;
    }

    public String toString() {
        return "*".repeat(stars) + " " + name;
    }

    @Override
    public int compareTo(Hotel other) {
        if (this.stars != other.stars) {
            return other.stars - this.stars;
        } else {
            return this.name.compareTo(other.name);
        }
    }
}
```
