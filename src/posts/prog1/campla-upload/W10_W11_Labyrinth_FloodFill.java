import java.util.*;

/**
 * W10: Labyrinth-Algorithmen über ein Interface (Polymorphie): Stupid, TryStraightFirst, Backtracking.
 * W11: Backtracking mit Gedächtnis (HashSet<Position>, equals/hashCode!), Flood Fill rekursiv und iterativ.
 */
public class W10_W11_Labyrinth_FloodFill {

    // Schnittstellen wie in der Kursvorlage (Figure kommt dort vom Framework)
    interface Figure {
        void turnLeft();
        void turnRight();
        void moveForward();
        boolean pathAhead();
        boolean pathToTheLeft();
        boolean pathToTheRight();
        boolean isGoalReached();
    }

    interface NaviAlgorithm {
        void navigate(Figure f);
    }

    static class StupidAlgorithm implements NaviAlgorithm {
        public void navigate(Figure f) {
            while (!f.isGoalReached()) f.moveForward();
        }
    }

    static class TryStraightFirst implements NaviAlgorithm {
        public void navigate(Figure f) {
            while (!f.isGoalReached()) {
                if (f.pathAhead()) {
                    f.moveForward();
                } else if (f.pathToTheLeft()) {
                    f.turnLeft();
                    f.moveForward();
                } else if (f.pathToTheRight()) {
                    f.turnRight();
                    f.moveForward();
                } else {
                    f.turnLeft();             // umkehren (180°)
                    f.turnLeft();
                }
            }
        }
    }

    /**
     * Backtracking: von jeder Position alle Richtungen (links, geradeaus, rechts) ausprobieren;
     * Sackgasse -> zurücklaufen (die Rekursion "merkt" sich den Rückweg).
     * Funktioniert nur ohne Schlaufen (sonst Endlosrekursion).
     */
    static class BacktrackingAlgorithm implements NaviAlgorithm {
        public void navigate(Figure f) {
            explore(f);
        }

        /** true, wenn das Ziel von hier aus erreicht wurde. Figur steht danach wieder gleich da, falls false. */
        boolean explore(Figure f) {
            if (f.isGoalReached()) return true;
            for (int dir = 0; dir < 3; dir++) {         // 0 = links, 1 = geradeaus, 2 = rechts
                if (dir == 0) f.turnLeft();
                else f.turnRight();                     // links -> geradeaus -> rechts
                if (f.pathAhead()) {
                    f.moveForward();
                    if (explore(f)) return true;
                    stepBack(f);
                }
            }
            f.turnLeft();                               // Blickrichtung wiederherstellen
            return false;
        }

        void stepBack(Figure f) {
            f.turnLeft();
            f.turnLeft();
            f.moveForward();
            f.turnLeft();
            f.turnLeft();
        }
    }

    /** Unveränderliche Position, als Schlüssel in HashSet -> equals UND hashCode nötig. */
    static final class Position {
        private final int x;
        private final int y;

        Position(int x, int y) {
            this.x = x;
            this.y = y;
        }

