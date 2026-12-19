import java.util.Arrays;
public class PermutationInString {

    /*
     * LeetCode 567: Permutation in String
     *
     * Approach:
     * Sliding Window + Frequency Array
     *
     * Time Complexity: O(n + m)
     * Space Complexity: O(1)
     *
     * Explanation:
     * 1. Store the frequency of characters in s1.
     * 2. Create a window of size s1.length() in s2.
     * 3. Compare character frequencies of both strings.
     * 4. Slide the window one position at a time.
     * 5. Add the incoming character and remove the outgoing character.
     * 6. If both frequency arrays match, return true.
     */

    public static boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1Count = new int[26];
        int[] windowCount = new int[26];

        for (int i = 0; i < s1.length(); i++) {

            s1Count[s1.charAt(i) - 'a']++;
            windowCount[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(s1Count, windowCount)) {
            return true;
        }

        for (int i = s1.length(); i < s2.length(); i++) {

            windowCount[s2.charAt(i) - 'a']++;

            windowCount[s2.charAt(i - s1.length()) - 'a']--;

            if (Arrays.equals(s1Count, windowCount)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        String s1 = "ab";
        String s2 = "eidbaooo";

        System.out.println(checkInclusion(s1, s2));
    }
}