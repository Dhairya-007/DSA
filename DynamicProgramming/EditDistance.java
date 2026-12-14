import java.util.*;

/** Minimum edits to turn one string into another. O(n * m) time. */
public class EditDistance {
    static int distance(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 0; i <= a.length(); i++)
            for (int j = 0; j <= b.length(); j++) {
                if (i == 0 || j == 0) dp[i][j] = i + j;
                else if (a.charAt(i - 1) == b.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1];
                else dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
            }
        return dp[a.length()][b.length()];
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(distance("horse", "ros"), 3);
        check(distance("intention", "execution"), 5);
        System.out.println("EditDistance: ok");
    }
}
