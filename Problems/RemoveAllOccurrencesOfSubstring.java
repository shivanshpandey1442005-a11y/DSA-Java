/*
 * Problem: Remove All Occurrences of a Substring
 * LeetCode: 1910
 * Approach: StringBuilder (Stack Technique)
 * Time Complexity: O(n * m)
 * Space Complexity: O(n)
 */

public class RemoveAllOccurrencesOfSubstring {

    public String removeOccurrences(String s, String part) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            result.append(s.charAt(i));

            if (result.length() >= part.length() &&
                result.substring(result.length() - part.length()).equals(part)) {

                result.delete(
                    result.length() - part.length(),
                    result.length()
                );
            }
        }

        return result.toString();
    }
}