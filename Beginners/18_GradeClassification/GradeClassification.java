import java.util.Scanner;

/*
 * Algorithm:
 * 1. create scanner
 * 2. greet
 * 3. ask for input and verify input
 * 4. refer to the check subroutine to verify
 * 5. store values in an array using for loop
 * 6. add all values using a for loop
 * 7. calculate average
 * 8. output average
 * 9. output grades based on if statements
 * 10. close scanner
 */
public class GradeClassification {
    //reusable code from last codeing project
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
                i am the grade classifier
                I help you find out what grade your average percentage lies in
                """);
        System.out.println("How many subjects do you have?");
        byte query = scanner.nextByte();
        double[] b = new double[query];
        //extreme inefficiency - using 2 for loops instead of 1.
        //on this scale though, it doesnt matter
        for(int i = 0; i<query; i++){
            double a = check(scanner, "Please input the percentage for your grade: ");
            b[i] = a;
        }
        //maybe i could have set an if statement saying if i = query -1, do average to reduce doint average outside
        //but it doesnt change anything either way except adding more complexity and nesting
        double sum = 0;
        for(int i = 0; i<query; i++){
            sum = sum + b[i];
        }
        double average = sum/query;
        System.out.println("Your average is: " + average);
        //i was gonna use a switch but then realized switch doesnt accept double
        System.out.print("Your grade for your average is: ");
        if(average>90){
            System.out.println("A");
        } else if(average > 80 && average <= 90){
            System.out.println("B");
        } else if(average > 70 && average <= 80 ){
            System.out.println("C");
        } else if (average > 60 && average <= 70){
            System.out.println("D");
        } else {
            System.out.println("Fail");
        }
        //this subroutine allows printing of values stored

        //ah i did not have to do the less than = part since java executes line by line, the fact that it reached next
        //else if proves that previous wasnt true so it would make sense that it is implied about average that
        //grades are below or = prevois condition.
    }
    
    //this would have been much more efficient. but it doesnt store the grades
    /*public static void home(Scanner scanner){
        System.out.println("""
                Hello,
                i am the grade classifier
                I help you find out what grade your average percentage lies in
                """);
        System.out.println("How many subjects do you have?");
        byte query = scanner.nextByte();
        double sum = 0;
        for(int i = 0; i<query; i++){
            double a = check(scanner, "Please input the percentage for your grade: ");
            sum = sum + a;
        }
    }*/
    
    //calls home() to run and also initiates the scanner
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        home(scanner);
        scanner.close();
    }
}
