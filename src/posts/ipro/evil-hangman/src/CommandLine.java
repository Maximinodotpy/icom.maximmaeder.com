import hangman.GameStates;
import hangman.Hangman;
import hangman.implementations.EvilHangman;
import hangman.implementations.InstantWinHangman;
import hangman.implementations.NeverWinHangman;
import hangman.implementations.RegularHangman;
import hangman.character.Character;
import other.TerminalColoring;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class CommandLine {
    public static void main(String[] args) {
        System.out.println("...start hangman...");

        ArrayList<Hangman> hangmanImplementations = new ArrayList<>();
        hangmanImplementations.add(new RegularHangman());
        hangmanImplementations.add(new InstantWinHangman());
        hangmanImplementations.add(new NeverWinHangman());
        hangmanImplementations.add(new EvilHangman());

        String lastInput = "";
        String quitPrompt = "quit";
        Hangman currentImplementation = null;
        final int STARTING_LIVES = 5;
        int lives = STARTING_LIVES;

        while(!Objects.equals(lastInput, quitPrompt)) {
            /* Choose Loop */
            StringBuilder hangmanPrompt = new StringBuilder("Which Hangman would you like to play? \n");
            for (int i = 0; i < hangmanImplementations.size(); i++) {
                hangmanPrompt.append((i + 1)).append(". ").append(hangmanImplementations.get(i).formatAsString()).append("\n");
            }

            lastInput = input(hangmanPrompt.toString());
            while (!Objects.equals(lastInput, quitPrompt) && currentImplementation == null) {
                /*IO.println(currentImplementation);*/
                try {
                    int chosenIndex = Integer.parseInt(lastInput);
                    chosenIndex -= 1;

                    if (chosenIndex < 0) {
                        lastInput = input("It seems like you entered a number below one, please try again.");
                        continue;
                    } else if (chosenIndex >= hangmanImplementations.size()) {
                        lastInput = input("It seems like you entered a number above " + (hangmanImplementations.size()) + ", please try again.");
                        continue;
                    }

                    currentImplementation = hangmanImplementations.get(chosenIndex);
                    currentImplementation.restart();
                    System.out.println("You chose \"" + currentImplementation.formatAsString() + "\" ... lets play!");
                } catch (NumberFormatException e) {
                    lastInput = input("Seems like you did not enter a number, please try again.");
                }
            }

            /* Game Loop */
            assert currentImplementation != null;
            System.out.println("... starting the game loop ...");

            clearWithWindowsCommand();
            lastInput = input(buildHangmanGuessingPrompt("Which character do you select?", currentImplementation.getCharacters(), currentImplementation.getUsedCharacters()));
            while (lastInput != quitPrompt && currentImplementation.getGameState() == GameStates.GUESSING && lives > 0) {
                try {
                    int chosenStringCharacterIndex = Integer.parseInt(lastInput);

                    if (chosenStringCharacterIndex < 0) {
                        lastInput = input(buildHangmanGuessingPrompt("It seems like you entered a number below one, please try again.", currentImplementation.getCharacters(), currentImplementation.getUsedCharacters()));
                        continue;
                    } else if (chosenStringCharacterIndex >= currentImplementation.getCharacters().size()) {
                        lastInput = input(buildHangmanGuessingPrompt("It seems like you entered a number above " + (currentImplementation.getCharacters().size()) + ", please try again.", currentImplementation.getCharacters(), currentImplementation.getUsedCharacters()));
                        continue;
                    }

                    Character character = currentImplementation.getCharacters().get(chosenStringCharacterIndex - 1);
                    /*System.out.println(currentImplementation.getCharacters());
                    System.out.println(currentImplementation.getUsedCharacters());*/

                    if (currentImplementation.getUsedCharacters().contains(character)) {
                        lastInput = input(buildHangmanGuessingPrompt("It seems like you entered a number which was already chosen, please try again.", currentImplementation.getCharacters(), currentImplementation.getUsedCharacters()));
                        continue;
                    }

                    boolean verdict = currentImplementation.guessCharacter(character);
                    if (verdict) {
                        lastInput = input(buildHangmanGuessingPrompt("Correct :)", currentImplementation.getCharacters(), currentImplementation.getUsedCharacters()));
                        continue;
                    } else {
                        lives -= 1;
                        lastInput = input(buildHangmanGuessingPrompt("Incorrect :(", currentImplementation.getCharacters(), currentImplementation.getUsedCharacters()));
                        continue;
                    }
                } catch (NumberFormatException e) {
                    lastInput = input(buildHangmanGuessingPrompt("Seems like you did not enter a number, please try again.", currentImplementation.getCharacters(), currentImplementation.getUsedCharacters()));
                }
            }

            currentImplementation = null;
            lives = STARTING_LIVES;
            System.out.println("... next hangman round ...");
        }

        System.out.println("... hangman finished ...");
    }

    public static String input(String prompt) {
        Scanner inputScanner = new Scanner(System.in);
        System.out.println(prompt);
        return inputScanner.nextLine();
    }

    public static String buildHangmanGuessingPrompt(String input_prompt, ArrayList<Character> characters, ArrayList<Character> usedCharacters) {
        String prompt = input_prompt + "\n\n";

        String currentLine = "";
        for (int i = 0; i < characters.size(); i++) {
            Character character = characters.get(i);
            /*if (!usedCharacters.contains(character)) {*/
                currentLine += TerminalColoring.color(
                        usedCharacters.contains(character) ? TerminalColoring.RED: TerminalColoring.GREEN,
                        padLeft((i + 1) + "",  (characters.size()+"").length()) + ". " + character.getCharacterAsString() + "\t"
                );
            /*}*/

            if (currentLine.length() > 80) {
                prompt += currentLine + "\n";
                currentLine = "";
            }
        }

        return prompt;
    }

    public static String padRight(String s, int n) {
        return String.format("%-" + n + "s", s);
    }

    public static String padLeft(String s, int n) {
        return String.format("%" + n + "s", s);
    }

    public static void clearWithWindowsCommand() {
        try {
            new ProcessBuilder("cmd", "/c", "cls")
                    .inheritIO()
                    .start()
                    .waitFor();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

}