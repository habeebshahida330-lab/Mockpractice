import java.util.Scanner;

public class ReverseWords {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String sentence = scanner.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println();
            return;
        }

        String[] words = sentence.split("\\s+");
        for (int i = words.length - 1; i >= 0; i--) {
            if (i < words.length - 1) {
                System.out.print(" ");
            }
            System.out.print(words[i]);
        }
        System.out.println();
    }
}
