import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class ArrayUnion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int firstLength = scanner.nextInt();
        Set<Integer> union = new LinkedHashSet<>();
        for (int i = 0; i < firstLength; i++) {
            union.add(scanner.nextInt());
        }

        int secondLength = scanner.nextInt();
        for (int i = 0; i < secondLength; i++) {
            union.add(scanner.nextInt());
        }
        System.out.println(union);
    }
}
