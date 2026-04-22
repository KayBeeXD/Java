public class BMI_calculator {
    public static void main(String[] arg){
        double weightInkg = 75.0;
        double heightInMeters = 1.7526;

        double BMI = weightInkg / (heightInMeters*heightInMeters);
        if (BMI<18.5) {
            System.out.println("Category: Underweight");
        }
        else if (BMI>=18.5 && BMI<=24.5) {
            System.out.println("Category: Normal weight");
        }
        else if (BMI>=25.0 && BMI<=29.9) {
            System.out.println("Category: Over weight");
        }
        else{
            System.out.println("Category: Obesse");
        }
        System.out.println("Your BMI is: " + BMI);
    }
}
