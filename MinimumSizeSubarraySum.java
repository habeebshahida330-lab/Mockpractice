import java.util.Scanner;

public class MinimumSizeSubarraySum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        long target = scanner.nextLong();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }

        int minimumLength = n + 1;
        int left = 0;
        long sum = 0;
        for (int right = 0; right < n; right++) {
            sum += values[right];
            while (sum >= target) {
                minimumLength = Math.min(minimumLength, right - left + 1);
                sum -= values[left++];
            }
        }
        System.out.println(minimumLength == n + 1 ? 0 : minimumLength);
    }
}
