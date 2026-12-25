public class RomanToInteger {

    /*
     * Algorithm: Greedy + Right-to-Left Traversal
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     *
     * Explanation:
     * Traverse the Roman numeral from right to left.
     * If the current value is smaller than the previous
     * value, subtract it; otherwise, add it.
     */

    public int romanToInt(String s) {

        int result = 0;
        int prev = 0;

        for (int i = s.length() - 1; i >= 0; i--) {

            int current = 0;

            // Convert Roman character into integer
            switch (s.charAt(i)) {

                case 'I':
                    current = 1;
                    break;

                case 'V':
                    current = 5;
                    break;

                case 'X':
                    current = 10;
                    break;

                case 'L':
                    current = 50;
                    break;

                case 'C':
                    current = 100;
                    break;

                case 'D':
                    current = 500;
                    break;

                case 'M':
                    current = 1000;
                    break;
            }

            // Apply addition or subtraction rule
            if (current < prev) {
                result -= current;
            } 
            else {
                result += current;
            }

            prev = current;
        }

        return result;
    }
}