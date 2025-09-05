import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println(" _____________");
        System.out.println("|   WELCOME   |");
        System.out.println(" -------------");
        System.out.print("What is your name?\n>>");
        String name = in.nextLine();
        System.out.print("How old are you?\n>>");
        int age = in.nextInt();
        in.nextLine();
        System.out.print("Whats your favorite hobby?\n>>");
        String hobby = in.nextLine();
        System.out.print("Whats your dream career?\n>>");
        String career = in.nextLine();
        if (age < 13) {
            greetchild(name, age, hobby, career);
        } else if (age < 17) {
            greetteen(name, age, hobby, career);
        } else {
            greetadult(name, age, hobby, career);
        }
    }
    static void greetchild(String name, int age, String hobby, String career) {
        System.out.println("Hello " + name + "!");
        System.out.println(hobby + " is super cool!");
        System.out.println("You are " + age + " years old!");
        System.out.println("You will be a great " + career + "when you grow up!");
    }
    static void greetteen(String name, int age, String hobby, String career) {
        System.out.println("Hello " + name + "!");
        System.out.println(hobby + " is a great hobby!");
        System.out.println("You are " + age + " years old!");
        if (isvowel(career)) {
            System.out.println("Becoming an " + career + " is a great choice");
        } else {
            System.out.println("Becoming a " + career + " is a great choice");
        }
    }
    static void greetadult(String name, int age, String hobby, String career) {
        System.out.println("Hello " + name + "!");
        System.out.println(hobby + " is a good hobby");
        System.out.println("You are " + age + " years old!");
        if (isvowel(career)) {
            System.out.println("An " + career + " is a great proffesion");
        } else {
            System.out.println("a " + career + " is a great proffesion");
        }
    }
    static boolean isvowel(String word) {
        switch (word.charAt(0)) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    return true;
                default:
                    return false;
        }
    }
}
