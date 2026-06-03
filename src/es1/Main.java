package es1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci una stringa");
        String str = scanner.nextLine();
        System.out.println(stringaPariDispari(str));

        System.out.println("Inserisci un anno per verificare se è bisestile o meno");
        int anno = Integer.parseInt(scanner.nextLine());
        System.out.println(annoBisestile(anno));
    }

    public static boolean stringaPariDispari(String str) {
        return str.length() % 2 == 0;
    }

    public static boolean annoBisestile(int anno) {
        return (anno % 4 == 0 && anno % 100 != 0) || anno % 400 == 0;
    }
}