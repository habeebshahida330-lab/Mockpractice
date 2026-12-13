import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class SortCharactersByFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        Map<Character, Integer> frequencies = new HashMap<>();
        for (char character : text.toCharArray()) {
            frequencies.put(character, frequencies.getOrDefault(character, 0) + 1);
        }

        List<Character> characters = new ArrayList<>(frequencies.keySet());
        characters.sort((a, b) -> {
            int byFrequency = Integer.compare(frequencies.get(b), frequencies.get(a));
            return byFrequency != 0 ? byFrequency : Character.compare(a, b);
        });

        for (char character : characters) {
            for (int i = 0; i < frequencies.get(character); i++) {
                System.out.print(character);
            }
        }
        System.out.println();
    }
}
