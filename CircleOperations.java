package softnexis;
import java.util.Scanner;
public class CircleOperations {
    public static double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }
    public static double calculateCircumference(double radius) {
        return 2 * Math.PI * radius;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        double area = calculateArea(radius);
        double circumference = calculateCircumference(radius);

        System.out.printf("Area = %.2f\n", area);
        System.out.printf("Circumference = %.2f\n", circumference);

        sc.close();
    }
}