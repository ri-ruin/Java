import java.util.Scanner;

/*
 * Algorithm:
 * 1. create scanner
 * 2. set up static variables with final and public
 * 3. introduce
 * 4. give options
 * 5. take input of conversion that needs to be done, check validity
 * 6. take input of vlaue to be converted
 * 7. based on case using switch, print results
 */
public class BasicUnitConversion {
    //public makes it accessible to all
    //final makes it unchangeable later in code
    //static because otherwise it would not be global but instance for an object
    public final static double KG_TO_LBS = 2.20462;
    final public static double CM_TO_INCH = 0.393701;

    //reused code for cheking double
    public static double check(Scanner scanner, String message){
        System.out.println(message);
        while (!scanner.hasNextDouble()){
            System.out.println("Invalid input, try again:");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    //flow of control
    public static void home(Scanner scanner){
        System.out.println("""
                Hello,
                Today i am going to help with some common conversion of units
                1. cm to m
                2. m to cm
                3. km to m
                4. m to km
                5. kg to lbs
                6. lbs to kg
                7. cm to inch
                8. inch to cm
                """);
        //taking valid option
        while (!scanner.hasNextByte()){
            System.out.println("Invalid input, please try again: ");
            scanner.next();
        }
        byte a = scanner.nextByte();

        //taking value and converting based on option chosen
        double b = check(scanner, "Please input value to convert");
        switch (a) {
            case 1 -> System.out.println("Result is: " + (b / 100));
            case 2 -> System.out.println("Result is: " + (b * 100));
            case 3 -> System.out.println("Result is: " + (b * 1000));
            case 4 -> System.out.println("Result is: " + (b / 1000));
            case 5 -> System.out.println("Result is: " + (b * KG_TO_LBS));
            case 6 -> System.out.println("Result is: " + (b / KG_TO_LBS));
            case 7 -> System.out.println("Result is: " + (b * CM_TO_INCH));
            case 8 -> System.out.println("Result is: " + (b / CM_TO_INCH));
            default -> System.out.println("Invalid option!");
        }
    }

    //calls home() to run
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        home(scanner);
        scanner.close();
    }
}
