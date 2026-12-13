import java.util.Scanner;

public class StringRotation {
    private static boolean isRotation(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        int length = first.length();
        for (int start = 0; start < length; start++) {
            int matched = 0;
            while (matched < length
                    && first.charAt((start + matched) % length) == second.charAt(matched)) {
                matched++;
            }
            if (matched == length) {
                return true;
            }
        }
        return length == 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String first = scanner.nextLine();
        String second = scanner.nextLine();
        System.out.println(isRotation(first, second) ? "Rotation" : "Not Rotation");
    }
}
