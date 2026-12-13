import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.Set;

public class KthLargestDistinct {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }
        int k = scanner.nextInt();
        Set<Integer> seen = new HashSet<>();
        PriorityQueue<Integer> largest = new PriorityQueue<>();

        for (int value : values) {
            if (seen.add(value)) {
                largest.add(value);
                if (largest.size() > k) {
                    largest.remove();
                }
            }
        }

        if (k <= 0 || largest.size() < k) {
            System.out.println(-1);
        } else {
            System.out.println(largest.peek());
        }
    }
}
