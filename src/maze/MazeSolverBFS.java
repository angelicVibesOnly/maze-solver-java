package maze;

import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class MazeSolverBFS {
    public static Deque<Point> solve(int[][] m) {
        int r = m.length, c = m[0].length;
        Point s = new Point(0, 0), t = new Point(r - 1, c - 1);
        Deque<Point> q = new LinkedList<>();
        Map<Point, Point> par = new HashMap<>();
        q.addLast(s);
        par.put(s, null);
        while (!q.isEmpty()) {
            Point cur = q.pollFirst();
            if (cur.equals(t)) return back(par, t);
            int x = cur.x, y = cur.y;
            if (x - 1 >= 0 && m[x - 1][y] == 0) {
                Point p = new Point(x - 1, y);
                if (!par.containsKey(p)) {
                    par.put(p, cur);
                    q.addLast(p);
                }
            }
            if (y + 1 < c && m[x][y + 1] == 0) {
                Point p = new Point(x, y + 1);
                if (!par.containsKey(p)) {
                    par.put(p, cur);
                    q.addLast(p);
                }
            }
            if (x + 1 < r && m[x + 1][y] == 0) {
                Point p = new Point(x + 1, y);
                if (!par.containsKey(p)) {
                    par.put(p, cur);
                    q.addLast(p);
                }
            }
            if (y - 1 >= 0 && m[x][y - 1] == 0) {
                Point p = new Point(x, y - 1);
                if (!par.containsKey(p)) {
                    par.put(p, cur);
                    q.addLast(p);
                }
            }
        }
        return null;
    }

    static Deque<Point> back(Map<Point, Point> par, Point t) {
        Deque<Point> path = new LinkedList<>();
        Point cur = t;
        while (cur != null) {
            path.addFirst(cur);
            cur = par.get(cur);
        }
        return path;
    }
}
