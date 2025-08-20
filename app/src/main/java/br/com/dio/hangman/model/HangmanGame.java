package br.com.dio.hangman.model;

import static br.com.dio.hangman.model.HangmanGameStatus.LOSE;
import static br.com.dio.hangman.model.HangmanGameStatus.PENDING;
import static br.com.dio.hangman.model.HangmanGameStatus.WIN;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import br.com.dio.hangman.exceptions.GameIsFinishedException;
import br.com.dio.hangman.exceptions.LetterAlreadyInputtedException;


public class HangmanGame {
    
    private final static int HANGMAN_INITIAL_LINE_LENGTH = 9;
    private final static int HANGMAN_INITIAL_LINE_LENGTH_WITH_LINE_SEPARATOR = 10;

    private final int lineSize;
    private final int hangmanInitialSize;
    private final List<HangmanChar> hangmanPaths;
    private final List<HangmanChar> letters;
    private final List<Character> failAttempts = new ArrayList<>();

    private String hangman;
    private HangmanGameStatus hangmanStatus;

    public HangmanGame(final List<HangmanChar> letters) {
        var whiteSpaces = " ".repeat(letters.size());
        var letterSpaces = "-".repeat(letters.size());
        lineSize = HANGMAN_INITIAL_LINE_LENGTH_WITH_LINE_SEPARATOR + whiteSpaces.length();
        this.hangmanStatus = PENDING;
        this.hangmanPaths = buildHangmanPathsPositions();
        buildHangmanDesign(whiteSpaces, letterSpaces);
        this.letters = this.setLetterSpacesPositionInGame(letters, whiteSpaces.length());
        this.hangmanInitialSize = hangman.length();
    }

    public void inputLetter(final char letter) {
        if(hangmanStatus != PENDING) {
            var message = this.hangmanStatus == WIN ?
                "Parabéns você ganhou!" : "Você perdeu, tente novamente";
            throw new GameIsFinishedException(message);
        }

        var found = this.letters.stream()
                        .filter(x -> x.getLetter() == letter)
                        .toList();


        if(failAttempts.contains(letter)) {
            throw new LetterAlreadyInputtedException("A letra '" + letter + "' já foi informada");
        }

        if(found.isEmpty()){
            failAttempts.add(letter);
            if(failAttempts.size() >= 6) {
               this.hangmanStatus = LOSE; 
            }

            rebuildHangman(this.hangmanPaths.removeFirst());
            return;
        }

        if(found.getFirst().isVisible()){
            throw new LetterAlreadyInputtedException("A letra '" + letter + "' já foi informada");
        }

        this.letters.forEach(c -> {
            if(c.getLetter() == found.getFirst().getLetter()){
                c.enableVisibility();
            }
        });

        if(letters.stream().noneMatch(HangmanChar::isInvisible)){
            this.hangmanStatus = WIN;
        }

        rebuildHangman(found.toArray(HangmanChar[]::new));
    }

    private List<HangmanChar> setLetterSpacesPositionInGame(final List<HangmanChar> letters, final int whiteSpacesAmount) {
        final var LINE_LETTER = 6;
        for(int i = 0; i < letters.size(); i++){
            letters.get(i).setPosition(this.lineSize * LINE_LETTER + HANGMAN_INITIAL_LINE_LENGTH + i);
        }
        return letters;
    }

    private List<HangmanChar> buildHangmanPathsPositions(){
        final var HEAD_LINE = 3;
        final var BODY_LINE = 4;
        final var LEGS_LINE = 5;

        return new ArrayList<>(List.of(
            new HangmanChar('0', this.lineSize * HEAD_LINE + 6),
            new HangmanChar('|', this.lineSize * BODY_LINE + 6),
            new HangmanChar('/', this.lineSize * BODY_LINE + 5),
            new HangmanChar('\\', this.lineSize * BODY_LINE + 7),
            new HangmanChar('/', this.lineSize * LEGS_LINE + 5),
            new HangmanChar('\\', this.lineSize * LEGS_LINE + 7)
        ));
    }

    private void rebuildHangman(final HangmanChar... hangmanChars) {
        var hangmanBuilder = new StringBuilder(this.hangman);
        Stream.of(hangmanChars).forEach(
            h -> hangmanBuilder.setCharAt(h.getPosition(), h.getLetter())
        );
        var failMessage = this.failAttempts.isEmpty() ? "" : "Tentativas" + this.failAttempts;
        this.hangman = hangmanBuilder.substring(0, hangmanInitialSize)+ failMessage;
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


    public HangmanGameStatus getHangmanStatus() {
        return hangmanStatus;
    }

    @Override
    public String toString() {
        return this.hangman;
    }
}
