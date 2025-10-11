import java.util.Scanner;

public class SimpleCalculator {
    public static void calculator(){
        Scanner sc = new Scanner(System.in);
        //declare variables
        byte x;//for options on the string
        double a;//for inputs
        double b;//for inputs
        double c;//for inputs

        //Create main page and take input towards what to do
        System.out.println("""
                Type the operation number (1,2,3,4) that you want to do:
                1. Addition
                2. Subtraction
                3. Multiplication
                4. Division
                """);
        while (true){
            if (sc.hasNextByte()){
                x = sc.nextByte();
                if (x>0 && x<5){
                    break;
                }
                else{
                    continue;
                }
            }else{
                continue;
            }
        }
        //Based on input, branches towards the output expected
        if (x == 1){
            System.out.println("Please input your first term for addition");
            a = sc.nextDouble();
            System.out.println("Please input your second term for addition");
            b = sc.nextDouble();
            c = a + b;
            System.out.println("The result is " + c);
        } else if (x==2) {
            System.out.println("Please input the Minuend");
            a = sc.nextDouble();
            System.out.println("Please input the Subtrahend");
            b = sc.nextDouble();
            c = a - b;
            System.out.println("The result is " + c);
        } else if (x==3) {
            System.out.println("Please input the multiplicand");
            a = sc.nextDouble();
            System.out.println("Please input the multiplicator");
            b = sc.nextDouble();
            c = a * b;
            System.out.println("The result is " + c);
        } else {
            System.out.println("Please input the dividend");
            a = sc.nextDouble();
            System.out.println("Please input the divisor");
            do {//makes sure denominator is not 0
                b = sc.nextDouble();
                if (b==0){
                    System.out.println("0 as divisor is invalid");
                }
            } while(b == 0);
            c = a / b;
            System.out.println("The result is " + c);
        }
        sc.close();
    }
    //main() - calls calculator()
    public static void main(String[] args){
        SimpleCalculator.calculator();
    }
}
