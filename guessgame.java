import java.util.Scanner;

public class guessgame{
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);
        int secretnumber = (int)(Math.random()*10) +1;
        int guessnumber = 0;
        int attempts = 0;
        System.out.println("--Welcome to Guessing Game--");
        System.out.println("I am thinking of a number from 1 to 10");

        while (guessnumber!=secretnumber) {
            System.out.print("Enter your guess: ");
            guessnumber = value.nextInt();
            attempts++;
            System.out.println("Number of attempts: "+ attempts);
            
            if (guessnumber < secretnumber) {
                System.out.println("Too Low! Try again...");
            }
            else if (guessnumber > secretnumber) {
                System.out.println("Too high! Try again...");
            }
            else{
                System.out.println("Congratulations!! You guesssed it right");
            }
            }
            value.close();
        }
    }