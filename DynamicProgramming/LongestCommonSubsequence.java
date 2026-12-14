import java.util.*;

/** Longest common subsequence of two strings. O(n * m) time, O(m) space. */
public class LongestCommonSubsequence {
    static int lcs(String a, String b) {
        int[] dp = new int[b.length() + 1];
        for (int i = 1; i <= a.length(); i++) {
            int diag = 0;
            for (int j = 1; j <= b.length(); j++) {
                int up = dp[j];
                dp[j] = a.charAt(i - 1) == b.charAt(j - 1) ? diag + 1 : Math.max(up, dp[j - 1]);
                diag = up;
            }
        }
        return dp[b.length()];
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(lcs("abcde", "ace"), 3);
        check(lcs("abc", "def"), 0);
        System.out.println("LongestCommonSubsequence: ok");
    }
}
