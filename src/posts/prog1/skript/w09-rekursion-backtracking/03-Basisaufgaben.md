# [Basisaufgaben](https://prog1.pages.fhnw.ch/2026hs/docs/w09-rekursion-backtracking/basisaufgaben.html)

[**](basisaufgaben.pdf)

## 1\. Umformungsaufgaben

Schreibe die folgenden Programme in eine rekursive Form um.

Aufgabe 1

``` rouge highlight nowrap
public int[] addArr(int[] a, int[] b) {
    assert a.length == b.length : "length of a and b has to match";

    int[] c = new int[a.length];
    for (int i = 0; i < a.length; ++i) {
        c[i] = a[i] + b[i];
    }

    return c;
}
```

**Lösung 1**

``` rouge highlight nowrap
public int[] addArr(int[] a, int[] b) {
    assert a.length == b.length : "length of a and b has to match";

    int[] c = new int[a.length];
    addRec(a, b, c, 0);
    return c;
}

private void addRec(int[] a, int[] b, int[] c, int i) {
    if (i == a.length) {
        return;
    } else {
        c[i] = a[i] + b[i];
        addRec(a, b, c, i + 1);
    }
}
```

oder kurz

``` rouge highlight nowrap
private void addRec(int[] a, int[] b, int[] c, int i) {
    if (i < a.length) {
        c[i] = a[i] + b[i];
        addRec(a, b, c, i + 1);
    }
}
```

Aufgabe 2

``` rouge highlight nowrap
public int findMax(int[] a) {
    int max = Integer.MIN_VALUE;
    for (int i = 0; i < a.length; i++) {
        if (a[i] > max) {
            max = a[i];
        }
    }
    return max;
}
```

**Lösung 2**

``` rouge highlight nowrap
public int findMax(int[] a) {
    return findMaxRec(a, 0, Integer.MIN_VALUE);
}

private int findMaxRec(int[] a, int i, int max) {
    if (i == a.length) {
        return max;
    } else {
        return findMaxRec(a, i + 1, Math.max(max, a[i]));
    }
}
```

oder mit einem echt rekursiv gedachten Lösungsansatz:  
*Der maximale Wert in `a` bis und mit Index `i` ist  
das Maximum von `a[i]` und  
dem maximalen Wert in `a` bis und mit Index `i - 1`.*

``` rouge highlight nowrap
public int findMax(int[] a) {
    return a.length > 0 ? findMaxRec(a, a.length - 1) : Integer.MIN_VALUE;
}

private int findMaxRec(int[] a, int i) {
    if (i == 0) {
        return a[0];
    } else {
        return Math.max(a[i], findMaxRec(a, i - 1));
    }
}
```

Aufgabe 3

``` rouge highlight nowrap
public String reverse(String s) {
    String res = "";
    for (int i = s.length() - 1; i >= 0; i--) {
        res += s.charAt(i);
    }
    return res;
}
```

**Lösung 3**

``` rouge highlight nowrap
public String reverse(String s) {
    return reverseRec(s, s.length() - 1, "");
}

private String reverseRec(String s, int i, String res) {
    if (i < 0) {
        return res;
    } else {
        res += s.charAt(i);
        return reverseRec(s, i - 1, res);
    }
}
```

oder mit einem echt rekursiv gedachten Lösungsansatz:  
*Der umgekehrte String in `s` ab Index `i` ist  
der umgekehrte String in `s` ab Index `i + 1`  
konkateniert mit dem Zeichen `s[i]`.*

``` rouge highlight nowrap
public String reverse(String s) {
    return reverseRec(s, 0);
}

private String reverseRec(String s, int i) {
    if (i == s.length()) {
        return "";
    } else {
        return reverseRec(s, i + 1) + s.charAt(i);
    }
}
```

## 2\. Stack untersuchen

