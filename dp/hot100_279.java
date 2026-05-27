import java.util.*;
/*完全平方数
输入 12 输出 3
先使用一个平方数 j*j，剩余：i - j*j，再加上当前这个平方数：+1
dp[i]=min(dp[i],dp[i−j*j]+1)
*/
public class hot100_279 {
    public static int numSquares(int n) {

        // dp[i]：组成i的最少平方数数量
        int[] dp = new int[n + 1];

        // 初始化为最大值
        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0;

        // 遍历每个数字
        for (int i = 1; i <= n; i++) {

            // 枚举平方数
            for (int j = 1; j * j <= i; j++) {

                dp[i] = Math.min(
                        dp[i],
                        dp[i - j * j] + 1
                );
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(numSquares(n));
    }
}
