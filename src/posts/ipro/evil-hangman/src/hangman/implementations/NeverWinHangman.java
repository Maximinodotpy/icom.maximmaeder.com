package hangman.implementations;

import hangman.GameStates;
import hangman.Hangman;
import hangman.character.Character;
import hangman.character.TextCharacter;

import java.util.ArrayList;
import java.util.TreeSet;

public class NeverWinHangman implements Hangman {
    private GameStates state = GameStates.GUESSING;

    private TreeSet<Character> characters;
    private TreeSet<Character> usedCharacters;

    public NeverWinHangman() {
        this.restart();
    }

    @Override
    public String formatAsString() {
        return "Never Win Hangman";
    }

    @Override
    public String formatAsSingleLineMarkdown() {
        return this.formatAsString();
    }

    @Override
    public TreeSet<Character> getCharacters() {
        return this.characters;
    }

    @Override
    public TreeSet<Character> getUsedCharacters() {
        return this.usedCharacters;
    }

    /// @return
    @Override
    public TreeSet<Character> getCorrectCharacters() {
        return null;
    }

    @Override
    public boolean guessCharacter(Character character) {
        /*this.usedCharacters.add(character);*/
        this.state = GameStates.GUESSING;
        return false;
    }

    @Override
    public GameStates getGameState() {
        return this.state;
    }

    /// @return
    @Override
    public String getStringHint() {
        return "";
    }

    @Override
    public void restart() {
        state = GameStates.GUESSING;

        this.characters = new TreeSet<>();
        this.characters.add(new TextCharacter('A'));

        this.usedCharacters = new TreeSet<>();
    }
}
