import java.util.Scanner;

public class SmallestGreatest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int smallest = scanner.nextInt();
        int greatest = smallest;

        for (int i = 1; i < n; i++) {
            int value = scanner.nextInt();
            if (value < smallest) {
                smallest = value;
            }
            if (value > greatest) {
                greatest = value;
            }
        }

        System.out.println("Smallest = " + smallest + ", Greatest = " + greatest);
    }
}
