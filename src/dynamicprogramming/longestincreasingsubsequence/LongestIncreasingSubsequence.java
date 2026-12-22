package dynamicprogramming.longestincreasingsubsequence;

public class LongestIncreasingSubsequence {
    public static int lengthOfLIS(int[] nums) {

        int n = nums.length;

        int[] dp = new int[n];

        // Every element itself is an LIS of length 1
        for (int i = 0; i < n; i++) {
            dp[i] = 1;
        }

        int maxLength = 1;

        for (int i = 1; i < n; i++) {

            for (int j = 0; j < i; j++) {

                if (nums[j] < nums[i]) {

                    dp[i] = Math.max(
                            dp[i],
                            1 + dp[j]
                    );
                }
            }

            maxLength = Math.max(maxLength, dp[i]);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};

        System.out.println(lengthOfLIS(nums));
    }

}


//Complexity	Value
//Time	O(n²)
//Space	O(n)
//- Outer loop executes n times.
//- Inner loop checks previous elements.
//- DP array requires n additional spaces.