import java.util.*; // For Scanner, Random, etc.

/** 
 * Number guessing game for humans.
 * 
 * Enter a seed number, and the computer will think of a number between 0 and
 * 99 that you have to guess in at most seven tries.
 */
public class HumanGame {
    Scanner sc = new Scanner(System.in);
    Random randomGenerator;

    /*
     * The method run()
     * asks for an arbitrary number for seed
     * chooses a random number between 0 and 99 and then asks the user to guess it
     * runs this 7 times while giving hints and then provides results
     */
    void run() {
        //------Seed input system in
        System.out.println("Type an arbitrary number:");
        long seed = sc.nextLong();
        randomGenerator = new Random(seed);

        //------Start of game
        System.out.println("Start guessing!");

        //------random number generator
        int code = randomGenerator.nextInt(100);

        //------stores the guesses made in an array form
        ArrayList<Integer> guesses = new ArrayList<>();

        //------For loop to accept input and give hints
        for (int i = 0; i < 7; i++) {
            int guess = sc.nextInt();
            guesses.add(guess);

            if (guess == code) {
                System.out.println("Good guess! You won in " + (i + 1) + " tries.");
                return;
            } else if (guess > code) {
                System.out.println("Lower!");
            } else {
                System.out.println("Higher!");
            }
        }

        //------End of game
        System.out.println("No more guesses, you lost. The number was: " + code);
        System.out.println("Your guesses: " + guesses);

        sc.close();
    }

    /*
     * main(String[] args)
     * calls in class HumanGame()
     * calls in method run() from that class
     * runs the method
     */
    public static void main(String[] args) {
        new HumanGame().run();
    }
}
