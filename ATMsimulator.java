import java.util.Scanner;

public class ATMsimulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double balance = 1000;
        boolean isrunning = true;
        while(isrunning){
            System.out.println("--Welcome to Java Bank ATM--");
            System.out.println("1. Check balance");
            System.out.println("2. Deposit money");
            System.out.println("3. Withdraw money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your balance is: " + balance);
                    break;
                case 2:
                    System.out.print("Deposit amount: ");
                    double deposit = input.nextDouble();
                    System.out.println("You deposited: " + deposit);
                    balance += deposit;
                    System.out.println("Your current balance is: " + balance);
                    break;
                case 3:
                    System.out.print("Withdraw amount: ");
                    double withdraw = input.nextDouble();
                    if (withdraw<=balance) {
                        balance -= withdraw;
                        System.out.println("Your current balance is: " + balance);
                    }else{
                        System.out.println("Error! Insufficient funds");
                    }
                    break;
                case 4:
                    System.out.println("Thank you. Visit Again.");
                    isrunning = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
        input.close();
    }
}
