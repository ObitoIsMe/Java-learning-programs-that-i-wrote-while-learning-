import java.util.Scanner;

public class AgeChecker {
    public static void main(String[] args){

        //Shopping cart Small Program

        int age;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Your Age: ");
        age = scanner.nextInt();

        if(age >= 18){
            System.out.println("Your Adult!");
        }
        else if(age < 18){
            System.out.println("Your child!");
        }
        else if(age <= 0){
            System.out.println("Your haven't bron yet!");
        }
        else{
            System.out.println("Your Entered an invalid!");
        }

        scanner.close();
    }
}