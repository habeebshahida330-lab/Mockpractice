import java.util.Scanner;

public class MaximumDifference {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n < 2) {
            System.out.println(0);
            return;
        }

        int minimumSoFar = scanner.nextInt();
        long maximumDifference = 0;
        for (int i = 1; i < n; i++) {
            int value = scanner.nextInt();
            maximumDifference = Math.max(maximumDifference, (long) value - minimumSoFar);
            minimumSoFar = Math.min(minimumSoFar, value);
        }
        System.out.println(maximumDifference);
    }
}
