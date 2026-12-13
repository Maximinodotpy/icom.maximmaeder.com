import java.io.File;
import java.util.*;

/**
 * W09: Rekursion, Divide & Conquer, Rucksack (alle Kombinationen, Pruning, Branch & Bound),
 * Backtracking (Sudoku), Türme von Hanoi, rekursive Figuren (MSP Aufgabe 4).
 *
 * Bestandteile einer rekursiven Lösung:
 *   1. Fassade (Wrapper) mit Startwerten   2. Basisfall (ohne Rekursion)
 *   3. Reduktion auf kleinere Teilaufgabe(n)  4. Teilergebnisse kombinieren
 */
public class W09_Rekursion {

    // ---------- einfache Rekursion (Umformungsaufgaben) ----------

    static int sumArr(int[] a) {
        return sumArrRec(a, 0);
    }

    static int sumArrRec(int[] a, int i) {
        if (i == a.length) return 0;                 // Basisfall
        return a[i] + sumArrRec(a, i + 1);
    }

    static int findMax(int[] a) {
        return findMaxRec(a, 0, Integer.MIN_VALUE);
    }

    static int findMaxRec(int[] a, int i, int max) {   // endrekursiv (Akkumulator)
        if (i == a.length) return max;
        return findMaxRec(a, i + 1, Math.max(max, a[i]));
    }

    static String reverse(String s) {
        if (s.isEmpty()) return "";
        return reverse(s.substring(1)) + s.charAt(0);
    }

    static boolean isPalindrome(String s, int l, int r) {
        if (l >= r) return true;
        return s.charAt(l) == s.charAt(r) && isPalindrome(s, l + 1, r - 1);
    }

    static long factorial(int n) {
        return n <= 1 ? 1 : n * factorial(n - 1);
    }

    /** Achtung: naive Fibonacci ist O(2^n). */
    static long fib(int n) {
        return n < 2 ? n : fib(n - 1) + fib(n - 2);
    }

    static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    /** Binäre Suche rekursiv (erstes Element >= x). */
    static int binarySearch(double[] a, double x) {
        return binarySearchRec(a, x, -1, a.length);
    }

    static int binarySearchRec(double[] a, double x, int left, int right) {
        if (left + 1 >= right) return right;
        int m = left + (right - left) / 2;
        if (a[m] < x) return binarySearchRec(a, x, m, right);
        return binarySearchRec(a, x, left, m);
    }

    /** Rekursive Struktur: Dateien in Verzeichnisbaum zählen. */
    static int countFiles(File d) {
        int sum = 0;
        File[] entries = d.listFiles();
        if (entries == null) return 0;
        for (File e : entries) {
            if (e.isFile()) sum++;
            else if (e.isDirectory()) sum += countFiles(e);
        }
        return sum;
    }

    /** Potenzmenge / alle Teilmengen (2^n) als Grundmuster für "alle Kombinationen". */
    static void subsets(int[] a, int i, Deque<Integer> current, List<List<Integer>> out) {
        if (i == a.length) {
            out.add(new ArrayList<>(current));
            return;
        }
        subsets(a, i + 1, current, out);              // ohne a[i]
        current.addLast(a[i]);
        subsets(a, i + 1, current, out);              // mit a[i]
        current.removeLast();                          // Backtracking: Zustand zurücksetzen
    }

    /** Alle Permutationen (n!). */
    static void permutations(List<Integer> rest, Deque<Integer> current, List<List<Integer>> out) {
        if (rest.isEmpty()) {
            out.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < rest.size(); i++) {
            int x = rest.remove(i);
            current.addLast(x);
            permutations(rest, current, out);
            current.removeLast();
            rest.add(i, x);
        }
    }

    // ---------- Türme von Hanoi: 2^n - 1 Züge ----------
    static int moves = 0;

    static void hanoi(int n, Deque<Integer> from, Deque<Integer> to, Deque<Integer> helper) {
        if (n == 0) return;
        hanoi(n - 1, from, helper, to);   // n-1 Scheiben aus dem Weg
        to.push(from.pop());              // grösste Scheibe
        moves++;
        hanoi(n - 1, helper, to, from);   // n-1 Scheiben drauf
    }

    // ---------- Rucksack-Problem (0/1-Knapsack) ----------
    static int[] weights = {7, 6, 5, 3};
    static int[] values = {70, 54, 50, 24};
    static int maxWeight = 9;
    static int currWeight, currValue, maxValue;

