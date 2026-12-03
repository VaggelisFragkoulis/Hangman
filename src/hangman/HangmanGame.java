package hangman;

import java.util.ArrayList;
import java.util.List;

public class HangmanGame {
    private static final int MAX_MISTAKES = 6;

    private final String secretWord;
    private final char[] guessedWord;
    private final List<Character> triedLetters;
    private int mistakes;

    public HangmanGame(String rawSecretWord) {
        if (rawSecretWord == null) {
            throw new IllegalArgumentException("Secret word cannot be null.");
        }

        String cleaned = rawSecretWord.trim().toUpperCase();
        if (cleaned.length() < 2 || !cleaned.matches("[A-Z]+")) {
            throw new IllegalArgumentException("Secret word must contain at least 2 letters (A-Z).");
        }

        this.secretWord = cleaned;
        this.guessedWord = new char[secretWord.length()];
        for (int i = 0; i < guessedWord.length; i++) {
            guessedWord[i] = '_';
        }
        this.triedLetters = new ArrayList<>();
        this.mistakes = 0;
    }

    public String guessLetter(char rawChar) {
        char letter = Character.toUpperCase(rawChar);

        if (!Character.isLetter(letter)) {
            return "Please enter a valid letter (A-Z).";
        }

        if (triedLetters.contains(letter)) {
            return "You have already tried the letter '" + letter + "'.";
        }

        triedLetters.add(letter);

        boolean found = false;
        for (int i = 0; i < secretWord.length(); i++) {
            if (secretWord.charAt(i) == letter) {
                guessedWord[i] = letter;
                found = true;
            }
        }

        if (found) {
            return "Good guess! The letter '" + letter + "' is in the word.";
        } else {
            mistakes++;
            return "Wrong guess! The letter '" + letter + "' is not in the word.";
        }
    }

    public boolean isWon() {
        for (char c : guessedWord) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    public boolean isLost() {
        return mistakes >= MAX_MISTAKES;
    }

    public boolean isGameOver() {
        return isWon() || isLost();
    }

    public String getMaskedWord() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < guessedWord.length; i++) {
            sb.append(guessedWord[i]);
            if (i < guessedWord.length - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public int getMistakes() {
        return mistakes;
    }

    public int getRemainingLives() {
        return Math.max(0, MAX_MISTAKES - mistakes);
    }

    public String getTriedLettersFormatted() {
        if (triedLetters.isEmpty()) {
            return "-";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < triedLetters.size(); i++) {
            sb.append(triedLetters.get(i));
            if (i < triedLetters.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    public String getSecretWord() {
        return secretWord;
    }
}