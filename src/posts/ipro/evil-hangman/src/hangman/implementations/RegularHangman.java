package hangman.implementations;

import hangman.GameStates;
import hangman.Hangman;
import hangman.character.Character;
import hangman.character.TextCharacter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.TreeSet;

public class RegularHangman implements Hangman {
    private GameStates state = GameStates.GUESSING;

    private TreeSet<Character> characters;
    private TreeSet<Character> usedCharacters;
    private TreeSet<Character> correctCharacters;

    private String word = "hello";
    private TreeSet<Character> wordSet;
    private ArrayList<String> words = new ArrayList<>();

    public RegularHangman() {
        this.restart();
    }

    @Override
    public String formatAsString() {
        return "Regular Hangman";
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

    @Override
    public TreeSet<Character> getCorrectCharacters() {
        return this.usedCharacters;
    }

    @Override
    public boolean guessCharacter(Character character) {
        this.usedCharacters.add(character);

        if (word.toLowerCase().contains((character.getCharacterAsString() + "").toLowerCase())) {
            this.correctCharacters.add(character);

            return true;
        } else {
            return false;
        }
    }

    @Override
    public GameStates getGameState() {
        return this.state;
    }

    @Override
    public String getStringHint() {
        var letters = this.word.split("");
        String hintString = "";

        System.out.println(letters);

        for (String letter : letters) {
            System.out.println(letter.charAt(0));
            if (this.getUsedCharacters().contains(new TextCharacter(letter.charAt(0)))) {
                hintString += letter;
            } else {
                hintString += "_";
            }
        }

        return hintString;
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
        this.correctCharacters = new TreeSet<>();
    }
}
