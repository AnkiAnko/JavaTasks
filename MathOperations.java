import java.util.Scanner;

public class MathOperations {
    public MathOperations() {
    }

    public static void main(String[] args) {
        Scanner scannerAB = new Scanner(System.in);
        System.out.print("Enter a whole number a: ");
        int a = scannerAB.nextInt();
        System.out.print("Enter a whole number b: ");
        int b = scannerAB.nextInt();
        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + a * b);
        if (b != 0) {
            System.out.println("Division: " + (double)a / (double)b);
        } else {
            System.out.println("Division: Dividing by zero is beyond my level of education.");
        }

        scannerAB.close();
    }
}
