import java.util.Scanner;

public class PalindromeCheck {
    public static void home(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                Hello!!!
                I am responsible to check if a given word is a palindrome
                Please give me a word input
                """);
        String a = scanner.nextLine().toLowerCase();
        int b = a.length();
        String c = "";
        for (int i = b; i>0; i--){
            char d = a.charAt(i-1);
            c = c + d;
        }
        if(c.equals(a)){
            System.out.println("The word " + c + " is a palindrome");
        } else {
            System.out.println("The word " + c + " is not a palindrome");
        }
        scanner.close();
    }
    
    
    
    public static void main(String[] args){
        home();
    }
}
