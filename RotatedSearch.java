
import java.util.*;

class RotatedSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int target = sc.nextInt();

        int left = 0, right = n - 1;
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (a[mid] == target) {
                ans = mid;
                break;
            }

            if (a[left] <= a[mid]) {

                if (target >= a[left] && target < a[mid])
                    right = mid - 1;
                else
                    left = mid + 1;

            } else {

                if (target > a[mid] && target <= a[right])
                    left = mid + 1;
                else
                    right = mid - 1;
            }
        }

        System.out.println(ans);
    }
}
