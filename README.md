# Maze Solver (Java)

Finds a path through a grid maze using two classic search algorithms, depth-first search (DFS) and breadth-first search (BFS), and compares the paths they find.

Built for a programming course at Riga Technical University.

## How it works

Each maze is a text file of `0`s (open cells) and `1`s (walls). The start is the top-left cell and the exit is the bottom-right cell. Moves go up, right, down or left.

```
00100
00100
00010
01010
00000
```

- **DFS** (`MazeSolverDFS`) explores one route as far as it can with a stack and backtracks at dead ends. It finds *a* path, but not necessarily the shortest.
- **BFS** (`MazeSolverBFS`) explores the maze level by level with a queue and records each cell's parent, then walks back from the exit. It always finds the shortest path.

For every maze, the program writes the solution to `<maze>_dfs.txt` and `<maze>_bfs.txt`, with the path marked by `*`:

```
**100
0*100
0**10
01*10
00***
```

## Results

Path length is the number of cells on the path, including start and exit.

| Maze | Size | DFS path | BFS path |
|---|---|---|---|
| maze1 | 5 × 5 | 9 | 9 |
| maze2 | 10 × 10 | 19 | 19 |
| maze3 | 10 × 10 | 23 | **19** |
| maze4 | 10 × 10 | 23 | **19** |
| maze5 | 10 × 10 | 21 | 21 |
| maze6 | 10 × 10 | 33 | **19** |
| maze7 | 20 × 20 | 45 | 45 |
| maze8 | 20 × 20 | 65 | 65 |
| maze9 | 20 × 20 | 67 | 67 |
| maze10 | 50 × 50 | 433 | **415** |
| maze100 | 100 × 100 | 985 | 985 |

BFS is never longer than DFS, as expected. In 4 of the 11 mazes DFS took a detour; in maze6 its path was 74% longer than the shortest one. Where the lengths match, the maze has only one route or DFS happened to choose the shortest one.

## Running it

In IntelliJ IDEA: open the project and run `Main`.

From the command line (Java 17), in the project folder:

```
javac -d out src/maze/*.java
java -cp out maze.Main
```

## Project structure

```
src/maze/
  Main.java           runs both solvers on every maze and prints the results
  MazeIO.java         reads maze files and writes solutions
  MazeSolverDFS.java  depth-first search with backtracking
  MazeSolverBFS.java  breadth-first search, shortest path
  Point.java          a grid cell (row, column)
```
