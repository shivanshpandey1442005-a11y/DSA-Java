public class CheckKnightTourConfiguration {

    public static boolean checkValidGrid(int[][] grid) {

        int n = grid.length;

        if (grid[0][0] != 0) {
            return false;
        }

        int[][] positions = new int[n * n][2];

        // Store coordinates of each visiting number
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                positions[grid[i][j]][0] = i;
                positions[grid[i][j]][1] = j;
            }
        }

        // Verify every consecutive move
        for (int i = 1; i < n * n; i++) {

            int r1 = positions[i - 1][0];
            int c1 = positions[i - 1][1];

            int r2 = positions[i][0];
            int c2 = positions[i][1];

            int rowDiff = Math.abs(r2 - r1);
            int colDiff = Math.abs(c2 - c1);

            if (!((rowDiff == 2 && colDiff == 1) ||
                  (rowDiff == 1 && colDiff == 2))) {

                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[][] grid = {
            {0, 11, 16, 5, 20},
            {17, 4, 19, 10, 15},
            {12, 1, 8, 21, 6},
            {3, 18, 23, 14, 9},
            {24, 13, 2, 7, 22}
        };

        System.out.println(checkValidGrid(grid));
    }
}