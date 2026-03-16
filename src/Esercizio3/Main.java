package Esercizio3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ContoCorrente conto = new ContoCorrente("Stefano", 1000.0);
        ContoOnLine online = new ContoOnLine("Sempre Stefano", 2000.0, 500.0);

        System.out.println("Benvenuto nel sistema bancario.");

        boolean continua = true;
        while (continua) {
            System.out.println("\nSeleziona conto: 1 (Standard) | 2 (Online) | 0 (Esci)");
            int scelta = scanner.nextInt();

            if (scelta == 0) break;

            System.out.println("Quanto vuoi prelevare?");
            double importo = scanner.nextDouble();

            try {
                if (scelta == 1) {
                    conto.preleva(importo);
                    System.out.println("Prelievo effettuato. Saldo residuo: " + conto.restituisciSaldo());
                } else if (scelta == 2) {
                    online.preleva(importo);
                    online.stampaSaldo();
                } else {
                    System.out.println("Scelta non valida.");
                }
            } catch (BancaException e) {
                System.err.println("ERRORE BANCARIO: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("ERRORE GENERICO: " + e.getMessage());
            }
        }

        System.out.println("Grazie per aver usato i nostri servizi.");
        scanner.close();
    }
}