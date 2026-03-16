package Esercizio2;

import java.util.Scanner;

import static java.lang.Integer.parseInt;

public class Main {
    public static void main(String[] args){
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Inserire il numero di KM percorsi dalla macchina");
            int km = parseInt(scanner.nextLine());
            System.out.println("Inserire quanti litri di carburante sono stati consumati");
            int litri = parseInt(scanner.nextLine());
            int result = km / litri;
            System.out.println("Km per litro: " + result);
        }
        catch (ArithmeticException e){
            System.out.println("Errore. Divisione non supportata. " + e.getMessage());
        }

    }
}
