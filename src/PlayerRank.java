import java.util.Scanner;

public class PlayerRank {
    public static void main(String[] args){

        //circumference = 2 * Math.PI * radius
        //area = Math.PI * Math.pow(radius, 2)
        //volume = (4.0 / 3.0) * Math.PI * Math,pow(radius, 3)

        String username;
        int lvl;
        String rank = "";

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Username: ");
        username = scanner.nextLine();

        System.out.print("Enter Player Level: ");
        lvl = scanner.nextInt();

        if(lvl >= 100){
            rank = "Legendary";
        }
        else if(lvl >= 75){
            rank = "Master";
        }
        else if(lvl >= 50){
            rank = "Elite";
        }
        else if(lvl >= 25){
            rank = "Warrior";
        }
        else if(lvl >= 0){
            rank = "beginner";
        }
        else{
            System.out.println("Invalid Level");
            return;
        }

        System.out.println("==== Player Stats ====");
        System.out.println("Username: " + username);
        System.out.println("Level: " + lvl);
        System.out.println("Rank: " + rank);
        System.out.println("======================");

        scanner.close();
    }
}