import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AlternatePositiveNegative {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        List<Integer> positive = new ArrayList<>();
        List<Integer> negative = new ArrayList<>();
        List<Integer> zero = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            if (value > 0) {
                positive.add(value);
            } else if (value < 0) {
                negative.add(value);
            } else {
                zero.add(value);
            }
        }

        List<Integer> result = new ArrayList<>();
        int positiveIndex = 0;
        int negativeIndex = 0;
        while (positiveIndex < positive.size() && negativeIndex < negative.size()) {
            result.add(positive.get(positiveIndex++));
            result.add(negative.get(negativeIndex++));
        }
        while (positiveIndex < positive.size()) {
            result.add(positive.get(positiveIndex++));
        }
        while (negativeIndex < negative.size()) {
            result.add(negative.get(negativeIndex++));
        }
        result.addAll(zero);
        System.out.println(result);
    }
}
