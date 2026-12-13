# [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w01-programmieren/basisaufgaben.html)

[**](basisaufgaben.pdf)

In folgenden Aufgaben kannst Du die Inhalte aus dem [Lernprogramm](lernprogramm.html) einüben und prüfen, ob Du alles verstanden hast. Es sind kleine Aufgaben, die Du am besten mit Stift und Papier löst, da es nicht viel zu schreiben, sondern vor allem zu denken gilt.

## 1\. Fallunterscheidungen und Logik

1.  Formuliere kürzer:
    
    ``` rouge highlight nowrap
    // int day has an arbitrary value
    if (day >= 1 && day <= 5) {
        IO.println("working day");
    }
    if (day == 6 || day == 7) {
        IO.println("weekend");
    }
    if (day <= 0 || day > 7) {
        IO.println("error");
    }
    ```
    
    **Lösung**
    
    ``` rouge highlight nowrap
    // int day has an arbitrary value
    if (day < 1 || day > 7) {
        IO.println("error");
    } else if (day < 6) {
        IO.println("working day");
    } else {
        IO.println("weekend");
    }
    ```

2.  Formuliere ohne Fallunterscheidung:
    
    ``` rouge highlight nowrap
    boolean b;
    if (Character.isDigit(ch)) {
        b = false;
    } else {
        b = true;
    }
    ```
    
    **Lösung**
    
    ``` rouge highlight nowrap
    boolean b = !Character.isDigit(ch);
    ```

3.  Formuliere ohne Fallunterscheidung:
    
    ``` rouge highlight nowrap
    if ("valid".equals(str)) {
        IO.println(true);
    } else {
        IO.println(false);
    }
    ```
    
    **Lösung**
    
    ``` rouge highlight nowrap
        IO.println("valid".equals(str));
    ```

4.  Für wie viele verschiedene Belegungen der Variablen `boolean a, b, c` ergibt die Java-Expression `a == b == c` den Wert `true`?
    
    **Lösung**
    
    `a == b == c` ergibt in genau den **4** Fällen `true`, in denen die Anzahl der Variablen `a`, `b` und `c` mit Wert `true` *ungerade* ist.

## 2\. Steuersatz

Die Gemeinde Exemplikon im Kanton Innerwald hat die Einkommenssteuer folgendermassen geregelt:

  - Bis zu einem Einkommen von 50'000 Fr. einschliesslich beträgt der Steuersatz 5%.

  - Ist das Einkommen höher, aber nicht mehr als 80'000 Fr., ist das gesamte Einkommen mit 6% zu versteuern.

  - Bei noch höheren Einkommen bis 100'000 Fr. gilt ein Steuersatz von 8%.

  - Wer ein noch höheres Einkommen hat, bezahlt 11%.

  - Bei verheirateten Personen wird der so ermittelte Steuersatz grundsätzlich um 3% reduziert.

Programmiere eine Fallunterscheidung, die anhand der Werte einer `int`-Variablen `income` und einer `boolean`-Variable `married` die zu bezahlende Steuer berechnet (`int`-Variable `tax`).

**Lösung**

``` rouge highlight nowrap
int rate;
if (income <= 50_000) {
    rate = 5;
} else if (income <= 80_000) {
    rate = 6;
} else if (income <= 100_000) {
    rate = 8;
} else {
    rate = 11;
}

if (married) {
    rate -= 3;
}

int tax = income * rate / 100;
```

## 3\. Lichtsignale und Geschwindigkeiten

