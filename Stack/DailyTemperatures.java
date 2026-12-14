import java.util.*;

/** Days until a warmer temperature with a monotonic stack. O(n) time. */
public class DailyTemperatures {
    static int[] days(int[] t) {
        int[] out = new int[t.length];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < t.length; i++) {
            while (!st.isEmpty() && t[st.peek()] < t[i]) { int j = st.pop(); out[j] = i - j; }
            st.push(i);
        }
        return out;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(Arrays.toString(days(new int[] {73, 74, 75, 71, 69, 72, 76, 73})), "[1, 1, 4, 2, 1, 1, 0, 0]");
        System.out.println("DailyTemperatures: ok");
    }
}
