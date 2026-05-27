import java.util.*;
/*零钱兑换，完全背包
3
1 2 5
11
输出3
 */
public class hot100_322 {
    public static int coinChange(int[] coins, int amount) {

        // dp[i]：凑成i的最少硬币数
        int[] dp = new int[amount + 1];

        // 初始化
        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0;

        // 遍历金额
        for (int i = 1; i <= amount; i++) {

            // 枚举硬币
            for (int coin : coins) {

                // 能够选择当前硬币
                if (i >= coin && dp[i - coin] != Integer.MAX_VALUE) {

                    dp[i] = Math.min(
                            dp[i],
                            dp[i - coin] + 1
                    );
                }
            }
        }

        return dp[amount] == Integer.MAX_VALUE
                ? -1
                : dp[amount];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 硬币种类数
        int n = sc.nextInt();

        int[] coins = new int[n];

        // 输入硬币
        for (int i = 0; i < n; i++) {
            coins[i] = sc.nextInt();
        }

        // 目标金额
        int amount = sc.nextInt();

        System.out.println(coinChange(coins, amount));
    }
}