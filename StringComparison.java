import java.util.Scanner;

public class StringComparison {
    public static void main (String[] args) {
        Scanner stringScanner = new Scanner(System.in);

        System.out.print("Enter line a: ");
        String a = stringScanner.nextLine();

        System.out.print("Enter line b: ");
        String b = stringScanner.nextLine();

        if (a.equals(b)) {
            System.out.println("lines are identical");
        } else {
            System.out.println("lines are not identical");
        }

        stringScanner.close();
    }
}
