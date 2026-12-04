public class WordSearch {
    static boolean exists(char[][] grid, String word) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for (int r = 0; r < grid.length; r++)
            for (int c = 0; c < grid[0].length; c++)
                if (search(grid, word, 0, r, c, visited)) return true;
        return false;
    }

    static boolean search(char[][] g, String w, int index, int r, int c, boolean[][] seen) {
        if (index == w.length()) return true;
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length ||
            seen[r][c] || g[r][c] != w.charAt(index)) return false;

        seen[r][c] = true;
        boolean found = search(g, w, index + 1, r - 1, c, seen)
                     || search(g, w, index + 1, r + 1, c, seen)
                     || search(g, w, index + 1, r, c - 1, seen)
                     || search(g, w, index + 1, r, c + 1, seen);
        seen[r][c] = false;
        return found;
    }

    public static void main(String[] args) {
        char[][] grid = {
            {'A','B','C','E'},
            {'S','F','C','S'},
            {'A','D','E','E'}
        };
        System.out.println(exists(grid, "ABCCED"));
    }
}
