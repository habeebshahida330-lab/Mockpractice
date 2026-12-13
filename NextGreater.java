
import java.util.*;

class NextGreater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] a = new int[n];
        int[] result = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        Stack<Integer> stack = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {

            while (!stack.isEmpty() && stack.peek() <= a[i])
                stack.pop();

            if (stack.isEmpty())
                result[i] = -1;
            else
                result[i] = stack.peek();

            stack.push(a[i]);
        }

        System.out.println(Arrays.toString(result));
    }
}
