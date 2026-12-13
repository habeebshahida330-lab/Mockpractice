import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class HappyNumber {
    private static int sumOfSquares(int number) {
        int sum = 0;
        while (number > 0) {
            int digit = number % 10;
            sum += digit * digit;
            number /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        Set<Integer> seen = new HashSet<>();

        while (number != 1 && number > 0 && seen.add(number)) {
            number = sumOfSquares(number);
        }
        System.out.println(number == 1 ? "Happy Number" : "Not Happy Number");
    }
}
