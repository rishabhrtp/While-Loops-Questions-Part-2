import java.util.Scanner;

public class Program20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base (a): ");
        int a = sc.nextInt();
        System.out.print("Enter power (b): ");
        int b = sc.nextInt();

        long result = 1;
        for (int i = 1; i <= b; i++) {
            result = result * a;
        }
        System.out.println(a + " to power " + b + " is: " + result);
    }
}
