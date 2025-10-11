import java.util.Scanner;

/*
 * Algorithm:
 * 1. create scanner
 * 2. greet
 * 3. ask for input of 'positive integer number'
 * 4. validate the value
 * 5. store input in 2 new variables to work with later
 * 6. create a count using one of the new variables
 * 7. create sum using another new variable
 * 8. compare sum with initial input, cant with other 2 variables since thay have been changed
 * 9. Print based on condition
 * 10. close scanner
 */
public class ArmstrongNumber {
    //A number is an Armstrong number if the sum of its own digits each raised to the power of the number of digits equals the number itself. - ChatGPT
    //Also called Narcissitic numbers

    //flow of control
    public static void home(Scanner scanner){
        //introduce
        System.out.println("""
                Hello,
                Today i am going to check if a number is an Armstrong number
                """);
        //take input
        System.out.println("Please input a Positive Integer number");
        //validate input for integer
        while(!scanner.hasNextInt()){
            System.out.println("Invalid input, please try again: ");
            scanner.next();
        }// i did not check for positive, only integer, dont know how to input positive here
        int a = scanner.nextInt();
        //validate input for positivity
        while (a <= 0) {
            System.out.println("Please enter a positive integer: ");
            a = scanner.nextInt();
        }
        //temperory variable
        int b = a;

        //count of digits in number
        int count = 0;
        while(b>0){
            b = b/10;
            count++;
        }

        //sum of digits raised to power of count
        double sum = 0;
        b = a;
        for(int i = 0; i<count; i++){
            int x = b%10;
            sum = sum + Math.pow(x, count);
            b = b/10;
        }// the loops for count and sum could be merged into one since they perform same things to a certain extent
        //though i will have to think more about how that would be structured.

        //output based on condition
        if (a == sum){
            System.out.println("Yes your number " + a + " is an armstrong number");
        } else {
            System.out.println("Your number " + a + " is not an armstrong number");
        }
    }
    
    //calls home() to run
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        home(scanner);
        scanner.close();
    }
}
