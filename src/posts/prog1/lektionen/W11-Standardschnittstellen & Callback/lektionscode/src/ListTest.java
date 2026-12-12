import java.awt.*;
import java.util.List;

public class ListTest {
    void main() {
        IO.println("List of ints:");
        var numbers = List.of(42, 7, 13, -1);
        IO.println(numbers.contains(13));
        IO.println(numbers.indexOf(7));
        IO.println();

        IO.println("List of strings:");
        var words = List.of("apple", "banana", "cherry", "pear");
        IO.println(words.contains("cherry"));
        IO.println(words.indexOf("banana"));
        IO.println();

        IO.println("List of points:");
        var points = List.of(new Point(1, 2), new Point(3, 4),
                new Point(5, 6), new Point(7, 8));
        IO.println(points.contains(new Point(5, 6)));
        IO.println(points.indexOf(new Point(3, 4)));
        IO.println();

        IO.println("List of colors:");
        var colors = List.of(new Color(255, 0, 0), new Color(0, 255, 0),
                new Color(0, 0, 255), new Color(255, 255, 255));
        IO.println(colors.contains(new Color(0, 0, 255)));
        IO.println(colors.indexOf(new Color(0, 255, 0)));
    }
}