import java.util.*;

/** Longest substring without repeating characters. O(n) time. */
public class LongestUniqueSubstring {
    static int longest(String s) {
        Map<Character, Integer> last = new HashMap<>();
        int best = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            Integer p = last.put(s.charAt(i), i);
            if (p != null) start = Math.max(start, p + 1);
            best = Math.max(best, i - start + 1);
        }
        return best;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(longest("abcabcbb"), 3);
        check(longest("abba"), 2);
        check(longest(""), 0);
        System.out.println("LongestUniqueSubstring: ok");
    }
}
