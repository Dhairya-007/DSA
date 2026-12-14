import java.util.*;

/** Fewest coins for an amount, bottom-up DP. O(amount * coins) time. */
public class CoinChange {
    static int coins(int[] c, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++)
            for (int x : c) if (x <= i) dp[i] = Math.min(dp[i], dp[i - x] + 1);
        return dp[amount] > amount ? -1 : dp[amount];
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(coins(new int[] {1, 2, 5}, 11), 3);
        check(coins(new int[] {2}, 3), -1);
        System.out.println("CoinChange: ok");
    }
}
