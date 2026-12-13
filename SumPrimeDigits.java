import java.util.Scanner;

public class SumPrimeDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long number = scanner.nextLong();
        int sum = 0;

        while (number != 0) {
            int digit = (int) Math.abs(number % 10);
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                sum += digit;
            }
            number /= 10;
        }
        System.out.println(sum);
    }
}
