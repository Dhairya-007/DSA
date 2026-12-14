import java.util.*;

/** Detect whether all courses can be finished with Kahn's algorithm. O(V + E) time. */
public class CourseSchedule {
    static boolean canFinish(int n, int[][] pre) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        int[] in = new int[n];
        for (int[] p : pre) { g.get(p[1]).add(p[0]); in[p[0]]++; }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (in[i] == 0) q.add(i);
        int done = 0;
        while (!q.isEmpty()) { done++; for (int v : g.get(q.poll())) if (--in[v] == 0) q.add(v); }
        return done == n;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(canFinish(2, new int[][] {{1, 0}}), true);
        check(canFinish(2, new int[][] {{1, 0}, {0, 1}}), false);
        System.out.println("CourseSchedule: ok");
    }
}
