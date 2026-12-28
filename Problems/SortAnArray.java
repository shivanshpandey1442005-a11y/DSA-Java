/*
 * LeetCode 912: Sort an Array
 *
 * Algorithm: Heap Sort
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(1)
 */

public class SortAnArray {

    public int[] sortArray(int[] nums) {

        int n = nums.length;

        // Step 1: Build Max Heap.
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(nums, n, i);
        }

        // Step 2: Extract elements from heap.
        for (int i = n - 1; i > 0; i--) {

            // Move largest element to the end.
            int temp = nums[0];
            nums[0] = nums[i];
            nums[i] = temp;

            // Restore heap property.
            heapify(nums, i, 0);
        }

        return nums;
    }

    // Maintains Max Heap property.
    private void heapify(int[] nums, int size, int root) {

        int largest = root;

        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < size && nums[left] > nums[largest]) {
            largest = left;
        }

        if (right < size && nums[right] > nums[largest]) {
            largest = right;
        }

        if (largest != root) {

            int temp = nums[root];
            nums[root] = nums[largest];
            nums[largest] = temp;

            heapify(nums, size, largest);
        }
    }
}