import java.util.*;

public class PalindromePartitioning {

    static List<List<String>> result = new ArrayList<>();
    static boolean[][] palindrome;

    public static List<List<String>> partition(String s) {

        int n = s.length();

        palindrome = new boolean[n][n];

        // Precompute palindrome substrings using DP
        for (int i = n - 1; i >= 0; i--) {

            for (int j = i; j < n; j++) {

                if (s.charAt(i) == s.charAt(j) &&
                    (j - i <= 2 || palindrome[i + 1][j - 1])) {

                    palindrome[i][j] = true;
                }
            }
        }

        backtrack(s, 0, new ArrayList<>());

        return result;
    }

    static void backtrack(String s, int start,
                          List<String> path) {

        if (start == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int end = start; end < s.length(); end++) {

            if (palindrome[start][end]) {

                path.add(s.substring(start, end + 1));

                backtrack(s, end + 1, path);

                // Remove last substring
                path.remove(path.size() - 1);
            }
        }
    }

    public static void main(String[] args) {

        String s = "aab";

        List<List<String>> answer = partition(s);

        System.out.println(answer);
    }
}