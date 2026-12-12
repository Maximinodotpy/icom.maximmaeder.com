package hangman.character;

public class TextCharacter implements Character {
    private char character;

    public TextCharacter(char character) {
        this.character = character;
    }

    @Override
    public char getCharacterAsString() {
        return this.character;
    }

    @Override
    public String toString() {
        return "TextCharacter( " + this.getCharacterAsString() + " )";
    }

    @Override
    public void setCharacterAsString(char character) {
        this.character = character;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof TextCharacter o) {
            return o.character == this.character;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return java.lang.Character.hashCode(this.character);
    }

    @Override
    public int compareTo(Character o) {
        if (this.equals(o)) return 0;
        return this.character - o.getCharacterAsString();
    }
}
