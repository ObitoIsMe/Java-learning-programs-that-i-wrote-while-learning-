import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args){

        double a;
        double p;
        int t;
        int n;
        double r;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the principal amount: ");
        p = scanner.nextDouble();

        System.out.print("Enter the rate of interest (in %): ");
        r = scanner.nextDouble() / 100;

        System.out.print("Enter the compound per year: ");
        n = scanner.nextInt();

        System.out.print("Enter For how many years: ");
        t = scanner.nextInt();

        a = p * Math.pow(1 + r/n, n*t);

        System.out.println();
        System.out.printf("The total amount is ₹%,.1f on the final year", a);

        scanner.close();
    }
}