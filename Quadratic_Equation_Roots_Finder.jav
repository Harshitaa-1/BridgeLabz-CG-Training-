import java.util.Scanner;
public class Quadratic_Equation_Roots_Finder{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter coefficient a: ");
        double a = sc.nextDouble();
        System.out.print("Enter coefficient b: ");
        double b = sc.nextDouble();
        System.out.print("Enter coefficient c: ");
        double c = sc.nextDouble();
        double discriminant = (b*b) - (4*a*c);
        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2*a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2*a);
            System.out.printf("Roots are real and different:%.2f and %.2f%n", root1, root2);
        } else if (discriminant == 0) {
            double root = -b / (2*a);
            System.out.printf("Root is real and repeated:%.2f%n", root);
        } else {
            System.out.println("Roots are complex and different");
        }
    }
}