import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class ArrayIntersection {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int firstLength = scanner.nextInt();
        int[] first = new int[firstLength];
        for (int i = 0; i < firstLength; i++) {
            first[i] = scanner.nextInt();
        }

        int secondLength = scanner.nextInt();
        HashSet<Integer> second = new HashSet<>();
        for (int i = 0; i < secondLength; i++) {
            second.add(scanner.nextInt());
        }

        HashSet<Integer> included = new HashSet<>();
        List<Integer> intersection = new ArrayList<>();
        for (int value : first) {
            if (second.contains(value) && included.add(value)) {
                intersection.add(value);
            }
        }
        System.out.println(intersection);
    }
}
