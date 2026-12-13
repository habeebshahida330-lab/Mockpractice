import java.util.Scanner;

public class CelebrityProblem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[][] knows = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                knows[i][j] = scanner.nextInt();
            }
        }

        int candidate = 0;
        for (int person = 1; person < n; person++) {
            if (knows[candidate][person] == 1) {
                candidate = person;
            }
        }

        boolean celebrity = n > 0;
        for (int person = 0; person < n && celebrity; person++) {
            if (person != candidate
                    && (knows[candidate][person] == 1 || knows[person][candidate] == 0)) {
                celebrity = false;
            }
        }
        if (celebrity) {
            System.out.println("Celebrity = " + candidate);
        } else {
            System.out.println("No Celebrity");
        }
    }
}
