import java.util.Scanner;

public class WeekdayChecker {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a Weekday: ");
        String day = scanner.nextLine();
        day = day.toLowerCase();

        switch(day){

            case "monday" -> System.out.println("It is a weekday 😕.");
            case "tuesday" -> System.out.println("It is a weekday 😕.");
            case "webnesday" -> System.out.println("It is a weekday 😕.");
            case "thursday" -> System.out.println("It is a weekday 😕.");
            case "friday" -> System.out.println("It is a weekday 😕.");
            case "saturday" -> System.out.println("It is a weekday 🙂.");
            case "sunday" -> System.out.println("It is a weekday 🙂.");
            default -> System.out.println(day + " is not a weekday!");

        }

        scanner.close();
    }
}