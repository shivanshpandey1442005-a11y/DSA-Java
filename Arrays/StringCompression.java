/*
 * Problem: String Compression
 * LeetCode: 443
 * Approach: Two Pointers (Read & Write)
 * Time Complexity: O(n)
 * Space Complexity: O(1) auxiliary space
 */

public class StringCompression {

    public int compress(char[] chars) {

        int read = 0;
        int write = 0;

        while (read < chars.length) {

            char current = chars[read];
            int count = 0;

            // Count consecutive repeating characters
            while (read < chars.length && chars[read] == current) {
                read++;
                count++;
            }

            // Write the character
            chars[write++] = current;

            // Write count if greater than 1
            if (count > 1) {

                String num = String.valueOf(count);

                for (char digit : num.toCharArray()) {
                    chars[write++] = digit;
                }
            }
        }

        return write;
    }
}