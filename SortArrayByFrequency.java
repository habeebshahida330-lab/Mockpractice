import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SortArrayByFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Integer[] values = new Integer[n];
        Map<Integer, Integer> frequencies = new HashMap<>();
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
            frequencies.put(values[i], frequencies.getOrDefault(values[i], 0) + 1);
        }

        Arrays.sort(values, (a, b) -> {
            int byFrequency = Integer.compare(frequencies.get(a), frequencies.get(b));
            return byFrequency != 0 ? byFrequency : Integer.compare(a, b);
        });
        System.out.println(Arrays.toString(values));
    }
}
