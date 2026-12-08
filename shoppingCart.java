import java.util.Scanner;

public class shoppingCart {
    public static void main(String[] args) {

        String item;
        int quantity;
        double price;
        double total;

        System.out.println("Welcome to the Shopping Cart!");
        Scanner sc = new Scanner(System.in);
        
        System.out.print("What would you like to buy?: ");
        item = sc.nextLine();

        System.out.print("How many " + item + " would you like to buy: ");
        quantity = sc.nextInt();

        System.out.print("What is the price of " + item + ": ");
        price = sc.nextDouble();

        total = quantity * price;

        System.out.println("\nYou have purchased " + quantity + " " + item + "(s) at $" + price + " each.");
        System.out.println("Your total is: $" + total);

        sc.close();
    }
}