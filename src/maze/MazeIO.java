package maze;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collection;
import java.util.List;

public class MazeIO {
    public static int[][] read(String p) {
        try {
            List<String> l = Files.readAllLines(Paths.get(p));
            int r = l.size(), c = l.get(0).length();
            int[][] m = new int[r][c];
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    m[i][j] = l.get(i).charAt(j) - '0';
                }
            }
            return m;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void write(int[][] m, Collection<Point> path, String out) {
        try {
            char[][] g = new char[m.length][m[0].length];
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[0].length; j++) {
                    g[i][j] = (char) (m[i][j] + '0');
                }
            }
            if (path != null) {
                for (Point p : path) {
                    g[p.x][p.y] = '*';
                }
            }
            BufferedWriter w = new BufferedWriter(new FileWriter(out));
            for (int i = 0; i < g.length; i++) {
                w.write(g[i]);
                w.newLine();
            }
            w.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
