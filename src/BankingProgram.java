import java.util.Scanner;

public class BankingProgram {
    static double balance = 10000;
    static double withdraw;
    static double deposit;
    static char userchoice;
    static String input;

    public static void main(String[] args) {
        //JAVA BANKING PROGRAM FOR BEGINNERS

        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================");
        System.out.println("WelCome To Beginner Bank");
        System.out.println();
        System.out.println("1. Show Balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("==========================");
        System.out.println();

        while (true) {
            System.out.print("SELECT OPTION: ");
            userchoice = scanner.next().charAt(0);

            if (userchoice <= '3' && userchoice >= '1') {
                break;
            } else {
                System.out.println();
                System.out.println("Invalid Choice!!");
                System.out.println("Correct choices are:");
                System.out.println("1. Show Balance");
                System.out.println("2. Withdraw");
                System.out.println("3. Deposit");
                System.out.println();
                continue;
            }
        }
        switch (userchoice) {
            case '1' -> balance(balance);
            case '2' -> {
                System.out.println();
                while (true) {
                    System.out.print("Enter Amount: ");

                    if (scanner.hasNextDouble()) {
                        withdraw = scanner.nextDouble();
                        if (withdraw <= 0) {
                            System.out.println("Avoid typing Negative numbers or 0.");
                            continue;
                        }
                    } else {
                        scanner.next();
                        System.out.println("Not a valid amount. Amount should be in Number.");
                        System.out.println("Avoid typing Negative numbers or Alphabet.");
                        continue;
                    }

                    if (withdraw <= balance) {
                        Double withdrawamount = withdraw;
                        System.out.println();
                        System.out.printf("Amount of $%.2f is debited from you'r Acc.\n", withdrawamount);
                        balance -= withdraw;
                        System.out.println("Left Balance is: " + balance);
                        break;
                    } else {
                        System.out.println("You don't have enough balance in bank.");
                        System.out.println("Current Balance: " + balance);
                    }
                }
            }
            case '3' -> {
                scanner.nextLine();
                while (true) {
                    System.out.print("Enter Deposit amount: ");
                    if (scanner.hasNextLine()) {
                        input = scanner.nextLine();
                        if (input.isBlank()) {
                            System.out.println("Avoid entering without any input.");
                            continue;
                        }
                        Scanner value = new Scanner(input);
                        if (value.hasNextDouble()) {
                            deposit = value.nextDouble();
                            if (value.hasNext()) {
                                System.out.println("Avoid adding spacing between numbers.");
                                continue;
                            }
                            else if (deposit <= 0 || deposit > 10000000) {
                                System.out.println("Avoid typing Negative number/zeros or numbers extremely big..");
                                continue;
                            }
                            else {
                                System.out.printf("Amount of %.2f is credited in your bank Acc.\n", deposit);
                                balance += deposit;
                                System.out.println("New Balance: " + balance);
                                break;
                            }
                        }
                        else {
                            System.out.println("You cannot deposite a Alphabet man -_-...");
                            continue;
                        }

                    }

                }
            }
            default -> {
                System.out.println("Invalid Choice");
            }


        }
        scanner.close();
        System.out.println("Thanks For visiting Our Bank Don't visit again cya!");
    }
    static void balance(double balance) {
        System.out.println("Your balance is: " + balance);
    }
}













