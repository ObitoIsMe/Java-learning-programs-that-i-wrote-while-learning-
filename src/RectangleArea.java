import java.util.Scanner;

public class RectangleArea {
    public static void main(String[] args){

        //MY FIRST JAVA PROGRAM

        double width;
        double height;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Rectangle width: ");
        width = scanner.nextDouble();

        System.out.print("Enter Rectangle height: ");
        height = scanner.nextDouble();

        System.out.print("Rectangle area is: " + (width*height));

        scanner.close();
    }
}