Zu der iterativen Version aus der [Aufgabe 3](#aufgabe::3) gibt Dir jede anständige IDE den Hinweis: **String concatenation += in a loop**. Was bedeutet das?

Verwende den [Java Visualizer](https://cscircles.cemc.uwaterloo.ca/java_visualize) für diese Aufgabe. Wähle dazu dort die Option «*Show String/Integer/etc objects, not just values*»:

![java visualizer objects option](../_original/w09-rekursion-backtracking/resources/java-visualizer-objects-option.png)

<table>
<colgroup>
<col style="width: 50%" />
<col style="width: 50%" />
</colgroup>
<tbody>
<tr class="odd">
<td><em></em></td>
<td><div class="paragraph">
<p>Der Java Visualizer verwendet eine ältere Java-Version und braucht deswegen ein vollständiges Programm mit einer Klasse und einer klassischen <code>main</code>-Methode. Füge die zu untersuchende Methode in diese Vorlage ein:</p>
</div>
<div class="listingblock">
<div class="content">
<pre class="rouge highlight nowrap"><code>public class Main {
    public static void main(String[] args) {
        System.out.println(new Main().reverse(&quot;hallo&quot;));
    }

    // insert reverse (and reverseRec) here
}</code></pre>
</div>
</div></td>
</tr>
</tbody>
</table>

1.  Kopiere zunächst die iterative Programm-Version in den Java Visualizer und lasse das Programm ausführen. Erkennst Du etwas Verdächtiges?

2.  Kopiere nun die rekursive Version in den Java Visualizer und lasse sie ausführen. Erkennst Du jetzt etwas Verdächtiges?

3.  Implementiere je eine iterative und eine rekursive Version, die von diesem Problem nicht betroffen sind.

**Lösung**

1.  Nein 😇

2.  Da Strings unveränderlich (*immutable*) sind, wird bei jeder Konkatenation ein neues String-Objekt erzeugt. Im Java Visualizer siehst Du deutlich, dass jeder Aufruf von `reverseRec` seinen eigenen String `res` festhält. Bis der Basisfall erreicht ist, existieren gleichzeitig \\(n+1\\) Strings, wenn \\(n\\) die Länge des ursprünglichen Strings ist.
    
    Für einen Aufruf mit `"hallo"` erhältst Du:  
    `""`  
    `"o"`  
    `"ol"`  
    `"oll"`  
    `"olla"`  
    `"ollah"`
    
    Diese Strings sind zusammen \\(0 + 1 + \\ldots + n\\) Zeichen lang. Das entspricht einem Speicherbedarf in \\(O(n^2)\\).
    
    In der iterativen Version werden dieselben Strings ebenfalls erzeugt. Der Visualizer zeigt sie aber nicht, weil `res` jeweils mit dem neuen String überschrieben wird und der alte nicht mehr gebraucht wird. Gleichzeitig im Speicher sind dort also nur wenige Strings. Das Problem ist hier die Laufzeit: Bei jeder Konkatenation werden alle bisherigen Zeichen kopiert, insgesamt also \\(O(n^2)\\) Zeichen. Genau davor warnt die IDE. Für kurze Strings sagt die asymptotische Komplexität allerdings wenig über die tatsächliche Laufzeit aus.

3.  Du kannst anstelle der String-Variablen den Typ `StringBuilder` verwenden, oder ein `char[]` in geeigneter Länge.

Iterative Version

``` rouge highlight nowrap
public String reverse(String s) {
    StringBuilder res = new StringBuilder();
    for (int i = s.length() - 1; i >= 0; i--) {
        res.append(s.charAt(i));
    }
    return res.toString();
}
```

Rekursive Version

``` rouge highlight nowrap
public String reverse(String s) {
    StringBuilder res = new StringBuilder();
    reverseRec(s, s.length() - 1, res);
    return res.toString();
}

private void reverseRec(String s, int i, StringBuilder res) {
    if (i >= 0) {
        res.append(s.charAt(i));
        reverseRec(s, i - 1, res);
    }
}
```

## 3\. Branch and Bound beim Rucksack-Problem

Im Lernprogramm hast Du das Rucksack-Problem kennengelernt. In der Beispielaufgabe war aus vier Gegenständen die wertvollste Kombination mit einem Gesamtgewicht von höchstens 9 zu finden.

Hier nochmals die Tabelle aus dem Lernprogramm:

| Gegenstand | Index i | Gewicht \\(g\_i\\) | Wert \\(w\_i\\) |
| ---------- | ------- | ------------------ | --------------- |
| ●          | 0       | 7                  | 70              |
| ▲          | 1       | 6                  | 54              |
| ◆          | 2       | 5                  | 50              |
| ■          | 3       | 3                  | 24              |

Als Teil des Lernprogramms hast Du einen *Brute-Force-Ansatz* implementiert. Dabei wurden *alle* möglichen Kombinationen von Gegenständen abgesucht.

In einer weiteren Frage hast Du überlegt, wie Du diesen Ansatz mit *Pruning* bei zu schwer gewordenem Rucksack verfeinern kannst. Wenn Du das noch nicht gemacht hast, erweitere Dein ursprüngliches Programm damit.

Programmiere nun eine weitere Variante mit der im Lernprogramm beschriebenen [*Pruning*-Regel für *Branch and Bound*](lernprogramm.html#branch_and_bound).

Für die Berechnung des jeweils aktuellen *Bounds* programmierst Du am besten eine eigene Methode `int bound(int i)`.

**Lösung**

``` rouge highlight nowrap
// task description
private int[] weights = {7, 6, 5, 3};
private int[] values = {70, 54, 50, 24};
private int maxWeight = 9;

// knapsack state
private int currWeight = 0;
private int currValue = 0;
private int maxValue = 0;

void main() {
    IO.println(maxValue());
}

private int maxValue() {            // Fassade
    currWeight = 0;                 // Knapsack init
    currValue = 0;
    maxValue = 0;
    pack(0);                        // start recursion with item 0
    return maxValue;
}

private void pack(int i) {          // decide on item i
    if (i == weights.length) {      // everything decided, evaluate combination
        if (currWeight <= maxWeight && currValue > maxValue) {
            maxValue = currValue;
        }
    } else if (currWeight <= maxWeight && bound(i) > maxValue) {
        pack(i + 1);
        loadItem(i);
        pack(i + 1);
        unloadItem(i);
    }
}

private void loadItem(int i) {
    currWeight = currWeight + weights[i];
    currValue = currValue + values[i];
}

private void unloadItem(int i) {
    currWeight = currWeight - weights[i];
    currValue = currValue - values[i];
}

private int bound(int i) {
    int value = currValue;
    for (int j = i; j < weights.length; j++) {
        if (currWeight + weights[j] <= maxWeight) {
            value += values[j];
        }
    }
    return value;
}
```
