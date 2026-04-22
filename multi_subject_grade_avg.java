import java.util.Scanner;

public class multi_subject_grade_avg {
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);

        System.out.print("How many subjects do you have? ");
        int total_sub = value.nextInt();

        double sum_of_marks = 0;

        for(int i=1; i<=total_sub; i++){
            System.out.print("Enter the marks for subject" + i + ":");
            double marks = value.nextDouble();

            sum_of_marks = sum_of_marks + marks;
        }

        double average = sum_of_marks / total_sub;
        
        System.out.println("\n--- Final Results ---");
        System.out.println("Total Marks: " + sum_of_marks);
        System.out.println("Average Grade: " + average);

        value.close();
    }
}
