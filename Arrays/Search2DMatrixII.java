/*
 * Problem: Search a 2D Matrix II
 * LeetCode: 240
 * Approach: Staircase Search (Starting from Top-Right)
 * Time Complexity: O(m + n)
 * Space Complexity: O(1)
 */

public class Search2DMatrixII {

    public boolean searchMatrix(int[][] matrix, int target) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        int i = 0;
        int j = cols - 1;

        while (i < rows && j >= 0) {

            if (matrix[i][j] == target) {
                return true;
            }
            else if (matrix[i][j] > target) {
                j--;
            }
            else {
                i++;
            }
        }

        return false;
    }
}