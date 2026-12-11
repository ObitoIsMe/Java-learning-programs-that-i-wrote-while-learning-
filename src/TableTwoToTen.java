import java.util.Scanner;

public class TableTwoToTen {

    public static void main(String[] args) throws InterruptedException {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Maths Multiplication Table Maker!");

        for(int row = 2; row <= 10; row++){
            System.out.printf("=== Table of %d ===\n", row);
            Thread.sleep(1000);
            for(int column = 1;column <= 10 ;column++){
                    int result = row * column;
                    Thread.sleep(400);
                    System.out.printf("%d X %d = %d\n",row, column, result);
            }
        }

        scanner.close();

    }

}
