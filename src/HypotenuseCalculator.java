import java.util.Scanner;

public class HypotenuseCalculator {
    public static void main(String[] args){

        //program to find 3d side of a triangle

        double a;
        double b;
        double c;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the length of side A: ");
        a = scanner.nextDouble();

        System.out.print("Enter the length of side B: ");
        b = scanner.nextDouble();

        c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

        System.out.println("The length of side C is " + c + "cm²");

        scanner.close();
    }
}