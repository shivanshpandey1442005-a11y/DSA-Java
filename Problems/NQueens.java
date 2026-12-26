import java.util.*;

public class NQueens {

    static List<List<String>> result = new ArrayList<>();

    static boolean[] cols;
    static boolean[] diagonal1;
    static boolean[] diagonal2;

    public static List<List<String>> solveNQueens(int n) {

        cols = new boolean[n];

        diagonal1 = new boolean[2 * n - 1];
        diagonal2 = new boolean[2 * n - 1];

        char[][] board = new char[n][n];

        for (char[] row : board) {
            Arrays.fill(row, '.');
        }

        backtrack(0, n, board);

        return result;
    }

    static void backtrack(int row, int n, char[][] board) {

        if (row == n) {

            List<String> solution = new ArrayList<>();

            for (char[] r : board) {
                solution.add(new String(r));
            }

            result.add(solution);
            return;
        }

        for (int col = 0; col < n; col++) {

            int d1 = row - col + n - 1;
            int d2 = row + col;

            if (cols[col] || diagonal1[d1] || diagonal2[d2]) {
                continue;
            }

            // Place queen
            board[row][col] = 'Q';

            cols[col] = true;
            diagonal1[d1] = true;
            diagonal2[d2] = true;

            backtrack(row + 1, n, board);

            // Remove queen (Backtracking)
            board[row][col] = '.';

            cols[col] = false;
            diagonal1[d1] = false;
            diagonal2[d2] = false;
        }
    }

    public static void main(String[] args) {

        int n = 4;

        List<List<String>> answer = solveNQueens(n);

        for (List<String> solution : answer) {

            for (String row : solution) {
                System.out.println(row);
            }

            System.out.println();
        }

        System.out.println("Total Solutions: " + answer.size());
    }
}