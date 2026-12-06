
import java.util.Scanner;

public class QuadraticEquation {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        double a = input.nextDouble();

        System.out.print("Enter value of b: ");
        double b = input.nextDouble();

        System.out.print("Enter value of c: ");
        double c = input.nextDouble();

        double d = Math.pow(b, 2) - (4 * a * c);

        if (d > 0) {
            double x = (-b + Math.sqrt(d)) / (2 * a);
            double y = (-b - Math.sqrt(d)) / (2 * a);

            System.out.println("Roots are real and values are " + x + " and " + y);
        } else if (d == 0) {
            double x = -b / (2 * a);
            System.out.println("Root is real and value is " + x);
        } else {
            System.out.println("Roots are not real");
        }
    }
}