    static int maxValue() {                          // Fassade
        currWeight = 0;
        currValue = 0;
        maxValue = 0;
        pack(0);
        return maxValue;
    }

    /** Branch & Bound: Teilbaum nur weiterverfolgen, wenn er noch besser werden kann. */
    static void pack(int i) {
        if (i == weights.length) {                    // alles entschieden: bewerten
            if (currWeight <= maxWeight && currValue > maxValue) maxValue = currValue;
        } else if (currWeight <= maxWeight && bound(i) > maxValue) {   // Pruning
            pack(i + 1);                              // ohne Gegenstand i
            loadItem(i);
            pack(i + 1);                              // mit Gegenstand i
            unloadItem(i);                            // Backtracking
        }
    }

    /** obere Schranke: aktueller Wert + Wert aller noch nicht entschiedenen Gegenstände. */
    static int bound(int i) {
        int b = currValue;
        for (int j = i; j < values.length; j++) b += values[j];
        return b;
    }

    static void loadItem(int i) {
        currWeight += weights[i];
        currValue += values[i];
    }

    static void unloadItem(int i) {
        currWeight -= weights[i];
        currValue -= values[i];
    }

    /** Variante ohne globale Variablen: liefert den besten Wert zurück. */
    static int knapsack(int i, int capacity) {
        if (i == weights.length) return 0;
        int without = knapsack(i + 1, capacity);
        if (weights[i] > capacity) return without;
        return Math.max(without, values[i] + knapsack(i + 1, capacity - weights[i]));
    }

    /** Jeder Gegenstand bis zu n-mal: pro Gegenstand Anzahl 0..n wählen, O((n+1)^k). */
    static int knapsackN(int i, int capacity, int n) {
        if (i == weights.length) return 0;
        int best = 0;
        for (int c = 0; c <= n && c * weights[i] <= capacity; c++) {
            best = Math.max(best, c * values[i] + knapsackN(i + 1, capacity - c * weights[i], n));
        }
        return best;
    }

    // ---------- Backtracking: Sudoku (0 = leer) ----------

