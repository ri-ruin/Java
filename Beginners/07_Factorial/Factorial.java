import java.util.Scanner;

public class Factorial {
    //home() - takes a value as input and then calculates the factorial of it
    public static void home(){
        //taking input of a value
        Scanner scanner = new Scanner(System.in);
        System.out.print("""
                Hello i take input and calculate the factorial for it.
                Please input a number here:
                """);
        int a;
        a = scanner.nextInt();

        //calculating factorial and printing it
        while (true){
            if (a<0){
                System.out.println("Factorials not defined for negatives, try again");
                continue;
            } else {
                long factorial = 1;
                for(int i = a; i>0; i--){
                    factorial = factorial * i;
                }
                System.out.println("The factorial of your input is: " + factorial);
                break;
            }
        }
        scanner.close(); 
    }
    
    //main() - calls home to execute
    public static void main(String[] args){
        Factorial.home();
    }
}
