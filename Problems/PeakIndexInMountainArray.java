/*
Problem: 852. Peak Index in a Mountain Array

Algorithm: Binary Search

Approach:
1. Initialize left and right pointers.
2. Find the middle element.
3. If arr[mid] < arr[mid + 1],
   move towards the right.
4. Otherwise, move towards the left.
5. When left == right, the peak is found.

Time Complexity: O(log n)
Space Complexity: O(1)
*/

public class PeakIndexInMountainArray {

    public int peakIndexInMountainArray(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int mid = left + (right - left) / 2;

            // Check whether we are on the increasing side
            if (arr[mid] < arr[mid + 1]) {
                left = mid + 1;
            } 
            // Peak is at mid or towards the left
            else {
                right = mid;
            }
        }

        return left;
    }
}