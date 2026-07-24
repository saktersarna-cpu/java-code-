import java.util.Scanner;
public class Circlearea {
    public static void main(String[] args) {
        double r, area;
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter Redius: ");
        r = scan.nextDouble();
        area = Math.PI * Math.pow(r, 2);
        System.out.print("Area=" + area);
        scan.close();// scanf("%d") এর বদলে nextInt()
    }
}
