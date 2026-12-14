import java.util.*;

/** Merge overlapping intervals after sorting by start. O(n log n) time. */
public class MergeIntervals {
    static int[][] merge(int[][] in) {
        Arrays.sort(in, (x, y) -> Integer.compare(x[0], y[0]));
        List<int[]> out = new ArrayList<>();
        for (int[] cur : in) {
            int[] last = out.isEmpty() ? null : out.get(out.size() - 1);
            if (last != null && cur[0] <= last[1]) last[1] = Math.max(last[1], cur[1]);
            else out.add(cur.clone());
        }
        return out.toArray(new int[0][]);
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(Arrays.deepToString(merge(new int[][] {{8, 10}, {1, 3}, {2, 6}})), "[[1, 6], [8, 10]]");
        System.out.println("MergeIntervals: ok");
    }
}
