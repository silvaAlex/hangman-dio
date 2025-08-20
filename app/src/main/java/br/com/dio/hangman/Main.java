package br.com.dio.hangman;

import java.util.Scanner;
import java.util.stream.Stream;

import br.com.dio.hangman.exceptions.GameIsFinishedException;
import br.com.dio.hangman.exceptions.LetterAlreadyInputtedException;
import br.com.dio.hangman.model.HangmanChar;
import br.com.dio.hangman.model.HangmanGame;

public class Main {
    
    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String... args) {
        if (verifyLetters(args)) {
            System.out.println("Erro: informe uma palavra válida como argumento, apenas letras únicas.");
            return;
        }

        var letters = Stream.of(args)
                        .map(x -> x.toLowerCase().charAt(0))
                        .map(HangmanChar::new)
                        .toList();

        System.out.println(letters);
        var hangmanGame = new HangmanGame(letters);
        System.out.println("Bem-vindo ao jogo da forca! Tente adivinhar a palavra. Boa sorte!");
        System.out.println(hangmanGame);
        menu(hangmanGame);
    }

    private static void menu(HangmanGame hangmanGame) {
        while(true) {
            System.out.println("\nSelecione uma das opções:");
            System.out.println("1 - Informar uma letra");
            System.out.println("2 - Verificar status do jogo");
            int option = readInt();
            switch (option) {
                case 1 -> inputCharater(hangmanGame);
                case 2 -> showGameStatus(hangmanGame);
                case 3 -> {
                    System.out.println("Saindo do jogo. Obrigado por jogar!");
                    System.exit(0);
                }
                default -> System.out.println("Opção inválida");
            }
        }
    }

    private static boolean verifyLetters(String... args) {
        return args.length == 0 
                || Stream.of(args).anyMatch(arg -> arg.length() != 1 
                || !Character.isLetter(arg.charAt(0)));
    }

    private static int readInt() {
        while (true) {
            try {
                System.out.print("Digite sua opção: ");
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static void showGameStatus(HangmanGame hangmanGame) {
        System.out.println("\nStatus atual do jogo:");
        System.out.println(hangmanGame.getHangmanStatus());
        System.out.println(hangmanGame);
    }

    private static void inputCharater(HangmanGame hangmanGame) {
        System.out.print("Informe uma letra: ");
        String input = scanner.nextLine().trim().toLowerCase();

        if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
            System.out.println("Entrada inválida. Digite apenas uma letra do alfabeto.");
            return;
        }

        char letter = input.charAt(0);

        try {
            hangmanGame.inputLetter(letter);
        } catch (LetterAlreadyInputtedException ex) {
            System.out.println("Atenção: " + ex.getMessage());
        } catch (GameIsFinishedException ex) {
            System.out.println(ex.getMessage());
            System.exit(0);
        }
        System.out.println(hangmanGame);
    }
}
