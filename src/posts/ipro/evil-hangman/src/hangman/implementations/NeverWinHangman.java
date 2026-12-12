package hangman.implementations;

import hangman.GameStates;
import hangman.Hangman;
import hangman.character.Character;
import hangman.character.TextCharacter;

import java.util.ArrayList;

public class NeverWinHangman implements Hangman {
    private GameStates state = GameStates.GUESSING;

    private ArrayList<Character> characters;
    private ArrayList<Character> usedCharacters;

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
    public ArrayList<Character> getCharacters() {
        return this.characters;
    }

    @Override
    public ArrayList<Character> getUsedCharacters() {
        return this.usedCharacters;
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

    @Override
    public void restart() {
        state = GameStates.GUESSING;

        this.characters = new ArrayList<>();
        this.characters.add(new TextCharacter('A'));

        this.usedCharacters = new ArrayList<>();
    }
}
