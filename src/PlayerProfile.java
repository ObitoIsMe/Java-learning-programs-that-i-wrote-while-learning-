import java.util.Scanner;

public class PlayerProfile {
    public static void main(String[] args){

        //MY FIRST JAVA PROGRAM

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter you name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Player level: ");
        int playerlevel = scanner.nextInt();

        System.out.print("Enter Balance: ");
        double balance = scanner.nextDouble();

        char currency = '$';

        System.out.println("===== PLAYER PROFILE =====");
        System.out.println("Username: " + name);
        System.out.println("Level: " + playerlevel);
        System.out.println("Balance: " + currency + balance);
        System.out.println("==========================");

        scanner.close();
    }
}