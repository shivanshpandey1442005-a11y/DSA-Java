public class LongestCommonPrefix {

    /*
     * LeetCode 14: Longest Common Prefix
     *
     * Approach:
     * Vertical Scanning
     *
     * Time Complexity: O(n * m)
     * Space Complexity: O(1)
     *
     * Explanation:
     * 1. Take the first string as the reference.
     * 2. Compare each character with the same
     *    position in all other strings.
     * 3. If a mismatch occurs or a string ends,
     *    return the prefix before that position.
     * 4. If all characters match, return the
     *    complete first string.
     */

    public String longestCommonPrefix(String[] strs) {

        String first = strs[0];

        for (int i = 0; i < first.length(); i++) {

            char current = first.charAt(i);

            for (int j = 1; j < strs.length; j++) {

                if (i >= strs[j].length() ||
                    strs[j].charAt(i) != current) {

                    return first.substring(0, i);
                }
            }
        }

        return first;
    }

    public static void main(String[] args) {

        LongestCommonPrefix obj = new LongestCommonPrefix();

        String[] strs = {"flower", "flow", "flight"};

        System.out.println(obj.longestCommonPrefix(strs));
    }
}