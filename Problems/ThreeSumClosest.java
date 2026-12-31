import java.util.Arrays;

public class ThreeSumClosest {

    public static int threeSumClosest(int[] nums, int target) {

        Arrays.sort(nums);

        int n = nums.length;

        int closestSum = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < n - 2; i++) {

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                // Update the closest sum
                if (Math.abs((long) sum - target) <
                    Math.abs((long) closestSum - target)) {

                    closestSum = sum;
                }

                // Exact target found
                if (sum == target) {
                    return target;
                }

                // Move pointers
                else if (sum < target) {
                    left++;
                }

                else {
                    right--;
                }
            }
        }

        return closestSum;
    }

    public static void main(String[] args) {

        int[] nums = {-1, 2, 1, -4};

        int target = 1;

        int result = threeSumClosest(nums, target);

        System.out.println("Closest Sum: " + result);
    }
}

/*
Algorithm: Sorting + Two Pointers

Time Complexity: O(n^2)
Space Complexity: O(1) auxiliary space
(excluding sorting implementation details)
*/