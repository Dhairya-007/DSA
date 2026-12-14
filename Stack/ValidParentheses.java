import java.util.*;

/** Balanced brackets with a stack. O(n) time. */
public class ValidParentheses {
    static boolean valid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') st.push(')');
            else if (c == '[') st.push(']');
            else if (c == '{') st.push('}');
            else if (st.isEmpty() || st.pop() != c) return false;
        }
        return st.isEmpty();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(valid("{[]}()"), true);
        check(valid("(]"), false);
        check(valid("("), false);
        System.out.println("ValidParentheses: ok");
    }
}
