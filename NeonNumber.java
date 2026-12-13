import java.util.Scanner;

public class NeonNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        long square = (long) number * number;
        long remaining = square;
        int digitSum = 0;

        while (remaining > 0) {
            digitSum += remaining % 10;
            remaining /= 10;
        }
        System.out.println(number >= 0 && digitSum == number ? "Neon Number" : "Not Neon Number");
    }
}
