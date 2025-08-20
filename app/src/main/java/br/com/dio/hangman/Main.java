package br.com.dio.hangman;

import java.util.stream.Stream;

import br.com.dio.hangman.model.HangmanChar;
import br.com.dio.hangman.model.HangmanGame;

public class Main {
    
    public static void main(String... args) {
        var letters = Stream.of(args)
                        .map(x -> x.toLowerCase().charAt(0))
                        .map(HangmanChar::new)
                        .toList();

        System.out.println(letters);
        System.out.println( new HangmanGame(letters));
    }
}
