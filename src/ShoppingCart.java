import java.util.Scanner;

public class ShoppingCart {
    public static void main(String[] args){

        //Shopping cart Small Program

        String item;
        Double price;
        int quantities;

        Scanner scanner = new Scanner(System.in);

        System.out.print("What item you would like to buy?: ");
        item = scanner.nextLine();

        System.out.print("What is the price of each?: ");
        price = scanner.nextDouble();

        System.out.print("How many would you like?: ");
        quantities = scanner.nextInt();

        System.out.println("You Bought " + quantities + " " + item + "/s");
        System.out.println("Your Total is $" + (price * quantities));

        scanner.close();
    }
}