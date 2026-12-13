import java.util.Scanner;

public class CountEvenOddDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long number = scanner.nextLong();
        int even = 0;
        int odd = 0;

        if (number == 0) {
            even = 1;
        } else {
            while (number != 0) {
                int digit = (int) Math.abs(number % 10);
                if (digit % 2 == 0) {
                    even++;
                } else {
                    odd++;
                }
                number /= 10;
            }
        }

        System.out.println("Even Digits = " + even + ", Odd Digits = " + odd);
    }
}
