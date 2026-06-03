package es3;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str;
        do {
            System.out.println("Inserisci una stringa");
            str = scanner.nextLine();
            System.out.println(String.join(",", str.split("")));
        } while (!str.equals(":q"));
    }
}