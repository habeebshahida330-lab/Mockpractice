import java.util.Scanner;

public class MedianOfTwoSortedArrays {
    private static double findMedian(int[] first, int[] second) {
        if (first.length > second.length) {
            return findMedian(second, first);
        }
        if (first.length + second.length == 0) {
            throw new IllegalArgumentException("Both arrays cannot be empty.");
        }

        int low = 0;
        int high = first.length;
        while (low <= high) {
            int cutFirst = low + (high - low) / 2;
            int cutSecond = (first.length + second.length + 1) / 2 - cutFirst;
            int leftFirst = cutFirst == 0 ? Integer.MIN_VALUE : first[cutFirst - 1];
            int rightFirst = cutFirst == first.length ? Integer.MAX_VALUE : first[cutFirst];
            int leftSecond = cutSecond == 0 ? Integer.MIN_VALUE : second[cutSecond - 1];
            int rightSecond = cutSecond == second.length ? Integer.MAX_VALUE : second[cutSecond];

            if (leftFirst <= rightSecond && leftSecond <= rightFirst) {
                int leftMax = Math.max(leftFirst, leftSecond);
                if ((first.length + second.length) % 2 == 1) {
                    return leftMax;
                }
                return (leftMax + (double) Math.min(rightFirst, rightSecond)) / 2.0;
            } else if (leftFirst > rightSecond) {
                high = cutFirst - 1;
            } else {
                low = cutFirst + 1;
            }
        }
        throw new IllegalArgumentException("Arrays must be sorted.");
    }

    private static int[] readArray(Scanner scanner) {
        int length = scanner.nextInt();
        int[] values = new int[length];
        for (int i = 0; i < length; i++) {
            values[i] = scanner.nextInt();
        }
        return values;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] first = readArray(scanner);
        int[] second = readArray(scanner);
        System.out.println(findMedian(first, second));
    }
}
