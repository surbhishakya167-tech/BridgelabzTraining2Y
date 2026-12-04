public class DreamWordPuzzle {
    static char[][] grid = {
        {'C','A','T','S'},
        {'O','R','E','A'},
        {'D','E','A','M'},
        {'E','L','L','S'}
    };
    static String word = "DREAM";
    static boolean[][] used = new boolean[4][4];
    static int[] dr = {-1,1,0,0,-1,-1,1,1};
    static int[] dc = {0,0,-1,1,-1,1,-1,1};

    static boolean search(int r, int c, int i) {
        if (i == word.length()) return true;
        if (r < 0 || c < 0 || r >= 4 || c >= 4 ||
            used[r][c] || grid[r][c] != word.charAt(i)) return false;

        used[r][c] = true;
        for (int d = 0; d < 8; d++)
            if (search(r + dr[d], c + dc[d], i + 1)) return true;
        used[r][c] = false;
        return false;
    }

    public static void main(String[] args) {
        boolean found = false;
        for (int r = 0; r < 4 && !found; r++)
            for (int c = 0; c < 4 && !found; c++)
                if (grid[r][c] == word.charAt(0))
                    found = search(r, c, 0);
        System.out.println(found ? "Word found" : "Word not found");
    }
}
