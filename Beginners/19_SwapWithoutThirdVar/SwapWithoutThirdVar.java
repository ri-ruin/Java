import java.util.Scanner;

/*
 * Algorithm
 * 1. create scanner
 * 2. Introduce
 * 3. assume ideal
 * 4. If statement for arithmetic or xor method
 * 5. Ask for input of 2 variables
 * 6. call the subroutine required
 * 7. perform steps
 * 8. Print results
 * 9. close scanner
 */
public class SwapWithoutThirdVar {
    
    //arithmetic converts both int and float
    public static void arithmetic(double x, double y){
        x = x + y;
        y = x - y;
        x = x - y;
        System.out.println("The current variable x = " + x);
        System.out.println("And the current variable y = " + y);
    }

    //xor only converts integers
    public static void xor(int x, int y){
        x = x ^ y;
        y = x ^ y;
        x = x ^ y;
        System.out.println("The current variable x = " + x);
        System.out.println("And the current variable y = " + y);
    }

    //flow of control
    public static void home(Scanner scanner){
        System.out.println("""
                Hello,
                Today i am trying to switch numbers assigned to variables without a new variable
                I can do so with 2 methods which i am learning
                1. Arithmetic
                2. XOR
                Please tell me which method you want to know about:
                I will be assuming perfect input here considering the fact that i am learning and not creating today.
                """);
        byte a = scanner.nextByte();
        if (a == 1){
            System.out.println("Please input 1st value (stored in x): ");
            double x = scanner.nextDouble();
            System.out.println("Please input 2nd value (stored in y): ");
            double y = scanner.nextDouble();
            arithmetic(x, y);
        } else if (a == 2){
            System.out.println("Please input 1st value (stored in x): ");
            int x = scanner.nextInt();
            System.out.println("Please input 2nd value (stored in y): ");
            int y = scanner.nextInt();
            xor(x, y);
        }
    }
    
    //calls home to run
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        home(scanner);
        scanner.close();
    }
}
