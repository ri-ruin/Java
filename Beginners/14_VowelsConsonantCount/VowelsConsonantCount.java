import java.util.Scanner;

/*
 * Algorithm:
 * Create scanner
 * Introduce and request input
 * take input of a string; .lowercase()
 * find length of string; int length = string.length();
 * int vowels = 0;
 * for loop: charat each index; if a e i o u, then vowels++;
 * int consonants = length - vowels;
 * Output the count of each of them
 * Complexity is O(n) - linear time since for loop goes through n letters once per letter
 */
public class VowelsConsonantCount {
    
    
    
    public static void home(){
        Scanner scanner = new Scanner(System.in);
        //introduction and request
        System.out.println("""
                Hello,
                I will help you find the vowel count and consonant count in a string
                Please input your String:
                """);
        String a = scanner.nextLine().toLowerCase();//takes input and lowercases it
        int b = a.length();
        //for count of vowels and consonants, better for switch case this way instead of doing subtraction
        int vowels = 0;
        int consonants = 0;
        for(int i=0; i<b; i++){
            //had to find out about the Character class for checking the letters otherwise it was also counting specials
            if(Character.isLetter(a.charAt(i))){
                //switch is better than if here due to case count
                switch(a.charAt(i)){
                    case 'a', 'e', 'i', 'o', 'u' -> vowels++;
                    default -> consonants++;
                }
                //nothing else is needed in this if as if the if statement fails then the whole for iteration is continued;
            }
        }
        System.out.printf("%d vowels were used and %d consonants were used.%n", vowels, consonants);
        scanner.close();
    }
    
    //calls home() to run
    public static void main(String[] args){
        home();
    }
}
