public class Program14 {
    public static void main(String[] args) {

        double sum = 0;

        for (int i = 2; i <= 100; i += 2) {
            sum = sum + (1.0 / i);
        }

        System.out.println("Sum of the series is: " + sum);
    }
}
