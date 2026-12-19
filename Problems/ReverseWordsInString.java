/*
 * Problem: Reverse Words in a String
 * LeetCode: 151
 * Approach: Split + Reverse
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

public class ReverseWordsInString {

    public String reverseWords(String s) {

        String[] words = s.trim().split("\\s+");

        StringBuilder result = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {

            result.append(words[i]);

            if (i > 0) {
                result.append(" ");
            }
        }

        return result.toString();
    }
}