
import java.util.*;

class LIS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] a = new int[n];
        int[] dp = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            dp[i] = 1;
        }

        int max = n > 0 ? 1 : 0;

        for (int i = 1; i < n; i++) {

            for (int j = 0; j < i; j++) {

                if (a[i] > a[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }

            max = Math.max(max, dp[i]);
        }

        System.out.println(max);
    }
}
