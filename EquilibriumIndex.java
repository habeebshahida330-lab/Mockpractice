import java.util.Scanner;

public class EquilibriumIndex {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] values = new int[n];
        long total = 0;
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
            total += values[i];
        }

        long leftSum = 0;
        for (int i = 0; i < n; i++) {
            total -= values[i];
            if (leftSum == total) {
                System.out.println(i);
                return;
            }
            leftSum += values[i];
        }
        System.out.println(-1);
    }
}
