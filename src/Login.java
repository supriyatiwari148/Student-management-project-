import java.util.Scanner;

public class Login {

    // Default Admin Credentials
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "admin123";

    // Method to verify login
    public boolean authenticate() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n====================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("====================================");

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            System.out.println("\nLogin Successful!");
            return true;
        } else {
            System.out.println("\nInvalid Username or Password!");
            return false;
        }
    }
}