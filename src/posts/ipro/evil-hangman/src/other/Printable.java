package other;

public interface Printable {
    /**
     * @return the string representation of this object
     */
    String formatAsString();

    /**
     * @return the string representation of this object, with Markdown syntax in a single line
     */
    String formatAsSingleLineMarkdown();
}
