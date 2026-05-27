import java.util.*;
/*分割等和子集
dp[j]:是否可以凑出和为j
对于数组num,如果dp[j-num]==true，说明能凑出
dp[j]=dp[j]or dp[j-num]//1.选择num,只有dp[j-num]成立即可，2.不选num，只要dp[j]之前能凑出j
 */
public class hot100_416 {
    public static boolean canPartition(int[] nums) {

        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        // 奇数一定无法平分
        if (sum % 2 != 0) {
            return false;
        }

        int target = sum / 2;

        // dp[j]：是否能组成j
        boolean[] dp = new boolean[target + 1];

        dp[0] = true;

        // 遍历数字
        for (int num : nums) {

            // 倒序遍历（0-1背包）
            for (int j = target; j >= num; j--) {

                dp[j] = dp[j] || dp[j - num];
            }
        }

        return dp[target];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println(canPartition(nums));
    }
}