        Position step(int dir) {                         // 0 = N, 1 = O, 2 = S, 3 = W
            return switch (dir) {
                case 0 -> new Position(x, y - 1);
                case 1 -> new Position(x + 1, y);
                case 2 -> new Position(x, y + 1);
                default -> new Position(x - 1, y);
            };
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof Position p && x == p.x && y == p.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    /**
     * Backtracking mit Gedächtnis auf einer Karte (0 = Wand, 1 = Weg, 2 = Start, 3 = Ziel).
     * Bereits besuchte Felder werden nicht nochmals betreten -> terminiert auch bei Schlaufen.
     */
    static boolean findPath(int[][] map, Position p, Set<Position> visited, Deque<Position> path) {
        if (p.y < 0 || p.y >= map.length || p.x < 0 || p.x >= map[0].length) return false;
        if (map[p.y][p.x] == 0 || !visited.add(p)) return false;  // Wand oder schon besucht
        path.addLast(p);
        if (map[p.y][p.x] == 3) return true;
        for (int dir = 0; dir < 4; dir++) {
            if (findPath(map, p.step(dir), visited, path)) return true;
        }
        path.removeLast();                               // Backtracking
        return false;
    }

    /** Kürzester Weg (Breitensuche, BFS) als Ergänzung. */
    static int shortestPath(int[][] map, Position start) {
        Map<Position, Integer> dist = new HashMap<>();
        Deque<Position> queue = new ArrayDeque<>();
        dist.put(start, 0);
        queue.add(start);
        while (!queue.isEmpty()) {
            Position p = queue.poll();
            if (map[p.y][p.x] == 3) return dist.get(p);
            for (int dir = 0; dir < 4; dir++) {
                Position n = p.step(dir);
                if (n.y >= 0 && n.y < map.length && n.x >= 0 && n.x < map[0].length
                        && map[n.y][n.x] != 0 && !dist.containsKey(n)) {
                    dist.put(n, dist.get(p) + 1);
                    queue.add(n);
                }
            }
        }
        return -1;
    }

    // ---------- Flood Fill (Bild als int[][] Farben) ----------

    interface FillAlgorithm {
        void fill(int[][] img, int x, int y, int newColor);
    }

    /** Einfache Farbersetzung (kein Flood Fill): alle Pixel gleicher Farbe. */
    static class ColorReplace implements FillAlgorithm {
        public void fill(int[][] img, int x, int y, int newColor) {
            int old = img[y][x];
            for (int[] row : img) {
                for (int i = 0; i < row.length; i++) {
                    if (row[i] == old) row[i] = newColor;
                }
            }
        }

        public String toString() {
            return "Farbersetzung";
        }
    }

    static class RecursiveFloodFill implements FillAlgorithm {
        public void fill(int[][] img, int x, int y, int newColor) {
            int old = img[y][x];
            if (old != newColor) fillRec(img, x, y, old, newColor);   // sonst Endlosrekursion
        }

        private void fillRec(int[][] img, int x, int y, int old, int newColor) {
            if (y < 0 || y >= img.length || x < 0 || x >= img[0].length) return;
            if (img[y][x] != old) return;                 // Basisfall: andere Farbe
            img[y][x] = newColor;
            fillRec(img, x, y - 1, old, newColor);
            fillRec(img, x + 1, y, old, newColor);
            fillRec(img, x, y + 1, old, newColor);
            fillRec(img, x - 1, y, old, newColor);
        }

        public String toString() {
            return "Flood Fill (rekursiv)";
        }
    }

    /** Iterativ mit Worklist (kein StackOverflowError bei grossen Flächen). */
    static class IterativeFloodFill implements FillAlgorithm {
        public void fill(int[][] img, int x, int y, int newColor) {
            int old = img[y][x];
            if (old == newColor) return;
            Deque<int[]> work = new ArrayDeque<>();      // als Stack (DFS) oder Queue (BFS) nutzbar
            work.push(new int[]{x, y});
            while (!work.isEmpty()) {
                int[] p = work.pop();
                int px = p[0], py = p[1];
                if (py < 0 || py >= img.length || px < 0 || px >= img[0].length) continue;
                if (img[py][px] != old) continue;
                img[py][px] = newColor;
                work.push(new int[]{px, py - 1});
                work.push(new int[]{px + 1, py});
                work.push(new int[]{px, py + 1});
                work.push(new int[]{px - 1, py});
            }
        }

        public String toString() {
            return "Flood Fill (iterativ)";
        }
    }

    public static void main(String[] args) {
        int[][] map = {
                {0, 1, 1, 1, 1, 1},
                {0, 1, 0, 0, 0, 1},
                {2, 1, 0, 3, 1, 1},
                {0, 1, 0, 0, 0, 1},
                {0, 1, 1, 1, 1, 1}};                    // Labyrinth mit Schlaufe
        Deque<Position> path = new ArrayDeque<>();
        System.out.println(findPath(map, new Position(0, 2), new HashSet<>(), path) + " " + path);
        System.out.println("kürzester Weg: " + shortestPath(map, new Position(0, 2)));

        for (FillAlgorithm alg : List.of(new ColorReplace(), new RecursiveFloodFill(), new IterativeFloodFill())) {
            int[][] img = {{0, 0, 1, 0}, {0, 1, 1, 0}, {1, 1, 0, 0}};
            alg.fill(img, 0, 0, 7);                      // Polymorphie: dynamische Bindung
            System.out.println(alg + ": " + Arrays.deepToString(img));
        }
    }
}
