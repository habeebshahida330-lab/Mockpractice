
import java.util.*;

class DecimalBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println(0);
            return;
        }

        StringBuilder binary = new StringBuilder();

        while (n > 0) {
            int rem = n % 2;
            binary.append(rem);
            n = n / 2;
        }

        System.out.println(binary.reverse());
    }
}
