import java.util.Scanner;

/* Pseodocode:
 * Create scanner
 * Introduce yourself
 * ask for input
 * take input as string
 * can be skipped directly to string builder if we construct and assign together
 * create a variable string that stores the original version unmutated
 * .reverse() the string builder
 * print the original and the reversed strings
 * close scanner
 */

 //responsible to take inputs create outputs and reverse strings
public class ReverseString {
    //holds logic and flow of control
    public static void home(){
        Scanner scanner = new Scanner(System.in);
        //introudce and request 
        System.out.println("""
                Hello,
                I will help you reverse your strings to make them funny
                Please input your String:
                """);
        //instead of taking string and then giving it to constructed StringBuilder, i directly did it
        StringBuilder a = new StringBuilder(scanner.nextLine());
        //Store original
        String b = a.toString();
        //reverse Stringbuilder
        a.reverse();
        //Output them
        System.out.printf("""
                Your input:
                %s
                Reversed String:
                %s
                """, b, a);
        scanner.close();
    }


    //calls subroutine home to run
    public static void main(String[] args){
        home();
    }
}
