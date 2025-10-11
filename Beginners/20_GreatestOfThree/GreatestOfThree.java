import java.util.Scanner;

/*
 * Algorthm:
 * 1. create scanner
 * 2. greet
 * 3. Take input
 * 4. validate input
 * 5. find max, use nested Math.max
 * 6. print max
 * 7. scanner close
 */
public class GreatestOfThree {
    //reusable check()
    public static double check(Scanner scanner, String message){
        System.out.println(message);
        while (!scanner.hasNextDouble()){
            System.out.println("Invalid input, try again:");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    public static void home(Scanner scanner){
        System.out.println("""
                Hello,
                Today i am going to help you find out the greatest number from the input
                """);
        double a = check(scanner, "Please first value: ");
        double b = check(scanner, "Please second value: ");
        double c = check(scanner, "Please third value: ");

        double d = Math.max(a, Math.max(b, c));
        System.out.println("The max number from the input is: " + d);
    }
    
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        home(scanner);
        scanner.close();
    }
}
