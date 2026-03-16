package Esercizio1;

import java.util.Scanner;

import static java.lang.Integer.parseInt;

public class Main{
    public static void main(String[] args){
        int[] arrayInteri = new int [5];
        Scanner scanner= new Scanner(System.in);
        for(int i = 0; i<arrayInteri.length; i++){
            arrayInteri[i] = (int)Math.floor(Math.random()*11);
        }
        int choice, position;
        while(true){
            try {
                for (int i = 0; i < arrayInteri.length; i++) {
                    System.out.println(arrayInteri[i]);
                }
                System.out.println("Inserisci la POSIZIONE del numero che vorresti modificare, inserire 0 per uscire");
                position = parseInt(scanner.nextLine());
                if (position == 0) break;
                System.out.println("Inserisci il nuovo valore del numero che vorresti modificare");
                choice = parseInt(scanner.nextLine());
                System.out.println("Posizione: " + position + " Valore: " + choice);
                arrayInteri[position+1] = choice;
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("Errore nella posizione dell'array. Inserire qualcosa di valido.");
            }
        }
    }
}