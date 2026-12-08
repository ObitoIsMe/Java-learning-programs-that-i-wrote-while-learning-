import java.util.Scanner;

public class Calculator{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        double num1;
        double num2;
        char operator = '0';
        double result;

        //Here User Enter His First Number.
        System.out.print("Enter 1st Number: ");
        num1 = scanner.nextDouble();

        //Here He Choosing An Operator.
        System.out.print("Enter Operator (+ , - , / , * , ^): ");
        if(scanner.hasNextInt()) {
            System.out.print("Operator cannot be an Integer!");
            return;
        }
        else operator = scanner.next().charAt(0);

        //Here User Enter His Second Number.
        System.out.print("Enter 2nd Number: ");
        num2 = scanner.nextDouble();

        //Back-end Calculation part.
        //Program calculate the answer here.
        switch(operator){
            case '+' -> result = num1 + num2;
            case '-' -> result = num1 - num2;
            case '/' -> {
                if(num2 == 0){
                    System.out.print("Cant divide by 0!");
                    return;
                }
                else result = num1 / num2;
            }
            case '*' -> result = num1 * num2;
            case '^' -> result = Math.pow(num1, num2);
            default -> {
                System.out.print("Invalid Operator!");
                return;
            }
        }

        //And Lastly Printing The Result
        System.out.printf("| %.2f" , result);

        scanner.close();
    }
}