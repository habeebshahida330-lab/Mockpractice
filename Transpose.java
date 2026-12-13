
import java.util.*;

class Transpose {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];
        int[][] t = new int[c][r];

        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = sc.nextInt();

        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                t[j][i] = a[i][j];

        System.out.println("Transpose:");

        for (int i = 0; i < c; i++) {
            for (int j = 0; j < r; j++)
                System.out.print(t[i][j] + " ");

            System.out.println();
        }

        boolean symmetric = true;

        if (r != c)
            symmetric = false;
        else {
            for (int i = 0; i < r; i++)
                for (int j = 0; j < c; j++)
                    if (a[i][j] != t[i][j])
                        symmetric = false;
        }

        System.out.println("Symmetric: " +
            (symmetric ? "Yes" : "No"));
    }
}
