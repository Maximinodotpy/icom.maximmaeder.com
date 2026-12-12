package hangman;

import hangman.character.Character;
import other.Printable;

import java.util.TreeSet;

public interface Hangman extends Printable {
    /// Get the list of usable characters for this Hangman implementation, should be used to show the selection that can
    /// be entered by the user
    ///
    /// @return a list of characters
    TreeSet<Character> getCharacters();

    /// Get the list of used characters for this Hangman implementation
    ///
    /// @return a list of characters
    TreeSet<Character> getUsedCharacters();

    /// Get the list of used characters for this Hangman implementation
    ///
    /// @return a list of characters
    TreeSet<Character> getCorrectCharacters();

    /// Guesses a character
    ///
    /// The same guess can be made multiple times
    ///
    /// @param character the character which should be checked
    /// @return whether this guess was correct
    boolean guessCharacter(Character character);

    /// get the game state.
    /// @return the game state
    GameStates getGameState();

    String getStringHint();

    /// fasdfa
    /// fasdfa
    void restart();
}
