public class RatInMaze {
    static boolean solve(int[][] maze, int r, int c, int[][] path) {
        int n = maze.length, m = maze[0].length;
        if (r < 0 || c < 0 || r >= n || c >= m ||
            maze[r][c] == 0 || path[r][c] == 1) return false;

        path[r][c] = 1;
        if (r == n - 1 && c == m - 1) return true;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for (int i = 0; i < 4; i++) {
            if (solve(maze, r + dr[i], c + dc[i], path)) return true;
        }
        path[r][c] = 0;
        return false;
    }

    public static void main(String[] args) {
        int[][] maze = {
            {1, 1, 0, 0},
            {0, 1, 1, 0},
            {0, 0, 1, 1},
            {0, 0, 0, 1}
        };
        int[][] path = new int[maze.length][maze[0].length];
        if (solve(maze, 0, 0, path)) {
            for (int[] row : path) {
                for (int x : row) System.out.print(x + " ");
                System.out.println();
            }
        } else System.out.println("No path found");
    }
}
