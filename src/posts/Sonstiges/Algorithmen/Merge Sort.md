---
zeitkomplexität: n log n
---
![[Pasted image 20261203201941.png]]

## In Worten

## In Code

```java
public class MergeSort {

    public static void mergeSort(double[] a, int beg, int end) {
        if (beg >= end) {
            return;
        }

        int m = beg + (end - beg) / 2;
        mergeSort(a, beg, m);
        mergeSort(a, m + 1, end);
        merge(a, beg, m, end);
    }

    public static void merge(double[] a, int beg, int m, int end) {
        int n1 = m - beg + 1; // Länge des linken Teilbereichs [beg .. m]
        int n2 = end - m;       // Länge des rechten Teilbereichs [m + 1 .. end]

        double[] left = new double[n1];
        double[] right = new double[n2];

        // Daten in temporäre Arrays kopieren
        for (int i = 0; i < n1; i++) {
            left[i] = a[beg + i];
        }
        for (int j = 0; j < n2; j++) {
            right[j] = a[m + 1 + j];
        }

        // Beide temporären Arrays zurück in a[beg .. end] mischen
        int i = 0, j = 0, k = beg;

        while (i < n1 && j < n2) {
            if (left[i] <= right[j]) { // "<=" erhält die Stabilität des Sortierens
                a[k++] = left[i++];
            } else {
                a[k++] = right[j++];
            }
        }

        // Restliche Elemente kopieren, falls ein Teilbereich schon leer ist
        while (i < n1) {
            a[k++] = left[i++];
        }
        while (j < n2) {
            a[k++] = right[j++];
        }
    }

    public static void main(String[] args) {
        double[] zahlen = { 38.5, 27.0, 43.2, 3.1, 9.0, 82.4, 10.0 };

        mergeSort(zahlen, 0, zahlen.length - 1);

        for (double z : zahlen) {
            System.out.print(z + " ");
        }
    }
}
```

![[Merge Sort 2026-12-03 20.20.24.excalidraw]]