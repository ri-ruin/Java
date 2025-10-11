import java.util.Scanner;

public class PrimeNumberCheck {
    
    public static void home(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                Hello!!
                I am responsible to check if a number is a prime number
                Please provide me with a number
                """);
        //Prime numbers are only possible in natural values
        int a = scanner.nextInt();
        
        if (a == 1){
            System.out.println("The number is a unit number");
        } else if(a ==2) {
            System.out.println("The number is prime.");
        }else {
            for (int i = 2; i<a; i++){
                int c = a%i;
                if (c == 0){
                    System.out.println("The number isn't a prime number");
                    break;
                }else{
                    if(i == a-1){
                        System.out.println("The number is prime.");
                    } else{
                        continue;
                    }
                }
            }
        }
        scanner.close();
    }
    public static void main(String[] args){
        home();
    }
}
//2 ways to do this more efficiently:
//1. use boolean to check 0 or not and afterwards evaluate the results, makes it easier
//2. if we did a check only till sqrt n, then it would be more efficient
//since that is the largst number that can multiply to get the required value
//this would reduce check cases in larger input by nearly 10 times easily