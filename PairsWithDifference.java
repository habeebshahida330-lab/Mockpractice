import java.util.Scanner;

public class PairsWithDifference {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }
        long difference = Math.abs((long) scanner.nextInt());
        boolean first = true;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (Math.abs((long) values[i] - values[j]) == difference) {
                    if (!first) {
                        System.out.print(", ");
                    }
                    System.out.print("(" + Math.min(values[i], values[j]) + ","
                            + Math.max(values[i], values[j]) + ")");
                    first = false;
                }
            }
        }
        System.out.println();
    }
}
