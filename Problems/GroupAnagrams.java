import java.util.*;

public class GroupAnagrams {

    /*
     * LeetCode 49: Group Anagrams
     *
     * Approach:
     * HashMap + Sorting
     *
     * Time Complexity: O(n * k log k)
     * Space Complexity: O(n * k)
     *
     * Where:
     * n = Number of strings
     * k = Maximum length of a string
     *
     * Explanation:
     * 1. Create a HashMap to store anagrams.
     * 2. Convert each string into a character array.
     * 3. Sort the character array.
     * 4. Convert the sorted array into a String (key).
     * 5. Store the original string against that key.
     * 6. Strings having the same sorted key belong to
     *    the same anagram group.
     * 7. Return all groups.
     */

    public static List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : strs) {

            // Convert string into character array
            char[] chars = s.toCharArray();

            // Sort characters
            Arrays.sort(chars);

            // Create key from sorted characters
            String key = new String(chars);

            // Create group if key does not exist
            map.putIfAbsent(key, new ArrayList<>());

            // Add original string to its group
            map.get(key).add(s);
        }

        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {

        String[] strs = {
            "eat", "tea", "tan", "ate", "nat", "bat"
        };

        List<List<String>> result = groupAnagrams(strs);

        System.out.println(result);
    }
}