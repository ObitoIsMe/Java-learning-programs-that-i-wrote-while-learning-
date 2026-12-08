import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args){
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        //Random Number Guessing Game!

        int guess;
        int attempts = 0;
        int min;
        int max;

        System.out.println("-----> Number Guessing Game! <-----");
        System.out.println();

        System.out.print("Min number range: ");
        min = scanner.nextInt();
        System.out.print("Max number range: ");
        max = scanner.nextInt();

        int range = max - min + 1;
        int randomNumber = random.nextInt(min , max + 1);

        //System.out.println(min);
        //System.out.println(max);

        System.out.println();
        System.out.println("Game Started!");
        System.out.printf("Guess numbers between %d-%d\n", min , max);
        if(range <= 20){
            System.out.println("Difficulty | -> Easy <-");
        }
        else if(range <= 50){
            System.out.println("Difficulty | -> Medium <-");
        }
        else if(range <= 100){
            System.out.println("Difficulty | -> Hard <-");
        }
        else{
            System.out.println("Difficulty | -> INSANE! <-");
            System.out.println("IF MAX IS ABOVE 100 THEN THE DIFFICULTY BECOME INSANE (NO MORE DIFFICULTIES AFTER INSANE).");
        }
        do{
            System.out.print("Guess The Number!: ");
            guess = scanner.nextInt();
            attempts++;
            if(guess < randomNumber){
                System.out.println("Too LOW! Try again.");
            }
            else if(guess > randomNumber){
                System.out.println("Too HIGH! Try again");
            }
            else{
                System.out.println("CORRECT!");
                System.out.println("The number was " + randomNumber + "!");
                System.out.println("Took [ " + attempts + " ] Attempts");
            }
        }while(guess != randomNumber);

        scanner.close();
    }
}