    static boolean solve(int[][] g) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (g[r][c] == 0) {
                    for (int v = 1; v <= 9; v++) {
                        if (allowed(g, r, c, v)) {
                            g[r][c] = v;
                            if (solve(g)) return true;
                            g[r][c] = 0;              // Backtracking
                        }
                    }
                    return false;                     // nichts passt: zurück
                }
            }
        }
        return true;                                  // kein leeres Feld mehr
    }

    /** Anzahl Lösungen zählen (nicht beim ersten Treffer aufhören). */
    static int countSolutions(int[][] g) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (g[r][c] == 0) {
                    int count = 0;
                    for (int v = 1; v <= 9; v++) {
                        if (allowed(g, r, c, v)) {
                            g[r][c] = v;
                            count += countSolutions(g);
                            g[r][c] = 0;
                        }
                    }
                    return count;
                }
            }
        }
        return 1;
    }

    static boolean allowed(int[][] g, int r, int c, int v) {
        for (int i = 0; i < 9; i++) {
            if (g[r][i] == v || g[i][c] == v) return false;
        }
        int br = r / 3 * 3, bc = c / 3 * 3;
        for (int i = br; i < br + 3; i++) {
            for (int j = bc; j < bc + 3; j++) {
                if (g[i][j] == v) return false;
            }
        }
        return true;
    }

    // ---------- Rekursive Figuren (MSP Aufgabe 4) ----------
    // Im Kurs: ch.trick17.gui.Gui. Hier ein Ersatz, damit die Datei ohne Bibliothek kompiliert.
    interface Gui {
        void drawLine(double x1, double y1, double x2, double y2);
    }

    static class Point {
        public int x;
        public int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static void drawTriangle(Gui g, Point p1, Point p2, Point p3) {
        g.drawLine(p1.x, p1.y, p2.x, p2.y);
        g.drawLine(p2.x, p2.y, p3.x, p3.y);
        g.drawLine(p3.x, p3.y, p1.x, p1.y);
    }

    static Point midPoint(Point p1, Point p2) {
        return new Point((p1.x + p2.x) / 2, (p1.y + p2.y) / 2);
    }

    /** Je Ecke ein halb so grosses Dreieck (Sierpinski-artig). */
    static void drawRecTriangles(Gui g, Point p1, Point p2, Point p3, int depth) {
        if (depth == 0) return;
        drawTriangle(g, p1, p2, p3);
        Point m12 = midPoint(p1, p2), m23 = midPoint(p2, p3), m13 = midPoint(p1, p3);
        drawRecTriangles(g, p1, m12, m13, depth - 1);
        drawRecTriangles(g, m12, p2, m23, depth - 1);
        drawRecTriangles(g, m13, m23, p3, depth - 1);
    }

    /** Koch-Kurve (Lernprogramm). */
    static final double SQRT3 = Math.sqrt(3);

    static void drawKoch(Gui gui, double x1, double y1, double x2, double y2, int level) {
        if (level == 0) {
            gui.drawLine(x1, y1, x2, y2);
            return;
        }
        double dx = (x2 - x1) / 3, dy = (y2 - y1) / 3;
        double x3 = x1 + dx * 1.5 + dy * SQRT3 / 2;
        double y3 = y1 + dy * 1.5 - dx * SQRT3 / 2;
        drawKoch(gui, x1, y1, x1 + dx, y1 + dy, level - 1);
        drawKoch(gui, x1 + dx, y1 + dy, x3, y3, level - 1);
        drawKoch(gui, x3, y3, x2 - dx, y2 - dy, level - 1);
        drawKoch(gui, x2 - dx, y2 - dy, x2, y2, level - 1);
    }

    /** Boxes-Fraktal: Quadrat zeichnen, in den 4 Ecken je ein halb so grosses. */
    static void drawBoxes(Gui g, double x, double y, double size, int depth) {
        if (depth == 0) return;
        g.drawLine(x, y, x + size, y);
        g.drawLine(x + size, y, x + size, y + size);
        g.drawLine(x + size, y + size, x, y + size);
        g.drawLine(x, y + size, x, y);
        double s = size / 4;
        drawBoxes(g, x - s, y - s, size / 2, depth - 1);
        drawBoxes(g, x + size - s, y - s, size / 2, depth - 1);
        drawBoxes(g, x - s, y + size - s, size / 2, depth - 1);
        drawBoxes(g, x + size - s, y + size - s, size / 2, depth - 1);
    }

    public static void main(String[] args) {
        int[] a = {3, 8, 1};
        System.out.println(sumArr(a) + " " + findMax(a) + " " + reverse("Hallo") + " " + isPalindrome("anna", 0, 3));
        System.out.println(factorial(10) + " " + fib(20) + " " + gcd(84, 36) + " " + binarySearch(new double[]{1, 2, 4}, 3));
        System.out.println(countFiles(new File(".")) >= 0);

        List<List<Integer>> sub = new ArrayList<>(), perm = new ArrayList<>();
        subsets(new int[]{1, 2, 3}, 0, new ArrayDeque<>(), sub);
        permutations(new ArrayList<>(List.of(1, 2, 3)), new ArrayDeque<>(), perm);
        System.out.println(sub + " " + perm.size());

        Deque<Integer> A = new ArrayDeque<>(), B = new ArrayDeque<>(), C = new ArrayDeque<>();
        for (int i = 5; i >= 1; i--) A.push(i);
        hanoi(5, A, C, B);
        System.out.println("Hanoi: " + C + " in " + moves + " Zügen");

        System.out.println(maxValue() + " " + knapsack(0, maxWeight) + " " + knapsackN(0, 9, 3));

        int[][] sudoku = {
                {5, 3, 0, 0, 7, 0, 0, 0, 0}, {6, 0, 0, 1, 9, 5, 0, 0, 0}, {0, 9, 8, 0, 0, 0, 0, 6, 0},
                {8, 0, 0, 0, 6, 0, 0, 0, 3}, {4, 0, 0, 8, 0, 3, 0, 0, 1}, {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0}, {0, 0, 0, 4, 1, 9, 0, 0, 5}, {0, 0, 0, 0, 8, 0, 0, 7, 9}};
        System.out.println("Lösungen: " + countSolutions(sudoku) + ", gelöst: " + solve(sudoku) + " " + Arrays.toString(sudoku[0]));

        int[] lines = {0};
        Gui counter = (x1, y1, x2, y2) -> lines[0]++;
        drawRecTriangles(counter, new Point(0, 0), new Point(800, 0), new Point(400, 600), 3);
        System.out.println("Linien Dreiecke depth 3: " + lines[0]);  // 3 * (1 + 3 + 9) = 39
    }
}
