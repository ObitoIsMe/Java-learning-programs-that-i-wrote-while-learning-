import java.util.Scanner;

public class MinecraftChatShop {
    public static void main(String[] args){

        char currency = '$';
        int total = 0;
        int price = 0;
        int amount = 0;
        String item = "";
        String firstletter;
        String otherletter;
        Scanner scanner = new Scanner(System.in);

        System.out.println("====== MINECRAFT SHOP ======");
        System.out.println("1. Diamond   - $100");
        System.out.println("2. Emerald   - $50");
        System.out.println("3. Iron      - $20");
        System.out.println("4. Gold      - $30");
        System.out.println("5. Netherite - $500");
        System.out.println("============================");
        System.out.println();
        System.out.println();

        System.out.print("What you wanna buy 'eg. diamond': ");
        if(scanner.hasNextInt()){
            System.out.println("You didn't enter a item. Enter item to buy it!");
            return;
        }
        else{
            item = scanner.nextLine();
        if(item.isEmpty()){
            System.out.println("You didn't enter a item. Enter item to buy it!");
            return;
        }
            firstletter = item.substring(0, 1).toUpperCase();
            otherletter = item.substring(1).toLowerCase();
            item = firstletter + otherletter;
            System.out.print("How many would you like to buy?: ");
            amount = scanner.nextInt();
            if(amount <=0){
                System.out.println("Amount cannot be 0 or negative!");
                return;
            }
            switch (item) {
                case "Diamond" -> price = 100;
                case "Emerald" -> price = 50;
                case "Iron" -> price = 20;
                case "Gold" -> price = 30;
                case "Netherite" -> price = 500;
                default -> {
                    System.out.println(item + " is not a valid item see shop listing and try again!");
                    return;
                }
            }
            total = amount * price;
            System.out.println();
            System.out.println();
            System.out.println("====== PURCHASE DETAILS ======");
            System.out.println("Item: " + item);
            System.out.println("Price: " + currency + price);
            System.out.println("Quantity: " + amount);
            System.out.println("Total: " + currency + total);
            System.out.println("==============================");

            scanner.close();
            }
        }
    }