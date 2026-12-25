public class MedianOfTwoSortedArrays {

    /*
     * Algorithm: Binary Search on Partition
     *
     * Time Complexity: O(log(min(m, n)))
     * Space Complexity: O(1)
     *
     * Explanation:
     * Binary search is performed on the smaller array.
     * Both arrays are divided into two equal halves.
     * We adjust the partitions until the left-side
     * elements are smaller than the right-side elements.
     */

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = 0;
        int high = m;

        while (low <= high) {

            int cut1 = (low + high) / 2;
            int cut2 = (m + n + 1) / 2 - cut1;

            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
            int right1 = (cut1 == m) ? Integer.MAX_VALUE : nums1[cut1];

            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
            int right2 = (cut2 == n) ? Integer.MAX_VALUE : nums2[cut2];

            // Check whether the partition is correct
            if (left1 <= right2 && left2 <= right1) {

                // Odd total length
                if ((m + n) % 2 == 1) {
                    return Math.max(left1, left2);
                }

                // Even total length
                return ((long) Math.max(left1, left2)
                        + Math.min(right1, right2)) / 2.0;
            }

            // Move binary search towards the left
            else if (left1 > right2) {
                high = cut1 - 1;
            }

            // Move binary search towards the right
            else {
                low = cut1 + 1;
            }
        }

        return 0.0;
    }
}