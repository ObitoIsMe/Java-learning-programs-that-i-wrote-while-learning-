import java.util.Random;
import java.util.Scanner;

public class DiesRollHMM {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int noOfRoll;
        int total = 0;

        System.out.println("⋯⋯⋯⋯⋯⋯Welcome TO Die Roller⋯⋯⋯⋯⋯⋯");
        while(true) {
            System.out.print("Enter # of Dies: ");
            if (scanner.hasNextInt()) {
                noOfRoll = scanner.nextInt();
                if (noOfRoll <= 0){
                    System.out.println("Dies amount cant be negative/zero!");
                    continue;
                }

                for (int i = 0; noOfRoll > i; i++) {
                    int die = random.nextInt(1, 7);
                    dieart(die);
                    System.out.println("You Rolled: " + die);
                    total = total + die;
                }
                System.out.println("Total: " + total);
                break;

            } else {
                System.out.println("INVALID INTEGER!");
                scanner.next();
                continue;

            }
        }
        System.out.println("Thanks For Using My Dies Roll \uD83D\uDE07");
        scanner.close();

    }
    static void dieart(int die){
        switch(die){
            case 1 -> System.out.print("""
                      ―――――――――
                     |         |
                     |    ●    |
                     |         |
                      ―――――――――
                    """);
            case 2 -> System.out.print("""
                      ―――――――――
                     |         |
                     |  ●   ●  |
                     |         |
                      ―――――――――
                    """);
            case 3 -> System.out.print("""
                      ―――――――――
                     |  ●      |
                     |    ●    |
                     |      ●  |
                      ―――――――――
                    """);
            case 4 -> System.out.print("""
                      ―――――――――
                     |  ●   ●  |
                     |         |
                     |  ●   ●  |
                      ―――――――――
                    """);
            case 5 -> System.out.print("""
                      ―――――――――
                     |  ●   ●  |
                     |    ●    |
                     |  ●   ●  |
                      ―――――――――
                    """);
            case 6 -> System.out.print("""
                      ―――――――――
                     |  ●   ●  |
                     |  ●   ●  |
                     |  ●   ●  |
                      ―――――――――
                    """);
            default -> System.out.println("INVALID NUMBER");
        }
    }
}
