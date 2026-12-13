import java.util.*;

/**
 * W02: Selection-, Insertion-Sort, Dutch National Flag, merge.
 * W08/W09: Mergesort (Top-Down, Bottom-Up), merge mit Iteratoren auf LinkedList (MSP-Aufgabe 1).
 * W11: Sortieren beliebiger Objekte mit Comparable / Comparator.
 */
public class W02_W09_Sortieren {

    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    /**
     * Selection-Sort, O(n^2), nicht stabil.
     * Inv: a[0..i-1] sortiert und enthält die i kleinsten Elemente.
     * Schritt: Minimum in a[i..n-1] suchen und an Position i tauschen.
     */
    static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[min]) min = j;
            }
            swap(a, i, min);
        }
    }

    /**
     * Insertion-Sort, O(n^2) (best case O(n) bei sortierten Daten), stabil.
     * Inv: a[0..i-1] sortiert (aber noch nicht final).
     * Schritt: a[i] nach links einsortieren.
     */
    static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int j = i, t = a[j];
            while (j > 0 && a[j - 1] > t) {
                a[j] = a[j - 1];
                j--;
            }
            a[j] = t;
        }
    }

    /** Insertion-Sort nur mit less/swap (wie im SortDemo). */
    static void insertionSortSwap(int[] a) {
        for (int i = 1; i < a.length; i++) {
            for (int j = i; j > 0 && a[j] < a[j - 1]; j--) {
                swap(a, j, j - 1);
            }
        }
    }

    /** Bubble-Sort, O(n^2), stabil (zum Vergleich). */
    static void bubbleSort(int[] a) {
        for (int end = a.length - 1; end > 0; end--) {
            for (int j = 0; j < end; j++) {
                if (a[j] > a[j + 1]) swap(a, j, j + 1);
            }
        }
    }

    /**
     * Dutch National Flag (Dijkstra), O(n), nur Vertauschungen.
     * 0 = rot, 1 = weiss, 2 = blau.
     * Inv: a[0..r-1] rot, a[r..w-1] weiss, a[w..b-1] unbekannt, a[b..n-1] blau.
     */
    static void dutchFlag(int[] a) {
        int r = 0, w = 0, b = a.length;
        while (w != b) {
            if (a[w] == 1) {
                w++;
            } else if (a[w] == 0) {
                swap(a, r, w);
                r++;
                w++;
            } else {
                b--;
                swap(a, w, b);
            }
        }
    }

    /** merge zweier sortierter Arrays, O(n + m), stabil (bei Gleichheit links zuerst: <=). */
    static int[] merge(int[] a, int[] b) {
        int[] res = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) res[k++] = a[i++];
            else res[k++] = b[j++];
        }
        while (i < a.length) res[k++] = a[i++];
        while (j < b.length) res[k++] = b[j++];
        return res;
    }

    /** merge der Teilbereiche a[lo..mid-1] und a[mid..hi-1] mit Hilfsarray. */
    static void merge(int[] a, int[] tmp, int lo, int mid, int hi) {
        int i = lo, j = mid, k = lo;
        while (i < mid && j < hi) {
            if (a[i] <= a[j]) tmp[k++] = a[i++];
            else tmp[k++] = a[j++];
        }
        while (i < mid) tmp[k++] = a[i++];
        while (j < hi) tmp[k++] = a[j++];
        for (k = lo; k < hi; k++) a[k] = tmp[k];
    }

    /** Mergesort Top-Down (rekursiv, Divide & Conquer): O(n log n) Zeit, O(n) Zusatzspeicher, stabil. */
    static void mergeSort(int[] a) {
        mergeSortRec(a, new int[a.length], 0, a.length);
    }

    static void mergeSortRec(int[] a, int[] tmp, int lo, int hi) {
        if (hi - lo <= 1) return;                 // Basisfall: 0 oder 1 Element
        int mid = (lo + hi) / 2;
        mergeSortRec(a, tmp, lo, mid);            // Divide
        mergeSortRec(a, tmp, mid, hi);
        merge(a, tmp, lo, mid, hi);               // Conquer
    }

    /** Mergesort Bottom-Up (iterativ): Läufe der Länge 1, 2, 4, ... zusammenführen. */
    static void mergeSortBottomUp(int[] a) {
        int[] tmp = new int[a.length];
        for (int len = 1; len < a.length; len *= 2) {
            for (int lo = 0; lo < a.length - len; lo += 2 * len) {
                merge(a, tmp, lo, lo + len, Math.min(lo + 2 * len, a.length));
            }
        }
    }

    /**
     * MSP Aufgabe 1: merge zweier sortierter LinkedLists mit Iteratoren, O(n + m).
     * Idee: von jeder Liste das aktuelle Element in einer Variable "vorhalten" (null = Liste fertig).
     */
    static <T extends Comparable<T>> LinkedList<T> merge(LinkedList<T> list1, LinkedList<T> list2) {
        LinkedList<T> result = new LinkedList<>();
        Iterator<T> it1 = list1.iterator();
        Iterator<T> it2 = list2.iterator();
        T x1 = it1.hasNext() ? it1.next() : null;
        T x2 = it2.hasNext() ? it2.next() : null;
        while (x1 != null && x2 != null) {
            if (x1.compareTo(x2) <= 0) {          // <= : stabil
                result.add(x1);
                x1 = it1.hasNext() ? it1.next() : null;
            } else {
                result.add(x2);
                x2 = it2.hasNext() ? it2.next() : null;
            }
        }
        if (x1 != null) result.add(x1);           // vorgehaltenes Element nicht vergessen!
        if (x2 != null) result.add(x2);
        while (it1.hasNext()) result.add(it1.next());
        while (it2.hasNext()) result.add(it2.next());
        return result;
    }

    /** Generisches Insertion-Sort für beliebige Comparable-Objekte. */
    static <T extends Comparable<T>> void insertionSort(T[] a) {
        for (int i = 1; i < a.length; i++) {
            T t = a[i];
            int j = i;
            while (j > 0 && a[j - 1].compareTo(t) > 0) {
                a[j] = a[j - 1];
                j--;
            }
            a[j] = t;
        }
    }

    record Person(String name, int age) implements Comparable<Person> {
        public int compareTo(Person o) {
            return Integer.compare(age, o.age);   // nie a - b bei möglichem Overflow
        }
    }

    public static void main(String[] args) {
        int[][] tests = {{5, 2, 9, 1, 5, 6}, {}, {1}, {3, 3, 1}};
        for (int[] t : tests) {
            int[] a = t.clone(), b = t.clone(), c = t.clone(), d = t.clone(), e = t.clone(), f = t.clone();
            selectionSort(a);
            insertionSort(b);
            insertionSortSwap(c);
            bubbleSort(d);
            mergeSort(e);
            mergeSortBottomUp(f);
            System.out.println(Arrays.toString(a) + Arrays.toString(b) + Arrays.toString(c)
                    + Arrays.toString(d) + Arrays.toString(e) + Arrays.toString(f));
        }
        int[] flag = {2, 0, 1, 2, 0, 1, 1, 0};
        dutchFlag(flag);
        System.out.println(Arrays.toString(flag) + " " + Arrays.toString(merge(new int[]{1, 4, 9}, new int[]{2, 3, 10, 11})));
        System.out.println(merge(new LinkedList<>(List.of(1, 4, 9)), new LinkedList<>(List.of(2, 3, 10, 11))));
        System.out.println(merge(new LinkedList<Integer>(), new LinkedList<>(List.of(2))));

        Person[] ps = {new Person("Ana", 30), new Person("Ben", 20), new Person("Cem", 25)};
        insertionSort(ps);
        System.out.println(Arrays.toString(ps));
        List<Person> list = new ArrayList<>(List.of(ps));
        list.sort(Comparator.comparing(Person::name).reversed());   // Comparator statt Comparable
        Collections.sort(list);                                     // natürliche Ordnung (compareTo)
        System.out.println(list);
    }
}
