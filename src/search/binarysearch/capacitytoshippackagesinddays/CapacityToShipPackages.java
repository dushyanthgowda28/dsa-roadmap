package search.binarysearch.capacitytoshippackagesinddays;

public class CapacityToShipPackages {
    public static int shipWithinDays(int[] weights, int days) {

        int left = 0;
        int right = 0;

        // Find minimum and maximum possible capacity
        for (int weight : weights) {
            left = Math.max(left, weight);
            right += weight;
        }

        int ans = right;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            int requiredDays = 1;
            int currentLoad = 0;

            // Calculate days required for this capacity
            for (int weight : weights) {

                if (currentLoad + weight > mid) {
                    requiredDays++;
                    currentLoad = 0;
                }

                currentLoad += weight;
            }

            if (requiredDays <= days) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] weights = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int days = 5;

        System.out.println(shipWithinDays(weights, days));
    }
}
