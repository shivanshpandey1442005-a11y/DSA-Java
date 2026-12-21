/*
 * LeetCode 1392: Longest Happy Prefix
 *
 * Approach:
 * KMP Algorithm (Knuth-Morris-Pratt)
 * Using LPS (Longest Prefix Suffix) Array
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 *
 * Explanation:
 * 1. Create an LPS array to store the longest proper
 *    prefix which is also a suffix for each position.
 *
 * 2. Start comparing characters from index 1.
 *
 * 3. If characters match, increase the length and
 *    update the LPS array.
 *
 * 4. If characters do not match, use the previous
 *    LPS value to avoid unnecessary comparisons.
 *
 * 5. The last element of the LPS array gives the
 *    length of the longest happy prefix.
 *
 * 6. Return the corresponding prefix of the string.
 */

public class LongestHappyPrefix {

    public String longestPrefix(String s) {

        int n = s.length();

        int[] lps = new int[n];

        int len = 0;
        int i = 1;

        while (i < n) {

            if (s.charAt(i) == s.charAt(len)) {

                len++;
                lps[i] = len;
                i++;

            } else {

                if (len != 0) {

                    len = lps[len - 1];

                } else {

                    lps[i] = 0;
                    i++;

                }
            }
        }

        return s.substring(0, lps[n - 1]);
    }
}