import java.util.*;

/*
 * Problem: Merge Intervals
 * LeetCode: 56
 *
 * Approach: Sorting + Greedy
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

class MergeIntervals {
    public int[][] merge(int[][] intervals) {

        // Sort intervals based on starting point
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // Store merged intervals
        List<int[]> ans = new ArrayList<>();

        // Traverse all intervals
        for (int i = 0; i < intervals.length; i++) {

            // If no overlap, add the interval
            if (ans.isEmpty() ||
                intervals[i][0] > ans.get(ans.size() - 1)[1]) {

                ans.add(intervals[i]);
            }

            // Merge overlapping intervals
            else {
                ans.get(ans.size() - 1)[1] =
                    Math.max(ans.get(ans.size() - 1)[1],
                             intervals[i][1]);
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}