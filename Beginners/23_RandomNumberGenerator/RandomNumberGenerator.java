import java.util.concurrent.ThreadLocalRandom;

/*
 * Algorithm:
 * 1. Generate random number based on private thread class usage called ThreadLocalRandom
 * 2. after this call current() subroutine and asign it to a variable
 * 3. print vairable
 * This method doesnt require object creation since java takes care of that due to the fact that
 * each thread is give a private Random and since this tries to avoid multiple threads sharing same Random
 * it doesnt allow construction of objects related to it using 'new'. so 'new' is not allowed
 */
public class RandomNumberGenerator {
    //flow of control
    public static void home(){
        int a = ThreadLocalRandom.current().nextInt(1, 101);
        System.out.println("Your random number between 0 and 101 is: " + a);
    }

    //calls home() to run
    public static void main(String[] args){
        home();
    }
}

/*
 * Another way of doing this is
 * 
 * import java.util.Random;

public class RandomNumberGenerator {
    public static void home(Random random){
        int a = random.nextInt(1, 101);
        //Random before java 17 did not have 2 bounds for nextInt(); it only had the upper bound with lower being 0
        System.out.println("Your random number between 0 and 101 is: " + a);
    }
    public static void main(String[] args){
        Random random = new Random();
        home(random);
    }
}
 */