import java.util.Scanner;

public class Java {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        String name = "Aryan";
        System.out.println("Hey, " + name + "!");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        sc.nextLine(); // Consume the newline character left by nextInt()

        System.out.print("Enter your name: ");
        String userName = sc.nextLine();
        System.out.println(userName + " is " + age + " years old.");
        
        sc.close();
    }
}
