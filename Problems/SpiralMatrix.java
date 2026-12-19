/*
 * LeetCode 54: Spiral Matrix
 *
 * Approach:
 * Boundary Traversal
 *
 * Brief Explanation:
 * 1. Maintain four boundaries:
 *    top, bottom, left and right.
 *
 * 2. Traverse the top row from left to right.
 *    Increment the top boundary.
 *
 * 3. Traverse the right column from top to bottom.
 *    Decrement the right boundary.
 *
 * 4. Traverse the bottom row from right to left
 *    if rows are still remaining.
 *    Decrement the bottom boundary.
 *
 * 5. Traverse the left column from bottom to top
 *    if columns are still remaining.
 *    Increment the left boundary.
 *
 * 6. Repeat until all boundaries cross.
 *
 * Time Complexity: O(m * n)
 * Every matrix element is visited exactly once.
 *
 * Space Complexity: O(1) auxiliary space.
 * Excluding the result list, only four boundary variables
 * are used.
 *
 * Result Space Complexity: O(m * n)
 * To store all matrix elements in the answer list.
 */

import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> ans = new ArrayList<>();

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {

            // Left to Right
            for (int i = left; i <= right; i++) {
                ans.add(matrix[top][i]);
            }
            top++;

            // Top to Bottom
            for (int i = top; i <= bottom; i++) {
                ans.add(matrix[i][right]);
            }
            right--;

            // Right to Left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    ans.add(matrix[bottom][i]);
                }
                bottom--;
            }

            // Bottom to Top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    ans.add(matrix[i][left]);
                }
                left++;
            }
        }

        return ans;
    }
}