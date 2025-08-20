package br.com.dio.hangman.exceptions;

public class GameIsFinishedException extends RuntimeException {
    public GameIsFinishedException(String message) { super(message); }
}
