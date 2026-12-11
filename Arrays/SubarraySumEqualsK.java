/*
 * LeetCode 560: Subarray Sum Equals K
 *
 * Approach:
 * Prefix Sum + HashMap
 *
 * Brief Explanation:
 * 1. Maintain a running prefix sum while traversing the array.
 * 2. Store the frequency of each prefix sum in a HashMap.
 * 3. Check whether (sum - k) exists in the HashMap.
 * 4. If it exists, add its frequency to count.
 * 5. Update the frequency of the current prefix sum.
 *
 * Initial Condition:
 * map.put(0, 1) handles subarrays starting from index 0.
 *
 * Time Complexity: O(n)
 * Each array element is processed once.
 *
 * Space Complexity: O(n)
 * HashMap can store up to n distinct prefix sums.
 */

import java.util.*;

class Solution {
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            sum += nums[i];

            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}
