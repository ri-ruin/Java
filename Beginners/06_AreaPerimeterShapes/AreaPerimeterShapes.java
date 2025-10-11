import java.util.Scanner;

//Calculates area and perimeter based on user interaction of 4 shapes
public class AreaPerimeterShapes{
    //calculations related to circle are in this method
    public static void circle(Scanner sc, double b){
        System.out.println("""
                What about the circle would you like to calculate
                1. Perimeter
                2. Area
                """);
        byte a;
        while (true){
            if(sc.hasNextByte()){
                a = sc.nextByte();
                if (a == 1) {
                    double perimeter = 2*Math.PI*b;
                    System.out.println("The perimeter of the circle is: " + perimeter + "units");
                    break;
                } else if(a == 2){
                    double area = Math.PI*Math.pow(b, 2);
                    System.out.println("The area of the circle is: " + area + "unit^2");
                    break;
                } else {
                    System.out.println("Invalid input");
                    continue;
                }
            }
        }
    }

    //calculations related to rectangle are in this subroutine
    public static void rectangle(Scanner sc, double b, double c){
        System.out.println("""
                What about the rectangle would you like to calculate
                1. Perimeter
                2. Area
                """);
        byte a;
        while (true){
            if(sc.hasNextByte()){
                a = sc.nextByte();
                if (a == 1) {
                    double perimeter = 2*(b+c);
                    System.out.println("The perimeter of the rectangle is: " + perimeter + "units");
                    break;
                } else if(a == 2){
                    double area = b*c;
                    System.out.println("The area of the rectangle is: " + area + "unit^2");
                    break;
                } else {
                    System.out.println("Invalid input");
                    continue;
                }
            }
        }
    }
    //calculations related to square are in thsi method
    public static void square(Scanner sc, double b){
        System.out.println("""
                What about the square would you like to calculate
                1. Perimeter
                2. Area
                """);
        byte a;
        while (true){
            if(sc.hasNextByte()){
                a = sc.nextByte();
                if (a == 1) {
                    double perimeter = 4*b;
                    System.out.println("The perimeter of the square is: " + perimeter + "units");
                    break;
                } else if(a == 2){
                    double area = Math.pow(b, 2);
                    System.out.println("The area of the square is: " + area + "unit^2");
                    break;
                } else {
                    System.out.println("Invalid input");
                    continue;
                }
            }
        }
    }
    //calculations related to right angled triangle are in this method
    public static void rightangletriangle(Scanner sc, double b, double h){
        System.out.println("""
                What about the triangle would you like to calculate
                1. Perimeter
                2. Area
                """);
        byte a;
        while (true){
            if(sc.hasNextByte()){
                a = sc.nextByte();
                if (a == 1) {
                    double d;
                    d = Math.sqrt(Math.pow(b, 2)+Math.pow(h,2));
                    double perimeter = b + h + d;
                    System.out.println("The perimeter of the triangle is: " + perimeter + "units");
                    break;
                } else if(a == 2){
                    double area = (1.0/2)*b*h;
                    System.out.println("The area of the triangle is: " + area + "unit^2");
                    break;
                } else {
                    System.out.println("Invalid input");
                    continue;
                }
            }
        }
    }
    //home is responsibel for flow of control in the code, acts as interface for everything
    public static void home(){
        Scanner sc = new Scanner(System.in);
        System.out.println("""
                Hello welcome to AreaPerimeterShapes
                I will help you calculate the Area and Perimeter of Shapes that i know about.
                1. Circle
                2. Rectangle
                3. Square
                4. Right Angled Triangle
                """);
        byte a;
        while (true){
            if(sc.hasNextByte()){
                a = sc.nextByte();
                break;
            } else {
                System.out.println("Invalid input, try again please");
                continue;
            }
        }
        if (a == 1){
            System.out.print("Please provide me with the radius of the circle: ");
            double b = sc.nextDouble();
            AreaPerimeterShapes.circle(sc, b);
        } else if(a == 2) {
            System.out.println("Please provide me with the length: ");
            double b = sc.nextDouble();
            System.out.println("Please provide me with the breadth: ");
            double c = sc.nextDouble();
            AreaPerimeterShapes.rectangle(sc, b, c);
        } else if (a==3){
            System.out.println("Please provide me with the side length: ");
            double b = sc.nextDouble();
            AreaPerimeterShapes.square(sc, b);
        } else if (a == 4){
            System.out.println("Provide me with the base: ");
            double b = sc.nextDouble();
            System.out.println("Please provide me with the height: ");
            double h = sc.nextDouble();
            AreaPerimeterShapes.rightangletriangle(sc, b, h);
        }
        sc.close();
    }

    //calls in the home to main so as to execute it
    public static void main(String[] args){
        AreaPerimeterShapes.home();
    }
}