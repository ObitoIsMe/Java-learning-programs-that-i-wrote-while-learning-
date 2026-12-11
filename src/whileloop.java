import java.util.Scanner;
import java.util.Random;

public class whileloop {
    public static void main(String[] args) {

        int num1;
        int num2;
        int realAnswer;
        int userAnswer;
        char operator = '+';
        String startorstop;

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        System.out.println("==== MATH QUIZ!! ====");

        System.out.println("'S' TO START AND 'Q' TO STOP THE QUIZ!");
        startorstop = scanner.next().toUpperCase();

        if(startorstop.equals("S")) {
            do {
                num1 = random.nextInt(10, 21);
                num2 = random.nextInt(10, 21);
                System.out.printf("%d %c %d = ", num1, operator, num2);
                realAnswer = num1 + num2;
                userAnswer = scanner.nextInt();
                if (userAnswer == realAnswer) {
                    System.out.println("Correct Answer!");
                } else {
                    System.out.printf("Oops! correct answer was %d!\n", realAnswer);
                }
                System.out.println("Enter S to continue or Q to quit:");
                startorstop = scanner.next().toUpperCase();
            } while(!startorstop.equals("Q"));
        }
        else{
            System.out.println("Game stopped!");
        }
    }


}
