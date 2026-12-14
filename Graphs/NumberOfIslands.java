import java.util.*;

/** Count islands in a grid with depth-first search. O(rows * cols) time. */
public class NumberOfIslands {
    static int count(String[] rows) {
        char[][] g = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray();
        int n = 0;
        for (int i = 0; i < g.length; i++)
            for (int j = 0; j < g[i].length; j++) if (g[i][j] == '1') { n++; sink(g, i, j); }
        return n;
    }

    static void sink(char[][] g, int i, int j) {
        if (i < 0 || j < 0 || i >= g.length || j >= g[i].length || g[i][j] != '1') return;
        g[i][j] = '0';
        sink(g, i + 1, j); sink(g, i - 1, j); sink(g, i, j + 1); sink(g, i, j - 1);
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(count(new String[] {"11000", "11000", "00100", "00011"}), 3);
        System.out.println("NumberOfIslands: ok");
    }
}
