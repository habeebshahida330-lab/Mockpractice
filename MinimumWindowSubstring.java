import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MinimumWindowSubstring {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String source = scanner.nextLine();
        String target = scanner.nextLine();
        if (target.isEmpty()) {
            System.out.println("No Window");
            return;
        }

        Map<Character, Integer> required = new HashMap<>();
        for (char character : target.toCharArray()) {
            required.put(character, required.getOrDefault(character, 0) + 1);
        }
        Map<Character, Integer> window = new HashMap<>();
        int formed = 0;
        int left = 0;
        int bestStart = 0;
        int bestLength = Integer.MAX_VALUE;

        for (int right = 0; right < source.length(); right++) {
            char added = source.charAt(right);
            window.put(added, window.getOrDefault(added, 0) + 1);
            if (required.containsKey(added) && window.get(added).intValue() == required.get(added).intValue()) {
                formed++;
            }

            while (formed == required.size()) {
                int length = right - left + 1;
                if (length < bestLength) {
                    bestLength = length;
                    bestStart = left;
                }
                char removed = source.charAt(left++);
                window.put(removed, window.get(removed) - 1);
                if (required.containsKey(removed) && window.get(removed) < required.get(removed)) {
                    formed--;
                }
            }
        }

        System.out.println(bestLength == Integer.MAX_VALUE
                ? "No Window" : source.substring(bestStart, bestStart + bestLength));
    }
}
