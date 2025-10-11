import java.util.Scanner;

public class MultiplicationTable {
    //home() of all logic and flow of control
    public static void home(){
        Scanner scanner = new Scanner(System.in);
        //greating and input
        System.out.println("""
                Hello!!!
                i will help you with the multiplication table that you want to know about
                Please provide me with the Real number of which i should create the multiplication table
                """);
        double a;
        //for me, the double had to have , as decimal point instead of .
        //check validity of Double
        while (!scanner.hasNextDouble()){
            System.out.print("Invalid input, please try again: ");
            scanner.next();
        }
        //take input double
        a = scanner.nextDouble();
        //Print the table
        System.out.println("The multiplication table of " + a + " is as follows:");
        for(double i = 1; i <=10; i++){
            //formats to appropriate decimal places
            System.out.printf("%.2f x %.1f = %.2f %n", a, i, a*i);
        }
        scanner.close();
    }
    


    //calls the subroutines to run
    public static void main(String[] args){
        home();
    }
}
