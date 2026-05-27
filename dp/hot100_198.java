import java.util.*;
/*打家劫舍
dp[i]=max(dp[i−1],dp[i−2]+nums[i])
5
2 7 9 3 1
输出12
 */
public class hot100_198 {
    public static int rob(int[] nums) {

        int n = nums.length;

        // 特殊情况
        if (n == 1) {
            return nums[0];
        }

        // dp[i]：偷到第i家时的最大金额
        int[] dp = new int[n];

        // 初始化
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        // 状态转移
        for (int i = 2; i < n; i++) {

            dp[i] = Math.max(
                    dp[i - 1],              // 不偷当前
                    dp[i - 2] + nums[i]    // 偷当前
            );
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println(rob(nums));
    }
}