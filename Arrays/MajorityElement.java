
/*
 * LeetCode 169 - Majority Element
 *
 * Approach: Boyer-Moore Voting Algorithm
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class MajorityElement {

    public int majorityElement(int[] nums) {

        int candidate = 0;
        int count = 0;

        for (int num : nums) {

            if (count == 0) {
                candidate = num;
            }

            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        return candidate;
    }
}