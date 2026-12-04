import java.util.Arrays;

public class NQueens {
    static int n = 4;
    static int[] queen = new int[n]; // queen[row] = column
    static boolean[] column = new boolean[n];
    static boolean[] diag1 = new boolean[2 * n - 1]; // row-col+n-1
    static boolean[] diag2 = new boolean[2 * n - 1]; // row+col

    static boolean solve(int row) {
        if (row == n) return true;
        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1, d2 = row + col;
            if (!column[col] && !diag1[d1] && !diag2[d2]) {
                queen[row] = col;
                column[col] = diag1[d1] = diag2[d2] = true;
                if (solve(row + 1)) return true;
                column[col] = diag1[d1] = diag2[d2] = false;
                queen[row] = -1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Arrays.fill(queen, -1);
        if (solve(0)) {
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++)
                    System.out.print(queen[r] == c ? "Q " : ". ");
                System.out.println();
            }
        } else System.out.println("No solution");
    }
}
