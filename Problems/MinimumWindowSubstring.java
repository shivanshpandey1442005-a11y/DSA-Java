public class MinimumWindowSubstring {

    /*
     * LeetCode 76: Minimum Window Substring
     *
     * Approach:
     * Sliding Window + Frequency Array
     *
     * Time Complexity: O(n + m)
     * Space Complexity: O(1)
     *
     * Explanation:
     * 1. Store the frequency of characters in t.
     * 2. Expand the window using the right pointer.
     * 3. Decrease the frequency of each character.
     * 4. When all required characters are found,
     *    shrink the window using the left pointer.
     * 5. Update the minimum window whenever a
     *    smaller valid substring is found.
     * 6. Return the minimum window substring.
     */

    public String minWindow(String s, String t) {

        if (s.length() < t.length()) {
            return "";
        }

        int[] freq = new int[128];

        for (char c : t.toCharArray()) {
            freq[c]++;
        }

        int left = 0;
        int required = t.length();

        int minLength = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            char current = s.charAt(right);

            if (freq[current] > 0) {
                required--;
            }

            freq[current]--;

            while (required == 0) {

                if (right - left + 1 < minLength) {

                    minLength = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);

                freq[leftChar]++;

                if (freq[leftChar] > 0) {
                    required++;
                }

                left++;
            }
        }

        return minLength == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLength);
    }

    public static void main(String[] args) {

        MinimumWindowSubstring obj = new MinimumWindowSubstring();

        String s = "ADOBECODEBANC";
        String t = "ABC";

        System.out.println(obj.minWindow(s, t));
    }
}