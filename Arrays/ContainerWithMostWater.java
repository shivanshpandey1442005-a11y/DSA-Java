/*
 * LeetCode Problem: 11
 * Problem Name: Container With Most Water
 *
 * Approach: Two Pointers
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Explanation:
 * We use two pointers, one at the beginning and
 * one at the end of the array.
 *
 * Calculate the area using the minimum height
 * multiplied by the distance between the pointers.
 *
 * Move the pointer with the smaller height inward
 * to potentially find a larger area.
 *
 * Continue until both pointers meet.
 */

public class ContainerWithMostWater {

    public int maxArea(int[] height) {

        int left = 0;
        int right = height.length - 1;

        int maxWater = 0;

        while (left < right) {

            int width = right - left;

            int currentHeight = Math.min(height[left], height[right]);

            int area = width * currentHeight;

            maxWater = Math.max(maxWater, area);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }
}