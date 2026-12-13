import java.util.Scanner;

public class StrongNumber {
    private static int factorial(int digit) {
        int result = 1;
        for (int i = 2; i <= digit; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int remaining = number;
        int sum = 0;

        if (remaining == 0) {
            sum = factorial(0);
        }
        while (remaining > 0) {
            sum += factorial(remaining % 10);
            remaining /= 10;
        }

        System.out.println(number >= 0 && sum == number ? "Strong Number" : "Not Strong Number");
    }
}
