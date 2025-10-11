import java.util.Scanner;

/*
 * Algorithm
 * 1. Create scanner
 * 2. introduce and request input
 * 3. take input
 * 4. check validity of input
 * 5. calculate simple interest, take input of p, r , t
 * 5.1. SI = prt/100, amount = principle 
 * 6. output simple interest and amount due
 * .. Close scanner
 */
public class CalculateSI {
    public static void home(){
        //construct scanner
        Scanner scanner = new Scanner(System.in);

        //introduce and start taking inputs while validating inputs as double
        System.out.println("""
                Hello,
                i am the simple interest and amount calculator
                I help to find if the interest and amount that is due based on the amount of time.
                Please provide me with the principle value:
                """);
        while (!scanner.hasNextDouble()){
            System.out.println("Invalid value! Please try again: ");
            scanner.next();
        }
        double p = scanner.nextDouble();
        System.out.println("Please input the rate in decimals: ");
        while (!scanner.hasNextDouble()){
            System.out.println("Invalid value! Please try again: ");
            scanner.next();
        }
        double r = scanner.nextDouble();
        System.out.println("Please input time period in years: ");
        while (!scanner.hasNextDouble()){
            System.out.println("Invalid value! Please try again: ");
            scanner.next();
        }
        double t = scanner.nextDouble();

        //calculation of simple interest and amount
        double si = p*r*t;
        double amount = si+p;

        //print the output
        System.out.printf("The simple interest for the principle of %.3f is %.3f and the final amount is therefore, %.3f", p, si, amount);
        scanner.close();
    }
    
    //calls home() to run
    public static void main(String[] args){
        home();
    }
}
