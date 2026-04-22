import java.util.Scanner;

public class simple_login_system {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int attempts = 0;
        int maxattempts = 3;
        boolean loggedin = false;
        String Username = "KayBee";
        String Password = "12345";
        System.out.println("--Welcome to the system--");
        System.out.println("Login");

        while (attempts<maxattempts && !loggedin) {
            System.out.print("Enter username: ");
            String userentry = input.nextLine();

            System.out.print("Enter password: ");
            String userpwd = input.nextLine();

            if (userentry.equals(Username) && userpwd.equals(Password)) {
                System.out.println("Login Successful");
                loggedin = true;  
            }
            else{
                attempts++;
                int rem_attempts = maxattempts - attempts;
                System.out.println("Invalid Credentials. Remaining attempts: "+ rem_attempts);
            }
        }
        if (!loggedin) {
            System.out.println("Access denied. Your account is locked");
        }
        input.close();

    

    }
}
