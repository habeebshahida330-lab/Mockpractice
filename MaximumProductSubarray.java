import java.util.Scanner;

public class MaximumProductSubarray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        long maximumEnding = scanner.nextLong();
        long minimumEnding = maximumEnding;
        long maximum = maximumEnding;

        for (int i = 1; i < n; i++) {
            long value = scanner.nextLong();
            if (value < 0) {
                long temporary = maximumEnding;
                maximumEnding = minimumEnding;
                minimumEnding = temporary;
            }
            maximumEnding = Math.max(value, maximumEnding * value);
            minimumEnding = Math.min(value, minimumEnding * value);
            maximum = Math.max(maximum, maximumEnding);
        }
        System.out.println(maximum);
    }
}
