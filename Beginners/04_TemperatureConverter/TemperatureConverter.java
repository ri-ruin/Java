import java.util.Scanner;

//Class responsible for conversion between fahrenheit and celcius
public class TemperatureConverter {
    
    //subroutine to convert fahrenheit to celsius
    public static double fahrenheitToCelcius(double x){
        double a;
        a = (x - 32)*(5.0/9);
        return a;
    }

    //subroutine to convert celsius to fahrenheit
    public static double celciusToFahrenheit(double x){
        double a;
        a = (x*(9.0/5)) + 32;//has to be with a decimal otherwise integer division would lead to 0
        return a;
    }

    //Home page for all the work to be done, all work is done here
    //methods are called here
    public static void home(){
        Scanner scanner = new Scanner(System.in);
        byte a;
        System.out.println("Welcome to Temperature Converter");
        System.out.println("What conversion would you like to do?");
        System.out.println("""
                1. Fahrenheit to Celcius
                2. Celcius to Fahrenheit
                """);
        while(true){//for correct input
            if (scanner.hasNextByte()){
                a = scanner.nextByte();
                break;
            } else {
                continue;
            }
        }
        if (a == 1){
            System.out.print("Please input the temperature to convert into Celcius: ");
            double b;
            b = scanner.nextDouble();
            double c = TemperatureConverter.fahrenheitToCelcius(b);
            String x = " °C";
            System.out.println("Your temperature in Celcius is: " + c + x);
        } else if(a == 2){
            System.out.print("Please input the temperature to convert into Fahrenheit: ");
            double b;
            b = scanner.nextDouble();
            double c = TemperatureConverter.celciusToFahrenheit(b);
            String x = " °F";
            System.out.println("Your temperature in Fahrenheit is: " + c + x);
        } else{
            ;//empty statement because i do not know if we are allowed to run it without else
        }
        scanner.close();
    }
    //calls the final methods to run them
    public static void main(String[] args){
        TemperatureConverter.home();
    }
}
