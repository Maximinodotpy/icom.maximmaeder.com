import java.util.Arrays;

/**
 * W01/W02: Sequenzielle Suche, binäre Suche, Invarianten-Beispiele.
 * Starten: javac W01_W02_Suchen.java && java W01_W02_Suchen
 */
public class W01_W02_Suchen {

    // ---------- Sequenzielle Suche (Grundmuster) ----------
    // while (noch Elemente && !(Element erfüllt E)) i++;   danach: gefunden <=> i < length

    /** Gibt es einen Wert > 90? */
    static boolean hasValueExceeding90(int[] arr) {
        int i = 0;
        while (i < arr.length && arr[i] <= 90) {
            i++;
        }
        return i < arr.length;
    }

    /** Index des ersten Elements == x, sonst -1. */
    static int indexOf(int[] arr, int x) {
        int i = 0;
        while (i < arr.length && arr[i] != x) {
            i++;
        }
        return i < arr.length ? i : -1;
    }

    /** Zählen: alle Elemente anschauen (kein Abbruch). */
    static int numberOfMultiplesOf4(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 4 == 0) count++;
        }
        return count;
    }

    static int numberOfNegatives(int[] arr) {
        int count = 0;
        for (int x : arr) {
            if (x < 0) count++;
        }
        return count;
    }

    /** Maximum (arr.length > 0). Invariante: max = grösstes von arr[0..i-1]. */
    static int maxPos(int[] arr) {
        int maxPos = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[maxPos]) maxPos = i;
        }
        return maxPos;
    }

    /** Sequenz sequenzieller Suchen: 7, dann negative Zahl, dann gerade Zahl. */
    static boolean hasSequence(int[] nums) {
        int i = 0;
        while (i < nums.length && nums[i] != 7) i++;
        i++;
        while (i < nums.length && nums[i] >= 0) i++;
        i++;
        while (i < nums.length && nums[i] % 2 != 0) i++;
        return i < nums.length;
    }

    // ---------- Binäre Suche (Kurs-Variante, Bisektion) ----------
    // Invariante: data[0..low] < x  und  data[high..n-1] >= x
    // Start: low = -1, high = n (beide Bereiche leer). Ende: low + 1 == high.

    /** Index des ersten Elements >= x (= Einfügeposition). O(log n). */
    static int binSearch(int[] data, int x) {
        int low = -1, high = data.length;
        while (low + 1 != high) {
            int m = (low + high) / 2;      // bzw. low + (high - low) / 2 gegen Overflow
            if (data[m] < x) {
                low = m;
            } else {
                high = m;
            }
        }
        return high;
    }

    /** Exakte Suche: Index von x oder -1. */
    static int binSearchExact(int[] a, int x) {
        int i = binSearch(a, x);
        return i < a.length && a[i] == x ? i : -1;
    }

    /** Index des letzten Elements <= x (-1 falls keins). */
    static int binSearchLast(int[] data, int x) {
        int low = -1, high = data.length;
        while (low + 1 != high) {
            int m = (low + high) / 2;
            if (data[m] <= x) low = m;
            else high = m;
        }
        return low;
    }

    /** Boolean-Array false...false true...true: Index des ersten true. */
    static int firstTrue(boolean[] data) {
        int low = -1, high = data.length;
        while (low + 1 != high) {
            int m = (low + high) / 2;
            if (!data[m]) low = m;
            else high = m;
        }
        return high;
    }

    /** Variante mit geschlossenem Intervall [left, right]. */
    static int binSearchClosed(int[] a, int x) {
        int left = 0, right = a.length - 1;
        while (left <= right) {
            int m = left + (right - left) / 2;
            if (a[m] == x) return m;
            if (a[m] < x) left = m + 1;
            else right = m - 1;
        }
        return -1;
    }

    // ---------- Weitere Invarianten-Beispiele (W02) ----------

    /** Summe. Inv: sum = arr[0] + ... + arr[i-1]. */
    static int sum(int[] arr) {
        int sum = 0;
        int i = 0;
        while (i != arr.length) {
            sum = sum + arr[i];
            i++;
        }
        return sum;
    }

    /** Exponent i der ersten 2er-Potenz > n. Inv: x == 2^i. */
    static int firstPowerOf2Above(int n) {
        int x = 1, i = 0;
        while (x <= n) {
            x = x * 2;
            i++;
        }
        return i;
    }

    /** Erste Zahl aus String lesen ("Gewicht 750g" -> 750, keine Zahl -> 0). */
    static int extractNumber(String s) {
        int i = 0;
        while (i < s.length() && !isDigit(s.charAt(i))) i++;
        int res = 0;
        while (i < s.length() && isDigit(s.charAt(i))) {
            res = res * 10 + s.charAt(i) - '0';
            i++;
        }
        return res;
    }

    static boolean isDigit(char ch) {
        return ch >= '0' && ch <= '9';
    }

    /** Schnelle Potenz b^e in O(log e). Inv: x * b^e == Ergebnis. */
    static long power(long b, int e) {
        long x = 1;
        while (e != 0) {
            if (e % 2 != 0) {
                x = x * b;
                e = e - 1;
            } else {
                b = b * b;
                e = e / 2;
            }
        }
        return x;
    }

    public static void main(String[] args) {
        int[] s = {1, 3, 5, 5, 5, 8, 12, 14, 14, 17, 24, 30};
        System.out.println(hasValueExceeding90(new int[]{1, 95}) + " " + indexOf(s, 8));
        System.out.println(numberOfMultiplesOf4(s) + " " + numberOfNegatives(new int[]{-1, 2, -3}) + " " + maxPos(s));
        System.out.println(hasSequence(new int[]{1, 7, 2, -7, 3, 7, 4}) + " " + hasSequence(new int[]{7, 7, -2}));
        System.out.println(binSearch(s, 5) + " " + binSearch(s, 14) + " " + binSearch(s, 0) + " " + binSearch(s, 99));
        System.out.println(binSearchExact(s, 13) + " " + binSearchLast(s, 5) + " " + binSearchClosed(s, 17));
        System.out.println(firstTrue(new boolean[]{false, false, true}) + " " + sum(s) + " " + firstPowerOf2Above(8));
        System.out.println(extractNumber("Gewicht 750g") + " " + power(3, 13) + " " + Arrays.toString(s));
    }
}
