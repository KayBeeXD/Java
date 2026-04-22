public class fizzbuzz {
    public static void main(String[] arg){
        for (int i=1; i<=50; i++){
            if (i%3==0 && i%5==0) {
                System.out.println(i +" is divisible by both 3 and 5 |FIZZBUZZ|");
            }
            else if (i%3==0) {
                System.out.println(i + " is divisible by 3 |FIZZ|");
            }
            else if (i%5==0) {
                System.out.println(i +" is divisible by 5 |BUZZ|");                
            }
            else{
                System.out.println(i +" is not divisible by either 3 or 5");
            }
            }
        }
    }
