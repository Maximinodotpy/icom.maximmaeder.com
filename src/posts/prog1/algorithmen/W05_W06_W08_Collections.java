import java.util.*;

/**
 * W05: Primzahltest-Varianten (Laufzeit).
 * W06: Zahlenpaar finden, Sieb des Eratosthenes, Set/Map-Muster.
 * W08: Iteratoren, remove beim Iterieren, Josephus-Problem, Wort zählen.
 * MSP Aufgabe 2: Anzahl verschiedener Artikel (HashSet) / Menge pro Artikel (HashMap).
 */
public class W05_W06_W08_Collections {

    // ---------- W05: Primzahltest ----------

    /** naiv: O(x) */
    static boolean isPrimeNaive(int x) {
        int t = 2;
        while (x % t != 0) t++;
        return t == x;
    }

    /** nur bis Wurzel: O(sqrt(x)) */
    static boolean isPrime(int x) {
        if (x < 2) return false;
        int t = 2;
        while (t * t <= x && x % t != 0) t++;
        return t * t > x;
    }

    // ---------- W06: Sieb des Eratosthenes, O(n log log n) ----------
    static List<Integer> primesUpTo(int n) {
        boolean[] composite = new boolean[n + 1];
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (!composite[i]) {
                primes.add(i);
                for (long j = (long) i * i; j <= n; j += i) composite[(int) j] = true;
            }
        }
        return primes;
    }

    // ---------- W06: Zahlenpaar mit Summe x finden ----------

    /** O(n^2) */
    static boolean hasPairNaive(List<Integer> nums, int x) {
        for (int i = 0; i < nums.size(); i++) {
            for (int j = i + 1; j < nums.size(); j++) {
                if (nums.get(i) + nums.get(j) == x) return true;
            }
        }
        return false;
    }

    /** O(n) mit HashSet (contains ist O(1) im Mittel). */
    static boolean hasPair(List<Integer> nums, int x) {
        Set<Integer> seen = new HashSet<>();
        for (int n : nums) {
            if (seen.contains(x - n)) return true;
            seen.add(n);
        }
        return false;
    }

    /** Variante: sortiert + zwei Zeiger, O(n log n). */
    static boolean hasPairSorted(int[] a, int x) {
        int[] s = a.clone();
        Arrays.sort(s);
        int i = 0, j = s.length - 1;
        while (i < j) {
            int sum = s[i] + s[j];
            if (sum == x) return true;
            if (sum < x) i++;
            else j--;
        }
        return false;
    }

    // ---------- MSP Aufgabe 2 ----------

    /** a) Anzahl verschiedener Artikel: HashSet (keine Duplikate, add/contains O(1)), Antwort = size(). */
    static class DistinctArticles {
        private final Set<String> articles = new HashSet<>();

        void register(String article, int number) {
            articles.add(article);
        }

        int count() {
            return articles.size();
        }
    }

    /** b) Gesamtmenge pro Artikel: HashMap Artikel -> Summe (Schlüssel eindeutig, get/put O(1)). */
    static class ArticleTotals {
        private final Map<String, Integer> totals = new HashMap<>();

        void register(String article, int number) {
            totals.put(article, totals.getOrDefault(article, 0) + number);
            // alternativ: totals.merge(article, number, Integer::sum);
        }

        int total(String article) {
            return totals.getOrDefault(article, 0);
        }
    }

    // ---------- W08: Iteratoren ----------

    /** Gerade Zahlen entfernen: nur über it.remove(), sonst ConcurrentModificationException. */
    static void removeEven(List<Integer> numbers) {
        Iterator<Integer> it = numbers.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) it.remove();
        }
        // kürzer: numbers.removeIf(x -> x % 2 == 0);
    }

    /** Minimum mit Iterator (Liste nicht leer). */
    static int min(Collection<Integer> c) {
        Iterator<Integer> it = c.iterator();
        int min = it.next();
        while (it.hasNext()) {
            int x = it.next();
            if (x < min) min = x;
        }
        return min;
    }

    /** Josephus mit ArrayList: remove(pos) ist O(n) -> gesamt O(n^2). */
    static List<Integer> josephusArrayList(int n, int k) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) list.add(i);
        int pos = 0;
        while (list.size() > 2) {
            pos = (pos + k - 1) % list.size();
            list.remove(pos);
        }
        return list;
    }

    /** Josephus mit LinkedList + Iterator: it.remove() ist O(1) -> gesamt O(n * k). */
    static List<Integer> josephusLinkedList(int n, int k) {
        LinkedList<Integer> list = new LinkedList<>();
        for (int i = 1; i <= n; i++) list.add(i);
        Iterator<Integer> it = list.iterator();
        while (list.size() > 2) {
            for (int i = 0; i < k; i++) {
                if (!it.hasNext()) it = list.iterator();   // Ring: wieder vorne beginnen
                it.next();
            }
            it.remove();
        }
        return list;
    }

    /** Häufigstes Wort (WordCounter). */
    static class WordCounter {
        private final Map<String, Integer> counts = new HashMap<>();

        void add(String word) {
            counts.merge(word.toLowerCase(), 1, Integer::sum);
        }

        String topWord() {
            String top = "";
            int max = 0;
            for (Map.Entry<String, Integer> e : counts.entrySet()) {
                if (e.getValue() > max) {
                    max = e.getValue();
                    top = e.getKey();
                }
            }
            return top;
        }
    }

    /** Lotto-Ziehung: k verschiedene Zahlen aus 1..n (Set verhindert Duplikate). */
    static Set<Integer> draw(int n, int k, Random rnd) {
        Set<Integer> res = new TreeSet<>();                 // TreeSet: sortiert
        while (res.size() < k) res.add(rnd.nextInt(n) + 1);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(isPrimeNaive(97) + " " + isPrime(97) + " " + isPrime(91) + " " + primesUpTo(30));
        List<Integer> nums = List.of(3, 9, 14, 2, 7);
        System.out.println(hasPairNaive(nums, 16) + " " + hasPair(nums, 16) + " " + hasPair(nums, 100) + " " + hasPairSorted(new int[]{3, 9, 14, 2}, 11));

        DistinctArticles d = new DistinctArticles();
        ArticleTotals t = new ArticleTotals();
        String[][] lines = {{"A1", "2"}, {"B7", "1"}, {"A1", "5"}};
        for (String[] l : lines) {
            d.register(l[0], Integer.parseInt(l[1]));
            t.register(l[0], Integer.parseInt(l[1]));
        }
        System.out.println(d.count() + " " + t.total("A1") + " " + t.total("Z"));

        List<Integer> l = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
        removeEven(l);
        System.out.println(l + " " + min(List.of(4, 2, 8)) + " " + josephusArrayList(10, 3) + " " + josephusLinkedList(10, 3));

        WordCounter wc = new WordCounter();
        for (String w : "der Hund und der Ball und der Baum".split(" ")) wc.add(w);
        System.out.println(wc.topWord() + " " + draw(42, 6, new Random(1)));
    }
}
