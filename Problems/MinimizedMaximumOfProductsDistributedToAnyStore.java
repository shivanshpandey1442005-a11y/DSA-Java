public class MinimizedMaximumOfProductsDistributedToAnyStore {

    public static int minimizedMaximum(int n, int[] quantities) {

        int low = 1;
        int high = 0;

        // Find maximum quantity
        for (int q : quantities) {
            high = Math.max(high, q);
        }

        while (low < high) {

            int mid = low + (high - low) / 2;

            long stores = 0;

            // Calculate the number of stores required
            for (int q : quantities) {

                stores += (q + mid - 1) / mid;
            }

            if (stores <= n) {

                // Possible answer, try smaller maximum
                high = mid;

            } else {

                // Need more stores, increase maximum
                low = mid + 1;
            }
        }

        return low;
    }

    public static void main(String[] args) {

        int n = 6;
        int[] quantities = {11, 6};

        System.out.println(minimizedMaximum(n, quantities));
    }
}