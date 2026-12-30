import java.util.Arrays;

public class CountTheNumberOfInversions {

    private static final int MOD = 1_000_000_007;

    public static int numberOfPermutations(
            int n, int[][] requirements) {

        int[] required = new int[n];

        Arrays.fill(required, -1);

        for (int[] req : requirements) {
            required[req[0]] = req[1];
        }

        int maxInv = n * (n - 1) / 2;

        long[] dp = new long[maxInv + 1];

        dp[0] = 1;

        int limit = 0;

        for (int i = 1; i <= n; i++) {

            long[] next = new long[maxInv + 1];

            long window = 0;

            int newLimit = limit + i - 1;

            for (int j = 0; j <= newLimit; j++) {

                window = (window + dp[j]) % MOD;

                if (j >= i) {
                    window = (window - dp[j - i] + MOD) % MOD;
                }

                next[j] = window;
            }

            int end = i - 1;

            if (required[end] != -1) {

                int target = required[end];

                if (target > newLimit) {
                    return 0;
                }

                long ways = next[target];

                Arrays.fill(next, 0);

                next[target] = ways;
            }

            dp = next;
            limit = newLimit;
        }

        int target = required[n - 1] == -1
                ? limit
                : required[n - 1];

        return (int) dp[target];
    }

    public static void main(String[] args) {

        int n = 3;

        int[][] requirements = {
            {2, 2},
            {0, 0}
        };

        System.out.println(
            numberOfPermutations(n, requirements)
        );
    }
}