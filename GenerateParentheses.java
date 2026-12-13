import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GenerateParentheses {
    private static void generate(int pairs, int opened, int closed, StringBuilder current, List<String> result) {
        if (current.length() == pairs * 2) {
            result.add(current.toString());
            return;
        }
        if (opened < pairs) {
            current.append('(');
            generate(pairs, opened + 1, closed, current, result);
            current.deleteCharAt(current.length() - 1);
        }
        if (closed < opened) {
            current.append(')');
            generate(pairs, opened, closed + 1, current, result);
            current.deleteCharAt(current.length() - 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pairs = scanner.nextInt();
        List<String> result = new ArrayList<>();
        generate(pairs, 0, 0, new StringBuilder(), result);
        System.out.println(String.join(", ", result));
    }
}
