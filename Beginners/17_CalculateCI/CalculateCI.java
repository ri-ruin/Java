import java.util.Scanner;

/*
 * Algorithm
 * 1. create scanner
 * 2. introduce and ask for input
 * 3. take input for p, r, t, compound time
 * 4. verify the inputs are proper and work - do this through a subroutine call
 * 5. find the amount based on the formula
 * 6. find the compound interest as well
 * 7. print the output as formattted text
 */
public class CalculateCI {

    //checker subroutine for correct input, could only make this for double otherwise it would be too long
    //a separate class for this would have been better with all input verifications
    public static double check(Scanner scanner, String message){
        System.out.println(message);
        while (!scanner.hasNextDouble()){
            System.out.println("Invalid input, try again:");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    //flow of control
    //i did not put scanner in home() since i found out that is better if i do not want to cause problems when reusing code or growing it later
    public static void home(Scanner scanner){
        System.out.println("""
                Hello,
                i am the compound interest and amount calculator
                I help to find if the interest and amount that is due based on the amount of time.
                """);
        double principle = check(scanner, "Please provide me with a principle amount: ");
        double rate = check(scanner, "Please provide me with rate in decimals: ");
        double time = check(scanner, "Please tell me how long you plan to compound it for: ");
        double compoundedQuant = check(scanner, "How many times does it compound yearly: ");

        double amount = principle * Math.pow(1 + (rate / compoundedQuant), compoundedQuant * time);
        double cInterest = amount - principle;

        System.out.printf("For the principle of %.3f; the compound rate of %.3f; %.3f times per year; the compound interest is %.3f and the amount is %.3f", principle, rate, compoundedQuant, cInterest, amount);
    }

    //calls home to run
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        home(scanner);
        scanner.close();
    }
}
//apparently the spelling of principle should actually be principal instead
