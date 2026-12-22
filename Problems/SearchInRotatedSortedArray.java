/*
Problem: 33. Search in Rotated Sorted Array

Algorithm: Modified Binary Search

Approach:
1. Initialize left and right pointers.
2. Calculate the middle index.
3. If the middle element equals target, return mid.
4. Check which half is sorted.
5. If the left half is sorted, check whether
   target belongs to that half.
6. Otherwise, search in the right half.
7. Repeat until target is found or search ends.

Time Complexity: O(log n)
Space Complexity: O(1)
*/

public class SearchInRotatedSortedArray {

    public int search(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            // Target found
            if (nums[mid] == target) {
                return mid;
            }

            // Check if left half is sorted
            if (nums[left] <= nums[mid]) {

                // Check whether target exists in left half
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }

            // Right half is sorted
            else {

                // Check whether target exists in right half
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
}