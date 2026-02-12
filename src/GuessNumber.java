import java.util.Random;
import java.util.Scanner;
//import java.util.random.*;

public class GuessNumber {

    public static void main(String[] args) {

        Random number = new Random();
        Scanner input = new Scanner(System.in);

        int secretNumber = number.nextInt(100) + 1; //nombre secret aleatoire entre 1 a- 100
        int guessNbr = 0; // variable pour stocker l'input
        int attends = 0; // nombre d'essaie

        System.out.println("Devinez le nombre : ");
        while (guessNbr != secretNumber){

            guessNbr = input.nextInt(); //lit le prochain nombre entier de l'input , c-a-d ne peut entrer que des entier

            if (guessNbr > secretNumber) {
                System.out.println("Plus petit");
                attends ++;
            } else if (guessNbr < secretNumber) {
                System.out.println("Plus grand");
                attends ++;
            } else {
                System.out.println("Bravo !! Vous avez reussit avec " + attends + " coups");
            }

        }
    }
}
