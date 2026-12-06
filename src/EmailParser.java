import java.util.Scanner;

public class EmailParser {
    public static void main(String[] args){

        String email;
        String username;
        String domain;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter you email: ");
        email = scanner.nextLine();

        if(email.contains("@")){
            username = email.substring(0, email.indexOf("@"));
            domain = email.substring(email.indexOf("@"));

            System.out.println(username);
            System.out.println(domain);
        }
        else{
            System.out.println("You entered an invalid email it should contain '@'");
        }

        scanner.close();
    }
}