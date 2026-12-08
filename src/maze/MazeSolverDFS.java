package maze;

import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

public class MazeSolverDFS {
    public static Deque<Point> solve(int[][] m) {
        int r = m.length, c = m[0].length;
        Point s = new Point(0, 0), t = new Point(r - 1, c - 1);
        Deque<Point> st = new LinkedList<>();
        Set<Point> vis = new HashSet<>();
        st.addLast(s);
        vis.add(s);
        while (!st.isEmpty()) {
            Point cur = st.pollLast();
            if (cur.equals(t)) {
                st.addLast(cur);
                return st;
            }
            Point next = null;
            int x = cur.x, y = cur.y;
            if (x - 1 >= 0 && m[x - 1][y] == 0) {
                Point p = new Point(x - 1, y);
                if (!vis.contains(p)) next = p;
            }
            if (next == null && y + 1 < c && m[x][y + 1] == 0) {
                Point p = new Point(x, y + 1);
                if (!vis.contains(p)) next = p;
            }
            if (next == null && x + 1 < r && m[x + 1][y] == 0) {
                Point p = new Point(x + 1, y);
                if (!vis.contains(p)) next = p;
            }
            if (next == null && y - 1 >= 0 && m[x][y - 1] == 0) {
                Point p = new Point(x, y - 1);
                if (!vis.contains(p)) next = p;
            }
            if (next != null) {
                st.addLast(cur);
                vis.add(next);
                st.addLast(next);
            }
        }
        return null;
    }
}
