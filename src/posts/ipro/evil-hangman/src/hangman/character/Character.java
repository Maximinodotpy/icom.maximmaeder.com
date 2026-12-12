package hangman.character;

public interface Character extends Comparable<Character> {
    /** This hangman character as a char.
     *
     * @return This hangman character as a char
     * */
    char getCharacterAsString();

    /** Set the string/char representation ot this character.
     *
     * @param character the desired character as a char
     * @return void
     * */
    void setCharacterAsString(char character);
}
