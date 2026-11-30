
import java.util.Scanner;

public class Check {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if (n % 5 == 0 && n % 11 == 0) {
            System.out.println("Divisible by both");
        } else {
            System.out.println("Not divisible by both");
        }
    }
}
