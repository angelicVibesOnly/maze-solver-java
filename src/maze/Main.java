package maze;

import java.util.Deque;
import java.util.function.Function;

public class Main {

    private static final String[] MAZE_FILES = {
            "maze1.txt", "maze2.txt", "maze3.txt", "maze4.txt", "maze5.txt",
            "maze6.txt", "maze7.txt", "maze8.txt", "maze9.txt", "maze10.txt",
            "maze100.txt"
    };

    public static void main(String[] args) {
        for (String file : MAZE_FILES) {
            int[][] maze = MazeIO.read(file);
            if (maze == null) {
                System.out.println("Can't read " + file);
                continue;
            }
            runSolver("dfs", file, maze, MazeSolverDFS::solve);
            runSolver("bfs", file, maze, MazeSolverBFS::solve);
        }
    }

    private static void runSolver(String name, String file, int[][] maze,
                                  Function<int[][], Deque<Point>> solver) {
        Deque<Point> path = solver.apply(maze);
        MazeIO.write(maze, path, file.replace(".txt", "_" + name + ".txt"));
        String found = (path == null) ? "no" : "yes";
        int length = (path == null) ? 0 : path.size();
        System.out.println(file + " " + name + " " + found + " len=" + length);
    }
}
