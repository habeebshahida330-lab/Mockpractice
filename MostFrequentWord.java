import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class MostFrequentWord {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String sentence = scanner.nextLine().toLowerCase(Locale.ROOT);
        String[] words = sentence.split("[^\\p{L}\\p{N}]+");
        Map<String, Integer> frequencies = new HashMap<>();
        for (String word : words) {
            if (!word.isEmpty()) {
                frequencies.put(word, frequencies.getOrDefault(word, 0) + 1);
            }
        }

        String mostFrequent = "";
        int highestCount = 0;
        for (Map.Entry<String, Integer> entry : frequencies.entrySet()) {
            if (entry.getValue() > highestCount
                    || (entry.getValue() == highestCount && entry.getKey().compareTo(mostFrequent) < 0)) {
                mostFrequent = entry.getKey();
                highestCount = entry.getValue();
            }
        }
        System.out.println(mostFrequent);
    }
}
