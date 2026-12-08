import java.util.Scanner;

public class mathClass {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first side: ");
        double side1 = sc.nextDouble();

        System.out.print("Enter the second side: ");
        double side2 = sc.nextDouble();

        double hypotenuse = Math.sqrt((Math.pow(side1,2)  + Math.pow(side2,2)));

        System.out.println("\nThe hypotenuse of the triangle is: " + hypotenuse + " units.");

        //-------------------------------------------

        System.out.print("\nEnter radius of the circle: ");
        double radius = sc.nextDouble();

        double area = Math.PI * Math.pow(radius, 2);
        System.out.println("\nThe area of the circle is: " + area + " square units.");

        double circumference = 2 * Math.PI * radius;
        System.out.println("The circumference of the circle is: " + circumference + " units.");

        double volume = (4.0/3.0) * Math.PI * Math.pow(radius, 3);
        System.out.println("The volume of the sphere is: " + volume + " cubic units.");

        sc.close();
    }
}
