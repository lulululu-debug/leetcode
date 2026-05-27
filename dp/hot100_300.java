import java.util.*;
/*最长递增子序列
8
10 9 2 5 3 7 101 18
输出4
 */
public class hot100_300 {
    public static int lengthOfLIS(int[] nums){
         int n = nums.length;

        // dp[i]：以nums[i]结尾的LIS长度
        int[] dp = new int[n];

        // 初始化
        Arrays.fill(dp, 1);

        int ans = 1;

        // 枚举当前位置
        for (int i = 1; i < n; i++) {

            // 枚举之前位置
            for (int j = 0; j < i; j++) {

                // 可以接在后面
                if (nums[j] < nums[i]) {

                    dp[i] = Math.max(
                            dp[i],
                            dp[j] + 1
                    );
                }
            }

            ans = Math.max(ans, dp[i]);
        }

        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println(lengthOfLIS(nums));
    }
}