Eisenbahnlichtsignale des [System L der Schweizer Eisenbahnen](https://gleis3a.de/threads/img/signalsystemschweiz/signalsystemschweiz01.svg?171066) arbeitet mit bis zu sechs Lampen (1 rote, 2 orange, 3 grüne), um erlaubte Geschwindigkeiten zu signalisieren. Dabei gelten folgende Regeln:

  - Leuchtet nur die rote Lampe: Halt (Geschwindigkeit 0)

  - Leuchtet genau eine grüne Lampe: Es gilt die jeweilige Streckengeschwindigkeit (ortsabhängig)

  - Leuchtet die orange und genau eine grüne Lampe: : 40 km/h erlaubt

  - Leuchten genau zwei orange Lampen: ebenfalls 40 km/h erlaubt

  - Leuchten genau zwei grüne Lampen: 60 km/h erlaubt

  - Leuchten genau drei grüne Lampen: 90 km/h erlaubt

In einem Programm seien drei `int`-Variablen (`red`, `orange`, `green`) deklariert, deren Inhalt die Anzahl leuchtender Lampen der entsprechenden Farbe angeben. Ausserdem enthält die `int`-Variable `vMax` die ortsabhängige Maximalgeschwindigkeit.

1.  Nimm an, dass die Variablen `red`, `orange`, `green` und `vMax` im Sinne obiger Regeln korrekt belegt sind, d.h. beispielsweise nicht ein rotes und ein grünes Licht zugleich leuchten können. Ausserdem soll das Signal keine Geschwindigkeit über der ortsabhängigen Höchstgeschwindigkeit zeigen.
    
    Programmiere eine Fallunterscheidung, die einer neuen `int`-Variablen die maximal erlaubte Geschwindigkeit zuweist.
    
    **Lösung**
    
    ``` rouge highlight nowrap
    int speed;
    if (red == 1) {
        speed = 0;
    } else if (green == 1 && orange == 0) {
        speed = vMax;
    } else if (orange != 0) {
        speed = 40;
    } else if (green == 2) {
        speed = 60;
    } else {
        speed = 90;
    }
    ```

2.  Programmiere eine zweite Fallunterscheidung, die ohne die Konsistenz-Annahme aus Teilaufgabe a. auskommt und die Geschwindigkeit `0` ergibt, falls das Signalbild ungültig ist. Das Resultat soll in keinem Fall den Wert von `vMax` überschreiten.
    
    **Lösung**
    
    ``` rouge highlight nowrap
    int speed = 0;
    if (red == 0) {
        if (orange == 0) { // red == 0 && orange == 0
            if (green == 1) {
                speed = vMax;
            } else if (green == 2) {
                speed = 60;
            } else if (green == 3) {
                speed = 90;
            }
        } else if (green == 1 && orange == 1 || green == 0 && orange == 2) {
            speed = 40;
        }
        if (speed > vMax) {
            speed = vMax;
        }
    }
    ```

## 4\. Anzahl negative Zahlen im Array

Gesucht ist ein Programm, das zählt, wie viele Elemente in einem Array von ganzen Zahlen (`int[]`) einen negativen Wert haben.

Vervollständige dazu:

``` rouge highlight nowrap
int[] nums; // assume this to be initialized

// write your program here

IO.println("There are " + n + " negative numbers.");
```

**Lösung**

``` rouge highlight nowrap
int[] nums; // assume this to be initialized
int n = 0;
for (int i = 0; i < nums.length; i++) {
    if (nums[i] < 0) {
        n++;
    }
}
IO.println("There are " + n + " negative numbers.");
```

## 5\. Grösster Zahlenwert im Array

Gesucht ist ein Programm, das den grössten Wert in einem Array von ganzen Zahlen (`int[]`) ermittelt.

Vervollständige dazu:

``` rouge highlight nowrap
int[] nums; // assume this to be initialized

// write your program here

IO.println("The maximum value is " + max);
```

**Lösung**

``` rouge highlight nowrap
int[] nums; // assume this to be initialized
int max = nums[0];
for (int i = 1; i < nums.length; i++) {
    if (nums[i] > max) {
        max = nums[i];
    }
}
IO.println("The maximum value is " + max);
```

## 6\. Schreibe ohne `break`

Schreibe folgendes Programm so um, dass es ohne `break` auskommt, aber immer noch dasselbe Resultat liefert.

**Tipp:** Überlege, unter welcher Bedingung die Schleife jeweils ein weiteres Mal durchläuft.

``` rouge highlight nowrap
char[] text; // assume this to be initialized
int i;
for (i = 0; i < text.length; i++) {
    if (text[i] == ' ') {
        break;
    }
}
if (i < text.length) {
    IO.println("blank at pos. " + i);
} else {
    IO.println("no blank");
}
```

**Lösung**

``` rouge highlight nowrap
char[] text; // assume this to be initialized
int i = 0;
while (i < text.length && text[i] != ' ') {
    i++;
}
if (i < text.length) {
    IO.println("blank at pos. " + i);
} else {
    IO.println("no blank");
}
```
