/*
 * LeetCode 287: Find the Duplicate Number
 *
 * Problem:
 * Given an array containing n + 1 integers where each integer
 * is in the range [1, n], find the only repeated number.
 *
 * Constraints:
 * 1. Do not modify the original array.
 * 2. Use only constant extra space.
 *
 * Approach: Floyd's Cycle Detection Algorithm
 * (Tortoise and Hare Algorithm)
 *
 * Explanation:
 * Treat each array element as a pointer to another index.
 * This creates a linked-list-like structure containing a cycle.
 *
 * Phase 1:
 * Use two pointers:
 * - Slow moves one step at a time.
 * - Fast moves two steps at a time.
 * They eventually meet inside the cycle.
 *
 * Phase 2:
 * Reset slow to nums[0].
 * Move both pointers one step at a time.
 * Their meeting point is the duplicate number.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * No modification of the original array.
 */

class Solution {
    public int findDuplicate(int[] nums) {

        // Phase 1: Detect the cycle
        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Phase 2: Find the entrance of the cycle
        slow = nums[0];

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        // Return the duplicate number
        return slow;
    }
}