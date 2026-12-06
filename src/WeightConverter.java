import java.util.Scanner;

public class WeightConverter {
    public static void main(String[] args){

        double weight;
        int choice;
        Scanner scanner = new Scanner(System.in);

        System.out.println("=====================================");
        System.out.println("Weight conversion program/calculator");
        System.out.println("Type '1' to convert kgs to lbs.");
        System.out.println("Type '2' to convert lbs to kgs.");
        System.out.println("=====================================");

        System.out.print("Enter your weight: ");
        weight = scanner.nextDouble();

        System.out.println();
        System.out.println("Your weight is " + weight + " In which format you want to convert you weight?");
        System.out.println("Type '1' to convert kgs to lbs.");
        System.out.println("Type '2' to convert lbs to kgs.");
        System.out.print("Enter the option: ");
        choice = scanner.nextInt();

        if(choice != 1 && choice !=2){
            System.out.println("Invalid choice. Valid choices are '1' or '2'");
            System.exit(0);
        }
        else{
            System.out.println((choice == 1) ? "Your weight is lbs is " + (weight * 2.20462) : "Your weight in kgs is " + (weight*0.453592));
        }

        scanner.close();
    }
}