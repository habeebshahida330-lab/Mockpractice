
import java.util.*;

class Subarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int target = sc.nextInt();
        int left = 0, sum = 0;
        boolean found = false;

        for (int right = 0; right < n; right++) {
            sum += a[right];

            while (sum > target && left <= right) {
                sum -= a[left];
                left++;
            }

            if (sum == target) {
                for (int i = left; i <= right; i++)
                    System.out.print(a[i] + " ");

                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("No subarray found");
    }
}
