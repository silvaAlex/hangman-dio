package br.com.dio.hangman.model;

//import static br.com.dio.hangman.model.HangmanGameStatus.LOSE;
//import static br.com.dio.hangman.model.HangmanGameStatus.PENDING;
//import static br.com.dio.hangman.model.HangmanGameStatus.WIN;

import java.util.List;


public class HangmanGame {

    private String hangman;

    public HangmanGame(final List<HangmanChar> letters) {
        var whiteSpaces = " ".repeat(letters.size());
        var letterSpaces = "-".repeat(letters.size());
        buildHangmanDesign(whiteSpaces, letterSpaces);
    }

    private void buildHangmanDesign(final String whiteSpaces, final String letterSpaces) {
        this.hangman = "  -----  " + whiteSpaces + System.lineSeparator() +
                       "  |   |  " + whiteSpaces + System.lineSeparator() +
                       "  |   |  " + whiteSpaces + System.lineSeparator() +
                       "  |      " + whiteSpaces + System.lineSeparator() +
                       "  |      " + whiteSpaces + System.lineSeparator() +
                       "  |      " + whiteSpaces + System.lineSeparator() +
                       "  |      " + whiteSpaces + System.lineSeparator() +
                       "=========" + letterSpaces + System.lineSeparator();
    }

    @Override
    public String toString() {
        return hangman;
    }
}
