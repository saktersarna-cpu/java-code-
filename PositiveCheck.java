import java.util.Scanner;

public class PositiveCheck {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.out);
        System.out.print("Enter an integer: ");
        int number = scan.nextInt();
        if (number > 0) {
            System.out.println(number + " is a positive integer.");
        } else if (number < 0) {
            System.out.println(number + " is a negative integer.");
        } else {
            System.out.println("The number is zero.");
        }

        scan.close();
    }
}
