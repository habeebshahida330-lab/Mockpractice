import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CoinChangeCombinations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Set<Integer> uniqueCoins = new HashSet<>();
        for (int i = 0; i < n; i++) {
            uniqueCoins.add(scanner.nextInt());
        }
        int amount = scanner.nextInt();
        long[] ways = new long[amount + 1];
        ways[0] = 1;

        for (int coin : uniqueCoins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("Coin denominations must be positive.");
            }
            for (int value = coin; value <= amount; value++) {
                ways[value] += ways[value - coin];
            }
        }
        System.out.println(ways[amount]);
    }
}
