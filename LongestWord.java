import java.util.Scanner;

public class LongestWord {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String sentence = scanner.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println();
            return;
        }

        String longest = "";
        for (String word : sentence.split("\\s+")) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        System.out.println(longest);
    }
}
