import java.util.Scanner;

/*
 * Algorithm:
 * 1. Create scanner
 * 2. Greetings and request for input
 * 3. Take input and store it in short type
 * 4. check if input is valid, can be done together with taking input
 * 5. go through the process of checking if the year is a leap year with if statement and a complicated condition
 * 6. if yes, print so else print otherwise
 */
public class CheckLeapYear {
    public static void home(){
        Scanner scanner = new Scanner(System.in);
        //greet adn request
        System.out.println("""
                Hello,
                i am the leap year recognizer,
                I help to find if an input year is a leap year or not
                Please provide me with the year you want to know about.
                """);
        //Check next input as short
        while (!scanner.hasNextInt()){
            System.out.println("Invalid input, please try again: ");
            scanner.next();
        }
        int a = scanner.nextInt();

        /*
         * Conditions for a leap year
         * 1. The year is divisible by 4
         * 2. The year is not divisible by 100
         * 3. The year is divisible by 400
         * [The last 2 are not necessary if the number is smaller than them though]
         */
        if(a%4 == 0 && (a%100 != 0 || a%400 == 0)){
            System.out.printf("The year %d is a leap year", a);
        } else {
            System.out.printf("The year %d is not a leap year", a);
        }
        scanner.close();
    }



    //calls home() to run
    public static void main(String[] args){
        home();
    }
}
