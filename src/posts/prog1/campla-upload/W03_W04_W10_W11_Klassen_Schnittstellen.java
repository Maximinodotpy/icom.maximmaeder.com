import java.util.*;

/**
 * Vorlagen W03/W04 (Klassen, Kapselung, Invarianten, Immutability, Defensive Copying),
 * W10 (Interfaces, Polymorphie), W11 (equals, hashCode, toString, compareTo, TreeSet/TreeMap).
 * Enthält die Lösung zu MSP Aufgabe 5 (TimeSpan).
 */
public class W03_W04_W10_W11_Klassen_Schnittstellen {

    /** Unveränderlich: private final, keine Setter, "verändernde" Methoden geben neues Objekt zurück. */
    static final class TimeSpan implements Comparable<TimeSpan> {
        private final int hours;
        private final int minutes;
        private final int seconds;

        public TimeSpan(int hours, int minutes, int seconds) {
            // Preconditions prüfen -> Klasseninvariante 0 <= minutes, seconds < 60
            if (hours < 0 || minutes < 0 || minutes >= 60 || seconds < 0 || seconds >= 60) {
                throw new IllegalArgumentException("ungültige Zeitspanne");
            }
            this.hours = hours;
            this.minutes = minutes;
            this.seconds = seconds;
        }

        private int totalSeconds() {
            return (hours * 60 + minutes) * 60 + seconds;
        }

        public TimeSpan plus(TimeSpan o) {
            int t = totalSeconds() + o.totalSeconds();
            return new TimeSpan(t / 3600, t / 60 % 60, t % 60);
        }

        @Override
        public int compareTo(TimeSpan other) {
            return Integer.compare(totalSeconds(), other.totalSeconds());
        }

        /** konsistent mit compareTo: equals <=> compareTo == 0 */
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof TimeSpan)) return false;      // deckt auch null ab
            TimeSpan other = (TimeSpan) o;                   // bzw. Pattern: o instanceof TimeSpan other
            return hours == other.hours && minutes == other.minutes && seconds == other.seconds;
        }

        /** Vertrag: a.equals(b) => a.hashCode() == b.hashCode(). Gleiche Attribute wie equals! */
        @Override
        public int hashCode() {
            return Objects.hash(hours, minutes, seconds);
            // von Hand: int h = hours; h = 31 * h + minutes; h = 31 * h + seconds; return h;
        }

        @Override
        public String toString() {
            return String.format("%d:%02d:%02d", hours, minutes, seconds);
        }
    }

    /** Kapselung + Defensive Copying (veränderliche Attribute nicht nach aussen geben). */
    static class Playlist {
        private final String name;
        private final List<String> songs;

        Playlist(String name, List<String> songs) {
            this.name = Objects.requireNonNull(name);
            this.songs = new ArrayList<>(songs);           // Kopie rein (kein Aliasing)
        }

        public List<String> getSongs() {
            return new ArrayList<>(songs);                 // Kopie raus (oder List.copyOf / unmodifiableList)
        }

        public String getName() {
            return name;
        }
    }

    /** Interface + Polymorphie (dynamische Bindung zur Laufzeit). */
    interface Shape extends Comparable<Shape> {
        double area();

        default int compareTo(Shape o) {
            return Double.compare(area(), o.area());
        }
    }

    record Circle(double r) implements Shape {
        public double area() {
            return Math.PI * r * r;
        }
    }

    record Rect(double w, double h) implements Shape {
        public double area() {
            return w * h;
        }
    }

    /** Callback: übergebenes Objekt wird später "zurückgerufen". */
    interface Listener {
        void onEvent(String msg);
    }

    static class Button {
        private final List<Listener> listeners = new ArrayList<>();

        void addListener(Listener l) {
            listeners.add(l);
        }

        void click() {
            for (Listener l : listeners) l.onEvent("geklickt");
        }
    }

    public static void main(String[] args) {
        TimeSpan a = new TimeSpan(1, 30, 0), b = new TimeSpan(1, 30, 0), c = new TimeSpan(0, 45, 10);
        System.out.println(a.equals(b) + " " + (a == b) + " " + (a.hashCode() == b.hashCode()) + " " + a.compareTo(c) + " " + a.plus(c));

        Set<TimeSpan> hs = new HashSet<>(List.of(a, b, c));       // braucht equals + hashCode
        Set<TimeSpan> ts = new TreeSet<>(List.of(a, b, c));       // braucht compareTo, sortiert
        System.out.println(hs.size() + " " + ts);

        TreeMap<String, Integer> tm = new TreeMap<>(Map.of("b", 2, "a", 1, "c", 3));
        System.out.println(tm + " " + tm.firstKey() + " " + tm.headMap("c"));

        List<Shape> shapes = new ArrayList<>(List.of(new Rect(2, 3), new Circle(1), new Rect(1, 1)));
        Collections.sort(shapes);
        double total = 0;
        for (Shape s : shapes) total += s.area();                 // dynamische Bindung
        System.out.println(shapes + " " + Math.round(total));

        Object o = shapes.get(0);
        if (o instanceof Rect r) System.out.println("Downcast ok: " + r.w());

        Playlist p = new Playlist("Mix", List.of("A", "B"));
        p.getSongs().add("X");                                    // ändert Original nicht
        System.out.println(p.getSongs());

        Button btn = new Button();
        btn.addListener(msg -> System.out.println("Callback: " + msg));
        btn.click();
    }
}
