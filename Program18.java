public class Program18 {
    public static void main(String[] args) {

        double sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum = sum + (1.0 / (i * (i + 1) + 1));
        }
        System.out.println("Sum of the series is: " + sum);
    }
}
