import java.util.Scanner;

//takes input from user and outputs the even or odd property of the input
public class EvenOrOdd {
    //all programming in home()
    public static void home(){
        Scanner scanner = new Scanner(System.in);

        //asks for input
        System.out.println("""
                Hello!!!
                i will help you find our if a number is odd or even
                Please provide me with the number
                """);
        int a;
        //checks the input
        while (true){
            if(scanner.hasNextInt()){
                a = scanner.nextInt();
                break;
            } else {
                System.out.println("Invalid input, please input an Integer number: ");
                scanner.next();
                continue;
            }
        }

        //check for odd or even
        if (a%2 == 0){
            System.out.println("The number " + a + " is even");
        } else {
            System.out.println("The number " + a + " is odd.");
        }
        scanner.close();
    }
    
    //calls home to run
    public static void main(String[] args){
        home();
    }
}
