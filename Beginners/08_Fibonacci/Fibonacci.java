import java.util.Scanner;

public class Fibonacci {
    public static void home(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                Hello i am the fibonacci number printer
                You may tell me the number of terms to print and i will do so.
                """);
        int a;
        while (true){
            if (scanner.hasNextInt()) {
                a = scanner.nextInt();
                if(a>0){
                    break;
                } else {
                    System.out.println("Invalid, please try again");
                    continue;
                }
            } else {
                System.out.println("Invalid, please try again");
                scanner.next();
                continue;
            }
        }
        int in = 0;
        System.out.print(in);
        
        if (a > 1){ 
            int se = 1;
            System.out.print(" " + se);
            for(int i = 0; i < (a - 2); i++){
                int th = in + se;
                in = se;
                se = th;
            System.out.print(" " + th);
            }
        }else {
            ;
        }
        
        scanner.close();
    }

    public static void main(String[] args){
        Fibonacci.home();
    }
}
