import java.util.HashSet;

/*
 * Problem: Longest Substring Without Repeating Characters
 * LeetCode: 3
 *
 * Approach: Sliding Window + HashSet
 *
 * Time Complexity: O(n)
 * Space Complexity: O(min(n, k))
 * k = Character set size
 */

class LongestSubstring {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        // Traverse the string
        for (int right = 0; right < s.length(); right++) {

            // Remove duplicate characters
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            // Add current character
            set.add(s.charAt(right));

            // Update maximum length
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}