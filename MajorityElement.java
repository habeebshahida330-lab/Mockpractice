
import java.util.*;

class MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int candidate = 0, count = 0;

        for (int num : a) {
            if (count == 0)
                candidate = num;

            if (num == candidate)
                count++;
            else
                count--;
        }

        count = 0;

        for (int num : a) {
            if (num == candidate)
                count++;
        }

        if (count > n / 2)
            System.out.println(candidate);
        else
            System.out.println("No Majority Element");
    }
}
