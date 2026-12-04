
/*
 * LeetCode Problem: 53
 * Problem Name: Maximum Subarray
 *
 * Approach: Kadane's Algorithm
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Explanation:
 * 1. Maintain a running sum and maximum sum.
 * 2. Add each element to the running sum.
 * 3. Update maxSum whenever a larger sum is found.
 * 4. Reset the running sum to 0 if it becomes negative.
 */

public class KadanesAlgorithm {

    public int maxSubArray(int[] nums) {
        int sum = 0;
        int maxSum = nums[0];

        for (int num : nums) {
            sum += num;
            maxSum = Math.max(maxSum, sum);

            if (sum < 0) {
                sum = 0;
            }
        }

        return maxSum;
    }
}
