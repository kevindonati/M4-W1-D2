package es4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci i secondi per il lancio");
        int secondi = Integer.parseInt(scanner.nextLine());

        if (secondi < 0) {
            secondi = Math.abs(secondi);
        }

        if (secondi > 20) {
            secondi = 20;
        }
        System.out.println(Countdown(secondi));
    }

    public static String Countdown(int sec) {
        String report = "Secondi al lancio: " + sec + "\n";

        for (int i = sec; i >= 1; i--) {
            if (i % 2 == 0) {
                report += "[OK] " + i + "\n";
            } else {
                report += "[CHECK] " + i + "\n";
            }

            if (i == 10) {
                report += "--- SEPARAZIONE STADIO ---\n";
            }
        }

        report += "--- 🚀 IGNITION ---";
        return report;
    }
}