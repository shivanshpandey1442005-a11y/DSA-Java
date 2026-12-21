/*
 * Problem: 7. Reverse Integer
 * Approach: Mathematical Approach (Digit Extraction)
 *
 * Algorithm:
 * 1. Extract the last digit using x % 10.
 * 2. Remove the last digit using x / 10.
 * 3. Append the extracted digit to the reversed number.
 * 4. Check integer overflow before updating the result.
 * 5. Return 0 if the reversed number exceeds 32-bit limits.
 *
 * Time Complexity: O(log10(n))
 * Space Complexity: O(1)
 */

public class ReverseInteger {

    public int reverse(int x) {

        int rev = 0;

        while (x != 0) {

            // Extract last digit
            int digit = x % 10;

            // Remove last digit
            x = x / 10;

            // Check positive integer overflow
            if (rev > Integer.MAX_VALUE / 10 ||
                (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            // Check negative integer overflow
            if (rev < Integer.MIN_VALUE / 10 ||
                (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            // Build reversed number
            rev = rev * 10 + digit;
        }

        return rev;
    }
}