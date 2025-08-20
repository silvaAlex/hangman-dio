package br.com.dio.hangman.exceptions;

public class LetterAlreadyInputtedException extends RuntimeException {
    public LetterAlreadyInputtedException(String message) { super(message); }
}
