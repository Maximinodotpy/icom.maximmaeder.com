# [Programmieren 1](https://prog1.pages.fhnw.ch/2026hs/docs/)

Unterrichtsmaterial für das Modul *Programmieren 1* (prog1).

``` rouge highlight nowrap
public class Library {
    private Book[] books;
    private int numberOfBooks;

    public int shelfOfBookTitled(String title) {
        int i;
        while (i < numberOfBooks && !books[i].title().equals(title)) {
            i++;
        }
        return i < numberOfBooks ? books[i].shelf() : -1;
    }
}
```

Das Material für die einzelnen Wochen erreichst Du über die Navigation auf der linken Seite. Der Link zum Drehbuch des Moduls befindet sich oben rechts.
