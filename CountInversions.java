import java.util.Scanner;

public class CountInversions {
    private static long mergeAndCount(int[] values, int[] temporary, int left, int middle, int right) {
        int i = left;
        int j = middle + 1;
        int k = left;
        long inversions = 0;

        while (i <= middle && j <= right) {
            if (values[i] <= values[j]) {
                temporary[k++] = values[i++];
            } else {
                temporary[k++] = values[j++];
                inversions += middle - i + 1;
            }
        }
        while (i <= middle) {
            temporary[k++] = values[i++];
        }
        while (j <= right) {
            temporary[k++] = values[j++];
        }
        for (i = left; i <= right; i++) {
            values[i] = temporary[i];
        }
        return inversions;
    }

    private static long count(int[] values, int[] temporary, int left, int right) {
        if (left >= right) {
            return 0;
        }
        int middle = left + (right - left) / 2;
        return count(values, temporary, left, middle)
                + count(values, temporary, middle + 1, right)
                + mergeAndCount(values, temporary, left, middle, right);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }
        System.out.println(count(values, new int[n], 0, n - 1));
    }
}
