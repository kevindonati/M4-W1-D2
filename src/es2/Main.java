package es2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci un numero tra 0 e 3");
        int num = Integer.parseInt(scanner.nextLine());

        String numeroInLettere = switch (num) {
            case 0 -> "zero";
            case 1 -> "uno";
            case 2 -> "due";
            case 3 -> "tre";
            default -> "Errore, numero inserito errato.";
        };

        System.out.println(numeroInLettere);
    }
}