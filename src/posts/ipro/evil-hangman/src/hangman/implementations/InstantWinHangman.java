package hangman.implementations;

import hangman.GameStates;
import hangman.Hangman;
import hangman.character.Character;
import hangman.character.TextCharacter;

import java.util.TreeSet;
import java.util.TreeSet;

public class InstantWinHangman implements Hangman {
    private GameStates state = GameStates.GUESSING;

    private TreeSet<hangman.character.Character> characters;
    private TreeSet<hangman.character.Character> usedCharacters;

    public InstantWinHangman() {
        this.restart();
    }

    @Override
    public String formatAsString() {
        return "Instant Win Hangman";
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
        this.usedCharacters.add(character);
        this.state = GameStates.WON;
        return true;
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
        this.characters.add(new TextCharacter('B'));
        this.characters.add(new TextCharacter('C'));
        this.characters.add(new TextCharacter('D'));
        this.characters.add(new TextCharacter('E'));
        this.characters.add(new TextCharacter('F'));
        this.characters.add(new TextCharacter('G'));
        this.characters.add(new TextCharacter('H'));
        this.characters.add(new TextCharacter('I'));
        this.characters.add(new TextCharacter('J'));
        this.characters.add(new TextCharacter('K'));
        this.characters.add(new TextCharacter('L'));
        this.characters.add(new TextCharacter('M'));
        this.characters.add(new TextCharacter('N'));
        this.characters.add(new TextCharacter('O'));
        this.characters.add(new TextCharacter('P'));
        this.characters.add(new TextCharacter('Q'));
        this.characters.add(new TextCharacter('R'));
        this.characters.add(new TextCharacter('S'));
        this.characters.add(new TextCharacter('T'));
        this.characters.add(new TextCharacter('U'));
        this.characters.add(new TextCharacter('V'));
        this.characters.add(new TextCharacter('W'));
        this.characters.add(new TextCharacter('X'));
        this.characters.add(new TextCharacter('Y'));
        this.characters.add(new TextCharacter('Z'));

        this.usedCharacters = new TreeSet<>();
    }
}
