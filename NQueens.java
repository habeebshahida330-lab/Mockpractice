import java.util.Scanner;

public class NQueens {
    private static int solutions = 0;

    private static void solve(int row, int n, int[] columns, boolean[] usedColumns,
            boolean[] usedDescending, boolean[] usedAscending) {
        if (row == n) {
            solutions++;
            for (int r = 0; r < n; r++) {
                for (int column = 0; column < n; column++) {
                    System.out.print(columns[r] == column ? 'Q' : '.');
                }
                System.out.println();
            }
            System.out.println();
            return;
        }

        for (int column = 0; column < n; column++) {
            int descending = row - column + n - 1;
            int ascending = row + column;
            if (!usedColumns[column] && !usedDescending[descending] && !usedAscending[ascending]) {
                columns[row] = column;
                usedColumns[column] = true;
                usedDescending[descending] = true;
                usedAscending[ascending] = true;
                solve(row + 1, n, columns, usedColumns, usedDescending, usedAscending);
                usedColumns[column] = false;
                usedDescending[descending] = false;
                usedAscending[ascending] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n < 1) {
            throw new IllegalArgumentException("N must be positive.");
        }

        solve(0, n, new int[n], new boolean[n], new boolean[2 * n - 1], new boolean[2 * n - 1]);
        if (solutions == 0) {
            System.out.println("No Solution");
        }
        System.out.println("Total Solutions = " + solutions);
    }
}
