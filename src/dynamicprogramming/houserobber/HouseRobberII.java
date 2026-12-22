package dynamicprogramming.houserobber;

public class HouseRobberII {
    public static int rob(int[] nums) {

        int n = nums.length;

        if (n == 0) return 0;

        if (n == 1) return nums[0];

        // Exclude last house
        int case1 = robRange(nums, 0, n - 2);

        // Exclude first house
        int case2 = robRange(nums, 1, n - 1);

        return Math.max(case1, case2);
    }

    public static int robRange(int[] nums, int start, int end) {

        int prev2 = 0;
        int prev1 = 0;

        for (int i = start; i <= end; i++) {

            int current = Math.max(
                    prev1,
                    nums[i] + prev2
            );

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    public static void main(String[] args) {

        int[] nums = {2, 3, 2};

        System.out.println(rob(nums));
    }
}
