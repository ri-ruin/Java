import java.util.Scanner;
//class to convert currency between yen and euro
public class CurrencyConverter {
    //converts euro to yen and returns it to home
    public static double toYen(double r, double x){
        double a;
        a = x * r;
        return a;
    }
    //converts yen to euro and returns it to home
    public static double toEuro(double r, double x){
        double a;
        a = x / r;
        return a;
    }
    //interface for all steps taken including the prints, subroutine calls and branches, so on.
    public static void home(){
        Scanner sc = new Scanner(System.in);
        double rate;
        rate = 152.55; //this rate could be put in the class as static attribute instead of class, outside subroutine, i think
        System.out.println("""
                Welcome to currency converter
                Which convertion would you like to do?
                1. Euro to Yen
                2. Yen to Euro
                """);
        byte a;
        mainloop: while(true){
            if (sc.hasNextByte()){
                a = sc.nextByte();
                if(a == 1 || a==2){
                    break mainloop;
                } else {
                    System.out.println("Invalid choice, please try again.");
                    continue mainloop;
                }
            }
        }
        if (a == 1){
            System.out.print("Please input the value that needs to be converted: ");
            double s = sc.nextDouble();
            double t = CurrencyConverter.toYen(rate, s);
            System.out.println("Your converted value is: ¥" + t);
        } else if(a == 2){
            System.out.print("Please input the value that needs to be converted: ");
            double s = sc.nextDouble();
            double t = CurrencyConverter.toEuro(rate, s);
            System.out.println("Your converted value is: $" + t);
        } else { //redundant, can be removed
            ;
        }
        sc.close();
    }
    //calls the home to main to execute
    public static void main(String[] args){
        CurrencyConverter.home();
    }
}
