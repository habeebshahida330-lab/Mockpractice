import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LongestEqualZeroOneSubarray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);
        int balance = 0;
        int longest = 0;

        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            balance += value == 0 ? -1 : 1;
            if (firstIndex.containsKey(balance)) {
                longest = Math.max(longest, i - firstIndex.get(balance));
            } else {
                firstIndex.put(balance, i);
            }
        }
        System.out.println(longest);
    }
}
