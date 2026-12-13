import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StringPermutations {
    private static void generate(String text, boolean[] used, StringBuilder current, List<String> result) {
        if (current.length() == text.length()) {
            result.add(current.toString());
            return;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!used[i]) {
                used[i] = true;
                current.append(text.charAt(i));
                generate(text, used, current, result);
                current.deleteCharAt(current.length() - 1);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        List<String> result = new ArrayList<>();
        generate(text, new boolean[text.length()], new StringBuilder(), result);
        System.out.println(String.join(", ", result));
    }
}
