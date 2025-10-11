public class Introduction {
    //Takes my information and prints it
    public static void aboutMe(){
        String name = "Ri";
        int age = 20;
        String hobby = "Sleeping";
        System.out.println("Hello, I am " + name + ".");
        System.out.println("I am " + age + " years old.");
        System.out.println("My hobby is " + hobby);
    }
    //main() - calls the subroutine aboutMe()
    public static void main(String[] args){
        Introduction.aboutMe();
    }
}
