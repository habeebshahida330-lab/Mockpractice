import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class LeadersInArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }

        List<Integer> leaders = new ArrayList<>();
        int greatestOnRight = Integer.MIN_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            if (values[i] >= greatestOnRight) {
                leaders.add(values[i]);
                greatestOnRight = values[i];
            }
        }
        Collections.reverse(leaders);
        System.out.println(leaders);
    }
}
