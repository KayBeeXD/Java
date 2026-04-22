import java.util.Scanner;

public class odd_even_sum {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       
       System.out.print("Enter the number to count upto: ");
       int count = input.nextInt();

       int oddsum = 0;
       int evensum = 0;

       for (int i=1; i<=count; i++){
            if (i%2==0) {
               evensum = evensum +i; 
            }else{
                oddsum = oddsum + i;
            }
       }
        System.out.println("The sum of all the even numbers upto " + count + " is: " + evensum);
        System.out.println("The sum of all the odd numbers upto " + count + " is: " + oddsum);
       
       input.close();
    }
}
