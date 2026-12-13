
import java.util.*;

class RainWater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int left = 0, right = n - 1;
        int leftMax = 0, rightMax = 0;
        int water = 0;

        while (left < right) {

            if (a[left] < a[right]) {

                if (a[left] >= leftMax)
                    leftMax = a[left];
                else
                    water += leftMax - a[left];

                left++;
            }

            else {

                if (a[right] >= rightMax)
                    rightMax = a[right];
                else
                    water += rightMax - a[right];

                right--;
            }
        }

        System.out.println(water);
    }
}
