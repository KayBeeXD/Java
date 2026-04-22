import java.util.Scanner;

public class tip_calculator {
    public static void main(String[] arg){
        Scanner reader = new Scanner(System.in);
        System.out.println("---Welcome to Tip Calculator---");
        
        System.out.print("Enter the bill amount: ");
        double bill = reader.nextDouble();

        System.out.print("What percentage would you like to tip? (e.g., 10, 15, 20): ");
        double tipPercent = reader.nextDouble();

        double tipAmount = bill * (tipPercent / 100);
        double finalTotal = bill + tipAmount;

        System.out.println("\n--- Your Receipt ---");
        System.out.println("Original Bill: " + bill);
        System.out.println("Tip Amount:    " + tipAmount);
        System.out.println("Final Total:   " + finalTotal);

        reader.close();
    }
}
