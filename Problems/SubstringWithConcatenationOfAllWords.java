import java.util.*;

public class SubstringWithConcatenationOfAllWords {

    public static List<Integer> findSubstring(String s, String[] words) {

        List<Integer> result = new ArrayList<>();

        if (s.length() == 0 || words.length == 0) {
            return result;
        }

        int wordLen = words[0].length();
        int wordCount = words.length;
        int totalLen = wordLen * wordCount;

        if (s.length() < totalLen) {
            return result;
        }

        // Store required frequency of words
        Map<String, Integer> required = new HashMap<>();

        for (String word : words) {
            required.put(word, required.getOrDefault(word, 0) + 1);
        }

        // Check each possible offset
        for (int offset = 0; offset < wordLen; offset++) {

            int left = offset;
            int right = offset;
            int count = 0;

            Map<String, Integer> seen = new HashMap<>();

            while (right + wordLen <= s.length()) {

                String word = s.substring(right, right + wordLen);

                right += wordLen;

                if (!required.containsKey(word)) {

                    seen.clear();
                    count = 0;
                    left = right;

                } else {

                    seen.put(word, seen.getOrDefault(word, 0) + 1);

                    count++;

                    // Remove extra occurrences
                    while (seen.get(word) > required.get(word)) {

                        String leftWord = s.substring(left, left + wordLen);

                        seen.put(leftWord, seen.get(leftWord) - 1);

                        left += wordLen;
                        count--;
                    }

                    // Check if all words are matched
                    if (count == wordCount) {

                        result.add(left);

                        String leftWord = s.substring(left, left + wordLen);

                        seen.put(leftWord, seen.get(leftWord) - 1);

                        left += wordLen;
                        count--;
                    }
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {

        String s = "barfoothefoobarman";

        String[] words = {"foo", "bar"};

        List<Integer> result = findSubstring(s, words);

        System.out.println(result);
    }
}