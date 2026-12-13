
import java.util.*;

class ProductArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] a = new int[n];
        int[] result = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int prefix = 1;

        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix *= a[i];
        }

        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= a[i];
        }

        System.out.println(Arrays.toString(result));
    }
}
