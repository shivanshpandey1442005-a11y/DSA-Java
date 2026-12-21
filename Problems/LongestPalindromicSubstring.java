/*
 * Problem: 5. Longest Palindromic Substring
 *
 * Algorithm: Expand Around Center
 *
 * Approach:
 * 1. Consider every character as the center of a palindrome.
 * 2. Expand outward while characters on both sides match.
 * 3. Check both odd-length and even-length palindromes.
 * 4. Store the starting and ending indexes of the longest palindrome.
 * 5. Return the longest palindromic substring.
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(1) auxiliary space
 */

public class LongestPalindromicSubstring {

    public String longestPalindrome(String s) {

        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {

            // Check odd-length palindrome
            int len1 = expand(s, i, i);

            // Check even-length palindrome
            int len2 = expand(s, i, i + 1);

            int len = Math.max(len1, len2);

            // Update longest palindrome indexes
            if (len > end - start + 1) {

                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }

        return s.substring(start, end + 1);
    }

    // Expands around the given center
    private int expand(String s, int left, int right) {

        while (left >= 0 && right < s.length()
                && s.charAt(left) == s.charAt(right)) {

            left--;
            right++;
        }

        return right - left - 1;
    }
}