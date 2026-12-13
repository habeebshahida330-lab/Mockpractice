import java.util.Scanner;

public class CountFactors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int count = 0;
        for (int factor = 1; factor <= number / factor; factor++) {
            if (number % factor == 0) {
                count += factor == number / factor ? 1 : 2;
            }
        }
        System.out.println(count);
    }
}
