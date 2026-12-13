
import java.util.*;

class Sort012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int low = 0, mid = 0, high = n - 1;

        while (mid <= high) {

            if (a[mid] == 0) {
                int temp = a[low];
                a[low] = a[mid];
                a[mid] = temp;
                low++;
                mid++;
            }

            else if (a[mid] == 1) {
                mid++;
            }

            else {
                int temp = a[mid];
                a[mid] = a[high];
                a[high] = temp;
                high--;
            }
        }

        System.out.println(Arrays.toString(a));
    }
}
