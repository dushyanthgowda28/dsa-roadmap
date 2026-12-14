package dynamicprogramming.coinchange;

import java.util.Arrays;

public class CoinChange {

    public static int coinChange(int[] coins, int amount) {

        int[] dp = new int[amount + 1];

        // Initialize all values with infinity
        Arrays.fill(dp, amount + 1);

        // Base case: 0 coins required for amount 0
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {

            for (int coin : coins) {

                if (i >= coin) {

                    dp[i] = Math.min(
                            dp[i],
                            1 + dp[i - coin]
                    );
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {

        int[] coins = {1, 2, 5};
        int amount = 11;

        int result = coinChange(coins, amount);

        System.out.println("Minimum coins required: " + result);
    }
}


//- Time Complexity: O(amount × number of coins)
//- Space Complexity: O(amount) (auxiliary space)